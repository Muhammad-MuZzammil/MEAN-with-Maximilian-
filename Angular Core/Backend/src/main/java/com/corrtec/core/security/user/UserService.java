package com.corrtec.core.security.user;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.groupprivilege.GroupPrivilegeService;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.mis.common.ReportExporter;;

/**
 * The service class for the {@link com.corrtec.core.security.user.UserModel
 * UserModel} entity. <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Shahid Siddiqui
 */
@Service
public class UserService extends BaseService<UserModel> {

	// @Autowired
	UserRepository userRepository;
	GroupPrivilegeService groupPrivilegeService;
	ILoggerService logger;

	
	@Autowired
	public UserService(UserRepository userRepository, GroupPrivilegeService groupPrivilegeService,
			@Qualifier("setupLogService") ILoggerService logger) {

		super(userRepository, logger);
		tableID = EnmSysTable.USERS; // Setting base class's TableID / ModuleID for audit logging
		this.userRepository = userRepository;
		this.groupPrivilegeService = groupPrivilegeService;
	}

	@Override
	public long getSysSeq(UserModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(UserModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(UserModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(UserModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(UserModel objModel) {

		return objModel.getStatus();
	};

	/*
	 * public UserService() {
	 * 
	 * super(); tableID = EnmSysTable.USERS; //Setting base class's TableID /
	 * ModuleID for audit logging //this.userRepository = userRepository; }
	 * 
	 * @Override public long getSysSeq(UserModel objModel) { // TODO Auto-generated
	 * method stub return 0; }
	 * 
	 * @Override public void setStatus(UserModel objModel, int s) { // TODO
	 * Auto-generated method stub
	 * 
	 * }
	 * 
	 * @Override public int getVersionNo(UserModel objModel) { // TODO
	 * Auto-generated method stub return 0; }
	 * 
	 * @Override public void setVersionNo(UserModel objModel, int v) { // TODO
	 * Auto-generated method stub
	 * 
	 * }
	 */

	/**
	 * This method finds / selects a user record (from the repository) based on user
	 * name.
	 * 
	 * @param username The user name to be fetched
	 * @return A {@link com.corrtec.core.security.user.UserModel UserModel}
	 *         containing the user record.
	 */
	public UserModel findByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	public UserModel getUserCustomDetail(String username) {
		return userRepository.getUserCustomDetail(username);
	}

	public UserModel findByCode(String code) {
		return userRepository.findByCode(code);

	}

	/**
	 * This method searches a user record (from the repository) based on user name.
	 * 
	 * @param username The user name to be searched.
	 * @return A boolean flag indicating if the search was successful or not.
	 */
	public Boolean existsByUsername(String username) {
		return userRepository.existsByUsername(username);
	}

	/**
	 * This method searches a user record (from the repository) based on email
	 * address.
	 * 
	 * @param email The email to be searched.
	 * @return A boolean flag indicating if the search was successful or not.
	 */
	public Boolean existsByEmail(String email) {
		return userRepository.existsByEmail(email);
	}

	/**
	 * TODO
	 * 
	 * @param userName
	 * @return
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<SysTableTaskModel> findTableTasksStatusForUser(String userName) {

		// List<SysTableTaskModel> retObject =
		// userRepository.findTableTasksStatusForUser(userName);
		UserModel userModel = userRepository.findByUsername(userName);
		/*
		 * List<GroupPrivilegeModel> groupsPrivileges =
		 * userModel.getUserGroupModel().stream().flatMap(grp ->
		 * grp.getUserGroupModelPrnt().getGroupPrivileges().stream()).collect(Collectors
		 * .toList()); List<GrantedAuthority> authorities =
		 * groupsPrivileges.stream().map(priv -> new
		 * SimpleGrantedAuthority(priv.getTableId() + "_" +
		 * priv.getTaskId())).distinct().collect(Collectors.toList());
		 */

		// List<SysTableTaskModel> sysTableTaskModel =
		// userModel.getUserGroupModel().stream().flatMap(grp ->
		// grp.getUserGroupModelPrnt().getGroupPrivileges().stream()).map(gp ->
		// gp.getSysTableTaskModel()).distinct().collect(Collectors.toList());
		List<SysTableTaskModel> sysTableTaskModel = groupPrivilegeService
				.getAllSysTableTasksForUser(userModel.getSysSeq());
		return sysTableTaskModel;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public int checkExpiryAndStatus(String userName) {
		UserModel userModel = userRepository.findByUsername(userName);
		int check = 200;
		if (userModel.getActiveNoDays() != 0 && userModel.getActiveTo().compareTo(new java.util.Date()) < 0) {
			return 10; // 1 userExpires
		} else if (userModel.getStatus() == EnmSysStatus.None.getStatusIdInt()) {
			return 20;// User has been deleted
		} else if (userModel.getStatus() != EnmSysStatus.Verified.getStatusIdInt()) {
			return 30;// User not verified
		}
		return check;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UserModel> getLookup(int status, Pageable pageable) {

		return userRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UserModel> getLookup(List<Integer> status, Pageable pageable) {

		return userRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UserModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return userRepository.findAllByStatusNotIn(status, pageable);
	}

	public UserModel changePin(String username, long newPin, long oldPin) {
		UserModel userModel = userRepository.findByUsername(username);

		if (oldPin == userModel.getPin()) {
			userModel.setPin(newPin);
			return this.update(userModel.getSysSeq(), userModel);
		} else {
			throw new CorrCustomException("user.invalidOldPin", null);
		}
	}

	public UserModel changePassword(String username, String newPassword, String oldPassword) {
		UserModel userModel = userRepository.findByUsername(username);

		BCrypt.checkpw(oldPassword, userModel.getPassword());

		if (BCrypt.checkpw(oldPassword, userModel.getPassword())) {
			userModel.setPassword(newPassword);
			return this.update(userModel.getSysSeq(), userModel);
		} else {
			throw new CorrCustomException("user.invalidOldPassword", null);
		}
	}

	public boolean validatePin(String username, long newPin) {

		UserModel userModel = userRepository.findByUsername(username);

		if (newPin == userModel.getPin()) {
			return true;
		} else {
			return false;
//					throw new CorrCustomException("user.invalidPin", null);
		}
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		// ToDo: version checking before deletion
		// ToDo: Check for non existence
		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.DELETE;
		}

		// taskID = EnmSysTask.DELETE;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		userRepository.deleteUser(pvlsysSeq, pviversionNo);
		// baseRepository.deleteById(pvlsysSeq);
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		// appLogger.info("Record deleted successfully");
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public UserModel getDetail(long id) {

		// taskID = EnmSysTask.VIEW;
		// AuthorizeUserAspect.authorizeUser(tableID, taskID);

		Optional<UserModel> modelObject = userRepository.findById(id);
		modelObject.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		appLogger.info("Single Record has been fetched successfully");
//		findAll();
		return modelObject.get();

	}

}
