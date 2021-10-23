package com.corrtec.corrrisk.partboughtammendment;

import java.util.List;
import java.util.Set;

import javax.validation.Valid;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailOptionalModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailOptionalModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailOptionalModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailOptionalModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
interface PartBoughtAmmendmentMapper {

	
	@Mapping(target = "advCbCode", source = "advBank.cbcode")
	@Mapping(target = "applCode", source = "applicant.appCode")
	@Mapping(target = "beneCode", source = "beneficiary.beneCode")
	@Mapping(target = "branchCode", source = "bookingBranch.siteCode")
	@Mapping(target = "enteredByCode", source = "enteredByBranch.siteCode")
	@Mapping(target = "cpCode", source = "counterParty.cbcode")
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
	@Mapping(target = "ccyName", source = "currency.ccyCode") //Code should be mapped to name here in the case of currency
	@Mapping(target = "cpName", source = "counterParty.cbname")
	@Mapping(target = "cityName", source = "counterParty.cpModel.cpName") // added city name mapping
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
//	@Mapping(target = "firstApprUserName", source = "firstApprover.username")
	@Mapping(target = "icrCustGrpName", source = "icrCustGroup.customerGroupName")
	@Mapping(target = "icr2CustGrpName", source = "icr2CustGroup.customerGroupName")
	@Mapping(target = "pcpCustGrpName", source = "parentCounterPartyCustGroup.customerGroupName")
	@Mapping(target = "secStatusDescr", source = "secondaryStatusModel.statusDescr")
//	@Mapping(target = "secndApprUserName", source = "secondApprover.username")
	@Mapping(target = "sellerCpCode",source = "sellerCounterParty.cbcode")
	@Mapping(target = "sellerCpName",source = "sellerCounterParty.cbname")
	@Mapping(target = "sellerCtry", source ="sellerCounterParty.ctryModel.ctryName")
	//@Mapping(target="parentPbSysSeq", source = "parentPbSysSeq")
	PartBoughtAmmendmentDetailDto partBoughtAmmendmentModelToPartBoughtAmmendmentDetailDto(PartBoughtAmmendmentModel model);
	//PartBoughtAmmendmentModel partBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(@Valid PartBoughtAmmendmentDetailDto model);

	@Mapping(target="parentPbSysSeq", source = "parentPbSysSeq")
	//PartBoughtAmmendmentDetailDto partBoughtAmmendmentModelToPartBoughtAmmendmentDetailDto(PartBoughtAmmendmentModel model);
	PartBoughtAmmendmentModel partBoughtAmmendmentDetailDtoToPartBoughtAmmendmentModel(@Valid PartBoughtAmmendmentDetailDto model);



	
	DAATransPartBoughtCustModel daaTransPartBoughtAmendCustModelToDaaTransPartBoughtCustModelTo(DAATransPartBoughtAmendCustModel model);
	List<DAATransPartBoughtCustModel> daaTransPartBoughtAmendCustModelsToDaaTransPartBoughtCustModelTos(List<DAATransPartBoughtAmendCustModel> model);

	DAATransPartBoughtCustDetailModel daaTransPartBoughtAmendCustDetailModelToDaaTransPartBoughtCustDetailModelTo(DAATransPartBoughtAmendCustDetailModel model);
	List<DAATransPartBoughtCustDetailModel> daaTransPartBoughtAmendCustDetailModelsToDaaTransPartBoughtCustDetailModelTos(List<DAATransPartBoughtAmendCustDetailModel> model);

	DAATransPartBoughtCustExposureModel daaTransPartBoughtAmendCustExpModelToDaaTransPartBoughtCustExpModelTo(DAATransPartBoughtAmendCustExposureModel model);
	List<DAATransPartBoughtCustExposureModel> daaTransPartBoughtAmendCustExpModelsToDaaTransPartBoughtCustExpModelTos(List<DAATransPartBoughtAmendCustExposureModel> model);

	DAATransPartBoughtCustDetailOptionalModel daaTransPartBoughtAmendCustDetailOptionalModelToDaaTransPartBoughtCustDetailOptionalModelTo(DAATransPartBoughtAmendCustDetailOptionalModel model);
	List<DAATransPartBoughtCustDetailOptionalModel> daaTransPartBoughtAmendCustDetailOptionalModelsToDaaTransPartBoughtCustDetailOptionalModelTos(List<DAATransPartBoughtAmendCustDetailOptionalModel> model);

	DAATransPartBoughtCtryModel daaTransPartBoughtAmendCtryModelToDaaTransPartBoughtCtryModelTo(DAATransPartBoughtAmendCtryModel model);
	List<DAATransPartBoughtCtryModel> daaTransPartBoughtAmendCtryModelsToDaaTransPartBoughtCtryModelTos(List<DAATransPartBoughtAmendCtryModel> model);
	
	DAATransPartBoughtCtryDetailModel daaTransPartBoughtAmendCtryDetailModelToDaaTransPartBoughtCtryDetailModelTo(DAATransPartBoughtAmendCtryDetailModel model);
	List<DAATransPartBoughtCtryDetailModel> daaTransPartBoughtAmendCtryDetailModelsToDaaTransPartBoughtCtryDetailModelTos(List<DAATransPartBoughtAmendCtryDetailModel> model);

	DAATransPartBoughtCtryExposureModel daaTransPartBoughtAmendCtryExpModelToDaaTransPartBoughtCtryExpModelTo(DAATransPartBoughtAmendCtryExposureModel model);
	List<DAATransPartBoughtCtryExposureModel> daaTransPartBoughtAmendCtryExpModelsToDaaTransPartBoughtCtryExpModelTos(List<DAATransPartBoughtAmendCtryExposureModel> model);

	DAATransPartBoughtCtryDetailOptionalModel daaTransPartBoughtAmendCtryDetailOptionalModelToDaaTransPartBoughtCtryDetailOptionalModelTo(DAATransPartBoughtAmendCtryDetailOptionalModel model);
	List<DAATransPartBoughtCtryDetailOptionalModel> daaTransPartBoughtAmendCtryDetailOptionalModelsToDaaTransPartBoughtCtryDetailOptionalModelTos(List<DAATransPartBoughtAmendCtryDetailOptionalModel> model);

	DAAPartBoughtPfDetailModel daaTransPartBoughtAmendPfDetailModelToDaaTransPartBoughtPfDetailModelTo(DAAPartBoughtAmendPfDetailModel model);
	Set<DAAPartBoughtPfDetailModel> daaTransPartBoughtAmendPfDetailModelsToDaaTransPartBoughtPfDetailModelTos(List<DAAPartBoughtAmendPfDetailModel> model);

	DAAPartBoughtPfExposureModel daaTransPartBoughtAmendPfExpModelToDaaTransPartBoughtPfExpModelTo(DAAPartBoughtAmendPfExposureModel model);
	Set<DAAPartBoughtPfExposureModel> daaTransPartBoughtAmendPfExpModelsToDaaTransPartBoughtPfExpModelTos(List<DAAPartBoughtAmendPfExposureModel> model);
	
	DAAPartBoughtPfModel daaTransPartBoughtAmendPfModelToDaaTransPartBoughtPfModelTo(DAAPartBoughtAmendPfModel model);
	Set<DAAPartBoughtPfModel> daaTransPartBoughtAmendPfModelsToDaaTransPartBoughtPfModelTos(List<DAAPartBoughtAmendPfModel> model);
	


}
