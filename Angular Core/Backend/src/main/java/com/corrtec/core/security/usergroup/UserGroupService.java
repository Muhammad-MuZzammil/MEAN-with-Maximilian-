package com.corrtec.core.security.usergroup;

 




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.group.user.GroupUserRepository;
import com.corrtec.core.security.user.UserGroupCascadeModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.region.RegionModel;

/**
 * The service class for the {@link com.corrtec.core.security.usergroup.UserGroupModel UserGroupModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Taimoor Adil
 */
@Service
public class UserGroupService extends BaseService<UserGroupModel>{
	
	UserGroupRepository userGroupRepository;
	GroupUserRepository grpUsrRepository; 
	ILoggerService logger;
	
	@Autowired
	public UserGroupService(UserGroupRepository userGroupRepository, GroupUserRepository grpUserRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(userGroupRepository, logger);
		tableID = EnmSysTable.USER_GROUP; //Setting base class's TableID / ModuleID for audit logging
		this.userGroupRepository = userGroupRepository;
		this.grpUsrRepository = grpUserRepository;
	}	
	
	/**
	 * This method fetches the user groups for a specific user, from the {@link com.corrtec.core.security.group.user.GroupUserRepository GroupUserRepository} entity <br>
	 * @param userId The user ID for which data needs to be fetched.
	 * @return A list containing all the groups linked to a user.
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<UserGroupCascadeModel> getAll(long userId) {

		tableID = EnmSysTable.USERS; //Setting base class's TableID / ModuleID for audit logging		
		Iterable<UserGroupCascadeModel> modelObjects = grpUsrRepository.findByuserSysSeq(userId);

		return modelObjects;

	}
	

	@Override
	public long getSysSeq(UserGroupModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(UserGroupModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(UserGroupModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(UserGroupModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(UserGroupModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UserGroupModel> getLookup(int status, Pageable pageable) {

		return userGroupRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UserGroupModel> getLookup(List<Integer> status, Pageable pageable) {

		return userGroupRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UserGroupModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return userGroupRepository.findAllByStatusNotIn(status, pageable);
	}
	
}
