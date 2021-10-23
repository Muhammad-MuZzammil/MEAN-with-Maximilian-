package com.corrtec.core.limits.saflimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SmallAmountFacilityLimitMapper {

//	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
//	SmallAmountFacilityLimitGridDto smallAmountFacilityLimitModelToSmallAmountFacilityLimitGridDto(final SmallAmountFacilityLimitUVModel cbModel);
//	List<SmallAmountFacilityLimitGridDto> smallAmountFacilityLimitModelToSmallAmountFacilityLimitGridDtos(final Iterable<SmallAmountFacilityLimitUVModel> model);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "leCode", source = "legalEntityModel.leCode")
	@Mapping(target = "leName", source = "legalEntityModel.leName")
	@Mapping(target = "ccyCode", source = "currencyModel.ccyCode")
	@Mapping(target = "ccyRate", source = "currencyModel.avgRate")
	SmallAmountFacilityLimitDetailDto smallAmountFacilityLimitModelToSmallAmountFacilityLimitDetailDto(final SmallAmountFacilityLimitUVModel model);

//	List<SmallAmountFacilityLimitDetailDto> smallAmountFacilityLimitModelToSmallAmountFacilityLimitDetailDtos(final Iterable<SmallAmountFacilityLimitModel> model);

	SmallAmountFacilityLimitUVModel smallAmountFacilityLimitDetailDtoToSmallAmountFacilityLimitModel(final SmallAmountFacilityLimitDetailDto smallAmountFacilityLimitDetailDto);

	SmallAmountFacilityLimitModel smallAmountFacilityLimitUVModelToSmallAmountFacilityLimitModel(final SmallAmountFacilityLimitUVModel smallAmountFacilityLimitUVModel);

	SmallAmountFacilityLimitUVModel smallAmountFacilityLimitModelToSmallAmountFacilityLimitUVModel(final SmallAmountFacilityLimitModel smallAmountFacilityLimitModel);

}
