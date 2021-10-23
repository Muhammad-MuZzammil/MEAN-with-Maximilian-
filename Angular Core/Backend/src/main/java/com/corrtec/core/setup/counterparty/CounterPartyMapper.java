package com.corrtec.core.setup.counterparty;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author Natesh Kumar
 *
 */

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CounterPartyMapper {

//	@Mapping(target="ctryCode", source="ctryModel.ctryCode")
//	@Mapping(target="statusDescr", source="statusModel.statusDescr")
//	@Mapping (target="branchCode",source="ctrprtyModel.cbcode")
//	@Mapping (target="branchName",source="ctrprtyModel.cbname")
//	@Mapping (target="custgrpName", source="custgrpModel.customerGroupName")
//	CounterPartyLookupDto counterPartyModelTocounterPartyLookupDto(final CounterPartyModel cpModel);	 
//	List<CounterPartyLookupDto> counterPartyModelTocounterPartyLookupDtos(final Iterable<CounterPartyModel> cpModel);
//	
	
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ctryName", source="ctryModel.ctryName")
	CounterPartyGridDto counterPartyModelToCounterPartyGridDto(final CounterPartyModel cpModel);

	List<CounterPartyGridDto> counterPartyModelToCounterPartyGridDtos(final Iterable<CounterPartyModel> cpModel);
	
//	@Mapping(target="ucrDescr", source="ucrModel.ucrDescr")
//	@Mapping(target="custgrpName", source="custgrpModel.customerGroupName")
//	@Mapping(target="cptypeName", source="cptModel.cptypeName")
//	@Mapping(target="cbtierName", source="cbtierModel.cptierName")
//	@Mapping(target="cbtierCode", source="cbtierModel.cptierCode")
//	@Mapping (target="branchCode",source="ctrprtyModel.cbcode")
//  	@Mapping (target="branchName",source="ctrprtyModel.cbname")
	
	
	@Mapping(target="cuName", source="cuModel.cuName")
	@Mapping(target="cuCode", source="cuModel.cuCode")
	@Mapping(target="cpName", source="cpModel.cpName")
	@Mapping(target="cpCode", source="cpModel.cpCode")
	@Mapping(target="ctryName", source="ctryModel.ctryName")
	@Mapping(target="ctryCode", source="ctryModel.ctryCode")
	@Mapping(target="ctryRiskType", source="ctryModel.isRiskCountry")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	//@Mapping (target="prntCtryRskType",source="ctrprtyModel.ctryModel.isRiskCountry")
	@Mapping (target="prntCtryCode",source="ctrprtyModel.ctryModel.ctryCode")
	@Mapping (target="prntCtryName",source="ctrprtyModel.ctryModel.ctryName")
	@Mapping (target="prntCpCode",source="ctrprtyModel.cpModel.cpCode")
	@Mapping (target="prntCpName",source="ctrprtyModel.cpModel.cpName")
	@Mapping (target="relatinshpMgrName", source="userRelModel.name")
	@Mapping (target="cntctPersonName", source="userModel.name")
	@Mapping (target="agrmtSysSeq", source="agrmtModel.sysSeq")
	@Mapping (target="agrmtCode", source="agrmtModel.agreementCode")
	@Mapping (target="agrmtName", source="agrmtModel.agreementName")
	
	
	CounterPartyDetailDto counterPartyModelToCounterPartyDetailDto(final CounterPartyModel cpModel);
	
	
	CounterPartyModel counterPartyDetailDtoCounterPartyModel (final CounterPartyDetailDto cpDetailDto);
	
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ctrySysSeq", source="ctryModel.sysSeq")
	CounterPartyLookupForCBLimitDto counterPartyModelToCounterPartyLookupForCBLimitDto(final CounterPartyModel cpModel);
	List<CounterPartyLookupForCBLimitDto> counterPartyModelsToCounterPartyLookupForCBLimitDtos(final Iterable<CounterPartyModel> cpModel);
	 
	@Mapping(target="cuName", source="cuModel.cuName")
	@Mapping(target="cuCode", source="cuModel.cuCode")
	@Mapping(target="statusDescr", source="statusModel.statusDescr")
	@Mapping(target="ucrDescr", source="ucrModel.ucrDescr")
	@Mapping(target="cpName", source="cpModel.cpName")
	@Mapping(target="cpCode", source="cpModel.cpCode")
	@Mapping(target="ctryName", source="ctryModel.ctryName")
	@Mapping(target="ctryCode", source="ctryModel.ctryCode")
	@Mapping(target="cptypeName", source="cptModel.cptypeName")
	@Mapping(target="cbtierName", source="cbtierModel.cptierName")
	@Mapping(target="cbtierCode", source="cbtierModel.cptierCode")
	@Mapping(target="cityName", source="cpModel.cpName")
	@Mapping (target="custgrpName", source="custgrpModel.customerGroupName")
	@Mapping (target="branchName",source="ctrprtyModel.cbname")
	
	CounterPartyLookupDto counterPartyModelTocounterPartyLookupDto(final CounterPartyModel cpModel);
	 
	List<CounterPartyLookupDto> counterPartyModelTocounterPartyLookupDtos(final Iterable<CounterPartyModel> cpModel);
	
	@AfterMapping
    default void beforeMappingCtryRskType(@MappingTarget CounterPartyDetailDto target, CounterPartyModel source) {
        if (source.getCtrprtyModel()!= null && source.getCtrprtyModel().getCtryModel().getIsRiskCountry()==1) {
            target.setPrntCtryRskType("Risk");
        } else if(source.getCtrprtyModel()!= null && source.getCtrprtyModel().getCtryModel().getIsRiskCountry()==0) {
        	target.setPrntCtryRskType("Non-Risk");
        }
        
  }
	
	@AfterMapping
    default void beforeMappingCtryRsk(@MappingTarget CounterPartyLookupDto target, CounterPartyModel source) {
        if (source.getCtryModel().getIsRiskCountry()==1) {
            target.setCtryRiskType("Risk");
        } else if(source.getCtryModel().getIsRiskCountry()==0) {
            target.setCtryRiskType("Non-Risk");
        }
        if (source.getCbtype().equals("HO")) {
		 		target.setCpActAs(0);
		 		
	 	} else if(source.getCbtype().equals("BR")) {
	 		target.setCpActAs(1);
   }
  }
	@AfterMapping
    default void beforeMappingCntrPrtyGridDto(@MappingTarget CounterPartyGridDto target, CounterPartyModel source) {
		if (source.getCbtype().equals("HO")) {
	 		target.setCbtype("Head Office");
	 		
 	} else if(source.getCbtype().equals("BR")) {
 		target.setCbtype("Branch Office");
 	}
	}
//	@AfterMapping
//    default void beforeMappingCtryRskType(@MappingTarget CounterPartyDetailDto  target, CounterPartyModel source) {
//		  if (source.getCbtype().equals("HO")) {
//			  target.setSubsdryOf(source.getCtrprtyModel().getCbname());
//		  }
//	  else if(source.getCbtype().equals("BR")) {
//		  target.setBranchName(source.getCtrprtyModel().getCbname());
//	      target.setBranchCode(source.getCtrprtyModel().getCbcode());
//	}
//	
//	}

}
