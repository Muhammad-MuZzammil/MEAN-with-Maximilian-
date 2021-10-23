package com.corrtec.core.configuration.workflow.messaging.template;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientModel;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientDto;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MessageTemplateMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	MessageTemplateGridDto messageTemplateModelToMessageTemplateGridDto(final MessageTemplateModel messageTemplModel);

	List<MessageTemplateGridDto> messageTemplateModelsToMessageTemplateGridDtos(
			final Iterable<MessageTemplateModel> messageTemplModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "dealTypeName", source = "dealTypeModel.dealTypeName")
	@Mapping(target = "dealTypeCode", source = "dealTypeModel.dealTypeCode")
	@Mapping(target = "taskId", source = "dealActionModel.taskModel.taskId")
	@Mapping(target = "taskDesc", source = "dealActionModel.taskModel.taskDesc")
	MessageTemplateDetailDto messageTemplateModelToMessageTemplateDetailDto(
			final MessageTemplateModel messageTemplModel);

	MessageTemplateModel messageTemplateDetailDtoToMessageTemplateModel(
			final MessageTemplateDetailDto messageTemplDetailDto);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "groupCode", source = "userGroupModel.groupCode")
	@Mapping(target = "groupName", source = "userGroupModel.groupName")
	TodoRecipientDto todoRecipientModelToTodoRecipientDto(final TodoRecipientModel todoRecipientModelList);
	
	List<TodoRecipientDto> todoRecipientModelToTodoRecipientDtos(
			final Iterable<TodoRecipientModel> todoRecipientModelList);
	
	
	@Mapping(target = "username", source = "userModel.username")
	@Mapping(target = "groupCode", source = "userGroupModel.groupCode")
	@Mapping(target = "groupName", source = "userGroupModel.groupName")
	EmailRecipientDto emailRecipientModelToEmailRecipientDto(final EmailRecipientModel emailRecipientModelList);

	List<EmailRecipientDto> emailRecipientModelToEmailRecipientDtos(
			final Iterable<EmailRecipientModel> emailRecipientModelList);

//	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
//	@Mapping(target = "dealTypeName", source = "dealTypeModel.dealTypeName")
//	@Mapping(target = "dealTypeCode", source = "dealTypeModel.dealTypeCode")
//	List<DealTypeDto> messageTemplateModelToDealTypeDtos(final Iterable<MessageTemplateModel> messageTempleModel);

	
	EmailRecipientModel EmailRecipientDtoToEmailRecipientModel(final EmailRecipientDetailDto emailRecipientDto);
}