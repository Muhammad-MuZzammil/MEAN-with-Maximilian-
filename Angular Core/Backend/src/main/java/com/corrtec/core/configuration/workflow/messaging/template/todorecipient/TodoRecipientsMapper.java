package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TodoRecipientsMapper {
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	TodoRecipientsGridDto todoRecipientsModelToTodoRecipientsGridDto(final TodoRecipientModel todoRecipientsModel);

	List<TodoRecipientsGridDto> todoRecipientsModelsToTodoRecipientsGridDtos(
			final Iterable<TodoRecipientModel> todoRecipientsModel);

	
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
//	@Mapping(target = "groupCode", source = "userGroupModel.groupCode")
//	@Mapping(target = "groupCode", source = "userGroupModel.groupCode")
	TodoRecipientsDetailDto todoRecipientsModelToTodoRecipientsDetailDto(final TodoRecipientModel todoRecipientsModel);
	
	
	
	TodoRecipientModel TodoRecipientsDetailDtoTotodoRecipientsModel(final TodoRecipientsDetailDto todoRecipientDetailDto);
	
}
