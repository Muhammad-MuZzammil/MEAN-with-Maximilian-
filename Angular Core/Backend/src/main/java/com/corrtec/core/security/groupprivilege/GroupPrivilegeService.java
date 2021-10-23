package com.corrtec.core.security.groupprivilege;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel;
import com.corrtec.core.security.policyprivilege.PolicyPrivilegeModel;
import com.corrtec.core.security.policyprivilege.PolicyPrivilegeService;

/**
 * The service class for the {@link com.corrtec.core.security.groupprivilege.GroupPrivilegeModel GroupPrivilegeModel} entity. <br>
 * This class has some specific implementations related to attachment and detachment of Privileges to User Groups. 
 * @author Taimoor Adil
 */
@Service
public class GroupPrivilegeService extends BaseService<GroupPrivilegeModel>{
	
	private PolicyPrivilegeService policyPrivilegeService;
	ILoggerService logger;
	
	GroupPrivilegeRepository groupPrivilegeRepository;
	
	@Autowired
	public GroupPrivilegeService(GroupPrivilegeRepository groupPrivilegeRepository,
								 PolicyPrivilegeService policyPrivilegeService, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(groupPrivilegeRepository, logger);
		tableID = EnmSysTable.COLLATERAL; //Setting base class's TableID / ModuleID for audit logging
		
		this.policyPrivilegeService = policyPrivilegeService;
		this.groupPrivilegeRepository = groupPrivilegeRepository;
	}

