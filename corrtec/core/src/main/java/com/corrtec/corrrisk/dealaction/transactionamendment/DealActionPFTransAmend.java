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
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.dealaction.transaction.DealActionPFTrans;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfRepository;

@Service
public class DealActionPFTransAmend  extends BlockUnBlockLimit<PortfolioLimitDetailModel,CBLimitReservationModel,DAATransAmendPfModel,DAATransAmendPfDetailModel,
				DAATransAmendPfExposureModel,DAATransPfExposureModel>{
	

	private PortfolioLimitDetailService pfLimitDetailService;
	private DAATransAmendPfRepository daaTransAmendPfRepository;
	private DAATransAmendPfDetailRepository daaTransAmendPfDetailRepository;
	private DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository;
	
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	private DealActionPFTrans dealActionPfTrans;
	
	private List<DAATransAmendPfModel> lstDAATransAmendPfModel;
	private List<DAATransAmendPfDetailModel> lstDAATransAmendPfDetailModel;
	private List<DAATransAmendPfExposureModel> lstDAATransAmendPfExposureModel;
	
	
	@Autowired
	public DealActionPFTransAmend( PortfolioLimitDetailService pfLimitDetailService,
			DAATransAmendPfRepository daaTransAmendPfRepository, DAATransAmendPfDetailRepository daaTransAmendPfDetailRepository,
			DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			DAATransPfExposureRepository daaTransPfExposureRepository,DealActionPFTrans dealActionPfTrans)
			{
			super(workflowLimitBlockRuleService);
			this.pfLimitDetailService = pfLimitDetailService;
			this.daaTransAmendPfRepository = daaTransAmendPfRepository;
			this.daaTransAmendPfDetailRepository = daaTransAmendPfDetailRepository;
			this.daaTransAmendPfExposureRepository = daaTransAmendPfExposureRepository;
			this.daaTransPfExposureRepository = daaTransPfExposureRepository;
			this.dealActionPfTrans = dealActionPfTrans;
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
		
		loadTransData(pvlDealSysSeq);
		
		if(lstDAATransAmendPfModel.isEmpty())
			return;

		List<PortfolioLimitDetailModel> lstPortfolioLimitDetailModel =  new ArrayList<PortfolioLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
		Map<Long,Long> actorList = new HashMap<Long, Long>();
		
		lstDAATransAmendPfModel.forEach(p->{

			if(!actorList.containsKey((p.getPfSysSeq())))
			{
				lstPortfolioLimitDetailModel.addAll(pfLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getPfSysSeq(),pvlLegalEntitySysSeq));
				actorList.put(p.getPfSysSeq(), p.getPfSysSeq());
			}
			});

		actorList.clear();
		
		
		Long prntDealSysSeq = getParentDealSysSeqFromDAA(lstDAATransAmendPfModel); 
		
		List<DAATransAmendPfExposureModel> netAmendExposurModel = new ArrayList<DAATransAmendPfExposureModel>();
		
		if (prntDealSysSeq != null) {
		
			List<DAATransPfExposureModel> daaTransPfExp = 	daaTransPfExposureRepository.getDAATransPfExposureModel(prntDealSysSeq);
			
			Map<Long, List<Long>>  transMapLmt  = dealActionPfTrans.getlimitMapList(prntDealSysSeq);
			
			Map<Long, List<Long>>  transAmendMapLmt  = indexDAALmtSysSeqForIsLimitChange(lstDAATransAmendPfModel,lstDAATransAmendPfDetailModel,lstDAATransAmendPfExposureModel);
			
			netAmendExposurModel = lstDAATransAmendPfExposureModel.get(0).copy(lstDAATransAmendPfExposureModel) ;
			
			lstDAATransAmendPfExposureModel  = updateNetAmendExposureAmt(transAmendMapLmt, lstDAATransAmendPfExposureModel, transMapLmt,daaTransPfExp);

		}
		
		blockUnBlockLimitDetail(lstPortfolioLimitDetailModel,lstCBLimitReservationModel,lstDAATransAmendPfModel,lstDAATransAmendPfDetailModel,lstDAATransAmendPfExposureModel,
				pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq,pvlActionCode , pvlActionPrfmLmt );
		
		if (prntDealSysSeq != null) 
		{
			lstDAATransAmendPfExposureModel = restoreActualExposure(lstDAATransAmendPfExposureModel, netAmendExposurModel );
		}

		pfLimitDetailService.saveList(lstPortfolioLimitDetailModel);
		daaTransAmendPfExposureRepository.saveAll(lstDAATransAmendPfExposureModel);
		
		lstDAATransAmendPfModel = null;
		lstDAATransAmendPfDetailModel = null;
		lstDAATransAmendPfExposureModel = null;
	}
	
	
	
	@Transactional(propagation = Propagation.SUPPORTS )
	public void loadTransData(Long pvlDealSysSeq) {
		
		lstDAATransAmendPfModel = daaTransAmendPfRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransAmendPfDetailModel = daaTransAmendPfDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransAmendPfExposureModel = daaTransAmendPfExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransAmendPfModel = lstDAATransAmendPfModel.stream()
									.filter(a-> getIsBlockLimitDAA(a) == 1)
									.collect(Collectors.toList());
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)	
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {

		List<DAATransAmendPfExposureModel> daaTansAmendCustExposureModel = daaTransAmendPfExposureRepository.findAllByDealSysSeq(transSysSeq);
		
		
		daaTansAmendCustExposureModel.forEach(t->{
			
			t.setGrossExposureAmt(t.getGrossExposureAmt().subtract(reduceByAmt));
			t.setGrossExposureAmtCV(t.getGrossExposureAmtCV().subtract(reduceByAmtCV));
			t.setNetExposureAmt(t.getNetExposureAmt().subtract(reduceByAmt));
			t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(reduceByAmtCV));
			t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(reduceByAmt));
			t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(reduceByAmtCV));
			
			
			t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
			t.setUtilizedAmtCV(t.getUtilizedAmtCV().subtract(reduceByAmtCV));
			
			});
		daaTransAmendPfExposureRepository.saveAll(daaTansAmendCustExposureModel);
		daaTansAmendCustExposureModel = null;
	}

	Long getParentDealSysSeqFromDAA(List<DAATransAmendPfModel> lstDAATransAmendPfModel) {
		if(lstDAATransAmendPfModel != null && lstDAATransAmendPfModel.size() > 0)
			return lstDAATransAmendPfModel.get(0).getParentDealSysSeq();
		else
				return null;
		
	}
	
	public List<DAATransAmendPfExposureModel>  updateNetAmendExposureAmt(Map<Long, List<Long>> amendMapLst,List<DAATransAmendPfExposureModel> amendExp,Map<Long, List<Long>> prntMapLst,List<DAATransPfExposureModel> prntExp )
	{
		
		//SHD_A Do the net calculation for amend cases
		
		amendExp.forEach(amend->{
			if(prntMapLst.get(amend.getPfLimitDetailSysSeq()) != null) {
			List<DAATransPfExposureModel> trnExp =	prntExp.stream()
					.filter(prnt -> (amend.getDaaTransAmendPfModel().getPfSysSeq() == prnt.getDaaTransPfModel().getPfSysSeq() 
							&& amend.getDaaTransAmendPfModel().getActorTypeSysSeq() == prnt.getDaaTransPfModel().getActorTypeSysSeq()
							&& amend.getPfLimitDetailSysSeq().equals(prnt.getPfLimitDetailSysSeq())
							//&& (amend.getCbLimitDetailSysSeq().equals(prnt.getCbLimitDetailSysSeq()) && amend.getGrossExposureAmt().compareTo(prnt.getGrossExposureAmt()) == 1 ) 
							) )
					.collect(Collectors.toList());
			//compare two lists
			if( amendMapLst.get(amend.getPfLimitDetailSysSeq()).equals(prntMapLst.get(amend.getPfLimitDetailSysSeq()))) {
				if(trnExp != null && trnExp.size() > 0 ) {
					System.out.println("SHD_A: Daa Count " + trnExp.size());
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
	
	public void calculateAndSetNetExp(DAATransAmendPfExposureModel amend,DAATransPfExposureModel prntExp)
	{
		amend.setGrossExposureAmt(amend.getGrossExposureAmt().subtract(prntExp.getGrossExposureAmt()));
		amend.setGrossExposureAmtCV(amend.getGrossExposureAmtCV().subtract(prntExp.getGrossExposureAmtCV()));
			
		amend.setNetExposureAmt(amend.getNetExposureAmt().subtract(prntExp.getNetExposureAmt()));
		amend.setNetExposureAmtCV(amend.getNetExposureAmtCV().subtract(prntExp.getNetExposureAmtCV()));
				
		amend.setCummulativeExposureAmt(amend.getCummulativeExposureAmt().subtract(prntExp.getCummulativeExposureAmt()));
		amend.setCummulativeExposureAmtCV(amend.getCummulativeExposureAmtCV().subtract(prntExp.getCummulativeExposureAmtCV()));
	}
	
	
	
	public List<DAATransAmendPfExposureModel> restoreActualExposure(List<DAATransAmendPfExposureModel> lstDAATransAmendPfExposureModel, List<DAATransAmendPfExposureModel> netAmendExposurModel ){
		
		lstDAATransAmendPfExposureModel = lstDAATransAmendPfExposureModel.stream()
				.sorted(Comparator.comparingLong(DAATransAmendPfExposureModel::getSysSeq))
				.collect(Collectors.toList());
		netAmendExposurModel = netAmendExposurModel.stream()
				.sorted(Comparator.comparingLong(DAATransAmendPfExposureModel::getSysSeq))
				.collect(Collectors.toList());
		
		for( int  i=0 ;i<lstDAATransAmendPfExposureModel.size() ;i++)
		{
			if(lstDAATransAmendPfExposureModel.get(i).getSysSeq() == netAmendExposurModel.get(i).getSysSeq() ) {
				
				lstDAATransAmendPfExposureModel.get(i).setGrossExposureAmt( netAmendExposurModel.get(i).getGrossExposureAmt());
				lstDAATransAmendPfExposureModel.get(i).setGrossExposureAmtCV( netAmendExposurModel.get(i).getGrossExposureAmtCV());
				
				lstDAATransAmendPfExposureModel.get(i).setNetExposureAmt( netAmendExposurModel.get(i).getNetExposureAmt());
				lstDAATransAmendPfExposureModel.get(i).setNetExposureAmtCV( netAmendExposurModel.get(i).getNetExposureAmtCV());
				
				lstDAATransAmendPfExposureModel.get(i).setCummulativeExposureAmt( netAmendExposurModel.get(i).getCummulativeExposureAmt());
				lstDAATransAmendPfExposureModel.get(i).setCummulativeExposureAmtCV( netAmendExposurModel.get(i).getCummulativeExposureAmtCV());
			}
		}
		
		return lstDAATransAmendPfExposureModel;
		
	
	}
	
	
	

	@Override
	public long getSysSeq(DAATransAmendPfModel obj) {
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransAmendPfModel obj) {
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransAmendPfModel obj) {
		return obj.getPfSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransAmendPfDetailModel obj) {
		return obj.getPfLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransAmendPfDetailModel obj) {
		return obj.getPrntPFLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransAmendPfDetailModel obj) {
		return obj.getDaaTransAmendPfModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransAmendPfDetailModel obj) {
		return obj.getPfLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransAmendPfExposureModel obj) {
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
	public BigDecimal getGrossExpCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}
	
	@Override
	public BigDecimal getGrossExpDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getGrossExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getNetExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}
	
	@Override
	public BigDecimal getCumExpDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}
	
	@Override
	public void setGrossExpDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmtCV(value);
	}
	
	@Override
	public  void setCumExpDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}

	@Override
	public void setSubmitAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		obj.setSubmitAmtCV(value);
	}
	
	@Override
	public  void setCumExpCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmtCV(value);
	}
	
	@Override
	public  BigDecimal getSubmittedAmtCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getSubmittedAmtCV();
	}
	
	@Override
	public  void setSubmittedAmtCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);
	}
	
	@Override
	public  BigDecimal getSubmittedAmtDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public  void setSubmittedAmtDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getBlockedAmtCV();
		
	}
	
	@Override
	public  void setBlockedAmtCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmtCV(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getBlockedAmt();
	}
	
	@Override
	public  void setBlockedAmtDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmt(value);
	}
	
	@Override
	public  BigDecimal getUtilizedAmtCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getUtilizedAmtCV();
	}
	
	@Override
	public  void setUtilizedAmtCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV( value);
	}
	
	@Override
	public  BigDecimal getUtilizedAmtDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getUtilizedAmt();
	}
	
	@Override
	public  void setUtilizedAmtDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getMitigatedAmtCV();
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransAmendPfExposureModel obj) {
		return obj.getMitigationAmt();
	}
	
	@Override
	public void setMitigationAmtDAADE(DAATransAmendPfExposureModel obj, BigDecimal value) {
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
	public String getLmtKeyDAAD(DAATransAmendPfDetailModel obj) {
		return obj.getPfLimitDetailModel().getLmtKey();
	}
	
	@Override
	public  BigDecimal getAppDistEffectsCVDAADE(DAATransAmendPfExposureModel obj){
		return obj.getApprovedDistEffectsAmtCV();
	}
	
	@Override
	public  void setAppDistEffectsCVDAADE(DAATransAmendPfExposureModel obj,BigDecimal value){
		obj.setApprovedDistEffectsAmtCV(value);
	}
	
	@Override
	public  BigDecimal getAppDistEffectsDAADE(DAATransAmendPfExposureModel obj){
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public  void setAppDistEffectsDAADE(DAATransAmendPfExposureModel obj,BigDecimal value){
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public  BigDecimal getUnAppDistEffectsCVDAADE(DAATransAmendPfExposureModel obj){
		return obj.getUnapprovedDistEffectsAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransAmendPfExposureModel obj,BigDecimal value){
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public  BigDecimal getUnAppDistEffectsDAADE(DAATransAmendPfExposureModel obj){
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAATransAmendPfExposureModel obj,BigDecimal value){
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
