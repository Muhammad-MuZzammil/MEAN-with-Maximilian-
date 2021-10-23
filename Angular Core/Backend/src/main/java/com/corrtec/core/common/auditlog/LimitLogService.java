/**
 * 
 */
package com.corrtec.core.common.auditlog;

import java.util.Date;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.configuration.params.sysParams.SysParamsRepository;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.security.user.UserRepository;

/**
 * This service class adds / fetch audit log records for setup / static data entities.
 * The setup log records would be added while performing CRUD operations on individual
 * entities (from either baseService() methods or any entity's service class methods).
 * 
 * <b><i> Note: It is an independent service and need NOT to be inherited from baseService(). </i></b>
 * 
 * @author Asad Sheikh
 * @see com.corrtec.core.base.BaseService
 */

@Service("limitLogService")
public class LimitLogService implements  ILoggerService{

	SetupLogRepository setupLogRepository;

	@Autowired
	SysParamsRepository sysParamsRepository;
	@Autowired
	UserRepository usrRepository;
	
	public static final String systemUserName = "SYSTEM";

	@Autowired
	public LimitLogService(SetupLogRepository setupLogRepository) {
		this.setupLogRepository = setupLogRepository;
	}

	/**
	* This method adds a setup log record into the setup log tables (via setup log repository methods)    
	* <br><br>
	 * <b> Note: </b> <br> 
	* 1. The Transaction Propagation is set to "Use an existing transaction" <br>
	* 2. The preferred way is NOT to call this method because this call would 
	*         be handled by the BaseService's methods. <br>
	* <i> If the caller method overrides the BaseService's method implementation, then this 
	* method should be called directly. </i>
	* 
	* @author Asad Sheikh
	* @param recordID - The numeric ID of the setup record being edited / added / deleted.
	* @param tableID - EnmSysTable compatible tableID of a setup module.
	* @param taskID - EnmSysTask compatible taskID of an action being performed.
	* @return void - Although it returns the newly added setup log record but
	* 		 this return type may never be used by the caller.
	* @see com.corrtec.core.common.EnmSysTable
	* @see com.corrtec.core.common.EnmSysTask
	*/
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public SetupLogModel add(long recordID, EnmSysTable tableID, EnmSysTask taskID) {

		getLogTimeGMT();
		SetupLogModel modelObject = new SetupLogModel();
		Date currentDate = new Date();

		// Setting all necessary params for a SetupLogModel
		modelObject.setLogRecordId(recordID);
		modelObject.setLogTableId(tableID.getTableID());
		modelObject.setLogTaskId(taskID.getTaskID());
		modelObject.setLogUserSysSeq(GetCurrentUserID()); //The numeric ID of the user
		modelObject.setLogUserId("N/A"); //Deprecated field - to be removed later
		modelObject.setLogActionDateTime(currentDate);

		modelObject = setupLogRepository.save(modelObject);
		return modelObject; // This return type may never be used by the caller

	}
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public SetupLogModel addSystemUserLog(long recordID, EnmSysTable tableID, EnmSysTask taskID) {
		
		//getLogTimeGMT();

		getLogTimeGMT();
		Long systemUserId = usrRepository.getUserSysSeqByUserName(systemUserName); //Fetch ID of the SYSTEM user
		//Long userSiteSysSeq = usrRepository.getUserSiteSysSeq(systemUserId);
		
		SetupLogModel modelObject = new SetupLogModel();
		Date currentDate = new Date();

		// Setting all necessary params for a SetupLogModel
		modelObject.setLogRecordId(recordID);
		modelObject.setLogTableId(tableID.getTableID());
		modelObject.setLogTaskId(taskID.getTaskID());
		modelObject.setLogUserSysSeq(systemUserId); //The numeric ID of the user
		modelObject.setLogUserId("N/A"); //Deprecated field - to be removed later
		modelObject.setLogActionDateTime(currentDate);

		modelObject = setupLogRepository.save(modelObject);
		return modelObject; // This return type may never be used by the caller

	}
	
	

	/**
	 * This service method returns the setup log records (i.e. the audit logs) for a particular
	 * setup record item in a descending order.
	 * @author Asad Sheikh
	 * @param pageable GridRequestObject (must also include the tableID and recordID parameter)
	 * @param tableID EnmSysTable's compatible value of a setup module
	 * @param recordID The numeric ID (sysSeq) of a setup record 
	 * @return SetupLogDto Model containing all log actions on a setup record
	 * @see SetupLogRepository#findLogByRecordIDAndTableID(Pageable, long, long) findLogByRecordIDAndTableID
	 * @see SetupLogDto
	 */

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SetupLogDto> getGrid(Pageable pageable, long tableID, long recordID) {

		Page<SetupLogDto> retObject = setupLogRepository.findLogByRecordIDAndTableID(pageable, tableID, recordID);			
		return retObject;
	}

	/**
	 * This method returns the current logged in UserID (based on Spring Security's context holder).
	 * @author Asad Sheikh
	 * @return The active session's user ID.
	 */
	
//	private String GetCurrentUserID() {
//
//		//For calls from postman a default currentUserID is set - sgd. This is for development purpose only.
//		String currentUserID = "sgd";
//		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//		// Check to confirm, if the user principle is (actually) authenticated or not
//		if (!(auth instanceof AnonymousAuthenticationToken)) {
//			currentUserID = auth.getName();
//
//		}
//		return currentUserID;
//
//	}
	
	private Long GetCurrentUserID() {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		Long userSysSeq = null;
		
		// Check to confirm, if the user principle is (actually) authenticated or not
		if (!(auth instanceof AnonymousAuthenticationToken)) {
			UserPrinciple userObj = (UserPrinciple) auth.getPrincipal();
			userSysSeq = userObj.getId();
		}
		
		return userSysSeq;

	}
	
	public boolean getLogTimeGMT()
	{
		String serverGMT = sysParamsRepository.findById(1L).get().getServerGMT();
		String gmt  = (serverGMT == null || serverGMT.length() == 0)
	      ? null 
	      : (serverGMT.substring(0, serverGMT.length() - 2));
		
		TimeZone.setDefault(TimeZone.getTimeZone("GMT" + gmt + ":00"));
		return true;
	}
}
