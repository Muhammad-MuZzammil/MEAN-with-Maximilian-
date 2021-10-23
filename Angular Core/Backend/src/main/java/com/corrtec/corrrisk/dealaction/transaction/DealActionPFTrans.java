package com.corrtec.corrrisk.dealaction.transaction;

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
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfRepository;

@Service
public class DealActionPFTrans extends BlockUnBlockLimit<PortfolioLimitDetailModel,CBLimitReservationModel,DAATransPfModel,DAATransPfDetailModel,DAATransPfExposureModel,DAATransPfExposureModel>{
	

	private PortfolioLimitDetailService pfLimitDetailService;
	private DAATransPfRepository daaTransPfRepository;
	private DAATransPfDetailRepository daaTransPfDetailRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	private List<DAATransPfModel> lstDAATransPfModel;
	private List<DAATransPfDetailModel> lstDAATransPfDetailModel;
	private List<DAATransPfExposureModel> lstDAATransPfExposureModel;
	
	
	@Autowired
	public DealActionPFTrans( PortfolioLimitDetailService pfLimitDetailService,
			DAATransPfRepository daaTransPfRepository, DAATransPfDetailRepository daaTransPfDetailRepository,
			DAATransPfExposureRepository daaTransPfExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService)
			{
			super(workflowLimitBlockRuleService);
			this.pfLimitDetailService = pfLimitDetailService;
			this.daaTransPfRepository = daaTransPfRepository;
			this.daaTransPfDetailRepository = daaTransPfDetailRepository;
			this.daaTransPfExposureRepository = daaTransPfExposureRepository;
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
		
		loadTransData(pvlDealSysSeq);
		
		if(lstDAATransPfModel.isEmpty())
			return;

		List<PortfolioLimitDetailModel> lstPortfolioLimitDetailModel =  new ArrayList<PortfolioLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
		Map<Long,Long> actorList = new HashMap<Long, Long>();
		
		lstDAATransPfModel.forEach(p->{

			if(!actorList.containsKey((p.getPfSysSeq())))
			{
				lstPortfolioLimitDetailModel.addAll(pfLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getPfSysSeq(),pvlLegalEntitySysSeq));
				actorList.put(p.getPfSysSeq(), p.getPfSysSeq());
			}
			});

		actorList.clear();
		
		blockUnBlockLimitDetail(lstPortfolioLimitDetailModel,lstCBLimitReservationModel,lstDAATransPfModel,lstDAATransPfDetailModel,lstDAATransPfExposureModel,
				pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq,pvlActionCode , pvlActionPrfmLmt );
		
		pfLimitDetailService.saveList(lstPortfolioLimitDetailModel);
		daaTransPfExposureRepository.saveAll(lstDAATransPfExposureModel);
		
