package com.corrtec.corrrisk.transactionamendment;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.corrtec.corrrisk.transaction.TransGuarantorDetailDto;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransactionAmendmentGuarantorMapper  {

	@Mapping(target = "guarCpCode", source = "guarCounterParty.cbcode")
	@Mapping(target = "dcrCode", source = "guarDcr.ctryCode")
	@Mapping(target = "icrCode", source = "guarIcr.ctryCode")
	@Mapping(target = "icr2Code", source = "guarIcr2.ctryCode")
	@Mapping(target = "custCode", source = "guarCustomer.cbcode")
	@Mapping(target = "pcpCode", source = "guarParentCounterParty.cbcode")
	@Mapping(target = "guarCpName", source = "guarCounterParty.cbname")
	@Mapping(target = "custName", source = "guarCustomer.cbname")
	@Mapping(target = "dcrName", source = "guarDcr.ctryName")
	@Mapping(target = "icrName", source = "guarIcr.ctryName")
	@Mapping(target = "icr2Name", source = "guarIcr2.ctryName")
	@Mapping(target = "pcpName", source = "guarParentCounterParty.cbname")
	@Mapping(target = "guarCpSysSeq",source = "guarCounterParty.sysSeq")
	@Mapping(target = "pcpCustGrpSysSeq",source = "pcpCustGroup.sysSeq")
	@Mapping(target = "cpCustGrpSysSeq",source = "counterPartyCustGroup.sysSeq")
	@Mapping(target = "custCustGrpSysSeq",source = "customerCustGroup.sysSeq")
	@Mapping(target = "dcrCustGrpSysSeq",source = "dcrCustGroup.sysSeq")
	@Mapping(target = "icrCustGrpSysSeq",source = "icrCustGroup.sysSeq")
	@Mapping(target = "icr2CustGrpSysSeq",source = "icr2CustGroup.sysSeq")
	@Mapping(target = "custSysSeq",source = "guarCustomer.sysSeq")
	@Mapping(target = "dcrSysSeq",source = "guarDcr.sysSeq")
	@Mapping(target = "icrSysSeq",source = "guarIcr.sysSeq")
	@Mapping(target = "icr2SysSeq",source = "guarIcr2.sysSeq")
	@Mapping(target = "pcpSysSeq",source = "guarParentCounterParty.sysSeq")
	@Mapping(target = "cpCustGrpName", source = "counterPartyCustGroup.customerGroupName")
	@Mapping(target = "custCustGrpName", source = "customerCustGroup.customerGroupName")
	@Mapping(target = "dcrCustGrpName", source = "dcrCustGroup.customerGroupName")
	@Mapping(target = "icrCustGrpName", source = "icrCustGroup.customerGroupName")
	@Mapping(target = "icr2CustGrpName", source = "icr2CustGroup.customerGroupName")
	@Mapping(target = "pcpCustGrpName", source = "pcpCustGroup.customerGroupName")

	TransactionAmendmentGuarantorDetailDto TransAmendGuarModelToTransAmendGuarDetailDto(final TransactionAmendmentGuarantorModel trxGuarModel);
	TransactionAmendmentGuarantorModel TransAmendGuarDetailDtoToTransAmendGuarModel(final TransactionAmendmentGuarantorDetailDto transGuarDetailDto);
	
	List<TransactionAmendmentGuarantorModel> TransAmendGuarDetailDtosToTransAmendGuarModels(final List<TransactionAmendmentGuarantorDetailDto> transGuarDetailDtos);
	
	TransGuarantorModel transGuarantorModelToTransactionAmendmentGuarantorModel(final TransactionAmendmentGuarantorModel amendmentGuarantorModel);

//	List<TransGuarantorModel> transGuarantorModelsToTransactionAmendmentGuarantorModels(final List<TransactionAmendmentGuarantorModel> amendmentGuarantorModels);
}
