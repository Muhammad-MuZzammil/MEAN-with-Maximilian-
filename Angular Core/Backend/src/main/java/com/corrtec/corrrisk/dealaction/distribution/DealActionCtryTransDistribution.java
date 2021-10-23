package com.corrtec.corrrisk.dealaction.distribution;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgr;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureRepository;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrRepository;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailRepository;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryExposureModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryExposureRepository;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryRepository;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntRepository;

@Service
public class DealActionCtryTransDistribution extends BlockUnBlockLimit<CtryLimitDetailModel,CtryLimitReservationModel,DAATransDistributionCtryModel,DAATransDistributionCtryDetailModel,DAATransDistributionCtryExposureModel,DAATransDistributionCtryExposureModel>{
	

	private CtryLimitDetailService ctryLimitDetailService;
	private DAATransDistributionCtryRepository daaTransDistributionCtryRepository;
	private DAATransDistributionCtryDetailRepository daaTransDistributionCtryDetailRepository;
	private DAATransDistributionCtryExposureRepository daaTransDistributionCtryExposureRepository;
	private UWPrtcpntRepository uwPrtcpntRepository;
	private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
	private List<DAATransDistributionCtryModel> lstDAATransDistributionCtryModel;
	private List<DAATransDistributionCtryDetailModel> lstDAATransDistributionCtryDetailModel;
	private List<DAATransDistributionCtryExposureModel> lstDAATransDistributionCtryExposureModel;
	private List<CtryLimitDetailModel> lstCtryLimitDetailAllModel = new ArrayList<CtryLimitDetailModel>();
	
	@Autowired
	public DealActionCtryTransDistribution( CtryLimitDetailService ctryLimitDetailService,
			DAATransDistributionCtryRepository daaTransDistributionCtryRepository, DAATransDistributionCtryDetailRepository daaTransDistributionCtryDetailRepository,
			DAATransDistributionCtryExposureRepository daaTransDistributionCtryExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
			UWPrtcpntRepository uwPrtcpntRepository	)
			{
			super(workflowLimitBlockRuleService);
			this.ctryLimitDetailService = ctryLimitDetailService;
			this.daaTransDistributionCtryRepository = daaTransDistributionCtryRepository;
			this.daaTransDistributionCtryDetailRepository = daaTransDistributionCtryDetailRepository;
			this.daaTransDistributionCtryExposureRepository = daaTransDistributionCtryExposureRepository;
			this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
			this.uwPrtcpntRepository = uwPrtcpntRepository;
	}
	
	public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
			EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
	
		loadTransDistributionData(pvlDealSysSeq);
		if(lstDAATransDistributionCtryModel == null || lstDAATransDistributionCtryModel.size() < 1)
			return;

		List<CtryLimitDetailModel> lstCtryLimitDetailModel =  new ArrayList<CtryLimitDetailModel>();
		List<CtryLimitReservationModel> lstCtryLimitReservationModel =  new ArrayList<CtryLimitReservationModel>();
		
		lstDAATransDistributionCtryModel.forEach(p->{
			lstCtryLimitDetailModel.addAll(ctryLimitDetailService.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(p.getCtrySysSeq(),pvlLegalEntitySysSeq));
		});
 
		lstCtryLimitDetailAllModel.addAll(blockUnBlockLimitDetail(lstCtryLimitDetailModel,lstCtryLimitReservationModel,lstDAATransDistributionCtryModel,lstDAATransDistributionCtryDetailModel,lstDAATransDistributionCtryExposureModel,
				pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq,pvlActionCode , pvlActionPrfmLmt ));
		
		ctryLimitDetailService.saveList(lstCtryLimitDetailModel);
		daaTransDistributionCtryExposureRepository.saveAll(lstDAATransDistributionCtryExposureModel);

