package com.corrtec.corrrisk.transaction.blockexposure;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaModel;
import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaService;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumExposureType;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;

@Service
public class BlockTransExposure{
	
	@Autowired
	SysDealExpFormulaService sysDealExpFormulaService;
	
	public BlockTransExposure(SysDealExpFormulaService sysDealExpFormulaService) {
		this.sysDealExpFormulaService = sysDealExpFormulaService;
	}
	
	public DAATransCtryExposureModel BlockCtryExposure(DAATransCtryExposureModel pvoExpModel,DAADealInfoDto daadDealInfoDto) {

		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());

		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
			 
		if(daadDealInfoDto.getIsGuarantor() && pvoExpModel.getDaaTransCtryModel().getGuarSysSeq() != null ) 
		{
				pvoExpModel.setGrossExpAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				pvoExpModel.setNetExpAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				
		}
		else { 
				if(daadDealInfoDto.getDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/  && pvoExpModel.getDaaTransCtryModel().getGuarSysSeq() == null) 
				{
					if( pvoExpModel.getIsGross() == 1) /*Calculation trans exposure for gross Limit Rows.*/
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 1: // block gross Limit Exposure by subtracting only dist 
								
								pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());

								pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())));
								pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnAppDistEffectAmtCV()).add(pvoExpModel.getAppDistEffectAmtCV())));
								
								pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())));
								pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getAppDistEffectAmtCV())));
								
								break;
								
							case 10:// block gross Limit Exposure by subtracting guarantor, collateral & Distribution
								
								pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());

								pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								
								pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnAppDistEffectAmtCV()).add(pvoExpModel.getAppDistEffectAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getAppDistEffectAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								pvoExpModel.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								
								
								break;
							
						}
				}
				else{ /*Calculation trans exposure for NET rows.*/
					switch(NetExpFormulaSysSeq) { 
						case 2: // lock Net Limit Exposure by subtracting guarantor, collateral & Distribution
							pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
							pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());

							pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
							pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnAppDistEffectAmtCV()).add(pvoExpModel.getAppDistEffectAmtCV())
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
							
							pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
							pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getAppDistEffectAmtCV())
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
							
							pvoExpModel.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
							pvoExpModel.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
							
							break;
							}
					} 
				}
			}
		
		return pvoExpModel;
	}
	
	public DAATransCustExposureModel BlockCustExposure(DAATransCustExposureModel pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		

		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		/*If gurantor rows */
		if(daadDealInfoDto.getIsGuarantor()  && (pvoExpModel.getDaaTransCustModel().getGuarSysSeq() == null)) 
		{
		
			pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
			pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
		
			pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
			pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
			
			pvoExpModel.setNetExposureAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
			pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				
		}
		else { /*else transaction rows */
				
				if(daadDealInfoDto.getDealType() == EnumDealType.T.getDealTypeSysSeq()  && (pvoExpModel.getDaaTransCustModel().getGuarSysSeq() == null) /*Transaction*/) 
				{
						
					if( pvoExpModel.getIsGross() == 1) 
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 1:// block gross Limit Exposure by subtracting only dist
								
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnapprovedDistEffectsAmtCV()).add(pvoExpModel.getApprovedDistEffectsAmtCV())));

								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getApprovedDistEffectsAmtCV())));
								
								break;
								
							case 10: // block gross Limit Exposure by subtracting guarantor, collateral & Distribution
								
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnapprovedDistEffectsAmtCV()).add(pvoExpModel.getApprovedDistEffectsAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getApprovedDistEffectsAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								pvoExpModel.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								
								break;
							}
					}
				else{ /*Calculation trans exposure for NET rows.*/
					switch(NetExpFormulaSysSeq) { 
						case 2:// Block Net Limit Exposure by subtracting guarantor, collateral & Distribution
							pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
							pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
							
							pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
							pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnapprovedDistEffectsAmtCV()).add(pvoExpModel.getApprovedDistEffectsAmtCV())
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
							
							pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
							pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getApprovedDistEffectsAmtCV())
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
							
							pvoExpModel.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
							pvoExpModel.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
							
							break;
						}
					} 
				}
			}
		return pvoExpModel;
	}
	
	public List<DAATransCtryExposureModel> BlockCtryExposure(List<DAATransCtryExposureModel> pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
			
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		pvoExpModel.forEach(t->{
			

			/*If gurantor rows */
			if(daadDealInfoDto.getIsGuarantor() && ! (t.getDaaTransCtryModel().getGuarSysSeq()  == null) )
			{
				t.setGrossExpAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				t.setGrossExpAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				
				t.setCumulativeExpAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				t.setCumulativeExpAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				
				t.setNetExpAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				t.setNetExpAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				
			}
			else { /*else transaction rows */
				
				if(daadDealInfoDto.getDealType() == EnumDealType.T.getDealTypeSysSeq()  && (t.getDaaTransCtryModel().getGuarSysSeq() == null) /*Transaction*/) 
				{
 
					if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 1:// block gross Limit Exposure by subtracting only dist
							
								t.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(t.getAppDistEffectAmt())));
								t.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

								t.setCumulativeExpAmt((daadDealInfoDto.getMaxDealAmt().subtract( ( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount())  )).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setCumulativeExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract( (t.getUnAppDistEffectAmtCV()).add(t.getAppDistEffectAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv())))
																.subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setNetExpAmt((daadDealInfoDto.getMaxDealAmt().subtract( (t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount()))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setNetExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getAppDistEffectAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv()) )).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								break;
								
							case 10: // block gross Limit Exposure by subtracting guarantor, collateral & Distribution
							
								t.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt().subtract( (daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())) ));
								t.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract( (daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv()))));
								
								t.setCumulativeExpAmt((daadDealInfoDto.getMaxDealAmt().subtract( ( t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())))
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								
								t.setCumulativeExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnAppDistEffectAmtCV().add(t.getAppDistEffectAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())) )
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setNetExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount()))
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setNetExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getAppDistEffectAmtCV().add(daadDealInfoDto.getBidDetchAmountCv()) )
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								
								break;
	
							}
					}
					else{ /*Calculation trans exposure for NET rows.*/
						switch(NetExpFormulaSysSeq) { 
							case 2:// Block Net Limit Exposure by subtracting guarantor, collateral & Distribution
							
								t.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())  ));
								t.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  ));
	
								t.setCumulativeExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount()) ))
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								
								t.setCumulativeExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnAppDistEffectAmtCV().add(t.getAppDistEffectAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())))
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setNetExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())  )
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setNetExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getAppDistEffectAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  )
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								break;
								}
						} 
					}
				}
			});
		
		return pvoExpModel;
	}
		
	public List<DAATransCustExposureModel> BlockCustExposure(List<DAATransCustExposureModel> pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		pvoExpModel.forEach(t->{
			
			/*If gurantor rows */
			if(daadDealInfoDto.getIsGuarantor() && ! (t.getDaaTransCustModel().getGuarSysSeq() == null)) 
			{
				t.setGrossExposureAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				t.setGrossExposureAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				t.setCummulativeExposureAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				t.setCummulativeExposureAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				t.setNetExposureAmt(daadDealInfoDto.getGuarantorEffectiveAmt());
				t.setNetExposureAmtCV(daadDealInfoDto.getGuarantorEffectiveAmtCV());
				
			}
			else { /*else transaction rows */
				
				if(daadDealInfoDto.getDealType() == EnumDealType.T.getDealTypeSysSeq()  && (t.getDaaTransCustModel().getGuarSysSeq() == null) /*Transaction*/) {
					
					if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 1:// block gross Limit Exposure by subtracting only dist
								
								t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
								t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  ));
								
								t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV().add(t.getApprovedDistEffectsAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv()))))
										.subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt()))).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
								t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV())).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv()))));
								
								break;
								
								
							case 10:// block gross Limit Exposure by subtracting guarantor, collateral & Distribution
								
								t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount()) ));
								t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
								
								t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount()))
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV().add(t.getApprovedDistEffectsAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv()) )
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())  )
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  )
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								t.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								
								break;
								
							}
					}
					else{ /*Calculation trans exposure for NET rows.*/
						switch(NetExpFormulaSysSeq) { 
							case 2:// Block Net Limit Exposure by subtracting guarantor, collateral & Distribution
								
								t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())  ));
								t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  ));
								
								t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount()))  
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								
								t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnAppDistEffectAmt().add(t.getApprovedDistEffectsAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv()))
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount()))
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
								
								t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  )
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
								
								t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								t.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								break;
								}
						} 
					}
				}
			});
		
		return pvoExpModel;
	}
	

	public List<DAATransCustExposureModel> WfBlokDistEffectOnCust(List<DAATransCustExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	//if coverType is Ctry or none then return no need to update
    if(pvoDistInfoDto.getCoverType() == 2 || pvoDistInfoDto.getCoverType() == 4) {
		return pvoExpModel;
	}
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
		if(t.getDaaTransCustModel().getGuarSysSeq() == null) 
		{
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 1:// block gross Limit unAppDistEffect for Gross Rows by subtracting distAmount(Guarantor and collateral are coverd seperately)
							if(pvoDistInfoDto.getDistType() == 2l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								
									t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
									t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										
										t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
									
										t.setNetExposureAmt(t.getNetExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
									}
									else 
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
										{
											t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
											t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										}
										else 
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
												t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
											}
							}
							break;
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 2:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
							t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;

							t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
							t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{

								t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
								t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;								
								
								t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
								t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));

								t.setNetExposureAmt(t.getNetExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
								t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							}
							else 
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
								{
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
									t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								}
								else 
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
										t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									}
						break;
				}
			}
		}
	
	}
	});
	return pvoExpModel;
}
	
	public List<DAATransCustExposureModel> WfUnBlokDistEffectOnCust(List<DAATransCustExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	//System.out.println("SHD_A: CoverType " + pvoDistInfoDto.getCoverType());
	//if coverType is Ctry or none then return no need to update
	if(pvoDistInfoDto.getCoverType() == 2 || pvoDistInfoDto.getCoverType() == 4) {
		return pvoExpModel;
	}
	
	
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
		if(t.getDaaTransCustModel().getGuarSysSeq() == null) 
		{
			//System.out.println("WfUnBlokDistEffectOnCust parent DealType " + pvoDistInfoDto.getParentDealType()  );
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 1:
							if(pvoDistInfoDto.getDistType() == 2l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
									
									t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
									t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{

										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										
										t.setNetExposureAmt(t.getNetExposureAmt().add(pvoDistInfoDto.getBalAmount()));
										t.setNetExposureAmtCV(t.getNetExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
	
										t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
										t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
									}
									else 
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
										{
											t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
											t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
										}
										else 
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
												t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
	
											}
							}
							break;
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 2:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
							t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
							
							t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
							t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
								t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								
								t.setNetExposureAmt(t.getNetExposureAmt().add(pvoDistInfoDto.getBalAmount()));
								t.setNetExposureAmtCV(t.getNetExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								
								t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
								t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));

							}
							else 
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
								{
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
								}
								else 
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;

									}

						break;
				}
			}
		}
	 }
	});
