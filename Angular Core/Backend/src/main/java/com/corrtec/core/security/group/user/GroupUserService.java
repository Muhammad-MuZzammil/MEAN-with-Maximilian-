package com.corrtec.core.security.group.user;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUser;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserGroupCascadeModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.security.user.UserRepository;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * The service class for the {@link com.corrtec.core.security.usergroup.UserGroupModel UserGroupModel} entity. <br>
 * This class has some specific implementations related to attachment and detachment of User Groups to Users 
 * @author Taimoor Adil
 */
@Service
public class GroupUserService extends BaseService<UserGroupCascadeModel> {

	private GroupUserRepository groupUserRepository;
	ILoggerService logger;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	public GroupUserService(GroupUserRepository groupUserRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(groupUserRepository, logger);
		this.groupUserRepository = groupUserRepository;
		tableID = EnmSysTable.USERS; // Setting base class's TableID / ModuleID for audit logging
		// TODO Auto-generated constructor stub
	}

	/**
	 * This method associates / attaches a user group to a user, in the {@link com.corrtec.core.security.usergroup.UserGroupModel UserGroupModel}   
	 * @param userSysSeq The user sys sequence which needs to be modified / updated.
	 * @param usergroupSysSeq The group sys sequence which needs to be deleted from the user.
	 * @return The model object containing the newly added user group association.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	@AuthorizeUser(table = EnmSysTable.USERS, task = EnmSysTask.ADD_USER_USERGROUP)
	public UserGroupCascadeModel associateUserGroup(long userSysSeq, long usergroupSysSeq) {

		UserGroupCascadeModel userGroupModel = new UserGroupCascadeModel();

		userGroupModel.setUserSysSeq(userSysSeq);
		userGroupModel.setGroupSysSeq(usergroupSysSeq);

		UserGroupCascadeModel retModel = super.add(userGroupModel);
		Optional<UserModel> userModel = userRepository.findById(userSysSeq);
		if(userModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(userModel.get().getSysSeq(), userModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return retModel;
	}

	/**
	 * This method dis-associates / detaches a user group from a user, in the {@link com.corrtec.core.security.usergroup.UserGroupModel UserGroupModel}   
	 * @param sysSeq The user sys sequence which needs to be modified / updated.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	@AuthorizeUser(table = EnmSysTable.USERS, task = EnmSysTask.DELETE_USER_USERGROUP)
	public void disassociateUserGroup(long sysSeq, long userSysSeq) {

		groupUserRepository.deleteById(sysSeq);
		// groupUserRepository.deleteByUserGroupSysSeq(groupSysSeq);
		

		Optional<UserModel> userModel = userRepository.findById(userSysSeq);
		if(userModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(userModel.get().getSysSeq(), userModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		

	}
	
	
	public UserGroupCascadeModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		UserGroupCascadeModel tretModel = null;
		UserModel tmodelObject = userRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = userRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}

	@Override
	public long getSysSeq(UserGroupCascadeModel objModel) {

		return objModel.getGroupSysSeq();

	}

	@Override
	public void setStatus(UserGroupCascadeModel objModel, int s) {

	}

	@Override
	public int getVersionNo(UserGroupCascadeModel objModel) {

		return 0;

	}

	@Override
	public void setVersionNo(UserGroupCascadeModel objModel, int version) {

	}
	
	@Override
	public  int getStatus(UserGroupCascadeModel objModel)	{return -1;	};

}
