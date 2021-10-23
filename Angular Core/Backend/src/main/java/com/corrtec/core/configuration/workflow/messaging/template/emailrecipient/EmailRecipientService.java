package com.corrtec.core.configuration.workflow.messaging.template.emailrecipient;

import java.util.Optional;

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
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateRepository;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.messaging.common.message.MessageRepository;

@Service
public class EmailRecipientService extends BaseService<EmailRecipientModel> {
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	MessageTemplateService messageTemplateService;
	EmailRecipientRepository emailRecipientRepository;
	MessageTemplateRepository messageTemplateRepository;
	MessageRepository messageRepository;
	ILoggerService logger;

	@Autowired
	public EmailRecipientService(EmailRecipientRepository emailRecipientRepository, MessageRepository messageRepository,
			MessageTemplateRepository messageTemplateRepository, MessageTemplateService messageTemplateService,
			@Qualifier("setupLogService") ILoggerService logger) {
		super(emailRecipientRepository, logger);
		this.tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
		this.emailRecipientRepository = emailRecipientRepository;
		this.messageRepository = messageRepository;
		this.messageTemplateRepository = messageTemplateRepository;
		this.messageTemplateService = messageTemplateService;

	}

	@Override
	public long getSysSeq(EmailRecipientModel objModel) {
		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(EmailRecipientModel objModel) {
		return objModel.getVersionNo(); // This would return the version number from the model object)
	}

	@Override
	public void setVersionNo(EmailRecipientModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(EmailRecipientModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(EmailRecipientModel objModel) {

		return objModel.getStatus();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<EmailRecipientModel> getAll(long msgTemplate) {

		tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
		Iterable<EmailRecipientModel> emailRecipientModelObjects = emailRecipientRepository
				.findByMsgTemplateSysSeq(msgTemplate);

		return emailRecipientModelObjects;

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteRecord(long messageTemplateId, Long emailRecipientId) {
//		super.delete(emailRecipientId);	

		taskID = EnmSysTask.DELETE_EMAIL_RECIPIENT;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		emailRecipientRepository.deleteBySysSeq(emailRecipientId);
		createSetupLog(messageTemplateId);

		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record deleted successfully");
	}

	@Override()
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public EmailRecipientModel add(EmailRecipientModel objModel) {
		taskID = EnmSysTask.ADD_EMAIL_RECIPIENT;

		objModel = emailRecipientRepository.save(objModel);

		// fetching the sysSeq of the newly added record
		long sysSeq = this.getSysSeq(objModel);
		createSetupLog(objModel.getMsgTemplateSysSeq());
		Optional<MessageTemplateModel> messageTemplateModel = messageTemplateRepository
				.findById(objModel.getMsgTemplateSysSeq());
				if(messageTemplateModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		messageTemplateService.updateParentStatus(messageTemplateModel.get().getSysSeq(),
				messageTemplateModel.get().getVersionNo(), EnmSysTask.MODIFY, EnmSysStatus.Modified);
				}
		return objModel;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public EmailRecipientModel updateRecord(long messageTemplateId, Long emailRecipientId, EmailRecipientModel objModel) {

		taskID = EnmSysTask.MODIFY_EMAIL_RECIPIENT;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (this.getStatus(objModel) != EnmSysStatus.Entered.getStatusIdInt()) {
			this.setStatus(objModel, EnmSysStatus.Modified.getStatusIdInt());
		}
		System.out.println(this.getStatus(objModel));
		if (!emailRecipientRepository.existsById(emailRecipientId))
			throw new CorrCustomException("generic.ResrNotFound", null);

		EmailRecipientModel modelObj = emailRecipientRepository.save(objModel);

		createSetupLog(messageTemplateId);

		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record has been updated successfully");
		return modelObj;
	}

}
