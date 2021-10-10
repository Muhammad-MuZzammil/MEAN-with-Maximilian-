package com.corrtec.corrrisk.transactionamendment;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.transaction.TransactionDetailDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailOptionalModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailOptionalModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailOptionalModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailOptionalModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransactionAmendmentMapper {
	@Mapping(target = "advCbCode", source = "advBank.cbcode")
	@Mapping(target = "applCode", source = "applicant.appCode")
	@Mapping(target = "beneCode", source = "beneficiary.beneCode")
	@Mapping(target = "branchCode", source = "bookingBranch.siteCode")
	@Mapping(target = "enteredByCode", source = "enteredByBranch.siteCode")
	@Mapping(target = "cpCode", source = "counterParty.cbcode")
	@Mapping(target = "isDistReq", source = "counterParty.isDistReq")
	@Mapping(target = "cttypeCode", source = "counterPartyType.ctCode")
	@Mapping(target = "cuCode", source = "controllingUnit.cuCode")
	@Mapping(target = "custCode", source = "customer.cbcode")
	@Mapping(target = "dcrCode", source = "dcr.ctryCode")
	@Mapping(target = "gdsCode", source = "goods.gdsCode")
	@Mapping(target = "icrCode", source = "icr.ctryCode")
	@Mapping(target = "icr2Code", source = "icr2.ctryCode")
	@Mapping(target = "indCode", source = "industry.indCode")
	@Mapping(target = "leCode", source = "legalEntity.leCode")
	@Mapping(target = "lgdCode", source = "lgd.lgdCode")
	@Mapping(target = "pcpCode", source = "parentCounterParty.cbcode")
	@Mapping(target = "prodCode", source = "product.productCode")
	@Mapping(target = "prodIncdntDlIndctr", source = "product.incidentalDealIndicator")
	@Mapping(target = "regnCode", source = "region.regionCode")
	@Mapping(target = "sctrCode", source = "sector.sectorCode")
	@Mapping(target = "shipFinlDestCtryCode", source = "shipmentFinalDest.ctryCode")
	@Mapping(target = "shipFromCtryCode", source = "shipmentFrom.ctryCode")
	@Mapping(target = "shipToCtryCode", source = "shipmentTo.ctryCode")
	@Mapping(target = "shipViaCtryCode", source = "shipmentVia.ctryCode")
	@Mapping(target = "advCbName", source = "advBank.cbname")
	@Mapping(target = "applName", source = "applicant.appName")
	@Mapping(target = "beneName", source = "beneficiary.beneName")
	@Mapping(target = "beneComments", source = "beneficiary.comments")
	@Mapping(target = "appComments", source = "applicant.comments")
	@Mapping(target = "branchName", source = "bookingBranch.siteName")
	@Mapping(target = "enteredByName", source = "enteredByBranch.siteName")
	@Mapping(target = "ccyName", source = "currency.ccyCode")
	@Mapping(target = "cpName", source = "counterParty.cbname")
	@Mapping(target = "cityName", source = "counterParty.cpModel.cpName")
	@Mapping(target = "ctTypeName", source = "counterPartyType.ctName")
	@Mapping(target = "cuName", source = "controllingUnit.cuName")
	@Mapping(target = "custName", source = "customer.cbname")
	@Mapping(target = "dcrName", source = "dcr.ctryName")
	@Mapping(target = "gdsName", source = "goods.gdsName")
	@Mapping(target = "gdsIsRequiredComments", source = "goods.gdsIsRequiredComments")
	@Mapping(target = "icrName", source = "icr.ctryName")
	@Mapping(target = "icr2Name", source = "icr2.ctryName")
	@Mapping(target = "indName", source = "industry.indName")
	@Mapping(target = "leName", source = "legalEntity.leName")
	@Mapping(target = "lgdName", source = "lgd.lgdName")
	@Mapping(target = "pcpName", source = "parentCounterParty.cbname")
	@Mapping(target = "prodName", source = "product.productName")
	@Mapping(target = "regnName", source = "region.regionName")
	@Mapping(target = "sctrName", source = "sector.sectorName")
	@Mapping(target = "shipFinlDestCtryName", source = "shipmentFinalDest.ctryName")
	@Mapping(target = "shipFromCtryName", source = "shipmentFrom.ctryName")
	@Mapping(target = "shipToCtryName", source = "shipmentTo.ctryName")
	@Mapping(target = "shipViaCtryName", source = "shipmentVia.ctryName")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "cpCustGrpName", source = "counterPartyCustGroup.customerGroupName")
	@Mapping(target = "custCustGrpName", source = "customerCustGroup.customerGroupName")
	@Mapping(target = "dcrCustGrpName", source = "dcrCustGroup.customerGroupName")
	@Mapping(target = "icrCustGrpName", source = "icrCustGroup.customerGroupName")
	@Mapping(target = "icr2CustGrpName", source = "icr2CustGroup.customerGroupName")
	@Mapping(target = "pcpCustGrpName", source = "parentCounterPartyCustGroup.customerGroupName")
	@Mapping(target = "secStatusDescr", source = "secondaryStatusModel.statusDescr")
	TransactionAmendmentDetailDto TransactionAmendmentModelToTransactionAmendmentDetailDto(
			final TransactionAmendmentModel trxAmdModel);

	TransactionAmendmentModel TransactionAmendmentDetailDtoToTransactionAmendmentModel(
			final TransactionAmendmentDetailDto transactionAmdDetailDto);
	
	
	DAATransCustModel daaTransAmendCustModelToDaaTransCustModelTo(DAATransAmendCustModel model);
	List<DAATransCustModel> daaTransAmendCustModelsToDaaTransCustModelTos(List<DAATransAmendCustModel> model);

	DAATransCustDetailModel daaTransAmendCustDetailModelToDaaTransCustDetailModelTo(DAATransAmendCustDetailModel model);
	Set<DAATransCustDetailModel> daaTransAmendCustDetailModelsToDaaTransCustDetailModelTos(List<DAATransAmendCustDetailModel> model);

	DAATransCustExposureModel daaTransAmendCustExpModelToDaaTransCustExpModelTo(DAATransAmendCustExposureModel model);
	Set<DAATransCustExposureModel> daaTransAmendCustExpModelsToDaaTransCustExpModelTos(List<DAATransAmendCustExposureModel> model);

	DAATransCustDetailOptionalModel daaTransAmendCustDetailOptionalModelToDaaTransCustDetailOptionalModelTo(DAATransAmendCustDetailOptionalModel model);
	Set<DAATransCustDetailOptionalModel> daaTransAmendCustDetailOptionalModelsToDaaTransCustDetailOptionalModelTos(List<DAATransAmendCustDetailOptionalModel> model);

	DAATransCtryModel daaTransAmendCtryModelToDaaTransCtryModelTo(DAATransAmendCtryModel model);
	List<DAATransCtryModel> daaTransAmendCtryModelsToDaaTransCtryModelTos(List<DAATransAmendCtryModel> model);
	
	DAATransCtryDetailModel daaTransAmendCtryDetailModelToDaaTransCtryDetailModelTo(DAATransAmendCtryDetailModel model);
	Set<DAATransCtryDetailModel> daaTransAmendCtryDetailModelsToDaaTransCtryDetailModelTos(List<DAATransAmendCtryDetailModel> model);

	DAATransCtryExposureModel daaTransAmendCtryExpModelToDaaTransCtryExpModelTo(DAATransAmendCtryExposureModel model);
	Set<DAATransCtryExposureModel> daaTransAmendCtryExpModelsToDaaTransCtryExpModelTos(List<DAATransAmendCtryExposureModel> model);

	DAATransCtryDetailOptionalModel daaTransAmendCtryDetailOptionalModelToDaaTransCtryDetailOptionalModelTo(DAATransAmendCtryDetailOptionalModel model);
	Set<DAATransCtryDetailOptionalModel> daaTransAmendCtryDetailOptionalModelsToDaaTransCtryDetailOptionalModelTos(List<DAATransAmendCtryDetailOptionalModel> model);

	DAATransPfDetailModel daaTransAmendPfDetailModelToDaaTransPfDetailModelTo(DAATransAmendPfDetailModel model);
	Set<DAATransPfDetailModel> daaTransAmendPfDetailModelsToDaaTransPfDetailModelTos(List<DAATransAmendPfDetailModel> model);

	DAATransPfExposureModel daaTransAmendPfExpModelToDaaTransPfExpModelTo(DAATransAmendPfExposureModel model);
	Set<DAATransPfExposureModel> daaTransAmendPfExpModelsToDaaTransPfExpModelTos(List<DAATransAmendPfExposureModel> model);
	
	DAATransPfModel daaTransAmendPfModelToDaaTransPfModelTo(DAATransAmendPfModel model);
	List<DAATransPfModel> daaTransAmendPfModelsToDaaTransPfModelTos(List<DAATransAmendPfModel> model);
	
}
