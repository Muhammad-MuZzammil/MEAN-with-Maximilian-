package com.corrtec.corrrisk.dealaction.partboughtamendment;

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
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.dealaction.partbought.DealActionCustPartBought;
import com.corrtec.corrrisk.dealaction.partbought.DealActionPFPartBought;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;


@Service
public class DealActionPfPartBoughtAmend extends BlockUnBlockLimit<PortfolioLimitDetailModel,CBLimitReservationModel,DAAPartBoughtAmendPfModel,DAAPartBoughtAmendPfDetailModel,DAAPartBoughtAmendPfExposureModel,DAAPartBoughtAmendPfExposureModel>{
	

	private PortfolioLimitDetailService pfLimitDetailService;
	private DAAPartBoughtAmendPfRepository daaPbPfRepository;
	private DAAPartBoughtAmendPfDetailRepository daaPbPfDetailRepository;
	private DAAPartBoughtAmendPfExposureRepository daaPbPfExposureRepository;
	private List<DAAPartBoughtAmendPfModel> lstDAAPartBoughtAmendPfModel;
	private List<DAAPartBoughtAmendPfDetailModel> lstDAAPartBoughtAmendPfDetailModel;
	private List<DAAPartBoughtAmendPfExposureModel> lstDAAPartBoughtAmendPfExposureModel;
	
	private DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository;
	private DealActionPFPartBought  dealActionPfPartBought;
	
	@Autowired
	public DealActionPfPartBoughtAmend( PortfolioLimitDetailService pfLimitDetailService,
			DAAPartBoughtAmendPfRepository daaPbPfRepository, DAAPartBoughtAmendPfDetailRepository daaPbPfDetailRepository,
			DAAPartBoughtAmendPfExposureRepository daaPbPfExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository,DealActionPFPartBought  dealActionPfPartBought)
			{
			super(workflowLimitBlockRuleService);
			this.pfLimitDetailService = pfLimitDetailService;
			this.daaPbPfRepository = daaPbPfRepository;
			this.daaPbPfDetailRepository = daaPbPfDetailRepository;
			this.daaPbPfExposureRepository = daaPbPfExposureRepository;
			this.daaPartBoughtPfExposureRepository = daaPartBoughtPfExposureRepository;
			this.dealActionPfPartBought = dealActionPfPartBought;
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
									EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
		
		loadTransData(pvlDealSysSeq);
		if(lstDAAPartBoughtAmendPfModel == null || lstDAAPartBoughtAmendPfModel.size() < 1)
			return;
		
		List<PortfolioLimitDetailModel> lstPortfolioLimitDetailModel =  new ArrayList<PortfolioLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<>();
		Map<Long,Long> actorList = new HashMap<Long, Long>();
		
		lstDAAPartBoughtAmendPfModel.forEach(p->{
			if(!actorList.containsKey((p.getPfSysSeq())))
			{
				lstPortfolioLimitDetailModel.addAll(pfLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getPfSysSeq(),pvlLegalEntitySysSeq));
				actorList.put(p.getPfSysSeq(), p.getPfSysSeq());
			}
		});
		actorList.clear();
		
		//-----------Net Amount Calculation for Amentment cases-----------------
		
		Long prntDealSysSeq = getParentDealSysSeqFromDAA(lstDAAPartBoughtAmendPfModel); 
		
		List<DAAPartBoughtAmendPfExposureModel> netAmendExposurModel = new ArrayList<DAAPartBoughtAmendPfExposureModel>();
		
		if (prntDealSysSeq != null) {
		
			List<DAAPartBoughtPfExposureModel> daaPbPfExp = 	daaPartBoughtPfExposureRepository.getDAAPBPfExposureModel(prntDealSysSeq);
			
			Map<Long, List<Long>>  pbMapLmt  = dealActionPfPartBought.getlimitMapList(prntDealSysSeq);
			Map<Long, List<Long>>  pbAmendMapLmt  = indexDAALmtSysSeqForIsLimitChange(lstDAAPartBoughtAmendPfModel,lstDAAPartBoughtAmendPfDetailModel,lstDAAPartBoughtAmendPfExposureModel);
			netAmendExposurModel = lstDAAPartBoughtAmendPfExposureModel.get(0).copy(lstDAAPartBoughtAmendPfExposureModel) ;
			
			lstDAAPartBoughtAmendPfExposureModel  = updateNetAmendExposureAmt(pbAmendMapLmt, lstDAAPartBoughtAmendPfExposureModel, pbMapLmt,daaPbPfExp);
		}
				//----------------------------		

