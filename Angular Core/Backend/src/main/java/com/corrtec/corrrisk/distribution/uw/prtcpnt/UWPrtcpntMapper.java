package com.corrtec.corrrisk.distribution.uw.prtcpnt;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalUWLimitGridDto;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UWPrtcpntMapper {

//	@Mapping(target = "cpCode", source = "counterParty.cbcode")
//	@Mapping(target = "cpName", source = "counterParty.cbname")
//	@Mapping(target = "cpCustGrpName", source = "counterPartyCustGroup.customerGroupName")
//	
//	@Mapping(target = "custCode", source = "customer.cbcode")
//	@Mapping(target = "custName", source = "customer.cbname")
//	@Mapping(target = "custCustGrpName", source = "customerCustGroup.customerGroupName")
//	
//	@Mapping(target = "pcpCode", source = "parentCounterParty.cbcode")
//	@Mapping(target = "pcpName", source = "parentCounterParty.cbname")
//	@Mapping(target = "pcpCustGrpName", source = "parentCounterPartyCustGroup.customerGroupName")
//	
//	@Mapping(target = "dcrCode", source = "dcr.ctryCode")
//	@Mapping(target = "dcrName", source = "dcr.ctryName")
//	@Mapping(target = "dcrCustGrpName", source = "dcrCustGroup.customerGroupName")
//	
//	@Mapping(target = "icrCode", source = "icr.ctryCode")
//	@Mapping(target = "icrName", source = "icr.ctryName")
//	@Mapping(target = "icrCustGrpName", source = "icrCustGroup.customerGroupName")
//	
//	@Mapping(target = "icr2Code", source = "icr2.ctryCode")
//	@Mapping(target = "icr2Name", source = "icr2.ctryName")
//	@Mapping(target = "icr2CustGrpName", source = "icr2CustGroup.customerGroupName")
	
	
	@Mapping(target = "uwCpCode", source = "counterParty.cbcode")
	@Mapping(target = "uwCpName", source = "counterParty.cbname")
	
	
	//@Mapping(target = "cpCustGrpName", source = "counterPartyCustGroup.customerGroupName")
	

//	@Mapping(target = "uwCcyCode", source = "currency.ccyCode")
//	@Mapping(target = "uwCcyName", source = "currency.ccyName")
//	
//	@Mapping(target = "cpCbtierCode", source = "counterPartyCBTier.cptierCode")
//	@Mapping(target = "cpCbtierName", source = "counterPartyCBTier.cptierName")
//	@Mapping(target = "custCbtierCode", source = "customerCBTier.cptierCode")
//	@Mapping(target = "custCbtierName", source = "customerCBTier.cptierName")
//	@Mapping(target = "pcpCbtierCode", source = "parentCounterPartyCBTier.cptierCode")
//	@Mapping(target = "pcpCbtierName", source = "parentCounterPartyCBTier.cptierName")
//	@Mapping(target = "dcrCbtierCode", source = "dcrCBTier.cptierCode")
//	@Mapping(target = "dcrCbtierName", source = "dcrCBTier.cptierName")
//	@Mapping(target = "icrCbtierCode", source = "icrCBTier.cptierCode")
//	@Mapping(target = "icrCbtierName", source = "icrCBTier.cptierName")
//	@Mapping(target = "icr2CbtierCode", source = "icr2CBTier.cptierCode")
//	@Mapping(target = "icr2CbtierName", source = "icr2CBTier.cptierName")
	
//	@Mapping(target = "regnCode", source = "region.regionCode")
//	@Mapping(target = "regnName", source = "region.regionName")
//	
//	@Mapping(target = "leCode", source = "legalEntity.leCode")
//	@Mapping(target = "leName", source = "legalEntity.leName")
//	@Mapping(target = "cuCode", source = "controllingUnit.cuCode")
//	@Mapping(target = "cuName", source = "controllingUnit.cuCode")
	
	UWPrtcpntDto UWPrtcpntModelToUWPrtcpntDto(final UWPrtcpntModel uwPrtcpntModel);
	UWPrtcpntModel UWPrtcpntDtoToUWPrtcpntModel(final UWPrtcpntDto uwPrtcpntDto);
	
	
	
	

	@Mapping(target = "uwCpSysSeq", source = "cpSysSeq")
	@Mapping(target = "uwCpCode", source = "cpCode")
	@Mapping(target = "uwCpName", source = "cpName")
	
	UWPrtcpntDto CPViewMoreDetailDtoToUWPrtcpntDto(final CPViewMoreDetailDto cpViewMoreDetailDto);
	List<UWPrtcpntDto> CPViewMoreDetailDtosToUWPrtcpntDtos(final List<CPViewMoreDetailDto> cpViewMoreDetailDto);

	
//	@Mapping(target = "agreementSysSeq", source = "agreementSysSeq")
//	@Mapping(target = "agreementCode", source = "agreementCode")
//	@Mapping(target = "agreementName", source = "agreementName")
//	UWPrtcpntDto ExternalLimitUWLimitDtoToUWPrtcpntDto(final ExternalUWLimitGridDto externalUWLimitGridDto);
//	List<UWPrtcpntDto> ExternalLimitUWLimitDtosToUWPrtcpntDtos(final List<ExternalUWLimitGridDto> externalUWLimitGridDto);
}
