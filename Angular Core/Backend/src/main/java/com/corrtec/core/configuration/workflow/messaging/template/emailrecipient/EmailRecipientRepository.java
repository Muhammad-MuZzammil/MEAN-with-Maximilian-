package com.corrtec.core.configuration.workflow.messaging.template.emailrecipient;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientModel;

@Repository
public interface EmailRecipientRepository 
extends BaseRepository<EmailRecipientModel, Long>, CustomizedBaseRepository<EmailRecipientModel, Long> {
	List<EmailRecipientModel> findByMsgTemplateSysSeq(long msgTemplateSysSeq);
	
	Long deleteByMsgTemplateSysSeq(Long msgTemplateSysSeq);
	
	void deleteBySysSeq(Long SysSeq);
	boolean existsByMsgTemplateSysSeq(Long msgTemplateSysSeq);
}
