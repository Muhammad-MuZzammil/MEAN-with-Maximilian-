package com.corrtec.corrrisk.dealaction.transaction;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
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
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryRepository;


@Service
public class DealActionCtryTrans extends
		BlockUnBlockLimit<CtryLimitDetailModel, CtryLimitReservationModel, DAATransCtryModel, DAATransCtryDetailModel, DAATransCtryExposureModel,DAATransCtryExposureModel> {

	private CtryLimitReservationService ctryLimitReservationService;
	private CtryLimitDetailService ctryLimitDetailService;
	private DAATransCtryRepository daaTransCtryRepository;
	private DAATransCtryDetailRepository daaTransCtryDetailRepository;
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;

	private List<DAATransCtryModel> lstDAATransCtryModel;
	private List<DAATransCtryDetailModel> lstDAATransCtryDetailModel;
	private List<DAATransCtryExposureModel> lstDAATransCtryExposureModel;

	@Autowired
	public DealActionCtryTrans(CtryLimitDetailService ctryLimitDetailService,
			DAATransCtryRepository daaTransCtryRepository, DAATransCtryDetailRepository daaTransCtryDetailRepository,
			DAATransCtryExposureRepository daaTransCtryExposureRepository,
			WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			CtryLimitReservationService ctryLimitReservationService
	) {
		super(workflowLimitBlockRuleService);
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.daaTransCtryRepository = daaTransCtryRepository;
		this.daaTransCtryDetailRepository = daaTransCtryDetailRepository;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
		this.ctryLimitReservationService = ctryLimitReservationService;
	}

	public void executeWorkFlow(Long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {

		loadTransData(pvlDealSysSeq);
		if(lstDAATransCtryModel == null || lstDAATransCtryModel.size() < 1)
			return;

		List<CtryLimitDetailModel> lstCtryLimitDetailModel = new ArrayList<CtryLimitDetailModel>();
		List<CtryLimitReservationModel> lstCtryLimitReservationModel = new ArrayList<CtryLimitReservationModel>();
		Map<Long, Long> actorList = new HashMap<Long, Long>();
		lstDAATransCtryModel.forEach(p -> {
			if (!actorList.containsKey((p.getCtrySysSeq()))) {
				lstCtryLimitDetailModel.addAll(ctryLimitDetailService
						.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(p.getCtrySysSeq(), pvlLegalEntitySysSeq));
			}
		});
		actorList.clear();
		lstDAATransCtryDetailModel.forEach(p -> {
			if (p.getReservationSysSeq() != null) {
				if (!actorList.containsKey((p.getReservationSysSeq()))) {
					lstCtryLimitReservationModel.addAll(
							ctryLimitReservationService.getCtryLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
				}
			}
		});
		actorList.clear();
		blockUnBlockLimitDetail(lstCtryLimitDetailModel, lstCtryLimitReservationModel, lstDAATransCtryModel,
				lstDAATransCtryDetailModel, lstDAATransCtryExposureModel, pvlDealSysSeq, pveDealType,
				pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);

		ctryLimitDetailService.saveList(lstCtryLimitDetailModel);
		ctryLimitReservationService.saveList(lstCtryLimitReservationModel);
		daaTransCtryExposureRepository.saveAll(lstDAATransCtryExposureModel);

		lstDAATransCtryModel = null;
		lstDAATransCtryDetailModel = null;
		lstDAATransCtryExposureModel = null;
		
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public void loadTransData(Long pvlDealSysSeq) {
		//System.out.println("inside load data for "+ pvlDealSysSeq);
		lstDAATransCtryModel = daaTransCtryRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransCtryDetailModel = daaTransCtryDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		
		lstDAATransCtryExposureModel = daaTransCtryExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
		//System.out.println(" Blockun Block net Exp CV: " + lstDAATransCtryExposureModel.get(0).getNetExpAmtCV() + " Net Exp : " + lstDAATransCtryExposureModel.get(0).getNetExpAmtCV());
		
		lstDAATransCtryModel = lstDAATransCtryModel.stream().filter(a -> getIsBlockLimitDAA(a) == 1)
				.collect(Collectors.toList());

	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void updatePaymentExposures(Long transSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV) {
		List<DAATransCtryExposureModel> daaTansCtryExposureModel = daaTransCtryExposureRepository
				.findAllByDealSysSeq(transSysSeq);

		daaTansCtryExposureModel.forEach(t -> {
			t.setGrossExpAmt(t.getGrossExpAmt().subtract(reduceByAmt));
			t.setGrossExpAmtCV(t.getGrossExpAmtCV().subtract(reduceByAmtCV));
			
			t.setNetExpAmt(t.getNetExpAmt().subtract(reduceByAmt));
			t.setNetExpAmtCV(t.getNetExpAmtCV().subtract(reduceByAmtCV));
			
			t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(reduceByAmt));
			t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(reduceByAmtCV));

			t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
			t.setUtilizedAmtCv(t.getUtilizedAmtCv().subtract(reduceByAmtCV));

		});

		daaTransCtryExposureRepository.saveAll(daaTansCtryExposureModel);
		daaTansCtryExposureModel = null;

	}

	public Map<Long, List<Long>>  getlimitMapList(Long transSysSeq){
	
		List<DAATransCtryModel> daaTransCtry = 	 daaTransCtryRepository.findAllByDealSysSeq(transSysSeq);
		List<DAATransCtryDetailModel> daaTransDetail = 	daaTransCtryDetailRepository.findAllByDealSysSeq(transSysSeq);
		List<DAATransCtryExposureModel> daaTransCtryExp = 	daaTransCtryExposureRepository.getDAATransCtryExposureModel(transSysSeq);
		
		return indexDAALmtSysSeqForIsLimitChange(daaTransCtry,daaTransDetail,daaTransCtryExp);
		//Map<Long, List<Long>>  transMapLmt =  
	}
	
	


	@Override
	public long getSysSeq(DAATransCtryModel obj) {
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransCtryModel obj) {
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransCtryModel obj) {
		return obj.getCtrySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransCtryDetailModel obj) {
		return obj.getCtryLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransCtryDetailModel obj) {
		return obj.getParentLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransCtryDetailModel obj) {
		return obj.getDaaTransCtryModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransCtryDetailModel obj) {
		return obj.getCtryLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransCtryExposureModel obj) {
		return obj.getCtryLimitDetailSysSeq();
	}

	@Override
	public long getSysSeqLD(CtryLimitDetailModel obj) {
		return obj.getSysSeq();
	}

	@Override
	public Long getLmtEntitySysSeqLD(CtryLimitDetailModel obj) {
		return obj.getLmtEntitySysSeq();
	}

	@Override
	public Long getPrntDETSysSeqLD(CtryLimitDetailModel obj) {
		return obj.getPrntDETSysSeq();
	}

	@Override
	public String getLmtKeyLD(CtryLimitDetailModel obj) {
		return obj.getLmtKey();
	}

	@Override
	public BigDecimal getSubmitAmtCVLD(CtryLimitDetailModel obj) {
		return obj.getSubmitAmtCV();
	}

	@Override
	public int getIsGrossLmtLD(CtryLimitDetailModel obj) {
		return obj.getCtryLimitTypeInfoModel().getSysLimittypeModel().getIsGrossLmt();
	}

	@Override
	public void setSubmitAmtCVLD(CtryLimitDetailModel obj, BigDecimal Value) {
		obj.setSubmitAmtCV(Value);
	}

	@Override
	public BigDecimal getGrossExpDAADE(DAATransCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}

	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}

	@Override
	public BigDecimal getNetExpDAADE(DAATransCtryExposureModel obj) {
		return obj.getNetExpAmt();
	}

	@Override
	public BigDecimal getNetExpCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getNetExpAmtCV();
	}

	@Override
	public BigDecimal getCumExpDAADE(DAATransCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}

	@Override
	public BigDecimal getCumExpCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}

	@Override
	public void setGrossExpDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmt(value);
	}

	@Override
	public void setGrossExpCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmtCV(value);
	}

	@Override
	public void setNetExpDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmt(value);
	}

	@Override
	public void setNetExpCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmtCV(value);
	}

	@Override
	public void setCumExpDAADE(DAATransCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmt(Value);
	}

	@Override
	public void setCumExpCVDAADE(DAATransCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmtCV(Value);
	}

	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getSubmittedAmtCv();
	}

	@Override
	public void setSubmittedAmtCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCv(value);
	}

	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransCtryExposureModel obj) {
		return obj.getSubmittedAmt();
	}

	@Override
	public void setSubmittedAmtDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}

	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getBlockedAmtCv();
	}

	@Override
	public void setBlockedAmtCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCv(value);
	}

	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransCtryExposureModel obj) {
		return obj.getBlockedAmt();
	}

	@Override
	public void setBlockedAmtDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);
	}

	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getUtilizedAmtCv();
	}

	@Override
	public void setUtilizedAmtCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCv(value);
	}

	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransCtryExposureModel obj) {
		return obj.getUtilizedAmt();
	}

	@Override
	public void setUtilizedAmtDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}

	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getMitigationAmtCv();
	}

	@Override
	public void setMitigationAmtCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmtCv(value);
	}

	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransCtryExposureModel obj) {
		return obj.getMitigationAmt();
	}

	@Override
	public void setMitigationAmtDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);
	}

	@Override
	public BigDecimal getBlockAmtCVLD(CtryLimitDetailModel obj) {
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLD(CtryLimitDetailModel obj, BigDecimal value) {
		obj.setBlkAmtCV(value);
	}

	@Override
	public BigDecimal getUtilizeAmtCVLD(CtryLimitDetailModel obj) {
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLD(CtryLimitDetailModel obj, BigDecimal value) {
		obj.setUtlzAmtCV(value);
	}

	@Override
	public BigDecimal getMitigationAmtCVLD(CtryLimitDetailModel obj) {
		return obj.getMtgAmtCv();
	}

	@Override
	public void setMitigationAmtCVLD(CtryLimitDetailModel obj, BigDecimal value) {
		obj.setMtgAmtCv(value);
	}

	@Override
	public String getLmtKeyDAAD(DAATransCtryDetailModel obj) {
		return obj.getCtryLimitDetailModel().getLmtKey();
	}

	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getAppDistEffectAmtCV();
	}

	@Override
	public void setAppDistEffectsCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmtCV(value);
	}

	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransCtryExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}

	@Override
	public void setAppDistEffectsDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmtCV();
	}

	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmtCV(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}

	@Override
	public void setUnAppDistEffectsDAADE(DAATransCtryExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getBlockAmtCVLDR(CtryLimitReservationModel obj) {
		return obj.getBlkAmtCV();
	}

	@Override
	public void setBlockAmtCVLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		obj.setBlkAmtCV(Value);
	}

	@Override
	public BigDecimal getUtilizeAmtCVLDR(CtryLimitReservationModel obj) {
		return obj.getUtlzAmtCV();
	}

	@Override
	public void setUtilizeAmtCVLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		obj.setUtlzAmtCV(Value);
	}

	@Override
	public BigDecimal getAmtCVLDR(CtryLimitReservationModel obj) {
		return obj.getResAmtCV();
	}

	@Override
	public void setAmtCVLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		obj.setResAmtCV(Value);
	}

	@Override
	public BigDecimal getAmtLDR(CtryLimitReservationModel obj) {
		return obj.getResAmt();
	}

	@Override
	public void setAmtLDR(CtryLimitReservationModel obj, BigDecimal Value) {
		obj.setResAmt(Value);
	}

	@Override
	public Long getSysSeqLR(CtryLimitReservationModel obj) {
		return obj.getSysSeq();
	}

	@Override
	public Long getActorSysSeqLR(CtryLimitReservationModel obj) {
		return obj.getCtryLmtDetailSysSeq();
	}

}
