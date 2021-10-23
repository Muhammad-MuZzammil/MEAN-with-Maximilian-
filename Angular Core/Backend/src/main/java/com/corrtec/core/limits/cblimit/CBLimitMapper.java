package com.corrtec.core.limits.cblimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CBLimitMapper {

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "cbCode", source = "counterPartyModel.cbcode")
	@Mapping(target = "cbName", source = "counterPartyModel.cbname")
	CBLimitGridDto cbLimitModelToCBLimitGridDto(final CBLimitUVModel cbModel);
	List<CBLimitGridDto> cbLimitModelToCBLimitGridDtos(final Iterable<CBLimitUVModel> cbModel);

	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "cbCode", source = "counterPartyModel.cbcode")
	@Mapping(target = "cbName", source = "counterPartyModel.cbname")
	@Mapping(target = "leName", source = "legalEntityModel.leName")
	@Mapping(target = "cuName", source = "cuModel.cuName")
	@Mapping(target = "ccyCode", source = "currencyModel.ccyCode")
	@Mapping(target = "ccyRate", source = "currencyModel.avgRate")
	@Mapping(target = "committedLimitCcyCode", source = "committedLmtCurrencyModel.ccyCode")
	@Mapping(target = "committedLimitCcyRate", source = "committedLmtCurrencyModel.avgRate")
	@Mapping(target = "parentCBCode", source = "counterPartyModel.ctrprtyModel.cbcode")
	@Mapping(target = "parentCBName", source = "counterPartyModel.ctrprtyModel.cbname")
	@Mapping(target = "limitMultiplier", source = "counterPartyModel.isLmtMutlp")
	@Mapping(target = "ctrySysSeq", source = "counterPartyModel.ctrySysSeq")
	CBLimitDto cbLimitModelToCBLimitDto(final CBLimitUVModel cbModel);

	List<CBLimitDto> cbLimitModelToCBLimitDtos(final Iterable<CBLimitModel> cbModel);

	CBLimitUVModel cbLimitDtoToCBLimitModel(final CBLimitDto cbLimitDto);

	CBLimitModel cbLimitUVModelToCBLimitModel(final CBLimitUVModel cbLimitUVModel);

	CBLimitUVModel cbLimitModelToCBLimitUVModel(final CBLimitModel cbLimitModel);

}
