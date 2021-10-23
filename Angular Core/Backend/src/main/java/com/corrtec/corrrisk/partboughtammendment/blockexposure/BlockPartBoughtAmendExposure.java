package com.corrtec.corrrisk.partboughtammendment.blockexposure;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaModel;
import com.corrtec.core.configuration.businessPolicy.dealExpFormula.SysDealExpFormulaService;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel;



@Service
public class BlockPartBoughtAmendExposure {
	
	@Autowired
	SysDealExpFormulaService sysDealExpFormulaService;
	
	public BlockPartBoughtAmendExposure(SysDealExpFormulaService sysDealExpFormulaService) {
		this.sysDealExpFormulaService = sysDealExpFormulaService;
	}
	
	
	
	public DAATransPartBoughtAmendCtryExposureModel BlockCtryExposure(DAATransPartBoughtAmendCtryExposureModel pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
//			{
			
			if(daadDealInfoDto.getDealType() == ConstDealType.PBA /*Transaction*/) {
					
					
//				if( pvoExpModel.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
//				{ 
//					switch(grossExpFormulaSysSeq) { 
//						case 7:
//							
//							pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
//							pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());
//							
//							pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnAppDistEffectAmtCV()).subtract(pvoExpModel.getAppDistEffectAmtCV())
//									);
//							
//							pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getAppDistEffectAmtCV())
//									);
//							
//							break;
//						}
//				}
//				else{ /*Calculation trans exposure for NET rows.*/
//					switch(NetExpFormulaSysSeq) { 
//						case 8:
//							pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
//							pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());
//							
//							pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
//							pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnAppDistEffectAmtCV()).subtract(pvoExpModel.getAppDistEffectAmtCV()));
//							
//							pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
//							pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getAppDistEffectAmtCV()));
//							break;
//							}
//					} 
//				}
//				else {/*Else calculation participation bought exposure for gross rows.*/
					if( pvoExpModel.getIsGross() == 1)
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 7:
								pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnAppDistEffectAmtCV()).subtract(pvoExpModel.getAppDistEffectAmtCV()));
								
								pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getAppDistEffectAmtCV()));
							break;
							}
					}
					else{ /*Else calculation participation bought exposure for Net rows.*/
						switch(NetExpFormulaSysSeq) { 
							case 8:
								pvoExpModel.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCumulativeExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setCumulativeExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnAppDistEffectAmtCV()).subtract(pvoExpModel.getAppDistEffectAmtCV()));
								
								pvoExpModel.setNetExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setNetExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getAppDistEffectAmtCV()));								
							break;
							}
						} 
//				}
			}
			
		
		return pvoExpModel;
	}
	
	
	public DAATransPartBoughtAmendCustExposureModel BlockCustExposure(DAATransPartBoughtAmendCustExposureModel pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
	//		{
			
			if(daadDealInfoDto.getDealType() == ConstDealType.PBA /*Transaction*/) {
					
					
//				if( pvoExpModel.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
//				{ 
//					switch(grossExpFormulaSysSeq) { 
//						case 1:
//							
//							pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
//							pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
//							
//							pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV())
//									);
//							
//							pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV())
//									);
//							
//							break;
//						}
//				}
//				else{ /*Calculation trans exposure for NET rows.*/
//					switch(NetExpFormulaSysSeq) { 
//						case 2:
//							pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
//							pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
//							
//							pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV())
//									);
//							
//							pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV())
//									);
//							break;
//							}
//					} 
//				}
//				else {/*Else calculation participation bought exposure for gross rows.*/
					if( pvoExpModel.getIsGross() == 1)
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 7:
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
							break;
							}
					}
					else{ /*Else calculation participation bought exposure for Net rows.*/
						switch(NetExpFormulaSysSeq) { 
							case 8:
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));								
							break;
							}
						} 
				}
