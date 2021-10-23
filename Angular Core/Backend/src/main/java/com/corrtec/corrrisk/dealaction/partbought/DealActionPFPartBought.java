package com.corrtec.corrrisk.dealaction.partbought;

import java.math.BigDecimal;
import java.util.ArrayList;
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
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;

@Service
public class DealActionPFPartBought extends BlockUnBlockLimit<PortfolioLimitDetailModel,CBLimitReservationModel,DAAPartBoughtPfModel,DAAPartBoughtPfDetailModel,DAAPartBoughtPfExposureModel,DAAPartBoughtPfExposureModel>{
	

	private PortfolioLimitDetailService pfLimitDetailService;
	private DAAPartBoughtPfRepository daaPbPfRepository;
	private DAAPartBoughtPfDetailRepository daaPbPfDetailRepository;
	private DAAPartBoughtPfExposureRepository daaPbPfExposureRepository;
	private List<DAAPartBoughtPfModel> lstDAAPartBoughtPfModel;
	private List<DAAPartBoughtPfDetailModel> lstDAAPartBoughtPfDetailModel;
	private List<DAAPartBoughtPfExposureModel> lstDAAPartBoughtPfExposureModel;
	
	@Autowired
	public DealActionPFPartBought( PortfolioLimitDetailService pfLimitDetailService,
			DAAPartBoughtPfRepository daaPbPfRepository, DAAPartBoughtPfDetailRepository daaPbPfDetailRepository,
			DAAPartBoughtPfExposureRepository daaPbPfExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService	)
			{
			super(workflowLimitBlockRuleService);
			this.pfLimitDetailService = pfLimitDetailService;
			this.daaPbPfRepository = daaPbPfRepository;
			this.daaPbPfDetailRepository = daaPbPfDetailRepository;
			this.daaPbPfExposureRepository = daaPbPfExposureRepository;
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
									EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
		
		loadTransData(pvlDealSysSeq);
		if(lstDAAPartBoughtPfModel == null || lstDAAPartBoughtPfModel.size() < 1)
			return;
		
		List<PortfolioLimitDetailModel> lstPortfolioLimitDetailModel =  new ArrayList<PortfolioLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<>();
		Map<Long,Long> actorList = new HashMap<Long, Long>();
		
		lstDAAPartBoughtPfModel.forEach(p->{
			if(!actorList.containsKey((p.getPfSysSeq())))
			{
				lstPortfolioLimitDetailModel.addAll(pfLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getPfSysSeq(),pvlLegalEntitySysSeq));
				actorList.put(p.getPfSysSeq(), p.getPfSysSeq());
			}
		});
		actorList.clear();

		blockUnBlockLimitDetail(lstPortfolioLimitDetailModel,lstCBLimitReservationModel,lstDAAPartBoughtPfModel,lstDAAPartBoughtPfDetailModel,lstDAAPartBoughtPfExposureModel,
				pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq,pvlActionCode , pvlActionPrfmLmt );
		
		pfLimitDetailService.saveList(lstPortfolioLimitDetailModel);
		daaPbPfExposureRepository.saveAll(lstDAAPartBoughtPfExposureModel);
		
