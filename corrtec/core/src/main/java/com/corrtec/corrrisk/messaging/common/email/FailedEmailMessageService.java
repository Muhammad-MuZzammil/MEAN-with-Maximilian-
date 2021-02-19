package com.corrtec.corrrisk.messaging.common.email;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

@Service
public class FailedEmailMessageService extends BaseService<FailedEmailMessageModel> {
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	FailedEmailMessageRepository failedEmailMessageRepository;

	ILoggerService logger;

	@Autowired
	public FailedEmailMessageService(FailedEmailMessageRepository failedEmailMessageRepository,
			@Qualifier("setupLogService") ILoggerService logger) { // want
		super(failedEmailMessageRepository, logger);
		this.tableID = EnmSysTable.FAIL_MESSAGES; // Setting base class's TableID / ModuleID for audit logging
		this.failedEmailMessageRepository = failedEmailMessageRepository;

	}

	@Override
	public long getSysSeq(FailedEmailMessageModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setStatus(FailedEmailMessageModel objModel, int s) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getStatus(FailedEmailMessageModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getVersionNo(FailedEmailMessageModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVersionNo(FailedEmailMessageModel objModel, int v) {
		// TODO Auto-generated method stub

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteRecordFromDB(List<Long> idsArr) {
		
		// ToDo: version checking before deletion
				// ToDo: Check for non existence
				if (secondaryTaskID != null) {
					taskID = secondaryTaskID;
				} else {
					taskID = EnmSysTask.DELETE;
				}

				// taskID = EnmSysTask.DELETE;
				AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
		failedEmailMessageRepository.deleteBySysSeq(idsArr);
		for (Long long1 : idsArr) {
			
			createSetupLog(long1);
		}
		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		appLogger.info("Record deleted successfully");
		

	}

}