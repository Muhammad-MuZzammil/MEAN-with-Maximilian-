/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * The mapped interface for transforming Transaction Detail Model to Dto (and
 * vice versa)
 * 
 * @author Asad Sheikh
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransGuarantorMapper {
//	@Mapping(target = "ccyName", source = "guarCurrency.ccyCode") // Code should be mapped to name here in the case of currency model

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

	TransGuarantorDetailDto TransGuarModelToTransGuarDetailDto(final TransGuarantorModel trxGuarModel);
	@Mapping(source = "guarCpCode", target = "guarCounterParty.cbcode")
	@Mapping(source = "dcrCode", target = "guarDcr.ctryCode")
	@Mapping(source = "icrCode", target = "guarIcr.ctryCode")
	@Mapping(source = "icr2Code", target = "guarIcr2.ctryCode")
	@Mapping(source = "custCode", target = "guarCustomer.cbcode")
	@Mapping(source = "pcpCode", target = "guarParentCounterParty.cbcode")
	@Mapping(source = "guarCpName", target = "guarCounterParty.cbname")
	@Mapping(source = "custName", target = "guarCustomer.cbname")
	@Mapping(source = "dcrName", target = "guarDcr.ctryName")
	@Mapping(source = "icrName", target = "guarIcr.ctryName")
	@Mapping(source = "icr2Name", target = "guarIcr2.ctryName")
	@Mapping(source = "pcpName", target = "guarParentCounterParty.cbname")
	@Mapping(source = "guarCpSysSeq",target = "guarCounterParty.sysSeq")
	@Mapping(source = "pcpCustGrpSysSeq",target = "pcpCustGroup.sysSeq")
	@Mapping(source = "cpCustGrpSysSeq",target = "counterPartyCustGroup.sysSeq")
	@Mapping(source = "custCustGrpSysSeq",target = "customerCustGroup.sysSeq")
	@Mapping(source = "dcrCustGrpSysSeq",target = "dcrCustGroup.sysSeq")
	@Mapping(source = "icrCustGrpSysSeq",target = "icrCustGroup.sysSeq")
	@Mapping(source = "icr2CustGrpSysSeq",target = "icr2CustGroup.sysSeq")
	@Mapping(source = "custSysSeq",target = "guarCustomer.sysSeq")
	@Mapping(source = "dcrSysSeq",target = "guarDcr.sysSeq")
	@Mapping(source = "icrSysSeq",target = "guarIcr.sysSeq")
	@Mapping(source = "icr2SysSeq",target = "guarIcr2.sysSeq")
	@Mapping(source = "pcpSysSeq",target = "guarParentCounterParty.sysSeq")
	@Mapping(source = "cpCustGrpName", target = "counterPartyCustGroup.customerGroupName")
	@Mapping(source = "custCustGrpName", target = "customerCustGroup.customerGroupName")
	@Mapping(source = "dcrCustGrpName", target = "dcrCustGroup.customerGroupName")
	@Mapping(source = "icrCustGrpName", target = "icrCustGroup.customerGroupName")
	@Mapping(source = "icr2CustGrpName", target = "icr2CustGroup.customerGroupName")
	@Mapping(source = "pcpCustGrpName", target = "pcpCustGroup.customerGroupName")
	TransGuarantorModel TransGuarDetailDtoToTransGuarModel(final TransGuarantorDetailDto transGuarDetailDto);

}
