/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @author asadsheikh
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AutoApprovalRuleMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	AutoApprovalRuleGridDto autoApprovalRuleModelToGridDto(final AutoApprovalRuleModel autoApprovalRuleModel);

	List<AutoApprovalRuleGridDto> autoApprovalRuleModelToGridDtos(final Iterable<AutoApprovalRuleModel> autoApprovalRuleModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "ruleModeAppName", source = "rulModeAppForModel.ruleTypeModel.ruleTypeDesc")
	AutoApprovalRuleDetailDto autoApprovalRuleModelToDetailDto(final AutoApprovalRuleModel autoApprovalRuleModel);
	AutoApprovalRuleModel autoApprovalRuleDetailDtoToModel(final AutoApprovalRuleDetailDto autoApprovalRuleDto);

}

