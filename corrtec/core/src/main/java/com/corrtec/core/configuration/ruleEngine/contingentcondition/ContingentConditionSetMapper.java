package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ContingentConditionSetMapper {

	@Mapping(target = "parentSysSeq", source = "contingentExtSysSeq")
	ContingentConditionSetDetailDto contingentConditionSetModelToContingentConditionSetDetailDto(
			final ContingentConditionSetUVModel contingentConditionSetModel);

	List<ContingentConditionSetDetailDto> contingentConditionSetUVModelToContingentConditionSetDetailDtos(
			final Iterable<ContingentConditionSetUVModel> contingentConditionSetModel);

	ContingentConditionSetModel contingentConditionSetUVModelToContingentConditionSetModel(
			final ContingentConditionSetUVModel contingentConditionSetUVModel);

	List<ContingentConditionSetModel> contingentConditionSetUVModelToContingentConditionSetModels(
			final Iterable<ContingentConditionSetUVModel> contingentConditionSetUVModel);

	ContingentConditionSetUVModel contingentConditionSetModelToContingentConditionSetUVModel(
			final ContingentConditionSetModel contingentConditionSetModel);

	List<ContingentConditionSetUVModel> contingentConditionSetModelToContingentConditionSetUVModels(
			final Iterable<ContingentConditionSetModel> contingentConditionSetModel);

	@Mapping(target = "contingentExtSysSeq", source = "parentSysSeq")
	ContingentConditionSetUVModel PortoflioConditionSetDetailDtoToContingentConditionSetUVModel(
			final ContingentConditionSetDetailDto contingentConditionSetDetailDto);

	List<ContingentConditionSetUVModel> PortoflioConditionSetDetailDtoToContingentConditionSetUVModels(
			final Iterable<ContingentConditionSetDetailDto> contingentConditionSetDetailDto);

}