		lstDAAPartBoughtPfModel = null;
		lstDAAPartBoughtPfDetailModel = null;
		lstDAAPartBoughtPfExposureModel = null;
	}
	
	
	
	@Transactional(propagation = Propagation.SUPPORTS )
	public void loadTransData(Long pvlDealSysSeq) {
		
		lstDAAPartBoughtPfModel = daaPbPfRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAAPartBoughtPfDetailModel = daaPbPfDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAAPartBoughtPfExposureModel = daaPbPfExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAAPartBoughtPfModel = lstDAAPartBoughtPfModel.stream()
									.filter(a-> getIsBlockLimitDAA(a) == 1)
									.collect(Collectors.toList());
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)	
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {
		
		List<DAAPartBoughtPfExposureModel> daaTansCustExposureModel = daaPbPfExposureRepository.findAllByDealSysSeq(transSysSeq);
		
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
	public Map<Long, List<Long>>  getlimitMapList(Long transSysSeq){
		
		List<DAAPartBoughtPfModel> daaPartBoughtPf = 	 daaPbPfRepository.findAllByDealSysSeq(transSysSeq);
		List<DAAPartBoughtPfDetailModel> daaPartBoughtPfDetail = 	daaPbPfDetailRepository.findAllByDealSysSeq(transSysSeq);
		List<DAAPartBoughtPfExposureModel> daaPartBoughtPfExp = 	daaPbPfExposureRepository.getDAAPBPfExposureModel(transSysSeq);
		
		return indexDAALmtSysSeqForIsLimitChange(daaPartBoughtPf,daaPartBoughtPfDetail,daaPartBoughtPfExp);
		//Map<Long, List<Long>>  transMapLmt =  
	}

		

	@Override
	public long getSysSeq(DAAPartBoughtPfModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAAPartBoughtPfModel obj) {
		
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAAPartBoughtPfModel obj) {
		
		return obj.getPfSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAAPartBoughtPfDetailModel obj) {
		
		return obj.getPfLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAAPartBoughtPfDetailModel obj) {
		
		return obj.getPrntPFLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAAPartBoughtPfDetailModel obj) {
		
		return obj.getDaaPartBoughtPfModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAAPartBoughtPfDetailModel obj) {
		
		return obj.getPfLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAAPartBoughtPfExposureModel obj) {
		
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
	public BigDecimal getGrossExpCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}
	
	@Override
	public BigDecimal getGrossExpDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getGrossExposureAmt();
	}

	
	@Override
	public BigDecimal getNetExpDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getNetExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}
	
	@Override
	public BigDecimal getCumExpDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}
	
	
	@Override
	public void setGrossExpDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmtCV(value);
	}
	
	@Override
	public  void setCumExpDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}

	

	@Override
	public void setSubmitAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		
		obj.setSubmitAmtCV(value);
		
	}
	
	
	@Override
	public  void setCumExpCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmtCV(value);
	}
	
	@Override
	public  BigDecimal getSubmittedAmtCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getSubmittedAmtCV();
	}
	
	@Override
	public  void setSubmittedAmtCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);
	}
	
	
	@Override
	public  BigDecimal getSubmittedAmtDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public  void setSubmittedAmtDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getBlockedAmtCV();
		
	}
	
	@Override
	public  void setBlockedAmtCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmtCV(value);
		
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getBlockedAmt();
		
	}
	
	@Override
	public  void setBlockedAmtDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmt(value);
		
	}

	
	@Override
	public  BigDecimal getUtilizedAmtCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getUtilizedAmtCV();
	}
	
	@Override
	public  void setUtilizedAmtCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV( value);
		
	}
	
	@Override
	public  BigDecimal getUtilizedAmtDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getUtilizedAmt();
	}
	
	@Override
	public  void setUtilizedAmtDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
		
	}

	
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getMitigatedAmtCV();
		
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);
		
	}
	
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAAPartBoughtPfExposureModel obj) {
		return obj.getMitigationAmt();
		
	}
	
	@Override
	public void setMitigationAmtDAADE(DAAPartBoughtPfExposureModel obj, BigDecimal value) {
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
	public String getLmtKeyDAAD(DAAPartBoughtPfDetailModel obj) {
		
		return obj.getPfLimitDetailModel().getLmtKey();
	}
	
	@Override
	public  BigDecimal getAppDistEffectsCVDAADE(DAAPartBoughtPfExposureModel obj){
		return obj.getApprovedDistEffectsAmtCV();
	}
	
	@Override
	public  void setAppDistEffectsCVDAADE(DAAPartBoughtPfExposureModel obj,BigDecimal value){
		obj.setApprovedDistEffectsAmtCV(value);
	}
	
	@Override
	public  BigDecimal getAppDistEffectsDAADE(DAAPartBoughtPfExposureModel obj){
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public  void setAppDistEffectsDAADE(DAAPartBoughtPfExposureModel obj,BigDecimal value){
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public  BigDecimal getUnAppDistEffectsCVDAADE(DAAPartBoughtPfExposureModel obj){
		return obj.getUnapprovedDistEffectsAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAAPartBoughtPfExposureModel obj,BigDecimal value){
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public  BigDecimal getUnAppDistEffectsDAADE(DAAPartBoughtPfExposureModel obj){
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAAPartBoughtPfExposureModel obj,BigDecimal value){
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
