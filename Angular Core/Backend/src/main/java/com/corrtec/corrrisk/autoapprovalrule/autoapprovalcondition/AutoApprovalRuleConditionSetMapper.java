/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @author asadsheikh
 *
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AutoApprovalRuleConditionSetMapper {

	@Mapping(target = "parentSysSeq", source = "autoApprovalRuleSysSeq")
	AutoApprovalConditionSetDetailDto AutoApprovalRuleConditionSetModelToAutoApprovalRuleConditionSetDetailDto(final AutoApprovalConditionSetModel autoAppConditionSetModel);
	List<AutoApprovalConditionSetDetailDto> AutoApprovalRuleConditionSetModelToAutoApprovalRuleConditionSetDetailDtos(final Iterable<AutoApprovalConditionSetModel> autoAppConditionSetModel);
	
	@Mapping(target = "autoApprovalRuleSysSeq", source = "parentSysSeq")
	AutoApprovalConditionSetModel AutoApprovalRuleConditionSetDetailDtoToAutoApprovalRuleConditionSetModel(final AutoApprovalConditionSetDetailDto autoAppConditionSetDetailDto);
	List<AutoApprovalConditionSetModel> AutoApprovalRuleConditionSetDetailDtoToAutoApprovalRuleConditionSetModels(final Iterable<AutoApprovalConditionSetDetailDto> autoAppConditionSetDetailDto);
	
}
