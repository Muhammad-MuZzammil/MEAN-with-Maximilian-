package com.corrtec.corrrisk.distribution;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.Column;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntDto;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntModel;
import com.corrtec.corrrisk.transaction.TransValidationAndComputationDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.mis.operations.Transaction.TransactionOnePage.TransactionOnePageDBClass;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DistributionMapper {


    
	
	@Mapping(target = "uwCpCode", source = "uwModel.cbcode")
	@Mapping(target = "uwCpName", source = "uwModel.cbname")

	
	UWPrtcpntDto UWPrtcpntModelToUWPrtcpntDto(final UWPrtcpntModel uwPrtcpnt);
	List<UWPrtcpntDto> UWPrtcpntModelToUWPrtcpntDtos(final List<UWPrtcpntModel> uwPrtcpnt);
	
	
	
	@Mapping(target = "cpCode", source = "counterParty.cbcode")
	@Mapping(target = "cpName", source = "counterParty.cbname")
	@Mapping(target = "custCode", source = "customer.cbcode")
	@Mapping(target = "custName", source = "customer.cbname")
	@Mapping(target = "pcpCode", source = "parentCounterParty.cbcode")
	@Mapping(target = "pcpName", source = "parentCounterParty.cbname")
	@Mapping(target = "dcrCode", source = "dcr.ctryCode")
	@Mapping(target = "dcrName", source = "dcr.ctryName")
	@Mapping(target = "icrCode", source = "icr.ctryCode")
	@Mapping(target = "icrName", source = "icr.ctryName")
	@Mapping(target = "icr2Code", source = "icr2.ctryCode")
	@Mapping(target = "icr2Name", source = "icr2.ctryName")
	@Mapping(target = "leCode", source = "legalEntity.leCode")
	@Mapping(target = "leName", source = "legalEntity.leName")
	@Mapping(target = "cuCode", source = "controllingUnit.cuCode")
	@Mapping(target = "cuName", source = "controllingUnit.cuCode")
	@Mapping(target = "ccyCode", source = "currency.ccyCode")
	@Mapping(target = "ccyName", source = "currency.ccyName")
	@Mapping(target = "regnCode", source = "region.regionCode")
	@Mapping(target = "regnName", source = "region.regionName")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "cpCustGrpName", source = "counterPartyCustGroup.customerGroupName")
	@Mapping(target = "custCustGrpName", source = "customerCustGroup.customerGroupName")
	@Mapping(target = "pcpCustGrpName", source = "parentCounterPartyCustGroup.customerGroupName")
	@Mapping(target = "dcrCustGrpName", source = "dcrCustGroup.customerGroupName")
	@Mapping(target = "icrCustGrpName", source = "icrCustGroup.customerGroupName")
	@Mapping(target = "icr2CustGrpName", source = "icr2CustGroup.customerGroupName")
	@Mapping(target = "cpCbtierCode", source = "counterPartyCBTier.cptierCode")
	@Mapping(target = "cpCbtierName", source = "counterPartyCBTier.cptierName")
	@Mapping(target = "custCbtierCode", source = "customerCBTier.cptierCode")
	@Mapping(target = "custCbtierName", source = "customerCBTier.cptierName")
	@Mapping(target = "pcpCbtierCode", source = "parentCounterPartyCBTier.cptierCode")
	@Mapping(target = "pcpCbtierName", source = "parentCounterPartyCBTier.cptierName")
	@Mapping(target = "dcrCbtierCode", source = "dcrCBTier.cptierCode")
	@Mapping(target = "dcrCbtierName", source = "dcrCBTier.cptierName")
	@Mapping(target = "icrCbtierCode", source = "icrCBTier.cptierCode")
	@Mapping(target = "icrCbtierName", source = "icrCBTier.cptierName")
	@Mapping(target = "icr2CbtierCode", source = "icr2CBTier.cptierCode")
	@Mapping(target = "icr2CbtierName", source = "icr2CBTier.cptierName")
	@Mapping(target = "secStatusDescr", source = "secondaryStatusModel.statusDescr")
//	@Mapping(target = "firstApprUserName", source = "firstApprover.name")
//	@Mapping(target = "secndApprUserName", source = "secondApprover.name")
	
	@Mapping(target = "trxMaxAmount", source = "trx.maxTrxAmount")
	@Mapping(target = "trxMaxAmountCv", source = "trx.maxTrxAmountCv")
	@Mapping(target = "trxexpDate", source = "trx.expDate")
	@Mapping(target = "trxmatDate", source = "trx.matDate")
	@Mapping(target = "isBidDeal", source = "trx.isBidDeal")
//	@Mapping(target = "bidInprocessAmount", source = "trx.bidInprocessAmount")
//	@Mapping(target = "bidInprocessAmountCv", source = "trx.bidInprocessAmountCv")
//	@Mapping(target = "totallinkedAmount", source = "trx.balAmount")
//	@Mapping(target = "totallinkedAmountCv", source = "trx.balAmountCv")
	@Mapping(target = "uwPrtcpnt", source = "uwPrtcpnt")
	@Mapping(target = "agreementCode", source = "agrLmtModel.agreementCode")
	@Mapping(target = "agreementName", source = "agrLmtModel.agreementName")
	@Mapping(target = "bankSharePcnt", source = "agrLmtModel.bankSharePcnt")
	
	DistributionDetailDto DistributionModelToDistributionDetailDto(final DistributionModel trxDistModel);
	DistributionModel DistributionDetailDtoToDistributionModel(final DistributionDetailDto distributionDetailDto);
	
//	@Mapping(target = "sysSeq", source = "trxSysSeq")
	//Methods to exchange data between Transaction Model and Validation Dto (during trx save and modify operations)
	TransValidationAndComputationDto DistributionModelToValidationDto(final DistributionModel trxDistModel);
	TransactionModel ValidationDtoToTransModel (final TransValidationAndComputationDto vldCompDto);

	@Mapping(target = "secStatusDescr", source = "secondaryStatusModel.statusDescr")
	@Mapping(target = "cpCode", source = "counterParty.cbcode")
	@Mapping(target = "cpName", source = "counterParty.cbname")
	@Mapping(target = "ccyName", source = "currency.ccyName")
	DistributionGridDto DistributionModelToDistributionGridDto1(final DistributionModel trxDistModel);
	List<DistributionGridDto> DistributionModelToDistributionGridDto(final List<DistributionModel> trxDistModel);

}
