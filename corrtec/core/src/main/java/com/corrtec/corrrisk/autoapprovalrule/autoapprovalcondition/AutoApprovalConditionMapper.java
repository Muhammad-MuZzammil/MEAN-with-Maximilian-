/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author asadsheikh
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AutoApprovalConditionMapper {

	AutoApprovalConditionDetailDto AutoApprovalRuleConditionModelToAutoApprovalRuleConditionDetailDto(final AutoApprovalConditionModel autoAppConditionModel);
	List<AutoApprovalConditionDetailDto> AutoApprovalRuleConditionModelToAutoApprovalRuleConditionDetailDtos(final Iterable<AutoApprovalConditionModel> autoAppConditionModel);
	
	AutoApprovalConditionModel AutoApprovalRuleConditionDetailDtoToAutoApprovalRuleConditionModel(final AutoApprovalConditionDetailDto autoAppConditionDetailDto);
	List<AutoApprovalConditionModel> AutoApprovalRuleConditionDetailDtoToAutoApprovalRuleConditionModels(final Iterable<AutoApprovalConditionDetailDto> autoAppConditionDetailDto);
	
}