//	System.out.println("inside Trans WfUnBlokDistEffectOnCust " );
//	pvoExpModel.forEach(m->{
//		System.out.println("NetExp " + m.getNetExposureAmtCV() + " appdist " + m.getApprovedDistEffectsAmtCV());
//		
//	});
	
	
	return pvoExpModel;
}
	
	public List<DAATransCtryExposureModel> WfBlokDistEffectOnCtry(List<DAATransCtryExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	//if coverType is Customer or none then return no need to update
    if(pvoDistInfoDto.getCoverType() == 3 || pvoDistInfoDto.getCoverType() == 4) {
		return pvoExpModel;
	}
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
		if(t.getDaaTransCtryModel().getGuarSysSeq() == null) 
		{
			//System.out.println("inside ctry workfloe");
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 1:
							if(pvoDistInfoDto.getDistType() == 2l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									
									t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
									t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
										t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										
										t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));

										t.setNetExpAmt(t.getNetExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setNetExpAmtCV(t.getNetExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
									}
									else 
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
										{

											t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
											t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										}
										else
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
												t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
											}
							}
							break;
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 2:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
							
							t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
							t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							
							
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
								t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								
								t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
								t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));

								t.setNetExpAmt(t.getNetExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
								t.setNetExpAmtCV(t.getNetExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							}
							else
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
								{

									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
										t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									}
						break;
				}
			}
		}
	
	}
	});
	
