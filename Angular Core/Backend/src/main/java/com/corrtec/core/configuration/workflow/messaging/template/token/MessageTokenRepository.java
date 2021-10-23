package com.corrtec.core.configuration.workflow.messaging.template.token;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface MessageTokenRepository
		extends BaseRepository<MessageTokenModel, Long>, CustomizedBaseRepository<MessageTokenModel, Long> {
	
}
