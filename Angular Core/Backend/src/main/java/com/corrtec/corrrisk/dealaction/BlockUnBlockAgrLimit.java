package com.corrtec.corrrisk.dealaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitModel;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrDetailModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrModel;

public abstract class BlockUnBlockAgrLimit {
	
	
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;

	@Autowired
	public BlockUnBlockAgrLimit() {
		
	}
	
	
	public void blockUnBlockAgrLimitDetail(List<ExternalLimitModel> lstExternalLimitModel,List<InternalLimitModel> lstInternalLimitModel,
			List<ContingentConditionSetModel> lstContingentConditionSetModel,List<DAATransDistributionAgrModel> lstDAATransDistributionAgrModel,
			List<DAATransDistributionAgrDetailModel> lstDAATransDistributionAgrDetailModel,List<DAATransDistributionAgrExposureModel> lstDAATransDistributionAgrExposureModel,
			long pvlLegalEntitySysSeq, EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt) 
	{
		Map<Long, InternalLimitModel> mapInternalLimitDetailAll = new HashMap<>();
		Map<Long, ExternalLimitModel> mapExternalLimitDetailAll = new HashMap<>();
		Map<Long, ContingentConditionSetModel> mapContingentDetailAll = new HashMap<>();

		indexInternalLimitDetail(lstInternalLimitModel, mapInternalLimitDetailAll);
		indexExternalLimitDetail(lstExternalLimitModel, mapExternalLimitDetailAll);
		indexConditionLimitDetail(lstContingentConditionSetModel, mapContingentDetailAll);
		
		
		lstDAATransDistributionAgrModel.forEach( t-> {
			
			/*separate the DAAExtrnalDetails rows for this underwriter*/ 
			List<DAATransDistributionAgrDetailModel> fltrDAATransDistAgrExtDtlModel = lstDAATransDistributionAgrDetailModel.stream()
					.filter(u-> ( u.getDaaTransDistributionAgrModel().getSysSeq() == t.getSysSeq() && u.getLimitTypeSysSeq().equals(Long.valueOf("23"))))
					.collect(Collectors.toList());
			
			
			/*separate the DAAInternalDetails rows for this underwriter*/ 
			List<DAATransDistributionAgrDetailModel> fltrDAATransDistAgrIntDtlModel = lstDAATransDistributionAgrDetailModel.stream()
					.filter(u-> ( u.getDaaTransDistributionAgrModel().getSysSeq() == t.getSysSeq() && u.getLimitTypeSysSeq().equals(Long.valueOf("24"))))
					.collect(Collectors.toList());

			
			/*separate the Expousre rows for this underwriter*/
			List<DAATransDistributionAgrExposureModel> fltrDAATransDistExpModel = lstDAATransDistributionAgrExposureModel.stream()
						.filter(u-> u.getDaaTransDistributionAgrModel().getSysSeq() == t.getSysSeq())
						.collect(Collectors.toList());
			
			switch(pvlActionCode) {
			case BlockLimit:

				blockLimit(mapExternalLimitDetailAll,mapInternalLimitDetailAll,mapContingentDetailAll, fltrDAATransDistAgrExtDtlModel,fltrDAATransDistAgrIntDtlModel,fltrDAATransDistExpModel, pvlActionPrfmLmt,t.getUwSysSeq() );
				break;
				
			case UnBlockLimit:
				
				unBlockLimit(mapExternalLimitDetailAll,mapInternalLimitDetailAll,mapContingentDetailAll, fltrDAATransDistAgrExtDtlModel,fltrDAATransDistAgrIntDtlModel,fltrDAATransDistExpModel, pvlActionPrfmLmt,t.getUwSysSeq() );
				break;
			}
		});
	}
	
