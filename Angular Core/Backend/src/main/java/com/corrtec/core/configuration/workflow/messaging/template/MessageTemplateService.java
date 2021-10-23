package com.corrtec.core.configuration.workflow.messaging.template;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientRepository;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.messaging.common.message.MessageRepository;

@Service
public class MessageTemplateService extends BaseService<MessageTemplateModel> {
	
	MessageTemplateRepository messagingRepository;
	TodoRecipientRepository todoRecipientRepository;
	EmailRecipientRepository emailRecipientRepository;
	MessageRepository messageRepository;
	ILoggerService logger;

	@Autowired
	public MessageTemplateService(MessageTemplateRepository messagingRepository,
			TodoRecipientRepository todoRecipientRepository, EmailRecipientRepository emailRecipientRepository,
			MessageRepository messageRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(messagingRepository, logger);
		this.tableID = EnmSysTable.WF_MSG_TEMPLATE; // Setting base class's TableID / ModuleID for audit logging
		this.messagingRepository = messagingRepository;
		this.todoRecipientRepository = todoRecipientRepository;
		this.emailRecipientRepository = emailRecipientRepository;
		this.messageRepository = messageRepository;

	}

	@Override
	public long getSysSeq(MessageTemplateModel objModel) {
		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(MessageTemplateModel objModel) {
		return objModel.getVersionNo(); // This would return the version number from the model object)
	}

	@Override
	public void setVersionNo(MessageTemplateModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(MessageTemplateModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(MessageTemplateModel objModel) {

		return objModel.getStatus();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<TokenLookupDto> getLookupForMessageToken(Long dealTypeSysSeq, Pageable pageable) {

		return messagingRepository.findTokensForLookupFromMessageTemplate(dealTypeSysSeq.intValue(), pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<DealActionLookupDto> getLookupForDealAction(Long dlType, Pageable pageable) {

		return messagingRepository.findActionsForLookupFromDealAction(dlType, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<GroupLookupDto> getLookupForGroup(List<Long> status, Pageable pageable) {

		return messagingRepository.findGroupsForLookupFromMessageTemplate(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<UserLookupDto> getLookupForUser(List<Long> status, Pageable pageable) {

		return messagingRepository.findUserForLookupFromMessageTemplate(status, pageable);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteChildRecipientsAndMasterTemplate(Long msgTemplateSysSeq,int pviversionNo) {
		
		
		
			todoRecipientRepository.deleteByMsgTemplateSysSeq(msgTemplateSysSeq);
			emailRecipientRepository.deleteByMsgTemplateSysSeq(msgTemplateSysSeq);

			super.delete(msgTemplateSysSeq, pviversionNo);
		
	}
	
	


}
