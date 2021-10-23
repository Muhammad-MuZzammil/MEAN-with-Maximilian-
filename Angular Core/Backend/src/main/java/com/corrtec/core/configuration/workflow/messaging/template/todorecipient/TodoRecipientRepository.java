package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientModel;
import com.corrtec.core.setup.region.RegionModel;

@Repository
public interface TodoRecipientRepository
		extends BaseRepository<TodoRecipientModel, Long>, CustomizedBaseRepository<TodoRecipientModel, Long> {
	List<TodoRecipientModel> findByMsgTemplateSysSeq(long msgTemplateSysSeq);
	Long deleteByMsgTemplateSysSeq(Long msgTemplateSysSeq);
	void deleteBySysSeq(Long SysSeq);
	boolean existsByMsgTemplateSysSeq(Long msgTemplateSysSeq);
}