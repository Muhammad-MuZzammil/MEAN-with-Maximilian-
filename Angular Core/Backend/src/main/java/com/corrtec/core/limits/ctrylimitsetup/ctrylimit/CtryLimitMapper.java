package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @author SGD
 *
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CtryLimitMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "ctryCode", source = "countryModel.ctryCode")
	@Mapping(target = "ctryName", source = "countryModel.ctryName")
	CtryLimitGridDto ctryLimitModelToCtryLimitGridDto(final CtryLimitUVModel cbModel);

	List<CtryLimitGridDto> ctryLimitModelToCtryLimitGridDtos(final Iterable<CtryLimitUVModel> ctryModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "ctryCode", source = "countryModel.ctryCode")
	@Mapping(target = "ctryName", source = "countryModel.ctryName")
	@Mapping(target = "leName", source = "legalEntityModel.leName")
	@Mapping(target = "cuName", source = "cuModel.cuName")
	@Mapping(target = "ccyCode", source = "currencyModel.ccyCode")
	@Mapping(target = "ccyRate", source = "currencyModel.avgRate")
	@Mapping(target = "committedLimitCcyCode", source = "committedLmtCurrencyModel.ccyCode")
	@Mapping(target = "committedLimitCcyRate", source = "committedLmtCurrencyModel.avgRate")
	CtryLimitDto ctryLimitModelToCtryLimitDto(final CtryLimitUVModel ctryLimitUVModel);
	CtryLimitUVModel ctryLimitDtoToCtryLimitModel(final CtryLimitDto ctryLimitDto);
	
	List<CtryLimitDto> ctryLimitModelToCtryLimitDtos(final Iterable<CtryLimitModel> ctryModel);

	

	@Mapping(target = "ctryLimitDetailModel", ignore = true)
	CtryLimitModel ctryLimitUVModelToCtryLimitModel(final CtryLimitUVModel ctryLimitUVModel);

	@Mapping(target = "ctryLimitDetailModel", ignore = true)
	CtryLimitUVModel ctryLimitModelToCtryLimitUVModel(final CtryLimitModel cbLimitModel);

}
