/**
 * 
 */
package com.corrtec.corrrisk.common.translog;

import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import javax.print.attribute.standard.DateTimeAtCompleted;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.configuration.params.sysParams.SysParamsRepository;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.security.user.UserRepository;
import com.corrtec.corrrisk.common.ApprovalDetailDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.distribution.DistributionRepository;

/**
 * This service class adds / fetch audit log records for operations data
 * entities. The log records would be added while performing CRUD or any other
 * write operations on individual entities (from any entity's service class
 * methods).
 * 
 * @author Asad Sheikh
 */

@Service
public class TransLogService {

	TransLogRepository transLogRepository;
	UserRepository usrRepository;

	@Autowired
	SysParamsRepository sysParamsRepository;
	
	@Autowired
	DistributionRepository distributionRepository;
	public static final String systemUserName = "SYSTEM";
	
	@Autowired
	public TransLogService(TransLogRepository transLogRepository, UserRepository usrRepository) {
		this.transLogRepository = transLogRepository;
		this.usrRepository = usrRepository;
	}

	/**
	 * This method adds a operations log record into the log tables (via translog
	 * repository methods) <br>
	 * <br>
	 * <b> Note: </b> <br>
	 * 1. The Transaction Propagation is set to "Use an existing transaction" <br>
	 * 2. The preferred way is to call this method from operations service classes.
	 * <br>
	 * 
	 * @author Asad Sheikh
	 * @param recordID       - The numeric ID of the record being edited / added /
	 *                       deleted.
	 * @param tableID        - EnmSysTable compatible tableID of a operations
	 *                       module.
	 * @param taskID         - EnmSysTask compatible taskID of an action being
	 *                       performed.
	 * @param statusID       - EnmSysStatus compatible statusID of the current
	 *                       record.
	 * @param parentRecordID - In case of child deals, the ID of the parent deal
	 *                       (i.e. Transaction)
	 * @param dealType       - Type of the operations deals (T,PB,D,DA,TA,PBA,PP,MS,
	 *                       etc)
	 * @param siteID         - Numeric ID of the SITE_SYS_SEQ of the logged-in user
	 *                       (To be determined by the caller)
	 * @return void - Although it returns the newly added trans log record but this
	 *         return type may never be used by the caller.
	 * @see com.corrtec.core.common.EnmSysTable
	 * @see com.corrtec.core.common.EnmSysTask
	 * @see com.corrtec.core.common.EnmSysStatus
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	public void add(Long recordID, EnmSysTable tableID, EnmSysTask taskID, EnmSysStatus statusID, 
			Long parentRecordID, int dealTypeSysSeq) {
		
		getLogTimeGMT();
		
		TransLogModel modelObject = new TransLogModel();
		Long userSiteSysSeq = usrRepository.getUserSiteSysSeq(GetCurrentUserID());

		if(tableID == EnmSysTable.DISTRIBUTION)
		{
			parentRecordID = distributionRepository.getDistParentSysSeq(recordID);
		}
		Date currentDate = new Date();

		// Setting all necessary params for a SetupLogModel
		modelObject.setLogRecordId(recordID);
		modelObject.setLogTableId(tableID.getTableID());
		modelObject.setLogTaskId(taskID.getTaskID());
		modelObject.setLogUserSysSeq(GetCurrentUserID()); //The numeric ID of the user
		modelObject.setLogUserId("N/A"); //Deprecated field - to be removed later
		modelObject.setLogActionDateTime(currentDate);
		modelObject.setLogParentRecordID(parentRecordID);
		modelObject.setLogDealTypeSysSeq((long) dealTypeSysSeq);
		modelObject.setlogDealType("N/A"); //Deprecated field - to be removed later
		modelObject.setLogRecStatusID((long) statusID.getStatusId());
		modelObject.setLogSiteID(userSiteSysSeq);

		modelObject = transLogRepository.save(modelObject);
		// return modelObject; // This return type may never be used by the caller

	}

	/**
	 * This method adds a operations log record into the log tables (via translog
	 * repository methods). It is reserved only for system user operations in the system. <br>
	 * <br>
	 * <b> Note: </b> <br>
	 * 1. The Transaction Propagation is set to "Use an existing transaction" <br>
	 * 2. The preferred way is to call this method from operations service classes.
	 * <br>
	 * 
	 * @author Asad Sheikh
	 * @param recordID       - The numeric ID of the record being edited / added /
	 *                       deleted.
	 * @param tableID        - EnmSysTable compatible tableID of a operations
	 *                       module.
	 * @param taskID         - EnmSysTask compatible taskID of an action being
	 *                       performed.
	 * @param statusID       - EnmSysStatus compatible statusID of the current
	 *                       record.
	 * @param parentRecordID - In case of child deals, the ID of the parent deal
	 *                       (i.e. Transaction)
	 * @param dealType       - Type of the operations deals (T,PB,D,DA,TA,PBA,PP,MS,
	 *                       etc)
	 * @param siteID         - Numeric ID of the SITE_SYS_SEQ of the logged-in user
	 *                       (To be determined by the caller)
	 * @return void - Although it returns the newly added trans log record but this
	 *         return type may never be used by the caller.
	 * @see com.corrtec.core.common.EnmSysTable
	 * @see com.corrtec.core.common.EnmSysTask
	 * @see com.corrtec.core.common.EnmSysStatus
	 */
	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	public void addSystemLog(long recordID, EnmSysTable tableID, EnmSysTask taskID, EnmSysStatus statusID, 
			Long parentRecordID, int dealTypeSysSeq) {
		
		getLogTimeGMT();
		
		TransLogModel modelObject = new TransLogModel();
		
		Long systemUserId = usrRepository.getUserSysSeqByUserName(systemUserName); //Fetch ID of the SYSTEM user
		Long userSiteSysSeq = usrRepository.getUserSiteSysSeq(systemUserId);

		Date currentDate = new Date();
		
		// Setting all necessary params for a SetupLogModel
		modelObject.setLogRecordId(recordID);
		modelObject.setLogTableId(tableID.getTableID());
		modelObject.setLogTaskId(taskID.getTaskID());
		modelObject.setLogUserSysSeq(systemUserId);  //The numeric ID of the user
		modelObject.setLogUserId("N/A"); //Deprecated field - to be removed later
		modelObject.setLogActionDateTime(currentDate);
		modelObject.setLogParentRecordID(parentRecordID);
		modelObject.setLogDealTypeSysSeq((long) dealTypeSysSeq);
		modelObject.setlogDealType("N/A"); //Deprecated field - to be removed later
		modelObject.setLogRecStatusID((long) statusID.getStatusId());
		modelObject.setLogSiteID(userSiteSysSeq);

		modelObject = transLogRepository.save(modelObject);
		// return modelObject; // This return type may never be used by the caller

	}

	
	/**
	 * This service method returns the audit log records for a particular
	 * transaction record item in a descending order.
	 * 
	 * @author Asad Sheikh
	 * @param pageable GridRequestObject (must also include the tableID and recordID
	 *                 parameter)
	 * @param recordID Numeric sys sequence of the current Transaction record.
	 * @return TransLogDto Model containing all log actions on a transaction record
	 * @see TransLogRepository#findLogForTransByRecordID(Pageable, long)
	 *      findLogForTransByRecordID
	 * @see TransLogDto
	 */

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransLogDto> findLogForTransByRecordID(Pageable pageable, long recordID) {

		Page<TransLogDto> retObject = transLogRepository.findLogForTransByRecordID(pageable, recordID);
		return retObject;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TransLogDto> findLogForTransByRecordID(long recordID) {

		List<TransLogDto> retObject = transLogRepository.findLogForTransByRecordID(recordID);
		return retObject;
	}

	/**
	 * This service method returns the audit log records for a particular child deal
	 * item in a descending order.
	 * 
	 * @author Asad Sheikh
	 * @param pageable GridRequestObject (must also include the tableID and recordID
	 *                 parameter)
	 * @param recordID Numeric sys sequence of the current child deal record.
	 * @return TransLogDto Model containing all log actions on a child deal record.
	 * @see TransLogRepository#findLogForChildDealsByRecordID(Pageable, long, long)
	 *      findLogForChildDealsByRecordID
	 * @see TransLogDto
	 */

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<TransLogDto> findLogForChildDealByRecordID(Pageable pageable, long tableID, long recordID) {

		Page<TransLogDto> retObject = transLogRepository.findLogForChildDealsByRecordID(pageable, tableID, recordID);
		return retObject;
	}

	/**
	 * This method fetches the APPROVER details (both First and Second) from the
	 * TransLogModel for a operations record.
	 * 
	 * @param dealTypeSysSeq A param of type int corresponding to ConstDealType
	 * @param dealSysSeq     The numeric system sequence number of the record
	 *                       (T/PB/A/D etc)
	 * @return ApprovalDetailDto containing appropriate approver information.
	 */
	public ApprovalDetailDto fetchApproverDetailsFromLog(int dealTypeSysSeq, long dealSysSeq) {

		long logTableId = -1L;
		Date defaultDate = new Date();

		if (dealTypeSysSeq == ConstDealType.T) {
			logTableId = EnmSysTable.TRANSACTION.getTableID();
		} else if (dealTypeSysSeq == ConstDealType.PB) {
			logTableId = EnmSysTable.PARTICIPATION.getTableID();
		} else if (dealTypeSysSeq == ConstDealType.D) {
			logTableId = EnmSysTable.DISTRIBUTION.getTableID();
		}

		// Fetch first approver details
		List<ApprovalDetailDto> firstAllAppDetails = transLogRepository.fetchFirstApproverDetailFromLog(logTableId, dealSysSeq);
		
		ApprovalDetailDto firstAppDetails = null;
		
		if (!firstAllAppDetails.isEmpty())
			firstAppDetails = firstAllAppDetails.get(0);
		
		// Fetch second approver details
		ApprovalDetailDto secondAppDetails = transLogRepository.fetchSecondApproverDetailFromLog(logTableId,
				dealSysSeq);

		// Dto containing both approver details combined into one. (if applicable)
		ApprovalDetailDto approverDetails = new ApprovalDetailDto();

		// Always second approver info to be used in this field.
		approverDetails.setDealSysSeq(dealSysSeq);

		if (secondAppDetails != null) {
			approverDetails.setSecndApprDate(secondAppDetails.getSecndApprDate());
			approverDetails.setSecndApprUsername(secondAppDetails.getSecndApprUsername());
			approverDetails.setSecndApprUserSysSeq(secondAppDetails.getSecndApprUserSysSeq());
		}
		else {
			approverDetails.setSecndApprDate(defaultDate);
			approverDetails.setSecndApprUsername("N/A");
			approverDetails.setSecndApprUserSysSeq(-1L);
		}

		
		if (firstAppDetails != null) { 
			approverDetails.setFirstApprDate(firstAppDetails.getFirstApprDate());
			approverDetails.setFirstApprUsername(firstAppDetails.getFirstApprUsername());
			approverDetails.setFirstApprUserSysSeq(firstAppDetails.getFirstApprUserSysSeq());
		}	
		else {
			approverDetails.setFirstApprDate(defaultDate);
			approverDetails.setFirstApprUsername("N/A");
			approverDetails.setFirstApprUserSysSeq(-1L);
		}

		return approverDetails;

	}

	/**
	 * This method returns the current logged in UserID (based on Spring Security's
	 * context holder).
	 * The numeric system sequence number of the active logged-in user.
	 * @author Asad Sheikh
	 * @return The active session's user ID.
	 */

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

	public String linkedDealType(String dealType) {
		String linkedDealType = "";
		if (dealType.equals("T")) {
			linkedDealType = "Transaction";
		} else if (dealType.equals("D")) {
			linkedDealType = "Distribution";
		} else if (dealType.equals("PB") || dealType.equals("P")) {
			linkedDealType = "Participation Bought";
		} else 	if (dealType.equals("PM")) {
			linkedDealType = "Payment";
		}
		else{
			linkedDealType = dealType;
		}
		return linkedDealType;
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