		lstDAATransDistributionCtryModel = null;
		lstDAATransDistributionCtryDetailModel = null;
		lstDAATransDistributionCtryExposureModel = null;
	}
	
	
	public void loadTransDistributionData(Long pvlDealSysSeq) {
		
		lstDAATransDistributionCtryModel = daaTransDistributionCtryRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransDistributionCtryDetailModel = daaTransDistributionCtryDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
		lstDAATransDistributionCtryExposureModel = daaTransDistributionCtryExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);

		lstDAATransDistributionCtryModel = lstDAATransDistributionCtryModel.stream()
												.filter(a-> getIsBlockLimitDAA(a) == 1)
												.collect(Collectors.toList());
		
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void updatePaymentExposures(Long distSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV, int distType)
	{

		if(distType == 4) 
		{
			
			List<UWPrtcpntModel> uwPrtcpntModel = uwPrtcpntRepository.findAllByTrxDistSysSeq(distSysSeq);
			List<DAATransDistributionCtryModel> daaDistCtryModel = daaTransDistributionCtryRepository.findAllByDealSysSeq(distSysSeq);
			List<DAATransDistributionCtryExposureModel> daaDistCtryExposureModel = daaTransDistributionCtryExposureRepository.findAllByDealSysSeq(distSysSeq);
			
			
			uwPrtcpntModel.forEach(t-> {
				
				BigDecimal paymentPrcntAmt = (t.getUwEftvAmount().subtract((reduceByAmt.multiply(t.getUwPcnt())).divide(BigDecimal.valueOf(100l)))); 
				BigDecimal paymentPrcntAmtCV = (t.getUwEftvAmountCv().subtract((reduceByAmt.multiply(t.getUwPcnt())).divide(BigDecimal.valueOf(100l)))); 

				List<DAATransDistributionCtryModel>	tempDAACtry = daaDistCtryModel.stream()
								.filter(a-> ( a.getIsBlockLimit() == 1 && (  (  t.getDcrSysSeq() != null &&   a.getCtrySysSeq() == t.getDcrSysSeq().longValue() )|| ( t.getIcrSysSeq() !=null && a.getCtrySysSeq() == t.getIcrSysSeq().longValue() ) 
											|| ( t.getIcr2SysSeq() != null &&  a.getCtrySysSeq() == t.getIcr2SysSeq().longValue() ))   ))
								.collect(Collectors.toList());
			

			tempDAACtry.forEach(x->{
				
				List<DAATransDistributionCtryExposureModel>	tempDAAExpCust = daaDistCtryExposureModel.stream()
								.filter(b-> (x.getSysSeq() == b.getDaaTransDistributionCtryModel().getSysSeq()  ) )
								.collect(Collectors.toList());
				
				tempDAAExpCust.forEach(c->{
					
					c.setCumulativeExpAmt(paymentPrcntAmt /*t.getUwEftvAmount()*/);
					c.setCumulativeExpAmtCV(paymentPrcntAmtCV /*t.getUwEftvAmountCv()*/);
					
					c.setNetExpAmt(paymentPrcntAmt /*t.getUwEftvAmount()*/);
					c.setNetExpAmtCV(paymentPrcntAmtCV /*t.getUwEftvAmountCv()*/);
					
					c.setGrossExpAmt(paymentPrcntAmt/*t.getUwEftvAmount()*/);
					c.setGrossExpAmtCV(paymentPrcntAmtCV/*t.getUwEftvAmountCv()*/);
				});
				
			});
		});
			
			daaTransDistributionCtryExposureRepository.saveAll(daaDistCtryExposureModel);
		}
		else {

			List<DAATransDistributionCtryExposureModel> daaDistCtryExposureModel = daaTransDistributionCtryExposureRepository.findAllByDealSysSeq(distSysSeq);
			
			daaDistCtryExposureModel.forEach(t->{
				
				t.setGrossExpAmt(t.getGrossExpAmt().subtract(reduceByAmt));
				t.setGrossExpAmtCV(t.getGrossExpAmtCV().subtract(reduceByAmtCV));
				
				t.setNetExpAmt(t.getNetExpAmt().subtract(reduceByAmt));
				t.setNetExpAmtCV(t.getNetExpAmtCV().subtract(reduceByAmtCV));
				
				t.setCumulativeExpAmt(t.getCumulativeExpAmt().subtract(reduceByAmt));
				t.setCumulativeExpAmtCV(t.getCumulativeExpAmtCV().subtract(reduceByAmtCV));

				t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
				t.setUtilizedAmtCv(t.getUtilizedAmtCv().subtract(reduceByAmtCV));
			});
	
		daaTransDistributionCtryExposureRepository.saveAll(daaDistCtryExposureModel);
	}
		
	}



	@Override
	public long getSysSeq(DAATransDistributionCtryModel obj) {

		return obj.getSysSeq();
	}

	@Override
	public byte getIsBlockLimitDAA(DAATransDistributionCtryModel obj) {

		return obj.getIsBlockLimit();
	}

	@Override
	public long getActorSysSeqDAA(DAATransDistributionCtryModel obj) {

		return obj.getCtrySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAAD(DAATransDistributionCtryDetailModel obj) {

		return obj.getCtryLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorLimitDetailSysSeqDAAD(DAATransDistributionCtryDetailModel obj) {

		return obj.getParentLimitDetailSysSeq();
	}

	@Override
	public long getPrntActorDAASysSeq(DAATransDistributionCtryDetailModel obj) {

		return obj.getDaaTransDistributionCtryModel().getSysSeq();
	}

	@Override
	public long getLmtEntitySysSeqDAAD(DAATransDistributionCtryDetailModel obj) {

		return obj.getCtryLimitDetailModel().getLmtEntitySysSeq();
	}

	@Override
	public long getActorLimitDetailSysSeqDAADE(DAATransDistributionCtryExposureModel obj) {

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

		return obj.getCtryLimitTypeInfoModel().getSysLimittypeModel().getIsGrossLmt() ;
	}
	
	
	

	@Override
	public void setSubmitAmtCVLD(CtryLimitDetailModel obj, BigDecimal Value) {

		obj.setSubmitAmtCV(Value);
		
	}
	
	@Override
	public BigDecimal getGrossExpCVDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}
	
	@Override
	public BigDecimal getGrossExpDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}
	
	@Override
	public BigDecimal getNetExpDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getNetExpAmt();
	}
	
	@Override
	public BigDecimal getNetExpCVDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getNetExpAmtCV();
	}

	
	@Override
	public BigDecimal getCumExpDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getGrossExpAmt();
	}
	
	@Override
	public BigDecimal getCumExpCVDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getGrossExpAmtCV();
	}


	@Override
	public void setGrossExpDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		 obj.setGrossExpAmt(value);
	}
	
	@Override
	public void setGrossExpCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		 obj.setGrossExpAmtCV(value);
	}
	
	@Override
	public void setNetExpDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		 obj.setNetExpAmt(value);
	}
	
	@Override
	public void setNetExpCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		 obj.setNetExpAmtCV(value);
	}
	
	@Override
	public  void setCumExpDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setCumulativeExpAmt(value);
	}
	
	
	@Override
	public  void setCumExpCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setCumulativeExpAmtCV(value);
	}
	
	@Override
	public BigDecimal getSubmittedAmtDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getSubmittedAmt();
	}
	
	@Override
	public  void setSubmittedAmtDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmt(value);
	}
	
	@Override
	public BigDecimal getSubmittedAmtCVDAADE(DAATransDistributionCtryExposureModel obj) {

		return obj.getSubmittedAmtCv();
	}
	
	@Override
	public  void setSubmittedAmtCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setSubmittedAmtCv(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getBlockedAmt();
	}
	
	@Override
	public  void setBlockedAmtDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmt(value);
	}
	
	@Override
	public BigDecimal getBlockedAmtCVDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getBlockedAmtCv();
	}
	
	@Override
	public  void setBlockedAmtCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setBlockedAmtCv(value);
	}
	
	
	@Override
	public  BigDecimal getUtilizedAmtDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getUtilizedAmt();
	}
	
	@Override
	public  void setUtilizedAmtDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmt(value);
	}
	
	@Override
	public  BigDecimal getUtilizedAmtCVDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getUtilizedAmtCv();
	}
	
	@Override
	public  void setUtilizedAmtCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setUtilizedAmtCv(value);
	}
	
	@Override
	public BigDecimal getMitigationAmtDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getMitigationAmt();
	}
	
	@Override
	public void setMitigationAmtDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
		obj.setMitigationAmt(value);
		
	}
	
	@Override
	public BigDecimal getMitigationAmtCVDAADE(DAATransDistributionCtryExposureModel obj) {
		return obj.getMitigationAmtCv();
	}
	
	@Override
	public void setMitigationAmtCVDAADE(DAATransDistributionCtryExposureModel obj, BigDecimal value) {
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
	public String getLmtKeyDAAD(DAATransDistributionCtryDetailModel obj) {

		return obj.getCtryLimitDetailModel().getLmtKey();
	}

	@Override
	public  BigDecimal getAppDistEffectsCVDAADE(DAATransDistributionCtryExposureModel obj){
		return obj.getAppDistEffectAmtCV();
	}
	
	@Override
	public  void setAppDistEffectsCVDAADE(DAATransDistributionCtryExposureModel obj,BigDecimal value){
		obj.setAppDistEffectAmtCV(value);
	}
	
	@Override
	public  BigDecimal getAppDistEffectsDAADE(DAATransDistributionCtryExposureModel obj){
		return obj.getAppDistEffectAmt();
	}
	
	@Override
	public  void setAppDistEffectsDAADE(DAATransDistributionCtryExposureModel obj,BigDecimal value){
		obj.setAppDistEffectAmt(value);
	}
	
	@Override
	public  BigDecimal getUnAppDistEffectsCVDAADE(DAATransDistributionCtryExposureModel obj){
		return obj.getUnAppDistEffectAmtCV();
	}
	
	@Override
	public void setUnAppDistEffectsCVDAADE(DAATransDistributionCtryExposureModel obj,BigDecimal value){
		obj.setUnAppDistEffectAmtCV(value);
	}

	@Override
	public  BigDecimal getUnAppDistEffectsDAADE(DAATransDistributionCtryExposureModel obj){
		return obj.getUnAppDistEffectAmt();
	}
	
	@Override
	public void setUnAppDistEffectsDAADE(DAATransDistributionCtryExposureModel obj,BigDecimal value){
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

