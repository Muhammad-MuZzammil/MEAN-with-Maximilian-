package com.corrtec.corrrisk.dealaction.transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleModel;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustRepository;

@Service
public class DealActionCustTrans extends
		BlockUnBlockLimit<CBLimitDetailModel, CBLimitReservationModel, DAATransCustModel, DAATransCustDetailModel, DAATransCustExposureModel,DAATransCustExposureModel> {

	private CBLimitDetailService cbLimitDetailService;
	private CBLimitReservationService cbLimitReservationService;
	private DAATransCustRepository daaTransCustRepository;
	private DAATransCustDetailRepository daaTransCustDetailRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
	private List<DAATransCustModel> lstDAATransCustModel;
	private List<DAATransCustDetailModel> lstDAATransCustDetailModel;
	private List<DAATransCustExposureModel> lstDAATransCustExposureModel;


	@Autowired
	public DealActionCustTrans(CBLimitDetailService cbLimitDetailService, DAATransCustRepository daaTransCustRepository,
			DAATransCustDetailRepository daaTransCustDetailRepository,
			DAATransCustExposureRepository daaTransCustExposureRepository,
			WorkflowLimitBlockRuleService workflowLimitBlockRuleService
			, CBLimitReservationService cbLimitReservationService) {
		super(workflowLimitBlockRuleService);
		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransCustRepository = daaTransCustRepository;
		this.daaTransCustDetailRepository = daaTransCustDetailRepository;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
		this.cbLimitReservationService = cbLimitReservationService;
	}

	public void executeWorkFlow(Long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {

		loadTransData(pvlDealSysSeq);
		
		if(lstDAATransCustModel == null || lstDAATransCustModel.size() < 1)
			return;

		List<CBLimitDetailModel> lstCBLimitDetailModel = new ArrayList<CBLimitDetailModel>();
		List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
		Map<Long, Long> actorList = new HashMap();
		lstDAATransCustModel.forEach(p -> {
			if (!actorList.containsKey((p.getCbSysSeq()))) {

				lstCBLimitDetailModel.addAll(cbLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getCbSysSeq(),
						pvlLegalEntitySysSeq));
				actorList.put(p.getCbSysSeq(), p.getCbSysSeq());
			}
		});

		actorList.clear();
		lstDAATransCustDetailModel.forEach(p -> {
			if (p.getReservationSysSeq() != null) {
				if ( !actorList.containsKey((p.getReservationSysSeq()))) {
					lstCBLimitReservationModel.addAll(
							cbLimitReservationService.getCBLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());

				}
			}
		});
		
		actorList.clear();
		
		blockUnBlockLimitDetail(lstCBLimitDetailModel, lstCBLimitReservationModel, lstDAATransCustModel,
				lstDAATransCustDetailModel, lstDAATransCustExposureModel, pvlDealSysSeq, pveDealType,
				pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);
		
		for (CBLimitReservationModel cbLimitReservationModel : lstCBLimitReservationModel) {
			System.out.println(cbLimitReservationModel.getBlkAmtCV() + " AH - SHD ");
		}

		cbLimitDetailService.saveList(lstCBLimitDetailModel);
		cbLimitReservationService.saveList(lstCBLimitReservationModel);
		daaTransCustExposureRepository.saveAll(lstDAATransCustExposureModel);

		lstDAATransCustModel = null;
		lstDAATransCustDetailModel = null;
		lstDAATransCustExposureModel = null;

	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public void loadTransData(Long pvlDealSysSeq) {

		lstDAATransCustModel = daaTransCustRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransCustDetailModel = daaTransCustDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransCustExposureModel = daaTransCustExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransCustModel = lstDAATransCustModel.stream().filter(a -> getIsBlockLimitDAA(a) == 1)
				.collect(Collectors.toList());

	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {

		List<DAATransCustExposureModel> daaTansCustExposureModel = daaTransCustExposureRepository
				.findAllByDealSysSeq(transSysSeq);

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
		
		daaTransCustExposureRepository.saveAll(daaTansCustExposureModel);
		daaTansCustExposureModel = null;
	}
	
	public Map<Long, List<Long>>  getlimitMapList(Long transSysSeq){
		
		List<DAATransCustModel> daaTransCust = 	 daaTransCustRepository.findAllByDealSysSeq(transSysSeq);
		List<DAATransCustDetailModel> daaTransDetail = 	daaTransCustDetailRepository.findAllByDealSysSeq(transSysSeq);
		List<DAATransCustExposureModel> daaTransCustExp = 	daaTransCustExposureRepository.getDAATransCustExposureModel(transSysSeq);
		
		return indexDAALmtSysSeqForIsLimitChange(daaTransCust,daaTransDetail,daaTransCustExp);
		//Map<Long, List<Long>>  transMapLmt =  
	}

	@Override
	public long getSysSeq(DAATransCustModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransCustModel obj) {
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransCustModel obj) {
		
		return obj.getCbSysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransCustDetailModel obj) {
		
		return obj.getCbLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransCustDetailModel obj) {
		
		return obj.getPrntCBLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransCustDetailModel obj) {
		
		return obj.getDaaTransCustModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransCustDetailModel obj) {
		
		return obj.getCbLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransCustExposureModel obj) {
		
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
	public BigDecimal getGrossExpCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getGrossExposureAmtCV();
	}

	@Override
	public BigDecimal getGrossExpDAADE(DAATransCustExposureModel obj) {
		
		return obj.getGrossExposureAmt();
	}

	@Override
	public BigDecimal getNetExpDAADE(DAATransCustExposureModel obj) {
		
		return obj.getNetExposureAmt();
	}

	@Override
	public BigDecimal getNetExpCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getNetExposureAmtCV();
	}

	@Override
	public BigDecimal getCumExpDAADE(DAATransCustExposureModel obj) {
		
		return obj.getCummulativeExposureAmt();
	}

	@Override
	public BigDecimal getCumExpCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getCummulativeExposureAmtCV();
	}

	@Override
	public void setGrossExpDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setGrossExposureAmt(value);
	}

	@Override
	public void setGrossExpCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setGrossExposureAmtCV(value);
	}

	@Override
	public void setNetExpDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setNetExposureAmt(value);
	}

	@Override
	public void setNetExpCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setNetExposureAmtCV(value);
	}

	@Override
	public void setCumExpDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setCummulativeExposureAmt(value);
	}

	@Override
	public void setSubmitAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
		
		obj.setSubmitAmtCV(value);

	}

	@Override
	public void setCumExpCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setCummulativeExposureAmtCV(value);
	}

	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getSubmittedAmtCV();
	}

	@Override
	public void setSubmittedAmtCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setSubmittedAmtCV(value);
	}

	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransCustExposureModel obj) {
		
		return obj.getSubmittedAmt();
	}

	@Override
	public void setSubmittedAmtDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setSubmittedAmt(value);
	}

	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getBlockedAmtCV();
	}

	@Override
	public void setBlockedAmtCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setBlockedAmtCV(value);
	}

	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransCustExposureModel obj) {
		return obj.getBlockedAmt();

	}

	@Override
	public void setBlockedAmtDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setBlockedAmt(value);
	}

	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getUtilizedAmtCV();
	}

	@Override
	public void setUtilizedAmtCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setUtilizedAmtCV(value);
	}

	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransCustExposureModel obj) {
		
		return obj.getUtilizedAmt();
	}

	@Override
	public void setUtilizedAmtDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setUtilizedAmt(value);
	}

	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getMitigatedAmtCV();
	}

	@Override
	public void setMitigationAmtCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setMitigatedAmtCV(value);
	}

	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransCustExposureModel obj) {
		
		return obj.getMitigationAmt();
	}

	@Override
	public void setMitigationAmtDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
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
	public String getLmtKeyDAAD(DAATransCustDetailModel obj) {
		
		return obj.getCbLimitDetailModel().getLmtKey();
	}

	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getApprovedDistEffectsAmtCV();
	}

	@Override
	public void setAppDistEffectsCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setApprovedDistEffectsAmtCV(value);
	}

	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransCustExposureModel obj) {
		
		return obj.getAppDistEffectAmt();
	}

	@Override
	public void setAppDistEffectsDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransCustExposureModel obj) {
		
		return obj.getUnapprovedDistEffectsAmtCV();
	}

	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
		obj.setUnapprovedDistEffectsAmtCV(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransCustExposureModel obj) {
		
		return obj.getUnAppDistEffectAmt();
	}

	@Override
	public void setUnAppDistEffectsDAADE(DAATransCustExposureModel obj, BigDecimal value) {
		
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
