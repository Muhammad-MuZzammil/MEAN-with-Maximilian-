package com.corrtec.corrrisk.messaging.common.message;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MessageMapper {

	MessageGridDto messageModelToMessageGridDto(final MessageModel messageModel);

	List<MessageGridDto> messageModelToMessageGridDtos(final Iterable<MessageModel> messageModel);
}

