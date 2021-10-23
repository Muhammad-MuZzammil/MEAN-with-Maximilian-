package com.corrtec.corrrisk.dealaction.distribution;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule.WorkflowLimitBlockRuleService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationModel;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumDealActionPerformed;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;
import com.corrtec.corrrisk.dealaction.BlockUnBlockLimit;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureRepository;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrRepository;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryExposureModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustDetailModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustDetailRepository;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureRepository;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustRepository;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntModel;
import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
	@Service
	public class DealActionCustTransDistribution extends BlockUnBlockLimit<CBLimitDetailModel,CBLimitReservationModel,DAATransDistributionCustModel,DAATransDistributionCustDetailModel,DAATransDistributionCustExposureModel,DAATransDistributionCustExposureModel>{
		

		private CBLimitDetailService cbLimitDetailService;
		private DAATransDistributionCustRepository daaTransDistributionCustRepository;
		private DAATransDistributionCustDetailRepository daaTransDistributionCustDetailRepository;
		private DAATransDistributionCustExposureRepository daaTransDistributionCustExposureRepository;
		private WorkflowLimitBlockRuleService workflowLimitBlockRuleService;
		private DAATransDistributionAgrRepository daaTransDistributionAgrRepository;
		private DAATransDistributionAgrExposureRepository daaTransDistributionAgrExposureRepository;
		private UWPrtcpntRepository uwPrtcpntRepository;
		private List<DAATransDistributionCustModel> lstDAATransDistributionCustModel;
		private List<DAATransDistributionCustDetailModel> lstDAATransDistributionCustDetailModel;
		private List<DAATransDistributionCustExposureModel> lstDAATransDistributionCustExposureModel;
		private List<CBLimitDetailModel> lstCBLimitDetailAllModel =  new ArrayList<CBLimitDetailModel>();

		@Autowired
		public DealActionCustTransDistribution( CBLimitDetailService cbLimitDetailService,
				DAATransDistributionCustRepository daaTransDistributionCustRepository, DAATransDistributionCustDetailRepository daaTransDistributionCustDetailRepository,
				DAATransDistributionCustExposureRepository daaTransDistributionCustExposureRepository,WorkflowLimitBlockRuleService workflowLimitBlockRuleService,
				DAATransDistributionAgrRepository daaTransDistributionAgrRepository,
				DAATransDistributionAgrExposureRepository daaTransDistributionAgrExposureRepository,
				UWPrtcpntRepository uwPrtcpntRepository	)
				{
				super(workflowLimitBlockRuleService);
				this.cbLimitDetailService = cbLimitDetailService;
				this.daaTransDistributionCustRepository = daaTransDistributionCustRepository;
				this.daaTransDistributionCustDetailRepository = daaTransDistributionCustDetailRepository;
				this.daaTransDistributionCustExposureRepository = daaTransDistributionCustExposureRepository;
				this.workflowLimitBlockRuleService = workflowLimitBlockRuleService;
				this.daaTransDistributionAgrRepository = daaTransDistributionAgrRepository;
				this.daaTransDistributionAgrExposureRepository = daaTransDistributionAgrExposureRepository;
				this.uwPrtcpntRepository = uwPrtcpntRepository;
		}
		
		public void executeWorkFlow(Long pvlDealSysSeq,EnumDealType pveDealType, long pvlLegalEntitySysSeq,
				EnumSysDealAction pvlActionCode , EnumDealActionPerformed pvlActionPrfmLmt ) {
			
			loadTransDistributionData(pvlDealSysSeq);
			
			if(lstDAATransDistributionCustModel == null || lstDAATransDistributionCustModel.size() < 1)
				return;


			List<CBLimitDetailModel> lstCBLimitDetailModel =  new ArrayList<CBLimitDetailModel>();
			List<CBLimitReservationModel> lstCBLimitReservationModel = new ArrayList<CBLimitReservationModel>();
			lstDAATransDistributionCustModel.forEach(p->{
				lstCBLimitDetailModel.addAll(cbLimitDetailService.getCBLimitDetailByCBSysSeqAndLeSysSeq(p.getCbSysSeq(),pvlLegalEntitySysSeq));
				});

			lstCBLimitDetailAllModel.addAll( blockUnBlockLimitDetail(lstCBLimitDetailModel,lstCBLimitReservationModel,lstDAATransDistributionCustModel,lstDAATransDistributionCustDetailModel,lstDAATransDistributionCustExposureModel,
					pvlDealSysSeq,pveDealType,pvlLegalEntitySysSeq,pvlActionCode , pvlActionPrfmLmt ));
			
			cbLimitDetailService.saveList(lstCBLimitDetailModel);
			daaTransDistributionCustExposureRepository.saveAll(lstDAATransDistributionCustExposureModel);

			lstDAATransDistributionCustModel = null;
			lstDAATransDistributionCustDetailModel = null;
			lstDAATransDistributionCustExposureModel = null;
		}
		
		public void loadTransDistributionData(Long pvlDealSysSeq) {
			
			lstDAATransDistributionCustModel = daaTransDistributionCustRepository.findAllByDealSysSeq(pvlDealSysSeq);
			lstDAATransDistributionCustDetailModel = daaTransDistributionCustDetailRepository.findAllByDealSysSeq(pvlDealSysSeq);
			lstDAATransDistributionCustExposureModel = daaTransDistributionCustExposureRepository.findAllByDealSysSeq(pvlDealSysSeq);
			
			System.out.println("Inside BlockUnBlock dealApplicable" + lstDAATransDistributionCustModel.size());
			lstDAATransDistributionCustModel = lstDAATransDistributionCustModel.stream()
																			   .filter(a-> getIsBlockLimitDAA(a) == 1)
																			   .collect(Collectors.toList());
			
		}
		
		
		@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
		public void updatePaymentExposures(Long distSysSeq, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV,int distType)
		{
			
			if(distType == 4) 
			{

				List<UWPrtcpntModel> uwPrtcpntModel = uwPrtcpntRepository.findAllByTrxDistSysSeq(distSysSeq);
				List<DAATransDistributionCustModel> daaDistCustModel = daaTransDistributionCustRepository.findAllByDealSysSeq(distSysSeq);
				List<DAATransDistributionCustExposureModel> daaDistCustExposureModel = daaTransDistributionCustExposureRepository.findAllByDealSysSeq(distSysSeq);
				List<DAATransDistributionAgrModel> daaTransDistributionAgrModel = daaTransDistributionAgrRepository.findAllByDealSysSeq(distSysSeq);
				List<DAATransDistributionAgrExposureModel> daaTransDistributionAgrExposureModel = daaTransDistributionAgrExposureRepository.findAllByDealSysSeq(distSysSeq);
				
				
				uwPrtcpntModel.forEach(t-> {
					
					t.setUwEftvAmount(t.getUwEftvAmount().subtract((reduceByAmt.multiply(t.getUwPcnt())).divide(BigDecimal.valueOf(100l))));
					t.setUwEftvAmountCv(t.getUwEftvAmountCv().subtract((reduceByAmt.multiply(t.getUwPcnt())).divide(BigDecimal.valueOf(100l))));
					
					
					List<DAATransDistributionAgrModel> tempDAAAgr = (daaTransDistributionAgrModel.stream()
																	.filter( u-> ( t.getCpSysSeq().equals(u.getUwSysSeq()) && u.getIsBlockLimit() == 1 ))
																	.collect(Collectors.toList()));
					

					List<DAATransDistributionAgrExposureModel>	tempDAAExpAgr = daaTransDistributionAgrExposureModel.stream()
																				.filter(v-> (tempDAAAgr.get(0).getSysSeq() == v.getDaaTransDistributionAgrModel().getSysSeq() ) )
																				.collect(Collectors.toList());
					
					tempDAAExpAgr.forEach(w->{
						
						w.setCummulativeExposureAmt(t.getUwEftvAmount());
						w.setCummulativeExposureAmtCV(t.getUwEftvAmountCv());
						
						w.setNetExposureAmt(t.getUwEftvAmount());
						w.setNetExposureAmtCV(t.getUwEftvAmountCv());
						
						w.setGrossExposureAmt(t.getUwEftvAmount());
						w.setGrossExposureAmtCV(t.getUwEftvAmountCv());
					});

						
				List<DAATransDistributionCustModel>	tempDAACust = 
								daaDistCustModel.stream()
												.filter(a-> ( a.getIsBlockLimit() == 1 &&  ( (t.getCpSysSeq() != null &&  a.getCbSysSeq() == t.getCpSysSeq().longValue() ) || (  t.getCustSysSeq()!= null && a.getCbSysSeq() == t.getCustSysSeq().longValue() ) 
															|| ( t.getPcpSysSeq() != null &&  a.getCbSysSeq() == t.getPcpSysSeq().longValue() ))  ))
												.collect(Collectors.toList());
				

				tempDAACust.forEach(x->{
					
					List<DAATransDistributionCustExposureModel>	tempDAAExpCust =
							daaDistCustExposureModel.stream()
													.filter(b-> (x.getSysSeq() == b.getDaaTransDistributionCustModel().getSysSeq()  ) )
													.collect(Collectors.toList());
					
					tempDAAExpCust.forEach(c->{
						
						c.setCummulativeExposureAmt(t.getUwEftvAmount());
						c.setCummulativeExposureAmtCV(t.getUwEftvAmountCv());
						
						c.setNetExposureAmt(t.getUwEftvAmount());
						c.setNetExposureAmtCV(t.getUwEftvAmountCv());
						
						c.setGrossExposureAmt(t.getUwEftvAmount());
						c.setGrossExposureAmtCV(t.getUwEftvAmountCv());
					});
					
				});
			});
				uwPrtcpntRepository.saveAll(uwPrtcpntModel);
				daaTransDistributionCustExposureRepository.saveAll(daaDistCustExposureModel);
				daaTransDistributionAgrExposureRepository.saveAll(daaTransDistributionAgrExposureModel);
			}
			else 
			{
			
				List<DAATransDistributionCustExposureModel> daaDistCustExposureModel = daaTransDistributionCustExposureRepository.findAllByDealSysSeq(distSysSeq);
				daaDistCustExposureModel.forEach(t->{
					
					t.setGrossExposureAmt(t.getGrossExposureAmt().subtract(reduceByAmt));
					t.setGrossExposureAmtCV(t.getGrossExposureAmtCV().subtract(reduceByAmtCV));
					
					t.setNetExposureAmt(t.getNetExposureAmt().subtract(reduceByAmt));
					t.setNetExposureAmtCV(t.getNetExposureAmtCV().subtract(reduceByAmtCV));

					t.setCummulativeExposureAmt(t.getCummulativeExposureAmt().subtract(reduceByAmt));
					t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmtCV().subtract(reduceByAmtCV));
					
					t.setUtilizedAmt(t.getUtilizedAmt().subtract(reduceByAmt));
					t.setUtilizedAmtCV(t.getUtilizedAmtCV().subtract(reduceByAmtCV));
							
					});
					daaTransDistributionCustExposureRepository.saveAll(daaDistCustExposureModel);
			}
			
		}

		
		
		

		@Override
		public long getSysSeq(DAATransDistributionCustModel obj) {
			
			return obj.getSysSeq();
		}

		@Override
		public byte getIsBlockLimitDAA(DAATransDistributionCustModel obj) {
			
			return obj.getIsBlockLimit();
		}

		@Override
		public long getActorSysSeqDAA(DAATransDistributionCustModel obj) {
			
			return obj.getCbSysSeq();
		}

		@Override
		public long getActorLimitDetailSysSeqDAAD(DAATransDistributionCustDetailModel obj) {
			
			return obj.getCbLimitDetailSysSeq();
		}

		@Override
		public long getPrntActorLimitDetailSysSeqDAAD(DAATransDistributionCustDetailModel obj) {
			
			return obj.getPrntCBLimitDetailSysSeq();
		}

		@Override
		public long getPrntActorDAASysSeq(DAATransDistributionCustDetailModel obj) {
			
			return obj.getDaaTransDistributionCustModel().getSysSeq();
		}

		@Override
		public long getLmtEntitySysSeqDAAD(DAATransDistributionCustDetailModel obj) {
			
			return obj.getCbLimitDetailModel().getLmtEntitySysSeq();
		}


		@Override
		public long getActorLimitDetailSysSeqDAADE(DAATransDistributionCustExposureModel obj) {
			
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
		public BigDecimal getGrossExpDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getGrossExposureAmt();
		}
		
		@Override
		public BigDecimal getGrossExpCVDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getGrossExposureAmtCV();
		}

		@Override
		public BigDecimal getNetExpDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getNetExposureAmt();
		}
		
		@Override
		public BigDecimal getNetExpCVDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getNetExposureAmtCV();
		}
		
		@Override
		public BigDecimal getCumExpDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getCummulativeExposureAmt();
		}
		
		@Override
		public BigDecimal getCumExpCVDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getCummulativeExposureAmtCV();
		}
		
		
		@Override
		public void setGrossExpDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			 obj.setGrossExposureAmt(value);
		}
		
		@Override
		public void setGrossExpCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			 obj.setGrossExposureAmtCV(value);
		}
		
		
		@Override
		public void setNetExpDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			 obj.setNetExposureAmt(value);
		}
		
		@Override
		public void setNetExpCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			 obj.setNetExposureAmtCV(value);
		}
		
		@Override
		public  void setCumExpDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setCummulativeExposureAmt(value);
		}


		@Override
		public  void setCumExpCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setCummulativeExposureAmtCV(value);
		}


		@Override
		public void setSubmitAmtCVLD(CBLimitDetailModel obj, BigDecimal value) {
			
			obj.setSubmitAmtCV(value);
			
		}
				
		@Override
		public BigDecimal getSubmittedAmtDAADE(DAATransDistributionCustExposureModel obj) {
			
			return obj.getSubmittedAmt();
		}
		
		@Override
		public  void setSubmittedAmtDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setSubmittedAmt(value);
		}
		
		@Override
		public BigDecimal getSubmittedAmtCVDAADE(DAATransDistributionCustExposureModel obj) {
			
			return obj.getSubmittedAmtCV();
		}
		
		@Override
		public  void setSubmittedAmtCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setSubmittedAmtCV(value);
		}
		
		
		@Override
		public BigDecimal getBlockedAmtDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getBlockedAmt();
			
		}
		
		@Override
		public  void setBlockedAmtDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			 obj.setBlockedAmt(value);
			
		}
		
		@Override
		public BigDecimal getBlockedAmtCVDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getBlockedAmtCV();
			
		}
		
		@Override
		public  void setBlockedAmtCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			 obj.setBlockedAmtCV(value);
			
		}
		
		@Override
		public  BigDecimal getUtilizedAmtDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getUtilizedAmt();
		}
		
		@Override
		public  void setUtilizedAmtDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setUtilizedAmt( value);
			
		}
		
		@Override
		public  BigDecimal getUtilizedAmtCVDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getUtilizedAmtCV();
		}
		
		@Override
		public  void setUtilizedAmtCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setUtilizedAmtCV( value);
			
		}
		
		@Override
		public BigDecimal getMitigationAmtDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getMitigationAmt();
			
		}
		
		@Override
		public void setMitigationAmtDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setMitigationAmt(value);
			
		}
		
		@Override
		public BigDecimal getMitigationAmtCVDAADE(DAATransDistributionCustExposureModel obj) {
			return obj.getMitigatedAmtCV();
			
		}
		
		@Override
		public void setMitigationAmtCVDAADE(DAATransDistributionCustExposureModel obj, BigDecimal value) {
			obj.setMitigatedAmtCV(value);
			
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
		public String getLmtKeyDAAD(DAATransDistributionCustDetailModel obj) {
			
			return obj.getCbLimitDetailModel().getLmtKey();
		}

		@Override
		public  BigDecimal getAppDistEffectsCVDAADE(DAATransDistributionCustExposureModel obj){
			return obj.getApprovedDistEffectsAmtCV();
		}
		
		@Override
		public  void setAppDistEffectsCVDAADE(DAATransDistributionCustExposureModel obj,BigDecimal value){
			obj.setApprovedDistEffectsAmtCV(value);
		}
		
		@Override
		public  BigDecimal getAppDistEffectsDAADE(DAATransDistributionCustExposureModel obj){
			return obj.getAppDistEffectAmt();
		}
		
		@Override
		public  void setAppDistEffectsDAADE(DAATransDistributionCustExposureModel obj,BigDecimal value){
			obj.setAppDistEffectAmt(value);
		}
		
		@Override
		public  BigDecimal getUnAppDistEffectsCVDAADE(DAATransDistributionCustExposureModel obj){
			return obj.getUnapprovedDistEffectsAmtCV();
		}
		
		@Override
		public void setUnAppDistEffectsCVDAADE(DAATransDistributionCustExposureModel obj,BigDecimal value){
			obj.setUnapprovedDistEffectsAmtCV(value);
		}

		@Override
		public  BigDecimal getUnAppDistEffectsDAADE(DAATransDistributionCustExposureModel obj){
			return obj.getUnAppDistEffectAmt();
		}
		
		@Override
		public void setUnAppDistEffectsDAADE(DAATransDistributionCustExposureModel obj,BigDecimal value){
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

