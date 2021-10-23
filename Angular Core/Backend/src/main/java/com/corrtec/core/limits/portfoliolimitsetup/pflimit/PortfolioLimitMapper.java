/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.cblimit.CBLimitModel;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;

/**
 * @author Asad Sheikh
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PortfolioLimitMapper {

	
	// The limit grid to Model mapping is no longer req
	//@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	//PortfolioLimitGridDto portfolioLimitModelToportfolioLimitGridDto(final PortfolioLimitUVModel portfolioModel);

	//List<PortfolioLimitGridDto> portfolioLimitModelToportfolioLimitGridDtos(final Iterable<PortfolioLimitUVModel> portfolioModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "leName", source = "legalEntity.leName")
	@Mapping(target = "cuName", source = "controllingUnit.cuName")
	@Mapping(target = "ccyCode", source = "currency.ccyCode")
	@Mapping(target = "ccyRate", source = "currency.avgRate")
	@Mapping(target = "ruleModeAppName", source = "rulModeAppForModel.ruleTypeModel.ruleTypeDesc")
	PortfolioLimitDto portfolioLimitModelToportfolioLimitDto(final PortfolioLimitUVModel portfolioModel);

	List<PortfolioLimitDto> portfolioLimitModelToportfolioLimitDtos(final Iterable<PortfolioLimitModel> portfolioModel);
	
	//List<PortfolioLimitLookupDto> portfolioLimitModelToportfolioLimitLookupDtos(final Iterable<PortfolioLimitModel> portfolioModel);

	PortfolioLimitUVModel portfolioLimitDtoToportfolioLimitModel(final PortfolioLimitDto portfolioLimitDto);

	PortfolioLimitModel portfolioLimitUVModelToportfolioLimitModel(final PortfolioLimitUVModel portfolioLimitUVModel);

	PortfolioLimitUVModel portfolioLimitModelToportfolioLimitUVModel(final PortfolioLimitModel portfolioLimitModel);
}