//	System.out.println("inside Trans WfBlokDistEffectOnCtry " );
//	pvoExpModel.forEach(m->{
//		System.out.println("NetExp " + m.getNetExpAmtCV() + " appdist " + m.getAppDistEffectAmtCV());
//		
//	});
	return pvoExpModel;
}
	
	public List<DAATransCtryExposureModel> WfUnBlokDistEffectOnCtry(List<DAATransCtryExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
		
		//if coverType is Customer or none then return no need to update
	    if(pvoDistInfoDto.getCoverType() == 3 || pvoDistInfoDto.getCoverType() == 4) {
			return pvoExpModel;
		}
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
		if(t.getDaaTransCtryModel().getGuarSysSeq() == null) 
		{
			
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 1:
							if(pvoDistInfoDto.getDistType() == 2l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									//t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									
									t.setCumulativeExpAmt(t.getCumulativeExpAmt().add(pvoDistInfoDto.getBalAmount()));
									t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										//t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										
										t.setNetExpAmt(t.getNetExpAmt().add(pvoDistInfoDto.getBalAmount()));
										t.setNetExpAmtCV(t.getNetExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
										
										t.setCumulativeExpAmt(t.getCumulativeExpAmt().add(pvoDistInfoDto.getBalAmount()));
										t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
	
									}
									else
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
										{
											t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
											t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
											//t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										}
										else
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
												t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
												//t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
											}
							}
							break;
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 2:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
							//t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
							
							t.setCumulativeExpAmt(t.getCumulativeExpAmt().add(pvoDistInfoDto.getBalAmount()));
							t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
								t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								//t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								
								t.setNetExpAmt(t.getNetExpAmt().add(pvoDistInfoDto.getBalAmount()));
								t.setNetExpAmtCV(t.getNetExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								
								t.setCumulativeExpAmt(t.getCumulativeExpAmt().add(pvoDistInfoDto.getBalAmount()));
								t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));

							}
							else
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
								{
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									//t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										//t.setAppDistEffectAmtCV(t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									}
						break;
				}
			}
			}
		}
		});
		return pvoExpModel;
	}


	
	//---------------------------- PF Exposure
	
	public DAATransPfExposureModel BlockPfExposure(DAATransPfExposureModel pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
			{
			 
			
			{ /*else transaction rows */
				
				if(daadDealInfoDto.getDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/ ) {
					
					if( pvoExpModel.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 1:
								
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
	
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())));
	
								
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnapprovedDistEffectsAmtCV()).add(pvoExpModel.getApprovedDistEffectsAmtCV())));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())));
	
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getApprovedDistEffectsAmtCV())));
								
								
								break;
								
							case 10:// block gross exp by guarantor / collateral
								
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								//System.out.println( pvoExpModel.getSysSeq() +" Block Ctry exposure for having cumm guar amt= " + daadDealInfoDto.getCumGuarantorAmt()) ;
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnapprovedDistEffectsAmtCV()).add(pvoExpModel.getApprovedDistEffectsAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getApprovedDistEffectsAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								pvoExpModel.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								
								
								break;
								
							}
					}
					else{ /*Calculation trans exposure for NET rows.*/
						switch(NetExpFormulaSysSeq) { 
							case 2:
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								//System.out.println( pvoExpModel.getSysSeq() + " Block Ctry exposure for having cumm guar amt= " + daadDealInfoDto.getCumGuarantorAmt()) ;
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getUnAppDistEffectAmt()).add(pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getUnapprovedDistEffectsAmtCV()).add(pvoExpModel.getApprovedDistEffectsAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract((pvoExpModel.getAppDistEffectAmt())
										.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()))));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract((pvoExpModel.getApprovedDistEffectsAmtCV())
										.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()))));
								
								pvoExpModel.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
								pvoExpModel.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
								
								
								
								break;
								}
						} 
					}
				}
			}
		
		return pvoExpModel;
	}
	
	
	public List<DAATransPfExposureModel> BlockPfExposure(List<DAATransPfExposureModel> pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		pvoExpModel.forEach(t->{
			
			//System.out.println("shahidali ctry list");
			
			//System.out.println("LST_BlockCtryExposure is not a guarantor " + t.getDaaTransCtryModel().getGuarSysSeq()== null);
			// System.out.println("LST_BlockCtryExposure is call for guarantor " + daadDealInfoDto.getIsGuarantor());

			
			//else 
			{ /*else transaction rows */
				
				if(daadDealInfoDto.getDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) {
					//System.out.println("LST_BlockCtryExposure call for trans row"); 
					
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) { 
						case 1:
//							
							t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt()));
							t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV()));

							t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract( ( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount())  )).subtract(daadDealInfoDto.getPostedPaymentAmt()));
							
							t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract( (t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv())))
															.subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
							
							t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract( (t.getAppDistEffectAmt()).add(daadDealInfoDto.getBidDetchAmount()))).subtract(daadDealInfoDto.getPostedPaymentAmt()));

							t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV()).add(daadDealInfoDto.getBidDetchAmountCv()) )).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
							
							break;
							
						case 10: //Block exposure by guarantor / collateral at gr