//			}
		
		
		return pvoExpModel;
	}
	
	
	
	
	
	
	
	public List<DAATransPartBoughtAmendCtryExposureModel> BlockCtryExposure(List<DAATransPartBoughtAmendCtryExposureModel> pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
			
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		pvoExpModel.forEach(t->{
			
			
		if(daadDealInfoDto.getDealType() == ConstDealType.PBA /*Transaction*/) {
					
					
			if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
			{ 
				switch(grossExpFormulaSysSeq) { 
					case 7:
//						
						t.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

						t.setCumulativeExpAmt((daadDealInfoDto.getMaxDealAmt().subtract(( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
						t.setCumulativeExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnAppDistEffectAmtCV()).add(t.getAppDistEffectAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
						
						t.setNetExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt()))).subtract((daadDealInfoDto.getPostedPaymentAmt()).add(daadDealInfoDto.getBidDetchAmount())));
						t.setNetExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getAppDistEffectAmtCV()))).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

						break;
						
					case 10: //Block exposure by guarantor / collateral at gr
//						
						t.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setCumulativeExpAmt((daadDealInfoDto.getMaxDealAmt().subtract(( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt()))).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						
						t.setCumulativeExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnAppDistEffectAmtCV()).add(t.getAppDistEffectAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setNetExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt())
								)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						
						t.setNetExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getAppDistEffectAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						//t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
						//t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
						
						break;

					}
			}
			else{ /*Calculation trans exposure for NET rows.*/
				switch(NetExpFormulaSysSeq) { 
					case 8:

						t.setGrossExpAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setGrossExpAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

						t.setCumulativeExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt())
								)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						
						t.setCumulativeExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnAppDistEffectAmtCV()).add(t.getAppDistEffectAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setNetExpAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt())
								)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setNetExpAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getAppDistEffectAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						//t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
						//t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
						break;
						}
				} 
			}

			
		});
		
		return pvoExpModel;
	}
	
	
	public List<DAATransPartBoughtAmendCustExposureModel> BlockCustExposure(List<DAATransPartBoughtAmendCustExposureModel> pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		pvoExpModel.forEach(t->{
			
			
		if(daadDealInfoDto.getDealType() == ConstDealType.PBA /*Transaction*/) {
					
					
			if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
			{ 
				switch(grossExpFormulaSysSeq) { 
					case 7:
//						
						t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

						t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract(( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt()))).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV()))).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt()))).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV()))).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

						break;
						
					case 10: //Block exposure by guarantor / collateral at gr
//						
						t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract(( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt())))
								.subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						
						t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt())
								)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						
						t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						//t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
						//t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
						
						break;

					}
			}
			else{ /*Calculation trans exposure for NET rows.*/
				switch(NetExpFormulaSysSeq) { 
					case 8:
						t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

						t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt())
								)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						
						t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt())
								)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
						t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV())
								)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
						
						//t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
						//t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
						break;
						}
				} 
			}

			
		});
		
		return pvoExpModel;

	}



	public List<DAATransPartBoughtAmendCustExposureModel> WfBlokDistEffectOnCust(List<DAATransPartBoughtAmendCustExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) 
	{
		//if coverType is Ctry or none then return no need to update
		if(pvoDistInfoDto.getCoverType() == 2 || pvoDistInfoDto.getCoverType() == 4) {
			return pvoExpModel;
		}
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		System.out.println("partbought WfBlokDistEffectOnCust ");
		pvoExpModel.forEach(t->{
				if(pvoDistInfoDto.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() /*Transaction*/) 
				{
					if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
					{ 
						switch(grossExpFormulaSysSeq) 
						{ 
							case 7:
								if(pvoDistInfoDto.getDistType() == 1l)
								{
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
									{
										//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
										t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
										t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									
										t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
										t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
									}
									else
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
										{
											//t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
						case 8:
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
									//t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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

							
							
							break;
					}
				}
			}
		});
		return pvoExpModel;

		
	}

	public List<DAATransPartBoughtAmendCustExposureModel> WfUnBlokDistEffectOnCust(List<DAATransPartBoughtAmendCustExposureModel>  pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {

		//if coverType is Ctry or none then return no need to update
		if(pvoDistInfoDto.getCoverType() == 2 || pvoDistInfoDto.getCoverType() == 4) {
			return pvoExpModel;
		}
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
		pvoExpModel.forEach(t->{
	
				if(pvoDistInfoDto.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() /*Transaction*/) 
				{
					if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
					{ 
						switch(grossExpFormulaSysSeq) 
						{ 
							case 7:
								if(pvoDistInfoDto.getDistType() == 1l)
								{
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
												t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
						case 8:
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
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									}
									else 
										if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
										{
											//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
											t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
											t.setApprovedDistEffectsAmtCV((t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;

										}

							break;
					}
				}
			}
		 
		});
		return pvoExpModel;
		
	}

	public List<DAATransPartBoughtAmendCtryExposureModel> WfBlokDistEffectOnCtry(List<DAATransPartBoughtAmendCtryExposureModel>  pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	//if coverType is Customer or none then return no need to update
	if(pvoDistInfoDto.getCoverType() == 3 || pvoDistInfoDto.getCoverType() == 4) {
		return pvoExpModel;
	}
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 7:
							if(pvoDistInfoDto.getDistType() == 1l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									
									t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
									t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										//t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
											//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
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
					case 8:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
							
							t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(pvoDistInfoDto.getBalAmount()));
							t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							
							
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								//t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
									//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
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
		});
		return pvoExpModel;
	}

	public List<DAATransPartBoughtAmendCtryExposureModel> WfUnBlokDistEffectOnCtry(List<DAATransPartBoughtAmendCtryExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	//if coverType is Customer or none then return no need to update
	if(pvoDistInfoDto.getCoverType() == 3 || pvoDistInfoDto.getCoverType() == 4) {
		return pvoExpModel;
	}
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 7:
							if(pvoDistInfoDto.getDistType() == 1l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									
									t.setCumulativeExpAmt(t.getCumulativeExpAmt().add(pvoDistInfoDto.getBalAmount()));
									t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
										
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
										}
										else
											if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
											{
												t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
												t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
											}
							}
							break;
					}
			}
			else
			{ 
				switch(NetExpFormulaSysSeq) 
				{ 
					case 8:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
							
							t.setCumulativeExpAmt(t.getCumulativeExpAmt().add(pvoDistInfoDto.getBalAmount()));
							t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().add(pvoDistInfoDto.getBalAmountCV()));
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								//t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
								t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								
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
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setAppDistEffectAmtCV((t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									}
						break;
				}
			}
		}
	 
	});
	return pvoExpModel;
}