		blockUnBlockLimitDetail(lstPortfolioLimitDetailModel,lstCBLimitReservationModel,lstDAAPartBoughtAmendPfModel,lstDAAPartBoughtAmendPfDetailModel,lstDAAPartBoughtAmendPfExposureModel,
				pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq,pvlActionCode , pvlActionPrfmLmt );
		
		
		if (prntDealSysSeq != null) 
		{
			lstDAAPartBoughtAmendPfExposureModel = restoreActualExposure(lstDAAPartBoughtAmendPfExposureModel, netAmendExposurModel );
		}
		
		pfLimitDetailService.saveList(lstPortfolioLimitDetailModel);
		daaPbPfExposureRepository.saveAll(lstDAAPartBoughtAmendPfExposureModel);
		
		lstDAAPartBoughtAmendPfModel = null;
		lstDAAPartBoughtAmendPfDetailModel = null;
		lstDAAPartBoughtAmendPfExposureModel = null;
	}
	
	
	
	@Transactional(propagation = Propagation.SUPPORTS )
	public void loadTransData(Long pvlDealSysSeq) {
		
		lstDAAPartBoughtAmendPfModel = daaPbPfRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAAPartBoughtAmendPfDetailModel = daaPbPfDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAAPartBoughtAmendPfExposureModel = daaPbPfExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAAPartBoughtAmendPfModel = lstDAAPartBoughtAmendPfModel.stream()
									.filter(a-> getIsBlockLimitDAA(a) == 1)
									.collect(Collectors.toList());
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)	
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {
		
		List<DAAPartBoughtAmendPfExposureModel> daaTansCustExposureModel = daaPbPfExposureRepository.findAllByDealSysSeq(transSysSeq);
		
		daaTansCustExposureModel.forEach(t->{
			t.setGrossExposureAmt(t.getGrossExposureAmt().subtract(reduceByAmt));
			t.setGrossExposureAmtCV(t.getGrossExposureAmtCV().subtract(reduceByAmtCV));
			
			t.setNetExposureAmt(t.getNetExposureAmt().subtract(reduceByAmt));
			t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(reduceByAmtCV));

			t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(reduceByAmt));
			t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(reduceByAmtCV));
			
			t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
			t.setUtilizedAmtCV(t.getUtilizedAmtCV().subtract(reduceByAmtCV));
			
			});

		daaPbPfExposureRepository.saveAll(daaTansCustExposureModel);
	}


	
	 Long getParentDealSysSeqFromDAA(List<DAAPartBoughtAmendPfModel> lstDAAPartBoughtAmendPfModel) {
		if(lstDAAPartBoughtAmendPfModel != null && lstDAAPartBoughtAmendPfModel.size() > 0)
			return lstDAAPartBoughtAmendPfModel.get(0).getParentSysSeq();
		else
				return null;
		
	}
	 
	 public List<DAAPartBoughtAmendPfExposureModel>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAAPartBoughtAmendPfExposureModel> amendExp,Map<Long, List<Long>> prntMapLst,List<DAAPartBoughtPfExposureModel> prntExp )
		{
			
			//SHD_A Do the net calculation for amend cases
			
			amendExp.forEach(amend->{
				if(prntMapLst.get(amend.getPfLimitDetailSysSeq()) != null) {
				//compare two lists
				List<DAAPartBoughtPfExposureModel> trnExp =	prntExp.stream()
						.filter(prnt -> (amend.getDaaPartBoughtAmendPfModel().getPfSysSeq() == prnt.getDaaPartBoughtPfModel().getPfSysSeq() 
								&& amend.getDaaPartBoughtAmendPfModel().getActorTypeSysSeq() == prnt.getDaaPartBoughtPfModel().getActorTypeSysSeq()
								&& amend.getPfLimitDetailSysSeq().equals(prnt.getPfLimitDetailSysSeq())
								//&& (amend.getCbLimitDetailSysSeq().equals(prnt.getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(prnt.getGrossExposureAmt()) == 1 ) 
								) )
						.collect(Collectors.toList());

				if( amendMapLst.get(amend.getPfLimitDetailSysSeq()).equals(prntMapLst.get(amend.getPfLimitDetailSysSeq()))) {
					
					
					if(trnExp != null && trnExp.size() > 0 ) {
						//System.out.println("SHD_A: Daa Count " + trnExp.size());
						if ((amend.getPfLimitDetailSysSeq().equals(trnExp.get(0).getPfLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) == 1 )   )
						{
							calculateAndSetNetExp(amend,trnExp.get(0));
						}
						
						else if ((amend.getPfLimitDetailSysSeq().equals(trnExp.get(0).getPfLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) <= 0 )   )
						{
							setZeroExposure(amend);
						}
					}
				}
				//if lists are not equal means tenor / intermediate is changes
				else if( (amendMapLst.get(amend.getPfLimitDetailSysSeq()).size() == 2) // means LT->TN but tenor is changed
						//|| (amendMapLst.get(amend.getPfLimitDetailSysSeq()).size() > 2  // means LT->PD->TN (PD is same but tenor is changed
						//		&& amendMapLst.get(amend.getPfLimitDetailSysSeq()).get(1).equals(prntMapLst.get(amend.getPfLimitDetailSysSeq()).get(1)) )
						) 
				{
					System.out.println("inside Not Equal");
						if(pfLimitDetailService.getTenorByLimitSysSeq(prntMapLst.get(amend.getPfLimitDetailSysSeq()).get(1)) >=   pfLimitDetailService.getTenorByLimitSysSeq(amendMapLst.get(amend.getPfLimitDetailSysSeq()).get(1)) )      
						{
							if(trnExp != null && trnExp.size() > 0 ) 
							{
								//tenor is decreased but amount is increased
								if (amend.getPfLimitDetailSysSeq().equals(trnExp.get(0).getPfLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(trnExp.get(0).getGrossExposureAmt()) == 1    )
								{
									calculateAndSetNetExp(amend,trnExp.get(0));
								}
								else //tenor is decreased but amount is same or decreased
								{
									setZeroExposure(amend);
								}
							}
							else 
							{
								setZeroExposure(amend);
							}
						}
					}
				}
				
			});
			
			return amendExp;
		}
		
	 
	 public void calculateAndSetNetExp(DAAPartBoughtAmendPfExposureModel amend, DAAPartBoughtPfExposureModel prntExp)
	 {
		 	amend.setGrossExposureAmt(amend.getGrossExposureAmt().subtract(prntExp.getGrossExposureAmt()));
			amend.setGrossExposureAmtCV(amend.getGrossExposureAmtCV().subtract(prntExp.getGrossExposureAmtCV()));
				
			amend.setNetExposureAmt(amend.getNetExposureAmt().subtract(prntExp.getNetExposureAmt()));
			amend.setNetExposureAmtCV(amend.getNetExposureAmtCV().subtract(prntExp.getNetExposureAmtCV()));
					
			amend.setCummulativeExposureAmt(amend.getCummulativeExposureAmt().subtract(prntExp.getCummulativeExposureAmt()));
			amend.setCummulativeExposureAmtCV(amend.getCummulativeExposureAmtCV().subtract(prntExp.getCummulativeExposureAmtCV()));
		
	 }
	
	 public List<DAAPartBoughtAmendPfExposureModel> restoreActualExposure(List<DAAPartBoughtAmendPfExposureModel> lstDAAPartBoughtAmendPfExposureModel, List<DAAPartBoughtAmendPfExposureModel> netAmendExposurModel ){
			
			lstDAAPartBoughtAmendPfExposureModel = lstDAAPartBoughtAmendPfExposureModel.stream()
					.sorted(Comparator.comparingLong(DAAPartBoughtAmendPfExposureModel::getSysSeq))
					.collect(Collectors.toList());
			netAmendExposurModel = netAmendExposurModel.stream()
					.sorted(Comparator.comparingLong(DAAPartBoughtAmendPfExposureModel::getSysSeq))
					.collect(Collectors.toList());
			
			for( int  i=0 ;i<lstDAAPartBoughtAmendPfExposureModel.size() ;i++)
			{
				if(lstDAAPartBoughtAmendPfExposureModel.get(i).getSysSeq() == netAmendExposurModel.get(i).getSysSeq() ) {
					
					lstDAAPartBoughtAmendPfExposureModel.get(i).setGrossExposureAmt( netAmendExposurModel.get(i).getGrossExposureAmt());
					lstDAAPartBoughtAmendPfExposureModel.get(i).setGrossExposureAmtCV( netAmendExposurModel.get(i).getGrossExposureAmtCV());
					
					lstDAAPartBoughtAmendPfExposureModel.get(i).setNetExposureAmt( netAmendExposurModel.get(i).getNetExposureAmt());
					lstDAAPartBoughtAmendPfExposureModel.get(i).setNetExposureAmtCV( netAmendExposurModel.get(i).getNetExposureAmtCV());
					
					lstDAAPartBoughtAmendPfExposureModel.get(i).setCummulativeExposureAmt( netAmendExposurModel.get(i).getCummulativeExposureAmt());
					lstDAAPartBoughtAmendPfExposureModel.get(i).setCummulativeExposureAmtCV( netAmendExposurModel.get(i).getCummulativeExposureAmtCV());
				}
			}
			
			return lstDAAPartBoughtAmendPfExposureModel;
			
		
		}
	 

	@Override
	public long getSysSeq(DAAPartBoughtAmendPfModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAAPartBoughtAmendPfModel obj) {
		
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAAPartBoughtAmendPfModel obj) {
		
		return obj.getPfSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAAPartBoughtAmendPfDetailModel obj) {
		
		return obj.getPfLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAAPartBoughtAmendPfDetailModel obj) {
		
		return obj.getPrntPFLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAAPartBoughtAmendPfDetailModel obj) {
		
		return obj.getDaaPartBoughtAmendPfModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAAPartBoughtAmendPfDetailModel obj) {
		
		return obj.getPfLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		
		return obj.getPfLimitDetailSysSeq();
	}

	@Override
	public long getSysSeqLD(PortfolioLimitDetailModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeqLD(PortfolioLimitDetailModel obj) {
		
		return obj.getLmtEntitySysSeq();
	}

	@Override
	public Long getPrntDETSysSeqLD(PortfolioLimitDetailModel obj) {
		
		return obj.getPrntDETSysSeq();
	}

	@Override
	public String getLmtKeyLD(PortfolioLimitDetailModel obj) {
		
		return obj.getLmtKey();
	}

	@Override
	public BigDecimal getSubmitAmtCVLD(PortfolioLimitDetailModel obj) {
		
		return obj.getSubmitAmtCV();
	}
	
	@Override
	public int getIsGrossLmtLD(PortfolioLimitDetailModel obj) {
		
		return obj.getSysLimittypeModel().getIsGrossLmt();
	}
	
	@Override
	public BigDecimal getGrossExpCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}
	
	@Override
	public BigDecimal getGrossExpDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getGrossExposureAmt();
	}

	
	@Override
	public BigDecimal getNetExpDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getNetExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}
	
	@Override
	public BigDecimal getCumExpDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}
	
	
	@Override
	public void setGrossExpDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmtCV(value);
	}
	
	@Override
	public  void setCumExpDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}

	

	@Override
	public void setSubmitAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		
		obj.setSubmitAmtCV(value);
		
	}
	
	
	@Override
	public  void setCumExpCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmtCV(value);
	}
	
	@Override
	public  BigDecimal getSubmittedAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getSubmittedAmtCV();
	}
	
	@Override
	public  void setSubmittedAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);
	}
	
	
	@Override
	public  BigDecimal getSubmittedAmtDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public  void setSubmittedAmtDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getBlockedAmtCV();
		
	}
	
	@Override
	public  void setBlockedAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmtCV(value);
		
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getBlockedAmt();
		
	}
	
	@Override
	public  void setBlockedAmtDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmt(value);
		
	}

	
	@Override
	public  BigDecimal getUtilizedAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getUtilizedAmtCV();
	}
	
	@Override
	public  void setUtilizedAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV( value);
		
	}
	
	@Override
	public  BigDecimal getUtilizedAmtDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getUtilizedAmt();
	}
	
	@Override
	public  void setUtilizedAmtDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
		
	}

	
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getMitigatedAmtCV();
		
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);
		
	}
	
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAAPartBoughtAmendPfExposureModel obj) {
		return obj.getMitigationAmt();
		
	}
	
	@Override
	public void setMitigationAmtDAADE(DAAPartBoughtAmendPfExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);
		
	}

	
	@Override
	public BigDecimal getBlockAmtCVLD(PortfolioLimitDetailModel obj) {
		
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		
		obj.setBlkAmtCV(value);
	}
		
	@Override
	public BigDecimal getUtilizeAmtCVLD(PortfolioLimitDetailModel obj) {
		
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		
		obj.setUtlzAmtCV(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtCVLD(PortfolioLimitDetailModel obj) {
		
		return obj.getMtgAmtCv();
	}

	@Override
	public void setMitigationAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		
		obj.setMtgAmtCv(value);
	}

	@Override
	public String getLmtKeyDAAD(DAAPartBoughtAmendPfDetailModel obj) {
		
		return obj.getPfLimitDetailModel().getLmtKey();
	}
	
	@Override
	public  BigDecimal getAppDistEffectsCVDAADE(DAAPartBoughtAmendPfExposureModel obj){
		return obj.getApprovedDistEffectsAmtCV();
	}
	
	@Override
	public  void setAppDistEffectsCVDAADE(DAAPartBoughtAmendPfExposureModel obj,BigDecimal value){
		obj.setApprovedDistEffectsAmtCV(value);
	}
	
	@Override
	public  BigDecimal getAppDistEffectsDAADE(DAAPartBoughtAmendPfExposureModel obj){
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public  void setAppDistEffectsDAADE(DAAPartBoughtAmendPfExposureModel obj,BigDecimal value){
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public  BigDecimal getUnAppDistEffectsCVDAADE(DAAPartBoughtAmendPfExposureModel obj){
		return obj.getUnapprovedDistEffectsAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAAPartBoughtAmendPfExposureModel obj,BigDecimal value){
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public  BigDecimal getUnAppDistEffectsDAADE(DAAPartBoughtAmendPfExposureModel obj){
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAAPartBoughtAmendPfExposureModel obj,BigDecimal value){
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