//							
							t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract( (daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())) ));
							t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract( (daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv()))));
							
							t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract( ( t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())))
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
							
							t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV().add(t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())) )
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
							
							t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount()))
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
							
							t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv()) )
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
							
							
							t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
							t.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
							
							break;

						}
				}
				else{ /*Calculation trans exposure for NET rows.*/
					switch(NetExpFormulaSysSeq) { 
						case 2:
							
							t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())  ));
							t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  ));

							t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt().add(t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount()) ))
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
							
							t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV().add(t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())))
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
							
							t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())  )
									.add(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
							
							t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())  )
									.add(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
							
							t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
							t.setMitigatedAmtCV(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
							break;
							}
					} 
				}
			}
		});
		
		return pvoExpModel;
	}

	public List<DAATransPfExposureModel> WfBlokDistEffectOnPf(List<DAATransPfExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{

	//	if(t.getDaaTransPfModel().getGuarSysSeq() == null) 
	//	{
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 1:
							if(pvoDistInfoDto.getDistType() == 2l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								
									t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
									t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										
										t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
									
										t.setNetExposureAmt(t.getNetExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
									}
									else 
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
										{
											t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
											t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										}
										else 
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
												t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
											}
							
							}
							break;
							
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 2:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
							t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;

							t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
							t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							
							
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								//t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
								t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
								t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;								
								
								t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
								t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
								
								t.setNetExposureAmt(t.getNetExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
								t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							}
							else 
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
								{
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
									t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								}
								else 
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmountCV())) ;
										t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									}

						
						
						break;
				}
			}
		}
	
	//}
	});
	return pvoExpModel;
}

	public List<DAATransPfExposureModel> WfUnBlokDistEffectOnPf(List<DAATransPfExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
		//if(t.getDaaTransCustModel().getGuarSysSeq() == null) 
		//{
			
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.T.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 1:
							if(pvoDistInfoDto.getDistType() == 2l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
									
									t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
									t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										
										t.setNetExposureAmt(t.getNetExposureAmt().add(pvoDistInfoDto.getBalAmount()));
										t.setNetExposureAmtCV(t.getNetExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
	
										t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
										t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
									}
									else 
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
										{
											t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
											t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
										}
										else 
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
												t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
												t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
	
											}
							}
							break;
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 2:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
							t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
							
							t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
							t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								t.setAppDistEffectAmt( (t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
								t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								
								t.setNetExposureAmt(t.getNetExposureAmt().add(pvoDistInfoDto.getBalAmount()));
								t.setNetExposureAmtCV(t.getNetExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								
								t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().add(pvoDistInfoDto.getBalAmount()));
								t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().add(pvoDistInfoDto.getBalAmountCV()));

							}
							else 
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffects)
								{
									t.setUnAppDistEffectAmt( (t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount()) ) ;
									t.setUnapprovedDistEffectsAmtCV( (t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
								}
								else 
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										t.setAppDistEffectAmt( (t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())   ) ;
										t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())  ) ;

									}

						break;
				}
			}
		}
	 //}
	});
	return pvoExpModel;
}

	
	
	
	
	

}
