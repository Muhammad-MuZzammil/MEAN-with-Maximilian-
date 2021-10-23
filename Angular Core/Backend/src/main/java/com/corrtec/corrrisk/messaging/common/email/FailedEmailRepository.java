package com.corrtec.corrrisk.messaging.common.email;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.messaging.common.message.MessageModel;



@Repository
public interface FailedEmailRepository
		extends BaseRepository<FailedEmailMessageModel, Long>, CustomizedBaseRepository<FailedEmailMessageModel, Long> {
	
}
