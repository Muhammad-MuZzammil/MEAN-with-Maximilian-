package com.corrtec.corrrisk.dealaction.partbought;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;

@Service
public class DealActionCustPartBought extends
		BlockUnBlockLimit<CBLimitDetailModel, CBLimitReservationModel, DAATransPartBoughtCustModel, DAATransPartBoughtCustDetailModel, DAATransPartBoughtCustExposureModel,DAATransPartBoughtCustExposureModel> {

	private CBLimitReservationService cbLimitReservationService;
	private CBLimitDetailService cbLimitDetailService;
	private DAATransPartBoughtCustRepository daaTransPartBoughtCustRepository;
	private DAATransPartBoughtCustDetailRepository daaTransPartBoughtCustDetailRepository;
	private DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
	private PartBoughtRepository partBoughtRepository;

	private List<DAATransPartBoughtCustModel> lstDAATransPartBoughtCustModel;
	private List<DAATransPartBoughtCustDetailModel> lstDAATransPartBoughtCustDetailModel;
	private List<DAATransPartBoughtCustExposureModel> lstDAATransPartBoughtCustExposureModel;

	private List<CBLimitDetailModel> lstCBLimitDetailAllModel = new ArrayList<CBLimitDetailModel>();

	public DealActionCustPartBought(WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			CBLimitDetailService cbLimitDetailService,
			DAATransPartBoughtCustRepository daaTransPartBoughtCustRepository,
			DAATransPartBoughtCustDetailRepository daaTransPartBoughtCustDetailRepository,
			DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository,
			CBLimitReservationService cbLimitReservationService,
			WorkflowLimitBlockRuleService workflowLimitBlockRuleService2, PartBoughtRepository partBoughtRepository) {
		super(workflowLimitBlockRuleService);
		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransPartBoughtCustRepository = daaTransPartBoughtCustRepository;
		this.daaTransPartBoughtCustDetailRepository = daaTransPartBoughtCustDetailRepository;
		this.daaTransPartBoughtCustExposureRepository = daaTransPartBoughtCustExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService2;
		this.partBoughtRepository = partBoughtRepository;
		this.cbLimitReservationService = cbLimitReservationService;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void executeWorkFlow(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {

		loadPartBoughtData(pvlDealSysSeq);
		if(lstDAATransPartBoughtCustModel == null || lstDAATransPartBoughtCustModel.size() < 1)
			return;

		List<CBLimitDetailModel> lstCBLimitDetailModel = new ArrayList<CBLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
		Map<Long, Long> actorList = new HashMap();
		lstDAATransPartBoughtCustModel.forEach(p -> {
			if (!actorList.containsKey((p.getCbSysSeq()))) 
			{
				lstCBLimitDetailModel.addAll(cbLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getCbSysSeq(),pvlLegalEntitySysSeq));
				actorList.put(p.getCbSysSeq(), p.getCbSysSeq());
			}
		});
		actorList.clear();

		lstDAATransPartBoughtCustDetailModel.forEach(p -> {
			System.out.println("before BlockUnBlock");
			if (p.getReservationSysSeq() != null) 
			{
				if (!actorList.containsKey((p.getReservationSysSeq()))) 
				{
					lstCBLimitReservationModel.addAll(cbLimitReservationService.getCBLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
				}
			}
		});
		actorList.clear();

		blockUnBlockLimitDetail(lstCBLimitDetailModel, lstCBLimitReservationModel, lstDAATransPartBoughtCustModel,
				lstDAATransPartBoughtCustDetailModel, lstDAATransPartBoughtCustExposureModel, pvlDealSysSeq,
				pveDealType, pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);

		cbLimitDetailService.saveList(lstCBLimitDetailModel);
		cbLimitReservationService.saveList(lstCBLimitReservationModel);
		daaTransPartBoughtCustExposureRepository.saveAll(lstDAATransPartBoughtCustExposureModel);

		lstDAATransPartBoughtCustModel = null;
		lstDAATransPartBoughtCustDetailModel = null;
		lstDAATransPartBoughtCustExposureModel = null;

	}

	private void loadPartBoughtData(Long pvlDealSysSeq) {

		lstDAATransPartBoughtCustModel = daaTransPartBoughtCustRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtCustDetailModel = daaTransPartBoughtCustDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtCustExposureModel = daaTransPartBoughtCustExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransPartBoughtCustModel = lstDAATransPartBoughtCustModel.stream()
																	   .filter(a -> getIsBlockLimitDAA(a) == 1)
																	   .collect(Collectors.toList());
	}
	
	public Map<Long, List<Long>>  getlimitMapList(Long pbSysSeq){
		
		List<DAATransPartBoughtCustModel> daaPBCtry = 	 daaTransPartBoughtCustRepository.findAllByDealSysSeq(pbSysSeq);
		List<DAATransPartBoughtCustDetailModel> daaPBDetail = 	daaTransPartBoughtCustDetailRepository.findAllByDealSysSeq(pbSysSeq);
		List<DAATransPartBoughtCustExposureModel> daaPBCustExp = 	daaTransPartBoughtCustExposureRepository.getDAAPBCustExposureModel(pbSysSeq);
		
		return indexDAALmtSysSeqForIsLimitChange(daaPBCtry,daaPBDetail,daaPBCustExp);
		//Map<Long, List<Long>>  transMapLmt =  
	}


	@Override
	public long getSysSeq(DAATransPartBoughtCustModel obj) {

		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransPartBoughtCustModel obj) {

		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransPartBoughtCustModel obj) {

		return obj.getCbSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransPartBoughtCustDetailModel obj) {

		return obj.getCbLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransPartBoughtCustDetailModel obj) {

		return obj.getPrntCBLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransPartBoughtCustDetailModel obj) {

		return obj.getDaaTransPartBoughtCustModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransPartBoughtCustDetailModel obj) {

		return obj.getCbLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransPartBoughtCustExposureModel obj) {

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
	public BigDecimal getGrossExpDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getGrossExposureAmt();
	}

	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getGrossExposureAmtCV();
	}

	@Override
	public BigDecimal getNetExpDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getNetExposureAmt();
	}

	@Override
	public BigDecimal getNetExpCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getNetExposureAmtCV();
	}

	@Override
	public BigDecimal getCumExpDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getCummulativeExposureAmt();
	}

	@Override
	public BigDecimal getCumExpCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getCummulativeExposureAmtCV();
	}

	@Override
	public void setGrossExpDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setGrossExposureAmt(value);
	}

	@Override
	public void setGrossExpCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setGrossExposureAmtCV(value);
	}

	@Override
	public void setNetExpDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setNetExposureAmt(value);
	}

	@Override
	public void setNetExpCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setNetExposureAmtCV(value);
	}

	@Override
	public void setCumExpDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmt(value);
	}

	@Override
	public void setCumExpCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setCummulativeExposureAmtCV(value);
	}

	@Override
	public void setSubmitAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {

		obj.setSubmitAmtCV(value);

	}

	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransPartBoughtCustExposureModel obj) {

		return obj.getSubmittedAmtCV();
	}

	@Override
	public void setSubmittedAmtCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCV(value);

	}

	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransPartBoughtCustExposureModel obj) {

		return obj.getSubmittedAmt();
	}

	@Override
	public void setSubmittedAmtDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);

	}

	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getBlockedAmtCV();

	}

	@Override
	public void setBlockedAmtCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCV(value);

	}

	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getBlockedAmt();

	}

	@Override
	public void setBlockedAmtDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);

	}

	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getUtilizedAmtCV();
	}

	@Override
	public void setUtilizedAmtCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCV(value);

	}

	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getUtilizedAmt();
	}

	@Override
	public void setUtilizedAmtDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);

	}

	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getMitigatedAmtCV();

	}

	@Override
	public void setMitigationAmtCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setMitigatedAmtCV(value);

	}

	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getMitigationAmt();

	}

	@Override
	public void setMitigationAmtDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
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
	public String getLmtKeyDAAD(DAATransPartBoughtCustDetailModel obj) {
		
		return obj.getCbLimitDetailModel().getLmtKey();
	}

	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getApprovedDistEffectsAmtCV();
	}

	@Override
	public void setAppDistEffectsCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setApprovedDistEffectsAmtCV(value);
	}

	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}

	@Override
	public void setAppDistEffectsDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getUnapprovedDistEffectsAmtCV();
	}

	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransPartBoughtCustExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}

	@Override
	public void setUnAppDistEffectsDAADE(DAATransPartBoughtCustExposureModel obj, BigDecimal value) {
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
