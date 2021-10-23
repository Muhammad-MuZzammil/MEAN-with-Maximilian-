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
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationService;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;

@Service
public class DealActionCtryPartBought extends
		BlockUnBlockLimit<CtryLimitDetailModel, CtryLimitReservationModel, DAATransPartBoughtCtryModel, DAATransPartBoughtCtryDetailModel, DAATransPartBoughtCtryExposureModel,DAATransPartBoughtCtryExposureModel> {

	private CtryLimitReservationService ctryLimitReservationService;
	private CtryLimitDetailService ctryLimitDetailService;
	private DAATransPartBoughtCtryRepository daaTransPartBoughtCtryRepository;
	private DAATransPartBoughtCtryDetailRepository daaTransPartBoughtCtryDetailRepository;
	private DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;

	private List<DAATransPartBoughtCtryModel> lstDAATransPartBoughtCtryModel;
	private List<DAATransPartBoughtCtryDetailModel> lstDAATransPartBoughtCtryDetailModel;
	private List<DAATransPartBoughtCtryExposureModel> lstDAATransPartBoughtCtryExposureModel;

	private List<CtryLimitDetailModel> lstCtryLimitDetailAllModel = new ArrayList<CtryLimitDetailModel>();

	public DealActionCtryPartBought(CtryLimitDetailService ctryLimitDetailService,
			DAATransPartBoughtCtryRepository daaTransPartBoughtCtryRepository,
			DAATransPartBoughtCtryDetailRepository daaTransPartBoughtCtryDetailRepository,
			DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository,
			CtryLimitReservationService ctryLimitReservationService,
			WorkflowLimitBlockRuleService workflowLimitBlockRuleService) {
		super(workflowLimitBlockRuleService);
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.daaTransPartBoughtCtryRepository = daaTransPartBoughtCtryRepository;
		this.daaTransPartBoughtCtryDetailRepository = daaTransPartBoughtCtryDetailRepository;
		this.daaTransPartBoughtCtryExposureRepository = daaTransPartBoughtCtryExposureRepository;
		this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
		this.ctryLimitReservationService = ctryLimitReservationService;
	}

	public void executeWorkFlow(long pvlDealSysSeq, EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode, EnumDealActionPerformed pvlActionPrfmLmt) {

		LoadPartBoughtData(pvlDealSysSeq);
		
		if(lstDAATransPartBoughtCtryModel == null || lstDAATransPartBoughtCtryModel.size() < 1)
			return;

		List<CtryLimitReservationModel> lstCtryLimitReservationModel = new ArrayList<CtryLimitReservationModel>();
		List<CtryLimitDetailModel> lstCtryLimitDetailModel = new ArrayList<CtryLimitDetailModel>();
		Map<Long, Long> actorList = new HashMap<Long, Long>();
		
		lstDAATransPartBoughtCtryModel.forEach(p -> {
			if (!actorList.containsKey((p.getCtrySysSeq()))) 
			{
				lstCtryLimitDetailModel.addAll(ctryLimitDetailService.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(p.getCtrySysSeq(), pvlLegalEntitySysSeq));
			}
		});
		actorList.clear();
		
		lstDAATransPartBoughtCtryDetailModel.forEach(p -> {
			if (p.getReservationSysSeq() != null) 
			{
				if (!actorList.containsKey((p.getReservationSysSeq()))) 
				{
					lstCtryLimitReservationModel.addAll(ctryLimitReservationService.getCtryLimitReservationByRsrvSysSeq(p.getReservationSysSeq()));
					actorList.put(p.getReservationSysSeq(), p.getReservationSysSeq());
				}
			}
		});
		actorList.clear();
		System.out.println("calling pb Ctry block un block  Net Exp: " + lstDAATransPartBoughtCtryExposureModel.get(0).getNetExpAmtCV());
		blockUnBlockLimitDetail(lstCtryLimitDetailModel, lstCtryLimitReservationModel, lstDAATransPartBoughtCtryModel,
				lstDAATransPartBoughtCtryDetailModel, lstDAATransPartBoughtCtryExposureModel, pvlDealSysSeq,
				pveDealType, pvlLegalEntitySysSeq, pvlActionCode, pvlActionPrfmLmt);

		ctryLimitDetailService.saveList(lstCtryLimitDetailModel);
		ctryLimitReservationService.saveList(lstCtryLimitReservationModel);
		daaTransPartBoughtCtryExposureRepository.saveAll(lstDAATransPartBoughtCtryExposureModel);

		lstDAATransPartBoughtCtryModel = null;
		lstDAATransPartBoughtCtryDetailModel = null;
		lstDAATransPartBoughtCtryExposureModel = null;
	}

	public void LoadPartBoughtData(Long pvlDealSysSeq) {
		
		System.out.println("Inside Load PB Data");
		
		lstDAATransPartBoughtCtryModel = daaTransPartBoughtCtryRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtCtryDetailModel = daaTransPartBoughtCtryDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransPartBoughtCtryDetailModel.forEach(t->{
			System.out.println("SHD: DAASYSSEQ " +  t.getSysSeq());
			
			System.out.println("SHD: lmtentitysysseq " +  t.getCtryLimitDetailModel().getLmtEntitySysSeq());
			
		});
		
		lstDAATransPartBoughtCtryExposureModel = daaTransPartBoughtCtryExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransPartBoughtCtryModel = lstDAATransPartBoughtCtryModel.stream()
																	   .filter(a -> getIsBlockLimitDAA(a) == 1)
																	   .collect(Collectors.toList());
	}
	
	public Map<Long, List<Long>>  getlimitMapList(Long pbSysSeq){
		
		List<DAATransPartBoughtCtryModel> daaPBCtry = 	 daaTransPartBoughtCtryRepository.findAllByDealSysSeq(pbSysSeq);
		List<DAATransPartBoughtCtryDetailModel> daaPBDetail = 	daaTransPartBoughtCtryDetailRepository.findAllByDealSysSeq(pbSysSeq);
		List<DAATransPartBoughtCtryExposureModel> daaPBCtryExp = 	daaTransPartBoughtCtryExposureRepository.getDAAPBCtryExposureModel(pbSysSeq);
		
		return indexDAALmtSysSeqForIsLimitChange(daaPBCtry,daaPBDetail,daaPBCtryExp);
		//Map<Long, List<Long>>  transMapLmt =  
	}

	@Override
	public long getSysSeq(DAATransPartBoughtCtryModel obj) {
		
		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransPartBoughtCtryModel obj) {
		
		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransPartBoughtCtryModel obj) {
		
		return obj.getCtrySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransPartBoughtCtryDetailModel obj) {
		
		return obj.getCtryLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransPartBoughtCtryDetailModel obj) {
		
		return obj.getParentLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransPartBoughtCtryDetailModel obj) {
		
		return obj.getDaaTransPartBoughtCtryModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransPartBoughtCtryDetailModel obj) {
		
		return obj.getCtryLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransPartBoughtCtryExposureModel obj) {
		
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
	public BigDecimal getGrossExpDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}

	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}

	@Override
	public BigDecimal getNetExpDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getNetExpAmt();
	}

	@Override
	public BigDecimal getNetExpCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getNetExpAmtCV();
	}

	@Override
	public BigDecimal getCumExpDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}

	@Override
	public BigDecimal getCumExpCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}

	@Override
	public void setGrossExpDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmt(value);
	}

	@Override
	public void setGrossExpCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setGrossExpAmtCV(value);
	}

	@Override
	public void setNetExpDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmt(value);
	}

	@Override
	public void setNetExpCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setNetExpAmtCV(value);
	}

	@Override
	public void setCumExpDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmt(Value);
	}

	@Override
	public void setCumExpCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal Value) {
		obj.setCumulativeExpAmtCV(Value);
	}

	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		
		return obj.getSubmittedAmtCv();
	}

	@Override
	public void setSubmittedAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCv(value);
	}

	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransPartBoughtCtryExposureModel obj) {
		
		return obj.getSubmittedAmt();
	}

	@Override
	public void setSubmittedAmtDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}

	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getBlockedAmt();
	}

	@Override
	public void setBlockedAmtDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);
	}

	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getBlockedAmtCv();
	}

	@Override
	public void setBlockedAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCv(value);
	}

	@Override
	public BigDecimal getUtilizedAmtDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getUtilizedAmt();
	}

	@Override
	public void setUtilizedAmtDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}

	@Override
	public BigDecimal getUtilizedAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getUtilizedAmtCv();
	}

	@Override
	public void setUtilizedAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCv(value);
	}

	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getMitigationAmt();
	}

	@Override
	public void setMitigationAmtDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);

	}

	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getMitigationAmtCv();
	}

	@Override
	public void setMitigationAmtCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmtCv(value);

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
	public String getLmtKeyDAAD(DAATransPartBoughtCtryDetailModel obj) {
		
		return obj.getCtryLimitDetailModel().getLmtKey();
	}

	@Override
	public BigDecimal getAppDistEffectsCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getAppDistEffectAmtCV();
	}

	@Override
	public void setAppDistEffectsCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmtCV(value);
	}

	@Override
	public BigDecimal getAppDistEffectsDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getAppDistEffectAmt();
	}

	@Override
	public void setAppDistEffectsDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setAppDistEffectAmt(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsCVDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmtCV();
	}

	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
		obj.setUnAppDistEffectAmtCV(value);
	}

	@Override
	public BigDecimal getUnAppDistEffectsDAADE(DAATransPartBoughtCtryExposureModel obj) {
		return obj.getUnAppDistEffectAmt();
	}

	@Override
	public void setUnAppDistEffectsDAADE(DAATransPartBoughtCtryExposureModel obj, BigDecimal value) {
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
