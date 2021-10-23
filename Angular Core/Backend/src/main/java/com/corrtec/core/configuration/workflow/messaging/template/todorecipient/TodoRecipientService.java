package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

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
import com.corrtec.corrrisk.messaging.common.message.MessageRepository;

@Service
public class TodoRecipientService extends BaseService<TodoRecipientModel> {
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	TodoRecipientRepository todoRecipientsRepository;
	MessageTemplateRepository messageTemplateRepository;
	MessageRepository messageRepository;
	MessageTemplateService messageTemplateService;
	ILoggerService logger;

	@Autowired
	public TodoRecipientService(TodoRecipientRepository todoRecipientsRepository, MessageRepository messageRepository,
			@Qualifier("setupLogService") ILoggerService logger, MessageTemplateService messageTemplateService,
			MessageTemplateRepository messageTemplateRepository) {
		super(todoRecipientsRepository, logger);
		this.tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
		this.todoRecipientsRepository = todoRecipientsRepository;
		this.messageRepository = messageRepository;
		this.messageTemplateService = messageTemplateService;
		this.messageTemplateRepository = messageTemplateRepository;
	}

	@Override
	public long getSysSeq(TodoRecipientModel objModel) {
		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(TodoRecipientModel objModel) {
		return objModel.getVersionNo(); // This would return the version number from the model object)
	}

	@Override
	public void setVersionNo(TodoRecipientModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(TodoRecipientModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(TodoRecipientModel objModel) {

		return objModel.getStatus();
	}

	// The default method for non-Pageable Grid / list implementation (All records)
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<TodoRecipientModel> getAll(long msgTemplate) {

		tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
		Iterable<TodoRecipientModel> todoRecipientModelObjects = todoRecipientsRepository
				.findByMsgTemplateSysSeq(msgTemplate);

		return todoRecipientModelObjects;

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteRecord(long messageTemplateId,Long todoRecipientId) {
		taskID = EnmSysTask.DELETE_TODO_RECIPIENT;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		todoRecipientsRepository.deleteBySysSeq(todoRecipientId);
		createSetupLog(messageTemplateId);
		
		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record deleted successfully");
	}
	
	
	/**
	 * This is the method for ADDING a city / place record into the repository.
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param objModel The model object (containing input data) to be added in the
	 *                 repository.
	 * @return CityPlaceModel The newly entered city / place model object
	 */
	@Override()
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public TodoRecipientModel add(TodoRecipientModel objModel) {
		taskID = EnmSysTask.ADD_TODO_RECIPIENT;

		objModel = todoRecipientsRepository.save(objModel);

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

}
