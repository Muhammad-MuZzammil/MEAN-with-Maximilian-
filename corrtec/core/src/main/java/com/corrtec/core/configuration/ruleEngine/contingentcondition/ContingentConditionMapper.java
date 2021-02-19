package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ContingentConditionMapper {
	
	ContingentConditionDetailDto contingentConditionModelToContingentConditionDetailDto(
			final ContingentConditionUVModel contingentConditionModel);

	List<ContingentConditionDetailDto> contingentConditionSetUVModelToContingentConditionSetDetailDtos(
			final Iterable<ContingentConditionUVModel> contingentConditionModel);

	ContingentConditionModel contingentConditionUVModelToContingentConditionModel(
			final ContingentConditionUVModel contingentConditionUVModel);

	List<ContingentConditionModel> contingentConditionUVModelToContingentConditionModels(
			final Iterable<ContingentConditionUVModel> contingentConditionUVModel);

	ContingentConditionUVModel contingentConditionModelToContingentConditionUVModel(
			final ContingentConditionModel contingentConditionModel);

	List<ContingentConditionUVModel> contingentConditionModelToContingentConditionUVModels(
			final Iterable<ContingentConditionModel> contingentConditionModel);

	ContingentConditionUVModel contingentConditionDetailDtoToContingentConditionUVModel(
			final ContingentConditionDetailDto contingentConditionDetailDto);

	List<ContingentConditionUVModel> contingentConditionDetailDtoToContingentConditionUVModels(
			final Iterable<ContingentConditionDetailDto> contingentConditionDetailDto);

}
