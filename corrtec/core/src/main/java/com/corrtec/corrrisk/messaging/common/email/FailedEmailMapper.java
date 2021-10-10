package com.corrtec.corrrisk.messaging.common.email;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.messaging.common.message.MessageGridDto;
import com.corrtec.corrrisk.messaging.common.message.MessageModel;




@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FailedEmailMapper {

	
	FailedEmailGridDto failedEmailModelToFailedEmailGridDto(final FailedEmailMessageModel failedEmailMessageModel);

	List<FailedEmailGridDto> failedEmailModelToFailedEmailGridDtos(
			final Iterable<FailedEmailMessageModel> failedEmailMessageModel);
	
}