	public void blockLimit(Map<Long, ExternalLimitModel> mapExternalLimitDetailAll,Map<Long, InternalLimitModel> mapInternalLimitDetailAll,
			Map<Long, ContingentConditionSetModel> mapContingentDetailAll, List<DAATransDistributionAgrDetailModel> fltrDAATransDistAgrExtDtlModel,
			List<DAATransDistributionAgrDetailModel> fltrDAATransDistAgrIntDtlModel,List<DAATransDistributionAgrExposureModel> fltrDAATransDistExpModel,
			EnumDealActionPerformed pvlActionPrfmLmt,long  uwSysSeq)
	{
		
		fltrDAATransDistExpModel.forEach(t-> {
			switch (pvlActionPrfmLmt) 
			{
				case Submitted:
					if(t.getLimitTypeSysSeq().equals(Long.valueOf("23"))) 
					{

						fltrDAATransDistAgrExtDtlModel.forEach(v->{
							if(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setSubmitAmtCV(( 
									((mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getSubmitAmtCV()).add(t.getGrossExposureAmtCV())));
							}
							if(mapContingentDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapContingentDetailAll.get(v.getLimitDetailSysSeq())).setSubmitAmtCV((
									((mapContingentDetailAll.get(v.getLimitDetailSysSeq())).getSubmitAmtCV()).add(t.getGrossExposureAmtCV())));
							}
							
						});
					}
					else if(t.getLimitTypeSysSeq().equals(Long.valueOf("24")))
					{
						fltrDAATransDistAgrIntDtlModel.forEach(v->{
							if(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setSubmitAmtCV((
										((mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getSubmitAmtCV()).add(t.getGrossExposureAmtCV())));
							}
						});
						
					}
					
					t.setSubmittedAmt(t.getGrossExposureAmt());
					t.setSubmittedAmtCV(t.getGrossExposureAmtCV());

				break;

			case Blocked:
					
					if(t.getLimitTypeSysSeq().equals(Long.valueOf("23"))) 
					{
						fltrDAATransDistAgrExtDtlModel.forEach(v->{
							if(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null)
							{
								(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setBlockAmtCV(( 
										((mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getBlockAmtCV()).add(t.getGrossExposureAmtCV())));
							}
							
							if(mapContingentDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapContingentDetailAll.get(v.getLimitDetailSysSeq())).setBlkAmtCV((
									((mapContingentDetailAll.get(v.getLimitDetailSysSeq())).getBlkAmtCV()).add(t.getGrossExposureAmtCV())));
							}
						});
					}
					else if(t.getLimitTypeSysSeq().equals(Long.valueOf("24")))
					{
						fltrDAATransDistAgrIntDtlModel.forEach(v->{
							if(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null)
							{
								(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setBlockAmtCV((
								((mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getBlockAmtCV()).add(t.getGrossExposureAmtCV())));
							}
						});
					}
					
					t.setBlockedAmt(t.getGrossExposureAmt());
					t.setBlockedAmtCV(t.getGrossExposureAmtCV());
					
				//});

				break;
			
			case  Utilized:
				
				if(t.getLimitTypeSysSeq().equals(Long.valueOf("23"))) 
				{
					fltrDAATransDistAgrExtDtlModel.forEach(v->{
						if(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
						{
							(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setUtilizeAmtCV(( 
								((mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getUtilizeAmtCV()).add(t.getGrossExposureAmtCV()))); 
						}
						if(mapContingentDetailAll.get(v.getLimitDetailSysSeq()) != null)
						{
							(mapContingentDetailAll.get(v.getLimitDetailSysSeq())).setUtlzAmtCV((
								((mapContingentDetailAll.get(v.getLimitDetailSysSeq())).getUtlzAmtCV()).add(t.getGrossExposureAmtCV())));
						}
					});
				}
				else 
					if(t.getLimitTypeSysSeq().equals(Long.valueOf("24")))
					{
						fltrDAATransDistAgrIntDtlModel.forEach(v->{
							if(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setUtilizeAmtCV((
									((mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getUtilizeAmtCV()).add(t.getGrossExposureAmtCV())));
							}
						});
					}
				
				t.setUtilizedAmt(t.getGrossExposureAmt());
				t.setUtilizedAmtCV(t.getGrossExposureAmtCV());

				break;

			case Mitigation:
				
				break;
			}
		});
	}
	
	
	
	public void unBlockLimit(Map<Long, ExternalLimitModel> mapExternalLimitDetailAll,Map<Long, InternalLimitModel> mapInternalLimitDetailAll,
			Map<Long, ContingentConditionSetModel> mapContingentDetailAll, List<DAATransDistributionAgrDetailModel> fltrDAATransDistAgrExtDtlModel,
			List<DAATransDistributionAgrDetailModel> fltrDAATransDistAgrIntDtlModel,List<DAATransDistributionAgrExposureModel> fltrDAATransDistExpModel,
			EnumDealActionPerformed pvlActionPrfmLmt,long  uwSysSeq)
	{
		fltrDAATransDistExpModel.forEach(t-> {
			switch (pvlActionPrfmLmt) 
			{
			case Submitted:

				if(t.getLimitTypeSysSeq().equals(Long.valueOf("23"))) 
				{
						fltrDAATransDistAgrExtDtlModel.forEach(v->{
							if(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setSubmitAmtCV(( 
										((mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getSubmitAmtCV()).subtract(t.getGrossExposureAmtCV()))); 
							}
							if(mapContingentDetailAll.get(v.getLimitDetailSysSeq()) != null)
							{
								(mapContingentDetailAll.get(v.getLimitDetailSysSeq())).setSubmitAmtCV((
									((mapContingentDetailAll.get(v.getLimitDetailSysSeq())).getSubmitAmtCV()).subtract(t.getGrossExposureAmtCV())));
							}
						});
				}
				else 
					if(t.getLimitTypeSysSeq().equals(Long.valueOf("24")))
					{
						fltrDAATransDistAgrIntDtlModel.forEach(v->{
							if(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setSubmitAmtCV((
										((mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getSubmitAmtCV()).subtract(t.getGrossExposureAmtCV())));
							}
						});
					}
					
					t.setSubmittedAmt(BigDecimal.ZERO);
					t.setSubmittedAmtCV(BigDecimal.ZERO);
				break;

			case Blocked:
					
					if(t.getLimitTypeSysSeq().equals(Long.valueOf("23"))) 
					{
						fltrDAATransDistAgrExtDtlModel.forEach(v->{
							if(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null) 
							{
								(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setBlockAmtCV(( 
									((mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getBlockAmtCV()).subtract(t.getGrossExposureAmtCV()))); 
							}
							if(mapContingentDetailAll.get(v.getLimitDetailSysSeq()) != null)
							{
								(mapContingentDetailAll.get(v.getLimitDetailSysSeq())).setBlkAmtCV((
									((mapContingentDetailAll.get(v.getLimitDetailSysSeq())).getBlkAmtCV()).subtract(t.getGrossExposureAmtCV())));
							}
						});
					}
					else if(t.getLimitTypeSysSeq().equals(Long.valueOf("24")))
					{
						fltrDAATransDistAgrIntDtlModel.forEach(v->{
							
							if(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null)
								(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setBlockAmtCV((
										((mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getBlockAmtCV()).subtract(t.getGrossExposureAmtCV())));
						});
						
					}
					
					t.setBlockedAmt(BigDecimal.ZERO);
					t.setBlockedAmtCV(BigDecimal.ZERO);
					
				//});

				break;
			
			case  Utilized: // ConstantLimitHead.Submitted:
				
				//fltrDAATransDistExpModel.forEach(u->{
				
				if(t.getLimitTypeSysSeq().equals(Long.valueOf("23"))) 
				{
					fltrDAATransDistAgrExtDtlModel.forEach(v->{
						
						if(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null)
							(mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setUtilizeAmtCV(( 
									((mapExternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getUtilizeAmtCV()).subtract(t.getGrossExposureAmtCV()))); 
						
						if(mapContingentDetailAll.get(v.getLimitDetailSysSeq()) != null)
							(mapContingentDetailAll.get(v.getLimitDetailSysSeq())).setUtlzAmtCV((
								((mapContingentDetailAll.get(v.getLimitDetailSysSeq())).getUtlzAmtCV()).subtract(t.getGrossExposureAmtCV())));
						
					});
				}
				else if(t.getLimitTypeSysSeq().equals(Long.valueOf("24")))
				{
					fltrDAATransDistAgrIntDtlModel.forEach(v->{
						
						if(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq()) != null)
							(mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).setUtilizeAmtCV((
									((mapInternalLimitDetailAll.get(v.getLimitDetailSysSeq())).getUtilizeAmtCV()).subtract(t.getGrossExposureAmtCV())));
					});
					
				}
				
				t.setUtilizedAmt(BigDecimal.ZERO);
				t.setUtilizedAmtCV(BigDecimal.ZERO);
				break;

			case Mitigation:
				break;
			}
		});
	}
	
	
	
	private void indexExternalLimitDetail(List<ExternalLimitModel> lstExternalLimitModel ,Map<Long, ExternalLimitModel> mapExternalLimitDetailAll) {
		lstExternalLimitModel.stream().forEach(row -> {
			mapExternalLimitDetailAll.put(Long.valueOf(row.getSysSeq()), row);
		});
	}
	
	private void indexInternalLimitDetail(List<InternalLimitModel> lstInternalLimitModel ,Map<Long, InternalLimitModel> mapInternalLimitDetailAll) {
		lstInternalLimitModel.stream().forEach(row -> {
			mapInternalLimitDetailAll.put(Long.valueOf(row.getSysSeq()), row);
		});
	}
	
	
	private void indexConditionLimitDetail(List<ContingentConditionSetModel> lstConditionLimitModel ,Map<Long, ContingentConditionSetModel> mapConditionLimitDetailAll) {
		lstConditionLimitModel.stream().forEach(row -> {
			mapConditionLimitDetailAll.put(Long.valueOf(row.getSysSeq()), row);
		});
	}
	


}
