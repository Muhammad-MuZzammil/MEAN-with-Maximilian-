package com.corrtec.corrrisk.dealaction.transactionamendment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.dealaction.transaction.DealActionCustTrans;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustRepository;

@Service
public class DealActionCustTransAmend  extends
	BlockUnBlockLimit<CBLimitDetailModel, CBLimitReservationModel, DAATransAmendCustModel, DAATransAmendCustDetailModel, DAATransAmendCustExposureModel,DAATransCustExposureModel> {
	
	private CBLimitDetailService cbLimitDetailService;
	private CBLimitReservationService cbLimitReservationService;
	private DAATransAmendCustRepository daaTransAmendCustRepository;
	private DAATransAmendCustDetailRepository daaTransAmendCustDetailRepository;
	private DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
	private List<DAATransAmendCustModel> lstDAATransAmendCustModel;
	private List<DAATransAmendCustDetailModel> lstDAATransAmendCustDetailModel;
	private List<DAATransAmendCustExposureModel> lstDAATransAmendCustExposureModel;
	private DealActionCustTrans dealActionCustTrans;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	
	
	@Autowired
	public DealActionCustTransAmend(CBLimitDetailService cbLimitDetailService, DAATransAmendCustRepository daaTransAmendCustRepository,
		DAATransAmendCustDetailRepository daaTransAmendCustDetailRepository,DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository,
		WorkflowLimitBlockRuleService workflowLimitBlockRuleService	, CBLimitReservationService cbLimitReservationService,
		DealActionCustTrans dealActionCustTrans,DAATransCustExposureRepository daaTransCustExposureRepository) {
		super(workflowLimitBlockRuleService);
		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransAmendCustRepository = daaTransAmendCustRepository;
		this.daaTransAmendCustDetailRepository = daaTransAmendCustDetailRepository;
		this.daaTransAmendCustExposureRepository = daaTransAmendCustExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
		this.cbLimitReservationService = cbLimitReservationService;
		this.dealActionCustTrans = dealActionCustTrans;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
		EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {
	
		loadTransAmendData(pvlDealSysSeq);
		
		if(lstDAATransAmendCustModel == null || lstDAATransAmendCustModel.size() < 1)
			return;
		
		List<CBLimitDetailModel> lstCBLimitDetailModel = new ArrayList<CBLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
		Map<Long, Long> actorList = new HashMap();
		lstDAATransAmendCustModel.forEach(p -> {
			if (!actorList.containsKey((p.getCbSysSeq()))) {
		
				lstCBLimitDetailModel.addAll(cbLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getCbSysSeq(),
						pvlLegalEntitySysSeq));
				actorList.put(p.getCbSysSeq(), p.getCbSysSeq());
			}
		});
		
		actorList.clear();
		lstDAATransAmendCustDetailModel.forEach(p -> {
			if (p.getReservationSysSeq() != null) {
				if ( !actorList.containsKey((p.getReservationSysSeq()))) {
					lstCBLimitReservationModel.addAll(
							cbLimitReservationService.getCBLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
		
				}
			}
		});
		
		actorList.clear();
		
		Long prntDealSysSeq = getParentDealSysSeqFromDAA(lstDAATransAmendCustModel); 
		
		List<DAATransCustExposureModel> daaTransCustExp = 	daaTransCustExposureRepository.getDAATransCustExposureModel(prntDealSysSeq);
		
		Map<Long, List<Long>>  transMapLmt  = dealActionCustTrans.getlimitMapList(prntDealSysSeq);
		
		Map<Long, List<Long>>  transAmendMapLmt  = indexDAALmtSysSeqForIsLimitChange(lstDAATransAmendCustModel,lstDAATransAmendCustDetailModel,lstDAATransAmendCustExposureModel);
		
		List<DAATransAmendCustExposureModel> netAmendExposurModel = lstDAATransAmendCustExposureModel.get(0).copy(lstDAATransAmendCustExposureModel) ;
		
		lstDAATransAmendCustExposureModel  = updateNetAmendExposureAmt(transAmendMapLmt, lstDAATransAmendCustExposureModel, transMapLmt,daaTransCustExp);
	
		blockUnBlockLimitDetail(lstCBLimitDetailModel, lstCBLimitReservationModel, lstDAATransAmendCustModel,
			lstDAATransAmendCustDetailModel, lstDAATransAmendCustExposureModel, pvlDealSysSeq, pveDealType,
			pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);
		
		lstDAATransAmendCustExposureModel = restoreActualExposure(lstDAATransAmendCustExposureModel, netAmendExposurModel );
		
		
	
//		for (CBLimitReservationModel cbLimitReservationModel : lstCBLimitReservationModel) {
//			System.out.println(cbLimitReservationModel.getBlkAmtCV() + " AH - SHD ");
//		}
		
		cbLimitDetailService.saveList(lstCBLimitDetailModel);
		cbLimitReservationService.saveList(lstCBLimitReservationModel);
		daaTransAmendCustExposureRepository.saveAll(lstDAATransAmendCustExposureModel);
		
		lstDAATransAmendCustModel = null;
		lstDAATransAmendCustDetailModel = null;
		lstDAATransAmendCustExposureModel = null;
	}
	
	@Transactional(propagation = Propagation.SUPPORTS)
	public void loadTransAmendData(Long pvlDealSysSeq) {
	
		lstDAATransAmendCustModel = daaTransAmendCustRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransAmendCustDetailModel = daaTransAmendCustDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransAmendCustExposureModel = daaTransAmendCustExposureRepository.findAllCustExpByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransAmendCustModel = lstDAATransAmendCustModel.stream().filter(a -> getIsBlockLimitDAA(a) == 1)
				.collect(Collectors.toList());
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void updatePaymentExposures(Long TransAmendSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {
	
		List<DAATransAmendCustExposureModel> daaTansCustExposureModel = daaTransAmendCustExposureRepository
				.findAllCustExpByDealSysSeq(TransAmendSysSeq);
		
		daaTansCustExposureModel.forEach(t -> {
		
			t.setGrossExposureAmt(t.getGrossExposureAmt().subtract(reduceByAmt));
			t.setGrossExposureAmtCV(t.getGrossExposureAmtCV().subtract(reduceByAmtCV));
			
			t.setNetExposureAmt(t.getNetExposureAmt().subtract(reduceByAmt));
			t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(reduceByAmtCV));
		
			t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(reduceByAmt));
			t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(reduceByAmtCV));
		
			t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
			t.setUtilizedAmtCV(t.getUtilizedAmtCV().subtract(reduceByAmtCV));
		});
		
		daaTransAmendCustExposureRepository.saveAll(daaTansCustExposureModel);
		daaTansCustExposureModel = null;
	}
	
	
	public List<DAATransAmendCustExposureModel>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAATransAmendCustExposureModel> amendExp,Map<Long, List<Long>> prntMapLst,List<DAATransCustExposureModel> prntExp )
	{
		
		//SHD_A Do the net calculation for amend cases
		DAATransCustExposureModel tempExpToRemove = new DAATransCustExposureModel();
		amendExp.forEach(amend->{
			if(prntMapLst.get(amend.getCbLimitDetailSysSeq()) != null) {
			List<DAATransCustExposureModel> trnExp =	prntExp.stream()
					.filter(prnt -> (amend.getDaaTransAmendCustModel().getCbSysSeq() == prnt.getDaaTransCustModel().getCbSysSeq() 
							&& amend.getDaaTransAmendCustModel().getActorTypeSysSeq() == prnt.getDaaTransCustModel().getActorTypeSysSeq()
							&& amend.getCbLimitDetailSysSeq().equals(prnt.getCbLimitDetailSysSeq())
							//&& (amend.getCbLimitDetailSysSeq().equals(prnt.getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(prnt.getGrossExposureAmt()) == 1 ) 
							) )
					.collect(Collectors.toList());

			//compare two lists
			if( amendMapLst.get(amend.getCbLimitDetailSysSeq()).equals(prntMapLst.get(amend.getCbLimitDetailSysSeq()))) {
				
				
				
				if(trnExp != null && trnExp.size() > 0 ) {
					//System.out.println("SHD_A: Daa Count " + trnExp.size());
					if ((amend.getCbLimitDetailSysSeq().equals(trnExp.get(0).getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) == 1 )   )
					{
						calculateAndSetNetExp(amend,trnExp.get(0));			
					}
					else if ((amend.getCbLimitDetailSysSeq().equals(trnExp.get(0).getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) <= 0 )   )
					{
						setZeroExposure(amend);
					}
				}
			}
			//if lists are not equal means tenor / intermediate is changes
			else if( (amendMapLst.get(amend.getCbLimitDetailSysSeq()).size() == 2) // means LT->TN but tenor is changed
					|| (amendMapLst.get(amend.getCbLimitDetailSysSeq()).size() > 2  // means LT->PD->TN (PD is same but tenor is changed
							&& amendMapLst.get(amend.getCbLimitDetailSysSeq()).get(1).equals(prntMapLst.get(amend.getCbLimitDetailSysSeq()).get(1)) )) 
				{
				//System.out.println("inside Not Equal");
					int i = 1;
					if(amendMapLst.get(amend.getCbLimitDetailSysSeq()).size() > 2 )
						i= 2;
					if(cbLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getCbLimitDetailSysSeq()).get(i)) >=   cbLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getCbLimitDetailSysSeq()).get(i)) )      
					{
//					System.out.println("inside amendment decrease of tenor");
						if(trnExp != null && trnExp.size() > 0 ) 
						{
//							System.out.println("tenor rows count" + trnExp.size());
							//tenor is decreased but amount is increased
							//System.out.println("tenor is decreased but amount is increased");
							//System.out.println("Shd_A: amend = " + amend.getCbLimitDetailSysSeq() + "Shd_A: prnt = " + (trnExp.get(0).getCbLimitDetailSysSeq()) + " check " + amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt())  );
							if ((amend.getCbLimitDetailSysSeq().equals(trnExp.get(0).getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) == 1 )   )
							{
//								System.out.println("updating exposures");
								//System.out.println("tenor is decreased but amount is same or increased");
								calculateAndSetNetExp(amend,trnExp.get(0));
							}
							else //tenor is decreased but amount is same or decreased
							{
								//System.out.println("tenor is decreased but amount is same or decreased");
								setZeroExposure(amend);
							}
						}
						else 
						{
							//System.out.println("if prnt row not found");
							setZeroExposure(amend);
						}
					}
					else
					{
						//System.out.println("tenor is increased so no need to calculate instead block full");
					}
				}
			}
		});
		
		return amendExp;
	} 
	
	
	Long getParentDealSysSeqFromDAA(List<DAATransAmendCustModel> lstDAATransAmendCustModel) {
		if(lstDAATransAmendCustModel != null && lstDAATransAmendCustModel.size() > 0)
			return lstDAATransAmendCustModel.get(0).getParentDealSysSeq();
		else
				return null;
		
	}
	
	public List<DAATransAmendCustExposureModel> restoreActualExposure(List<DAATransAmendCustExposureModel> lstDAATransAmendCustExposureModel, List<DAATransAmendCustExposureModel> netAmendExposurModel ){
		
		lstDAATransAmendCustExposureModel = lstDAATransAmendCustExposureModel.stream()
				.sorted(Comparator.comparingLong(DAATransAmendCustExposureModel::getSysSeq))
				.collect(Collectors.toList());
		netAmendExposurModel = netAmendExposurModel.stream()
				.sorted(Comparator.comparingLong(DAATransAmendCustExposureModel::getSysSeq))
				.collect(Collectors.toList());
		
		for( int  i=0 ;i<lstDAATransAmendCustExposureModel.size() ;i++)
		{
			if(lstDAATransAmendCustExposureModel.get(i).getSysSeq() == netAmendExposurModel.get(i).getSysSeq() ) {
				
				lstDAATransAmendCustExposureModel.get(i).setGrossExposureAmt( netAmendExposurModel.get(i).getGrossExposureAmt());
				lstDAATransAmendCustExposureModel.get(i).setGrossExposureAmtCV( netAmendExposurModel.get(i).getGrossExposureAmtCV());
				
				lstDAATransAmendCustExposureModel.get(i).setNetExposureAmt( netAmendExposurModel.get(i).getNetExposureAmt());
				lstDAATransAmendCustExposureModel.get(i).setNetExposureAmtCV( netAmendExposurModel.get(i).getNetExposureAmtCV());
				
				lstDAATransAmendCustExposureModel.get(i).setCummulativeExposureAmt( netAmendExposurModel.get(i).getCummulativeExposureAmt());
				lstDAATransAmendCustExposureModel.get(i).setCummulativeExposureAmtCV( netAmendExposurModel.get(i).getCummulativeExposureAmtCV());
				
				
				lstDAATransAmendCustExposureModel.get(i).setAppDistEffectAmt( netAmendExposurModel.get(i).getAppDistEffectAmt());
				lstDAATransAmendCustExposureModel.get(i).setApprovedDistEffectsAmtCV( netAmendExposurModel.get(i).getApprovedDistEffectsAmtCV());
			}
		}
		
		return lstDAATransAmendCustExposureModel;
		
	
	}
	
	public void calculateAndSetNetExp(DAATransAmendCustExposureModel amend, DAATransCustExposureModel prntExp)
	{
		amend.setGrossExposureAmt(amend.getGrossExposureAmt().subtract(prntExp.getGrossExposureAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getGrossExposureAmt().subtract(prntExp.getGrossExposureAmt()) );
		amend.setGrossExposureAmtCV(amend.getGrossExposureAmtCV().subtract(prntExp.getGrossExposureAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getGrossExposureAmtCV().subtract(prntExp.getGrossExposureAmtCV()));
			
		amend.setNetExposureAmt(amend.getNetExposureAmt().subtract(prntExp.getNetExposureAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getNetExposureAmt().subtract(prntExp.getNetExposureAmt()));
		amend.setNetExposureAmtCV(amend.getNetExposureAmtCV().subtract(prntExp.getNetExposureAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getNetExposureAmtCV().subtract(prntExp.getNetExposureAmtCV()));
				
		amend.setCummulativeExposureAmt(amend.getCummulativeExposureAmt().subtract(prntExp.getCummulativeExposureAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getCummulativeExposureAmt().subtract(prntExp.getCummulativeExposureAmt()));
		amend.setCummulativeExposureAmtCV(amend.getCummulativeExposureAmtCV().subtract(prntExp.getCummulativeExposureAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getCummulativeExposureAmtCV().subtract(prntExp.getCummulativeExposureAmtCV()));
		
		amend.setAppDistEffectAmt(amend.getAppDistEffectAmt().subtract(prntExp.getAppDistEffectAmt()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getAppDistEffectAmt().subtract(prntExp.getAppDistEffectAmt()));
		amend.setApprovedDistEffectsAmtCV(amend.getApprovedDistEffectsAmtCV().subtract(prntExp.getApprovedDistEffectsAmtCV()).compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : amend.getApprovedDistEffectsAmtCV().subtract(prntExp.getApprovedDistEffectsAmtCV()));

	}
	
	
	@Override
	public long getSysSeq(DAATransAmendCustModel obj) {
	
	return obj.getSysSeq();
	}
	
	@Override
	public byte getIsBlockLimitDAA(DAATransAmendCustModel obj) {
		return obj.getIsBlockLimit();
	}
	
	@Override
	public long getActorSysSeqDAA(DAATransAmendCustModel obj) {
		return obj.getCbSysSeq();
	}
	
	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransAmendCustDetailModel obj) {
		return obj.getCbLimitDetailSysSeq();
	}
	
	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransAmendCustDetailModel obj) {
		return obj.getPrntCBLimitDetailSysSeq();
	}
	
	@Override
	public long getPrntActorDAASysSeq(DAATransAmendCustDetailModel obj) {
		return obj.getDaaTransAmendCustModel().getSysSeq();
	}
	
	@Override
	public long getLmtEntitySysSeqDAAD(DAATransAmendCustDetailModel obj) {
	
	return obj.getCbLimitDetailModel().getLmtEntitySysSeq();
	}
	
	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getCbLimitDetailSysSeq();
	}
	
	@Override
	public long getSysSeqLD(CBLimitDetailModel obj) {
		return obj.getSysSeq();
	}
	
	@Override
	public Long getLmtEntitySysSeqLD(CBLimitDetailModel obj) {
			return obj.getLmtEntitySysSeq();
	}
	
	@Override
	public Long getPrntDETSysSeqLD(CBLimitDetailModel obj) {
		return obj.getPrntDETSysSeq();
	}
	
	@Override
	public String getLmtKeyLD(CBLimitDetailModel obj) {
		return obj.getLmtKey();
	}
	
	@Override
	public BigDecimal getSubmitAmtCVLD(CBLimitDetailModel obj) {
		return obj.getSubmitAmtCV();
	}
	
	@Override
	public int getIsGrossLmtLD(CBLimitDetailModel obj) {
		return obj.getCbLimitTypeInfoModel().getSysLimittypeModel().getIsGrossLmt();
	}
	
	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}
	
	@Override
	public BigDecimal getGrossExpDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getGrossExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getNetExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}
	
	@Override
	public BigDecimal getCumExpDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}
	
	@Override
	public void setGrossExpDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setGrossExposureAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setGrossExposureAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setNetExposureAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setNetExposureAmtCV(value);
	}
	
	@Override
	public void setCumExpDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}
	
	@Override
	public void setSubmitAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		obj.setSubmitAmtCV(value);
	}
	
	@Override
	public void setCumExpCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
			obj.setCummulativeExposureAmtCV(value);
	}
	
	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getSubmittedAmtCV();
	}
	
	@Override
	public void setSubmittedAmtCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);
	}
	
	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public void setSubmittedAmtDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransAmendCustExposureModel obj) {
			return obj.getBlockedAmtCV();
	}
	
	@Override
	public void setBlockedAmtCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCV(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getBlockedAmt();
	}
	
	@Override
	public void setBlockedAmtDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);
	}
	
	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransAmendCustExposureModel obj) {
			return obj.getUtilizedAmtCV();
	}
	
	@Override
	public void setUtilizedAmtCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV(value);
	}
	
	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransAmendCustExposureModel obj) {
			return obj.getUtilizedAmt();
	}
	
	@Override
	public void setUtilizedAmtDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getMitigatedAmtCV();
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getMitigationAmt();
	}
	
	@Override
	public void setMitigationAmtDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);
	}
	
	@Override
	public BigDecimal getBlockAmtCVLD(CBLimitDetailModel obj) {
		return obj.getBlkAmtCV();
	}
	
	@Override
	public void setBlockAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		obj.setBlkAmtCV(value);
	}
	
	@Override
	public BigDecimal getUtilizeAmtCVLD(CBLimitDetailModel obj) {
		return obj.getUtlzAmtCV();
	}
	
	@Override
	public void setUtilizeAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		obj.setUtlzAmtCV(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtCVLD(CBLimitDetailModel obj) {
		return obj.getMtgAmtCv();
	}
	
	@Override
	public void setMitigationAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		obj.setMtgAmtCv(value);
	}
	
	@Override
	public String getLmtKeyDAAD(DAATransAmendCustDetailModel obj) {
		return obj.getCbLimitDetailModel().getLmtKey();
	}
	
	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getApprovedDistEffectsAmtCV();
	}
	
	@Override
	public void setAppDistEffectsCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setApprovedDistEffectsAmtCV(value);
	}
	
	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public void setAppDistEffectsDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getUnapprovedDistEffectsAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setUnapprovedDistEffectsAmtCV(value);
	}
	
	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransAmendCustExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAATransAmendCustExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmt(value);
	}
	
	@Override
	public BigDecimal getBlockAmtCVLDR(CBLimitReservationModel obj) {
		return obj.getBlkAmtCV();
	}
	
	@Override
	public void setBlockAmtCVLDR(CBLimitReservationModel obj, BigDecimal Value) {
		obj.setBlkAmtCV(Value);
	}
	
	@Override
	public BigDecimal getUtilizeAmtCVLDR(CBLimitReservationModel obj) {
		return obj.getUtlzAmtCV();
	}
	
	@Override
	public void setUtilizeAmtCVLDR(CBLimitReservationModel obj, BigDecimal Value) {
		obj.setUtlzAmtCV(Value);
	}
	
	@Override
	public BigDecimal getAmtCVLDR(CBLimitReservationModel obj) {
		return obj.getResAmtCV();
	}
	
	@Override
	public void setAmtCVLDR(CBLimitReservationModel obj, BigDecimal Value) {
		obj.setResAmtCV(Value);
	}
	
	@Override
	public BigDecimal getAmtLDR(CBLimitReservationModel obj) {
		return obj.getResAmt();
	}
	
	@Override
	public void setAmtLDR(CBLimitReservationModel obj, BigDecimal Value) {
		obj.setResAmt(Value);
	}
	
	@Override
	public Long getSysSeqLR(CBLimitReservationModel obj) {
		return obj.getSysSeq();
	}
	
	@Override
	public Long getActorSysSeqLR(CBLimitReservationModel obj) {
			return obj.getCbLmtDetailSysSeq();
	}
	
	}