//--------------------------- Portfolio Exposure update
	
	public DAAPartBoughtAmendPfExposureModel BlockPfExposure(DAAPartBoughtAmendPfExposureModel pvoExpModel,DAADealInfoDto daadDealInfoDto) {
		
		
		List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
		
		int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
		int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
		
			//{
			
			if(daadDealInfoDto.getDealType() == ConstDealType.PBA /*Transaction*/) {
					
					
//				if( pvoExpModel.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
//				{ 
//					switch(grossExpFormulaSysSeq) { 
//						case 1:
//							
//							pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
//							pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
//							
//							pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV())
//									);
//							
//							pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt())
//									);
//							pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV())
//									);
//							
//							break;
//						}
//				}
//				else{ /*Calculation trans exposure for NET rows.*/
//					switch(NetExpFormulaSysSeq) { 
//						case 2:
//							pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
//							pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
//							
//							pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
//							pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
//							
//							pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
//							pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
//							break;
//							}
//					} 
//				}
//				else {/*Else calculation participation bought exposure for gross rows.*/
					if( pvoExpModel.getIsGross() == 1)
					{ 
						switch(grossExpFormulaSysSeq) { 
							case 7:
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
							break;
							}
					}
					else{ /*Else calculation participation bought exposure for Net rows.*/
						switch(NetExpFormulaSysSeq) { 
							case 8:
								pvoExpModel.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt());
								pvoExpModel.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV());
								
								pvoExpModel.setCummulativeExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getUnAppDistEffectAmt()).subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setCummulativeExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getUnapprovedDistEffectsAmtCV()).subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));
								
								pvoExpModel.setNetExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(pvoExpModel.getAppDistEffectAmt()));
								pvoExpModel.setNetExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(pvoExpModel.getApprovedDistEffectsAmtCV()));								
							break;
							}
						} 
				}
	//		}
		
		
		return pvoExpModel;
	}
	
	public List<DAAPartBoughtAmendPfExposureModel> BlockPfExposure(List<DAAPartBoughtAmendPfExposureModel> pvoExpModel,DAADealInfoDto daadDealInfoDto) {
	
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(daadDealInfoDto.getDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
		
		
	if(daadDealInfoDto.getDealType() == ConstDealType.PBA /*Transaction*/) {
				
				
		if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
		{ 
			switch(grossExpFormulaSysSeq) { 
				case 7:
//					
					t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

					t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract(( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt().add(daadDealInfoDto.getBidDetchAmount())))).subtract(daadDealInfoDto.getPostedPaymentAmt()));
					t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())))).subtract(daadDealInfoDto.getPostedPaymentAmtCV()));
					
					t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt()))).subtract((daadDealInfoDto.getPostedPaymentAmt()).add(daadDealInfoDto.getBidDetchAmount())));
					t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV()))).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

					break;
					
				case 10: //Block exposure by guarantor / collateral at gr