		lstDAATransPfModel = null;
		lstDAATransPfDetailModel = null;
		lstDAATransPfExposureModel = null;
	}
	
	
	
	@Transactional(propagation = Propagation.SUPPORTS )
	public void loadTransData(Long pvlDealSysSeq) {
		
		lstDAATransPfModel = daaTransPfRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPfDetailModel = daaTransPfDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPfExposureModel = daaTransPfExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransPfModel = lstDAATransPfModel.stream()
									.filter(a-> getIsBlockLimitDAA(a) == 1)
									.collect(Collectors.toList());
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)	
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {

		List<DAATransPfExposureModel> daaTansCustExposureModel = daaTransPfExposureRepository.findAllByDealSysSeq(transSysSeq);
		
		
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
		daaTransPfExposureRepository.saveAll(daaTansCustExposureModel);
		daaTansCustExposureModel = null;
	}


	public Map<Long, List<Long>>  getlimitMapList(Long transSysSeq){
		
		List<DAATransPfModel> daaTransPf = 	 daaTransPfRepository.findAllByDealSysSeq(transSysSeq);
		List<DAATransPfDetailModel> daaTransPfDetail = 	daaTransPfDetailRepository.findAllByDealSysSeq(transSysSeq);
		List<DAATransPfExposureModel> daaTransPfExp = 	daaTransPfExposureRepository.getDAATransPfExposureModel(transSysSeq);
		
		return indexDAALmtSysSeqForIsLimitChange(daaTransPf,daaTransPfDetail,daaTransPfExp);
		//Map<Long, List<Long>>  transMapLmt =  
	}

	@Override
	public long getSysSeq(DAATransPfModel obj) {
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransPfModel obj) {
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransPfModel obj) {
		return obj.getPfSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransPfDetailModel obj) {
		return obj.getPfLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransPfDetailModel obj) {
		return obj.getPrntPFLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransPfDetailModel obj) {
		return obj.getDaaTransPfModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransPfDetailModel obj) {
		return obj.getPfLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransPfExposureModel obj) {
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
	public BigDecimal getGrossExpCVDAADE(DAATransPfExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}
	
	@Override
	public BigDecimal getGrossExpDAADE(DAATransPfExposureModel obj) {
		return obj.getGrossExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpDAADE(DAATransPfExposureModel obj) {
		return obj.getNetExposureAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAATransPfExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}
	
	@Override
	public BigDecimal getCumExpDAADE(DAATransPfExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAATransPfExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}
	
	@Override
	public void setGrossExpDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		 obj.setGrossExposureAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		 obj.setNetExposureAmtCV(value);
	}
	
	@Override
	public  void setCumExpDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}

	@Override
	public void setSubmitAmtCVLD(PortfolioLimitDetailModel obj, BigDecimal value) {
		obj.setSubmitAmtCV(value);
	}
	
	@Override
	public  void setCumExpCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmtCV(value);
	}
	
	@Override
	public  BigDecimal getSubmittedAmtCVDAADE(DAATransPfExposureModel obj) {
		return obj.getSubmittedAmtCV();
	}
	
	@Override
	public  void setSubmittedAmtCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);
	}
	
	@Override
	public  BigDecimal getSubmittedAmtDAADE(DAATransPfExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public  void setSubmittedAmtDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransPfExposureModel obj) {
		return obj.getBlockedAmtCV();
		
	}
	
	@Override
	public  void setBlockedAmtCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmtCV(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransPfExposureModel obj) {
		return obj.getBlockedAmt();
	}
	
	@Override
	public  void setBlockedAmtDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		 obj.setBlockedAmt(value);
	}
	
	@Override
	public  BigDecimal getUtilizedAmtCVDAADE(DAATransPfExposureModel obj) {
		return obj.getUtilizedAmtCV();
	}
	
	@Override
	public  void setUtilizedAmtCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV( value);
	}
	
	@Override
	public  BigDecimal getUtilizedAmtDAADE(DAATransPfExposureModel obj) {
		return obj.getUtilizedAmt();
	}
	
	@Override
	public  void setUtilizedAmtDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransPfExposureModel obj) {
		return obj.getMitigatedAmtCV();
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAATransPfExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransPfExposureModel obj) {
		return obj.getMitigationAmt();
	}
	
	@Override
	public void setMitigationAmtDAADE(DAATransPfExposureModel obj, BigDecimal value) {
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
	public String getLmtKeyDAAD(DAATransPfDetailModel obj) {
		return obj.getPfLimitDetailModel().getLmtKey();
	}
	
	@Override
	public  BigDecimal getAppDistEffectsCVDAADE(DAATransPfExposureModel obj){
		return obj.getApprovedDistEffectsAmtCV();
	}
	
	@Override
	public  void setAppDistEffectsCVDAADE(DAATransPfExposureModel obj,BigDecimal value){
		obj.setApprovedDistEffectsAmtCV(value);
	}
	
	@Override
	public  BigDecimal getAppDistEffectsDAADE(DAATransPfExposureModel obj){
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public  void setAppDistEffectsDAADE(DAATransPfExposureModel obj,BigDecimal value){
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public  BigDecimal getUnAppDistEffectsCVDAADE(DAATransPfExposureModel obj){
		return obj.getUnapprovedDistEffectsAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransPfExposureModel obj,BigDecimal value){
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public  BigDecimal getUnAppDistEffectsDAADE(DAATransPfExposureModel obj){
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAATransPfExposureModel obj,BigDecimal value){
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
