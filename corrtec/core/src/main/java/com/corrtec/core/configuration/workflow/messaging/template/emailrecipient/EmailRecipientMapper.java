package com.corrtec.core.configuration.workflow.messaging.template.emailrecipient;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.configuration.workflow.messaging.template.EmailRecipientDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmailRecipientMapper {
	
	
//	EmailRecipientModel EmailRecipientDtoToEmailRecipientModel(final EmailRecipientDto emailRecipientDto);
}