//					
					t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
					
					t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract(( t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt()))).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					
					t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV())
							)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
					
					t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt())
							)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					
					t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV())
							)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
					
					//t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
					//t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
					
					break;

				}
		}
		else{ /*Calculation trans exposure for NET rows.*/
			switch(NetExpFormulaSysSeq) { 
				case 8:

					t.setGrossExposureAmt(daadDealInfoDto.getMaxDealAmt().subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					t.setGrossExposureAmtCV(daadDealInfoDto.getMaxDealAmtCV().subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));

					t.setCummulativeExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getUnAppDistEffectAmt()).add(t.getAppDistEffectAmt())
							)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					
					t.setCummulativeExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getUnapprovedDistEffectsAmtCV()).add(t.getApprovedDistEffectsAmtCV())
							)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
					
					t.setNetExposureAmt((daadDealInfoDto.getMaxDealAmt().subtract((t.getAppDistEffectAmt())
							)).subtract(daadDealInfoDto.getPostedPaymentAmt().add(daadDealInfoDto.getBidDetchAmount())));
					t.setNetExposureAmtCV((daadDealInfoDto.getMaxDealAmtCV().subtract((t.getApprovedDistEffectsAmtCV())
							)).subtract(daadDealInfoDto.getPostedPaymentAmtCV().add(daadDealInfoDto.getBidDetchAmountCv())));
					
					//t.setMitigationAmt(daadDealInfoDto.getCumGuarantorAmt().add(daadDealInfoDto.getCumCollateralAmt()));
					//t.setMitigationAmtCv(daadDealInfoDto.getCumGuarantorAmtCV().add(daadDealInfoDto.getCumCollateralAmtCV()));
					break;
					}
			} 
		}

		
	});
	
	return pvoExpModel;
}

	public List<DAAPartBoughtAmendPfExposureModel> WfBlokDistEffectOnPf(List<DAAPartBoughtAmendPfExposureModel>  pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {
	
	
	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);
	
	pvoExpModel.forEach(t->{
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 7:
							if(pvoDistInfoDto.getDistType() == 1l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									
									t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
									t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
									{
										//t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
											//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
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
					case 8:
						if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
						{
							//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
							t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
							
							t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(pvoDistInfoDto.getBalAmount()));
							t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()));
							
							
						}
						else
							if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffectsAndExp)
							{
								//t.setUnAppDistEffectAmtCV((t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
									//t.setUnapprovedDistEffectsAmt(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnAppDistEffectAmt(t.getUnAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV(t.getUnapprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt(t.getAppDistEffectAmt().add(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV(t.getApprovedDistEffectsAmtCV().add(pvoDistInfoDto.getBalAmountCV())) ;
									}
						break;
					}
				}
			}
		});
		return pvoExpModel;
	}
	
	public List<DAAPartBoughtAmendPfExposureModel> WfUnBlokDistEffectOnPf(List<DAAPartBoughtAmendPfExposureModel> pvoExpModel, DistInfoDto pvoDistInfoDto,
			EnumDealActionPerformed pveEnumDealActionPerformed) {


	List<SysDealExpFormulaModel> sysDealExpFormulaModel = (List<SysDealExpFormulaModel>) sysDealExpFormulaService.findExpFormulaByDealType(pvoDistInfoDto.getParentDealType());
	int grossExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)1);
	int NetExpFormulaSysSeq =  (int)sysDealExpFormulaService.getExpoFormulaSysSeqByIsGrossLimit(sysDealExpFormulaModel, (byte)0);

	pvoExpModel.forEach(t->{
			if(pvoDistInfoDto.getParentDealType() == EnumDealType.PBA.getDealTypeSysSeq() /*Transaction*/) 
			{
				if( t.getIsGross() == 1) /*Calculation trans exposure for gross rows.*/
				{ 
					switch(grossExpFormulaSysSeq) 
					{ 
						case 7:
							if(pvoDistInfoDto.getDistType() == 1l)
							{
								if(pveEnumDealActionPerformed == EnumDealActionPerformed.UnAppDistEffectsAndExp)
								{
									t.setUnAppDistEffectAmt((t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
									t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
									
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
											t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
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
					case 8:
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
									t.setUnapprovedDistEffectsAmtCV((t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getUnapprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())) ;
								}
								else
									if(pveEnumDealActionPerformed == EnumDealActionPerformed.AppDistEffects)
									{
										t.setAppDistEffectAmt((t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getAppDistEffectAmt().subtract(pvoDistInfoDto.getBalAmount())) ;
										t.setApprovedDistEffectsAmtCV( (t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV())).compareTo(BigDecimal.ZERO) == -1 ? BigDecimal.ZERO : t.getApprovedDistEffectsAmtCV().subtract(pvoDistInfoDto.getBalAmountCV()) ) ;
									}
						break;
				}
			}
		}
	 
	});
	return pvoExpModel;
	}



	
}


