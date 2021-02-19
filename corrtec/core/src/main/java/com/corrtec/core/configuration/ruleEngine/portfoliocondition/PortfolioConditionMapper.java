package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PortfolioConditionMapper {

	PortfolioConditionDetailDto portfolioConditionModelToPortfolioConditionDetailDto(final PortfolioConditionUVModel portfolioConditionModel);
	List<PortfolioConditionDetailDto> portfolioConditionUVModelToPortfolioConditionDetailDtos(final Iterable<PortfolioConditionUVModel> portfolioConditionModel);
	
	
	
	PortfolioConditionModel portfolioConditionUVModelToPortfolioConditionModel(final PortfolioConditionUVModel portfolioConditionUVModel);
	List<PortfolioConditionModel> portfolioConditionUVModelToportfolioConditionModels(final Iterable<PortfolioConditionUVModel> portfolioConditionUVModel);
	
	
	
	PortfolioConditionUVModel portfolioConditionModelToPortfolioConditionUVModel(final PortfolioConditionModel portfolioConditionModel);
	List<PortfolioConditionUVModel> portfolioConditionModelToPortfolioConditionUVModels(final Iterable<PortfolioConditionModel> portfolioConditionModel);
	
	
	
	
	PortfolioConditionUVModel portoflioConditionDetailDtoToPortfolioConditionUVModel(final PortfolioConditionDetailDto portfolioConditionDetailDto);
	List<PortfolioConditionUVModel> portoflioConditionDetailDtoToPortfolioConditionUVModels(final Iterable<PortfolioConditionDetailDto> portfolioConditionDetailDto);

}