	@Override
	public long getSysSeq(GroupPrivilegeModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(GroupPrivilegeModel objModel) {
		
		return 0; //objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(GroupPrivilegeModel objModel, int version) {
		
		 // objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(GroupPrivilegeModel objModel, int status) {
		
		 // objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(GroupPrivilegeModel objModel)	{return -1;	};
	 
	
	/**
	 * This method associates / attaches privileges to a user group, in the {@link com.corrtec.core.security.groupprivilege.GroupPrivilegeModel GroupPrivilegeModel} entity. <br> 
	 * @param objModel Model object containing User Group Privileges.
	 * @return The model object containing the newly added user group privileges association.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Iterable<GroupPrivilegeModel> add(List<GroupPrivilegeModel> objModel) {

		taskID = EnmSysTask.ADD;
		AuthorizeUserAspect.authorizeUser(tableID, taskID);
		
		System.out.println("**********====== GROUP PRIVILEGE FOR UPDATE======************");
		System.out.println(objModel);
	
		groupPrivilegeRepository.deleteByGroupSysSeq(objModel.get(0).getGroupSysSeq());
		
		Iterable<GroupPrivilegeModel> modelObject = groupPrivilegeRepository.saveAll(objModel);

		createSetupLog(objModel.get(0).getGroupSysSeq());

		
		return modelObject;
	}
	
	
	/**
	 * TODO
	 * @param id
	 * @param policySysSeq
	 * @return
	 */
	
	public List<GroupPrivilegeDto> getAndSetGroupPrivileges(long id, long policySysSeq)
	{
		List<PolicyPrivilegeModel> policyPrivilegeModel2 = iterableToCollection(policyPrivilegeService.getAll()); //moduleAssignmentService.getGroupPrivileges();
		
		List<PolicyPrivilegeModel> policyPrivilegeModel = policyPrivilegeModel2.stream().filter(polModel -> polModel.getPolicySysSeq() == policySysSeq).collect(Collectors.toList());
		List<GroupPrivilegeModel> groupPrivilegeModel2 = iterableToCollection(getAll());
		List<GroupPrivilegeModel> groupPrivilegeModel = groupPrivilegeModel2.stream().filter(grpModel -> grpModel.getGroupSysSeq() == id).collect(Collectors.toList());
		
		//System.out.println("======= FILTERED MODELs ==========");
		//System.out.println(policyPrivilegeModel);
		//System.out.println(groupPrivilegeModel);
		
		
		List<GroupPrivilegeDto> modAssignment = prepareModuleAssignment(new ArrayList<GroupPrivilegeDto>(), policyPrivilegeModel,groupPrivilegeModel, 1);
		return modAssignment;
	}
	
	/**
	 * TODO
	 * @param topLevelDto
	 * @param policyPrivilegeModel
	 * @param groupPrivilegeModel
	 * @param iLevel
	 * @return
	 */
	public List<GroupPrivilegeDto>  prepareModuleAssignment(List<GroupPrivilegeDto> topLevelDto, List<PolicyPrivilegeModel> policyPrivilegeModel,List<GroupPrivilegeModel> groupPrivilegeModel,Integer iLevel)
	 {
		
		 
		
		List<PolicyPrivilegeModel> listTopLevel = policyPrivilegeModel.stream().filter(arg -> arg.getTableModel().getModuleSysSeq() == iLevel).collect(Collectors.toList());
		
		if (listTopLevel.size() <= 0) return null;
		
//		System.out.println("======= LEVEL # ==========");
//		System.out.println(iLevel);
		
		
		
		topLevelDto.add(new GroupPrivilegeDto (Long.toString(listTopLevel.get(0).getTableModel().getModuleModel().getSysSeq()),listTopLevel.get(0).getTableModel().getModuleModel().getModuleName(), false));
		

//		System.out.println("======= TOP LEVEL DTO ==========");
//		System.out.println(topLevelDto.size());
		
		
		Set<Long> listTableLevel = new HashSet<>(); 
		listTopLevel.forEach(list -> {
			listTableLevel.add(list.getTableId());
		});
		
		List<GroupPrivilegeDto> tblTableList = new ArrayList<>();
		listTableLevel.forEach(tblId -> {
			try {
		//			System.out.println("======= TABLE LEVEL ==========");
		//			System.out.println(listTableLevel);
					
					Optional <PolicyPrivilegeModel> ppmTableInfo = policyPrivilegeModel.stream().filter(arg -> arg.getTableId() == tblId).findFirst();
					
		//			System.out.println("======= TABLE LEVEL INFO==========");
		//			System.out.println(ppmTableInfo);
					
					String tblListId = Long.toString(ppmTableInfo.get().getPolicySysSeq())  + "-" + Long.toString(ppmTableInfo.get().getTableId());
					GroupPrivilegeDto tableLevelDto = new GroupPrivilegeDto (tblListId,Long.toString(iLevel.longValue()), ppmTableInfo.get().getTableModel().getTableDesc(), false);
					
		//			System.out.println("======= TABLE LEVEL DTO==========");
		//			System.out.println(tableLevelDto.toString());
					
					List<PolicyPrivilegeModel> listTaskLevel = policyPrivilegeModel.stream().filter(arg -> arg.getTableId() == tblId).collect(Collectors.toList());
					
		//			System.out.println("======= TASK LEVEL ==========");
		//			System.out.println(listTaskLevel);
					List<GroupPrivilegeDto> tblTaskList = new ArrayList<>();
					listTaskLevel.forEach(taskList -> {
						
						try {
							String tskListId = Long.toString(taskList.getPolicySysSeq())  + "-" + Long.toString(taskList.getTableId())  + "-" + Long.toString(taskList.getTaskId());
							GroupPrivilegeDto taskLevelDto = new GroupPrivilegeDto (tskListId,Long.toString(iLevel.longValue()), taskList.getTaskModel().getTaskDesc(), false,
																				 taskList.getSysSeq(), taskList.getPolicySysSeq(), -1, taskList.getTableId(), taskList.getTaskId(), taskList.getSysTableTaskSysSeq());
			//				System.out.println("======= TASK LEVEL DTO==========");
			//				System.out.println(taskLevelDto.toString());
							
							Optional <GroupPrivilegeModel> groupPrivilegeInfo = groupPrivilegeModel.stream().filter(arg -> (arg.getTableId() == tblId && arg.getTaskId() == taskList.getTaskId() && arg.getPolicySysSeq() == taskList.getPolicySysSeq()) ).findFirst();
							
//							System.out.println("======= GROUP PRIVILEGE INFO==========");
//							System.out.println(groupPrivilegeInfo);
							
							try {
								if (groupPrivilegeInfo != null) {
									
										taskLevelDto.setSelected(true);
										taskLevelDto.setGroupSysSeq(groupPrivilegeInfo.get().getGroupSysSeq());
									
									}
							}
							catch(Exception ex) {
								taskLevelDto.setSelected(false);
								taskLevelDto.setGroupSysSeq((long)-1);
							}
							
							
							tblTaskList.add(taskLevelDto);		
						}
						catch(Exception ex) {}
						
					});
					
					
					tableLevelDto.setItems(tblTaskList);
					tblTableList.add(tableLevelDto);
			
			}
			catch(Exception ex) {}
			
		});
		
		topLevelDto.get(iLevel - 1).setItems(tblTableList);
		
		
		prepareModuleAssignment(topLevelDto, policyPrivilegeModel,groupPrivilegeModel, iLevel+1);
		
		return topLevelDto; //Parent;
		
	 }
 
	/**
	 * TODO
	 * @param iterable
	 * @return
	 */
	 public <T> List<T> iterableToCollection(Iterable<T> iterable) {
		 List<T> list = new ArrayList<>();
		 iterable.forEach(list::add);
		  return list;
		}
	
	 public List<GroupPrivilegeModel> getAllGroupPrivilegesForUser(long userSysSeq) {
		 return groupPrivilegeRepository.getAllGroupPrivilegesForUser(userSysSeq);
	 }
	
	 public List<SysTableTaskModel> getAllSysTableTasksForUser(long userSysSeq) {
		 return groupPrivilegeRepository.getAllSysTableTasksForUser(userSysSeq);
	 }
	
}
