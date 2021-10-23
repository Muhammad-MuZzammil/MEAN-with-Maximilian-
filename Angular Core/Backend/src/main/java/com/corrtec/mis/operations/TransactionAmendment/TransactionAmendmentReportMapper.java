package com.corrtec.mis.operations.TransactionAmendment;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;
import com.corrtec.mis.operations.TransactionAmendment.TransactionAmendmentOnePage.TransactionAmendmentOnePageDBClass;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransactionAmendmentReportMapper {

	@Mapping(target = "dcrIg", source = "dcr.ucrModel.ucrCode")
	@Mapping(target = "icrIg", source = "icr.ucrModel.ucrCode")
	@Mapping(target = "cbIg", source = "counterParty.ucrModel.ucrCode")
	@Mapping(target = "ccyName", source = "currency.ccyCode")
	@Mapping(target = "shipFinlDestCtryName", source = "shipmentFinalDest.ctryName")
	@Mapping(target = "shipFromCtryName", source = "shipmentFrom.ctryName")
	@Mapping(target = "shipToCtryName", source = "shipmentTo.ctryName")
	@Mapping(target = "shipViaCtryName", source = "shipmentVia.ctryName")
	@Mapping(target = "statusDescr", source = "statusModel.statusDescr")
	@Mapping(target = "branchName", source = "bookingBranch.siteName")
	@Mapping(target = "cpName", source = "counterParty.cbname")
	@Mapping(target = "prodName", source = "product.productName")
	@Mapping(target = "dcrName", source = "dcr.ctryName")
	@Mapping(target = "icrName", source = "icr.ctryName")
	@Mapping(target = "applName", source = "applicant.appName")
	@Mapping(target = "beneName", source = "beneficiary.beneName")
	@Mapping(target = "gdsName", source = "goods.gdsName")
	@Mapping(target = "cityName", source = "counterParty.cpModel.cpName")
	@Mapping(target = "lgdName", source = "lgd.lgdName")
	TransactionAmendmentOnePageDBClass TransactionAmendmentModelToTransactionAmendmentOnePageDBClass1(final TransactionAmendmentModel trxModel);
	List<TransactionAmendmentOnePageDBClass> TransactionAmendmentModelToTransactionAmendmentOnePageDBClass(final List<TransactionAmendmentModel> trxModel);


}
