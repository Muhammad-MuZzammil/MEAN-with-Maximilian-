package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PortfolioConditionSetMapper {

	@Mapping(target = "parentSysSeq", source = "portfolioSysSeq")
	@Mapping(target = "condSetName", source = "pfLimitCondSet")
	PortfolioConditionSetDetailDto PortfolioConditionSetModelToPortfolioConditionSetDetailDto(
			final PortfolioConditionSetUVModel portfolioConditionSetModel);

	List<PortfolioConditionSetDetailDto> PortfolioConditionSetUVModelToPortfolioConditionSetDetailDtos(
			final Iterable<PortfolioConditionSetUVModel> portfolioConditionSetModel);

	PortfolioConditionSetModel portfolioConditionSetUVModelToPortfolioConditionSetModel(
			final PortfolioConditionSetUVModel portfolioConditionSetUVModel);

	List<PortfolioConditionSetModel> portfolioConditionSetUVModelToportfolioConditionSetModels(
			final Iterable<PortfolioConditionSetUVModel> portfolioConditionSetUVModel);

	PortfolioConditionSetUVModel portfolioConditionSetModelToPortfolioConditionSetUVModel(
			final PortfolioConditionSetModel portfolioConditionSetModel);

	List<PortfolioConditionSetUVModel> portfolioConditionSetModelToPortfolioConditionSetUVModels(
			final Iterable<PortfolioConditionSetModel> portfolioConditionSetModel);

	@Mapping(target = "portfolioSysSeq", source = "parentSysSeq")
	@Mapping(target = "pfLimitCondSet", source = "condSetName")
	PortfolioConditionSetUVModel PortoflioConditionSetDetailDtoToPortfolioConditionSetUVModel(
			final PortfolioConditionSetDetailDto portfolioConditionSetDetailDto);

	List<PortfolioConditionSetUVModel> PortoflioConditionSetDetailDtoToPortfolioConditionSetUVModels(
			final Iterable<PortfolioConditionSetDetailDto> portfolioConditionSetDetailDto);

}
