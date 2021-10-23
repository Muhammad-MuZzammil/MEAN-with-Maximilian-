package com.corrtec.core.setup.riskfeetype;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;





@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RiskFeeTypeMapper {

	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	RiskFeeTypeGridDto riskFeeTypeModelToRiskFeeTypeGridDto(final RiskFeeTypeModel riskFeeTypeModel);
	List<RiskFeeTypeGridDto> riskFeeTypeModelToRiskFeeTypeGridDtos(final Iterable<RiskFeeTypeModel> riskFeeTypeModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	//@Mapping(target="ccyName", source="CurrencyModel.ccyName")
	RiskFeeTypeLookupDto riskFeeTypeModelToRiskFeeTypeLookupDto(final RiskFeeTypeModel riskFeeTypeModel);
	List<RiskFeeTypeLookupDto> riskFeeTypeModelToRiskFeeTypeLookupDtos(final Iterable<RiskFeeTypeModel> riskFeeTypeModel);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ccyCode", source="currencyModel.ccyCode")
	RiskFeeTypeDetailDto riskFeeTypeModelToRiskFeeTypeDetailDto(final RiskFeeTypeModel riskFeeTypeModel);
	RiskFeeTypeModel riskFeeTypeDetailDtoToRiskFeeTypeModel(final RiskFeeTypeDetailDto riskFeeTypeDetailDto);
	
}
