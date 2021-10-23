package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.domain.Page;

/**
 * @author M. ALI
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AgreementLimitMapper {
	
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="brockCode", source="counterPartyModel.cbname")
	
	@Mapping(target="agreementCcyCode", source="currencyModelMinExpAmtCcy.ccyCode")
	@Mapping(target="minExposureCcyCode", source="currencyModelAgrCcy.ccyCode")
	
	
	AgreementLimitDto AgreementLimitModelToAgreementLimitDto(final AgreementLimitUVModel agreementLimitModel);
	List<AgreementLimitDto> AgreementLimitUVModelToAgreementLimitDtos(final Iterable<AgreementLimitUVModel> agreementLimitModel);
	
	
	
	AgreementLimitModel agreementLimitUVModelToAgreementLimitModel(final AgreementLimitUVModel agreementLimitUVModel);
	List<AgreementLimitModel> agreementLimitUVModelToportfolioConditionSetModels(final Iterable<AgreementLimitUVModel> agreementLimitUVModel);
	
	
	
	AgreementLimitUVModel agreementLimitModelToAgreementLimitUVModel(final AgreementLimitModel agreementLimitModel);
	List<AgreementLimitUVModel> agreementLimitModelToAgreementLimitUVModels(final Iterable<AgreementLimitModel> agreementLimitModel);
	
	
	
	
	AgreementLimitUVModel AgreementLimitDtoToAgreementLimitUVModel(final AgreementLimitDto agreementLimitDto);
	List<AgreementLimitUVModel> AgreementLimitDtoToAgreementLimitUVModels(final Iterable<AgreementLimitDto> agreementLimitDto);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	AgreementLimitGridDto AgreementLimitModelToAgreementLimitGridDto(final AgreementLimitModel agreementLimitModel);
	List<AgreementLimitGridDto> AgreementLimitModelToAgreementLimitGridDtos(final Iterable<AgreementLimitModel> agreementLimitModel);
	

}
