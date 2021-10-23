package com.corrtec.core.configuration.businessPolicy.dcricrRule;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDcrIcrRuleMapper {

	
	@Mapping(target="systemName", source="systemModel.systemName")
	SysDcrIcrRuleGridDto sysDcrIcrRuleModelToSysDcrIcrRuleGridDto(final SysDcrIcrRuleModel dcrIcrRuleModel);
	
	//@Mapping(target="systemName", source="systemModel.systemName")
	List<SysDcrIcrRuleGridDto> sysDcrIcrRuleModelToSysDcrIcrRuleGridDtos(final Iterable<SysDcrIcrRuleModel> dcrIcrRuleModel);
	
	@Mapping(target="systemName", source="systemModel.systemName")
	SysDcrIcrRuleDetailDto sysDcrIcrRuleModelToSysDcrIcrRuleDetailDto(final SysDcrIcrRuleModel dcrIcrRuleModel);
	
	
	SysDcrIcrRuleModel sysDcrIcrRuleDetailDtoToSysDcrIcrRuleModel(final SysDcrIcrRuleDetailDto dcrIcrRuledetailDto);
	
	
	
	
	
	
}
