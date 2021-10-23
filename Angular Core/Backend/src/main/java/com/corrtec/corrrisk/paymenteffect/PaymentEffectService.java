package com.corrtec.corrrisk.paymenteffect;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.math.*;

import org.bouncycastle.math.ec.ScaleXPointMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.constants.ConstSysStatus;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.distamend.DistributionAmendOptimizedDetailDto;
import com.corrtec.corrrisk.distamend.DistributionAmendService;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.distribution.DistributionService;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleModel;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleService;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.PartBoughtDetailDto;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtMsgTokenDto;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentOptimizedDetailDto;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentService;
import com.corrtec.corrrisk.payment.PaymentModel;
import com.corrtec.corrrisk.payment.PaymentRepository;
import com.corrtec.corrrisk.payment.PaymentService;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransCollateralRepository;
import com.corrtec.corrrisk.transaction.TransCollateralService;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransGuarantorRepository;
import com.corrtec.corrrisk.transaction.TransGuarantorService;
import com.corrtec.corrrisk.transaction.TransactionDetailDto;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.springbatch.processes.paymentreceive.PaymentReceiveConfiguration;

@Service
public class PaymentEffectService extends BaseService<PaymentEffectModel> {

	private TransGuarantorRepository transGuarantorRepository;
	private TransCollateralRepository transCollateralRepository;
	private DistributionRepository distRepository;
	private PartBoughtRepository partBoughtRepository;
	private TransactionRepository transactionRepository;
	private PaymentService paymentService;
	private PaymentEffectRepository paymentEffectRepository;
	private PaymentEffectMapper paymentEffectMapper;
	private TransactionService transactionService;
	private PartBoughtService partBoughtService;
	private DistributionService distributionService;
	private TransGuarantorService guarantorService;
	private TransCollateralService collateralService;
	private MaturityScheduleService maturityScheduleService;
	private StatusModePolicyService statusModePolicyService;
	private DistributionAmendService distributionAmendmentService;
	private TransactionAmendmentService transactionAmendmentService;
	private PartBoughtAmmendmentService partBoughtAmmendmentService;
	
	private MessageService messageService;
	private TransLogService dealLogger;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public PaymentEffectService(TransGuarantorRepository transGuarantorRepository,
			TransCollateralRepository transCollateralRepository, DistributionRepository distRepository,
			PartBoughtRepository partBoughtRepository, TransactionRepository transactionRepository,
			PaymentService paymentService, PaymentEffectRepository paymentEffectRepository,
			PaymentEffectMapper paymentEffectMapper, TransactionService transactionService,
			PartBoughtService partBoughtService, DistributionService distributionService,
			TransGuarantorService guarantorService, MaturityScheduleService maturityScheduleService,
			TransCollateralService collateralService, TransLogService dealLogger,
			DistributionAmendService distributionAmendmentService, StatusModePolicyService statusModePolicyService,
			PartBoughtAmmendmentService partBoughtAmmendmentService,
			TransactionAmendmentService transactionAmendmentService,
			MessageService messageService) {
		super();
		this.transGuarantorRepository = transGuarantorRepository;
		this.transCollateralRepository = transCollateralRepository;
		this.distRepository = distRepository;
		this.partBoughtRepository = partBoughtRepository;
		this.transactionRepository = transactionRepository;
		this.paymentService = paymentService;
		this.paymentEffectRepository = paymentEffectRepository;
		this.transactionService = transactionService;
		this.partBoughtService = partBoughtService;
		this.distributionService = distributionService;
		this.paymentEffectMapper = paymentEffectMapper;
		this.guarantorService = guarantorService;
		this.collateralService = collateralService;
		this.maturityScheduleService = maturityScheduleService;
		this.dealLogger = dealLogger;
		this.distributionAmendmentService = distributionAmendmentService;
		this.statusModePolicyService = statusModePolicyService;
		this.transactionAmendmentService = transactionAmendmentService;
		this.partBoughtAmmendmentService = partBoughtAmmendmentService;
		
		this.messageService=messageService;
	}

	public List<PaymentEffectModel> getPaymentEffectDtos(Long id) {

		List<PaymentEffectDto> dtos = getPaymentEffect(id);
		return paymentEffectMapper.PaymentEffectDtosToPaymentEffectModels(dtos);
	}

	public List<PaymentEffectDto> getPaymentEffect(Long id) {
		System.out.println("inside getPaymentEffect");
		PaymentModel pm = paymentService.getDetailById(id);
		System.out.println("inside getPaymentEffect");
		if (pm.getStatus() == EnmSysStatus.Entered.getStatusId()
				|| pm.getStatus() == EnmSysStatus.Modified.getStatusId()
				|| pm.getStatus() == EnmSysStatus.Verified.getStatusId()) {
			double pmtPercnt = 1d;

			if (pm.getDealTypeSysSeq().equals(EnumDealType.T.getDealTypeSysSeq())) {
				List<PaymentEffectDto> allDto = transactionRepository.getPaymentEffectDtoFromtrans(id,
						pm.getTrxSysSeq(), pmtPercnt);
				pmtPercnt = allDto.get(0).getPaymentAmt().doubleValue()
						/ allDto.get(0).getDealBalanceAmt().doubleValue();
				allDto.addAll(transGuarantorRepository.getPaymentEffectDtoFromGuars(id, pm.getTrxSysSeq(), pmtPercnt));
				allDto.addAll(transCollateralRepository.getPaymentEffectDtoFromColls(id, pm.getTrxSysSeq(), pmtPercnt));
				allDto.addAll(distRepository.getPaymentEffectDtoFromDists(id, pm.getTrxSysSeq(), pmtPercnt));
				return allDto;
			} else {
				List<PaymentEffectDto> allDto = partBoughtRepository.getPaymentEffectDtoFromPartBought(id,
						pm.getPartBoughtSysSeq(), pmtPercnt);
				pmtPercnt = allDto.get(0).getPaymentAmt().doubleValue()
						/ allDto.get(0).getDealBalanceAmt().doubleValue();
				allDto.addAll(distRepository.getPaymentEffectDtoFromDists(id, pm.getPartBoughtSysSeq(), pmtPercnt));
				return allDto;
			}
		} else {
			return paymentEffectRepository.getSavedPaymentEffect(id);
		}

	}

	@SuppressWarnings("deprecation")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public EnmPrivType approveAndPost(Long paymentSysSeq, List<PaymentEffectModel> payEffectModel,
			PaymentModel pvoPymntModel, MaturityScheduleModel pvoMatModel, Boolean pvbIsOverriden,boolean pvbIsCallFromBatch,boolean pvbIscallFromPaid) {

		EnmPrivType privType = EnmPrivType.NONE;
		PaymentModel pymntModel = pvoPymntModel;

		if (pvoMatModel == null) {
			//System.out.println(" paymentService.getDetailById for payment sysseq = " +  paymentSysSeq);
			pymntModel = paymentService.getDetailById(paymentSysSeq);
		}
		//System.out.println("Before Vld");
		vldPaymentApproveAndPost(pymntModel, pvbIsOverriden);

		
		PaymentModel paymentModel = pymntModel;
		
		if(pvbIsCallFromBatch)
		{
			privType = EnmPrivType.APPROVE_AND_POST;
		}
		else
		{
			privType = checkPrivilleges(paymentModel, payEffectModel, false,pvbIsCallFromBatch);
		}
		
		if (privType == EnmPrivType.NONE)
			return privType;
		
		List<PaymentEffectModel> temp2 = payEffectModel.stream()
				.filter(t -> (t.getDealTypeSysSeq() == EnumDealType.T.getDealTypeSysSeq()
						|| t.getDealTypeSysSeq() == EnumDealType.PB.getDealTypeSysSeq()))
				.collect(Collectors.toList());

		BigDecimal dealBalAmount = BigDecimal.ZERO;
		int versionNo = -1;
		long leSysSeq = -1L;
		TransactionDetailDto trxDto;
		PartBoughtDetailDto pbDto;
		if (temp2.get(0).getDealTypeSysSeq() == EnumDealType.T.getDealTypeSysSeq()) {
			trxDto = transactionService.getTransAmountDtoFromTransaction(temp2.get(0).getDealSysSeq());
			dealBalAmount = trxDto.getBalAmount();
			versionNo = trxDto.getVersionNo();
			leSysSeq = trxDto.getLeSysSeq();

		} else if (temp2.get(0).getDealTypeSysSeq() == EnumDealType.PB.getDealTypeSysSeq()) {
			pbDto = partBoughtService.getPBAmountFromPartBought(temp2.get(0).getDealSysSeq());
			dealBalAmount = pbDto.getBalAmount();
			versionNo = pbDto.getVersionNo();
			leSysSeq = pbDto.getLeSysSeq();
		}

		final int parentVersionNo = versionNo;
		final long parentLeSysSeq = leSysSeq;

		payEffectModel = (List<PaymentEffectModel>) paymentEffectRepository.saveAll(payEffectModel);

		if (privType == EnmPrivType.APPROVE) {
			paymentModel.setStatus(EnmSysStatus.Verified.getStatusId());
			// System.out.println("going to update payment");
			paymentService.paymentPosted(paymentSysSeq, paymentModel);
			Long maturitySysSeq = paymentModel.getMaturitySysSeq();
			
				
			
			if ((!(maturitySysSeq == null) && pvoMatModel != null)) {
				if(pvbIsCallFromBatch) {
					maturityScheduleService.updateStatus(pvoMatModel.getSysSeq(), pvoMatModel.getVersionNo(),
							EnmSysTask.RECIEVE_PAYMENT, EnmSysStatus.InProcessDU,pvbIsCallFromBatch);
				}
				else {
					maturityScheduleService.updateStatus(pvoMatModel.getSysSeq(), pvoMatModel.getVersionNo(),
						EnmSysTask.RECIEVE_PAYMENT, EnmSysStatus.InProcessDU);
				}
			}

			if(pvbIsCallFromBatch)
			{
				dealLogger.addSystemLog(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.VERIFY, EnmSysStatus.Verified,
						paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq()
								? paymentModel.getTrxSysSeq()
								: paymentModel.getPartBoughtSysSeq(),
						ConstDealType.PP);
			}
			
			else
			{
				dealLogger.add(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.VERIFY, EnmSysStatus.Verified,
					paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq()
							? paymentModel.getTrxSysSeq()
							: paymentModel.getPartBoughtSysSeq(),
					ConstDealType.PP);
			}
			return privType;
		}

		List<PaymentEffectModel> sortedList = payEffectModel.stream()
				.sorted(Comparator.comparingLong(PaymentEffectModel::getDealSysSeq).reversed())
				.collect(Collectors.toList());

		DAAdealRequestModel dealActionReqModel = new DAAdealRequestModel();

		BigDecimal paymentPercent = (paymentModel.getPaymentAmt().divide(dealBalAmount, 5, RoundingMode.CEILING));
		Map<String, Long> longData = new HashMap<>();
		Map<String, Integer> intData = new HashMap<>();
		Map<String, BigDecimal> bigData = new HashMap<>();
		//A trick to skip the local variable must be final error
		boolean[] isZeroBalance= {false}; 
		sortedList.forEach(t -> {
			// Mitigation is blocked with transaction BlockedLimit/UnBlockLimit wF;

			switch (t.getDealTypeSysSeq().intValue()) {
			case ConstDealType.T:
				// TransactionModel transactionModel =
				// transactionService.getDetail(t.getDealSysSeq());

				TransactionOptimizedDetailDto objTransDto = transactionService
						.getTransOptimizedDetail(t.getDealSysSeq());

				paymentModel.setDealBalanceAmt(objTransDto.getBalAmount());
				paymentModel.setDealBalanceAmtCV(objTransDto.getBalAmountCv());

				transactionService.applyPaymentEffect(objTransDto.getSysSeq(), EnumDealType.T,
						objTransDto.getLeSysSeq(), objTransDto.getVersionNo(), objTransDto.getLstActnStatus(),
						paymentModel.getPaymentAmt(), paymentModel.getPaymentAmtCV(), /* callFromPayment */1,
						/* CallFromMature */ 0);
				if (t.getAfterPaymentExpAmtCV().compareTo(new BigDecimal(0.00)) == 0 && pvbIscallFromPaid == false) {

					paid(objTransDto.getSysSeq(), EnumDealType.T, objTransDto.getLeSysSeq(),
							objTransDto.getVersionNo(),pvbIsCallFromBatch);
				}
				else
					if (t.getAfterPaymentExpAmtCV().compareTo(new BigDecimal(0.00)) == 0 && pvbIscallFromPaid == true) 
						isZeroBalance[0] =	true;
					


				break;
			case ConstDealType.G:

				TransGuarantorModel guarantorModel = guarantorService.getDetail(t.getParentDealSysSeq(),
						t.getParentDealSysSeq());
				paymentModel.setDealBalanceAmt(guarantorModel.getEffGuarAmount());
				paymentModel.setDealBalanceAmtCV(guarantorModel.getEffGuarAmountCv());
				longData.clear();
				intData.clear();
				bigData.clear();
				bigData.put("reduceByAmt", t.getReduceByAmt());
				bigData.put("reduceByAmtCV", t.getReduceByAmtCV());
				longData.put("sysSeq", guarantorModel.getTrxGuarSysSeq());
				longData.put("trxSysSeq", guarantorModel.getPrntTransactionSysSeq());
				longData.put("leSysSeq", parentLeSysSeq);
				longData.put("lstActnStatus", 590L);

				dealActionReqModel.setLongData(longData);
				dealActionReqModel.setIntData(intData);
				dealActionReqModel.setBigDecimalData(bigData);
				guarantorService.applyPaymentEffect(dealActionReqModel, guarantorModel);

				break;
			case ConstDealType.C:
				TransCollateralModel collateralModel = collateralService.getDetail(t.getParentDealSysSeq(),
						t.getDealSysSeq());
				paymentModel.setDealBalanceAmt(collateralModel.getEffCltrlAmount());
				paymentModel.setDealBalanceAmtCV(collateralModel.getEffCltrlAmountCv());
				longData.clear();
				intData.clear();
				bigData.clear();
				bigData.put("reduceByAmt", t.getReduceByAmt());
				bigData.put("reduceByAmtCV", t.getReduceByAmtCV());
				longData.put("sysSeq", collateralModel.getTrxCollSysSeq());
				longData.put("trxSysSeq", t.getParentDealSysSeq());
				longData.put("leSysSeq", parentLeSysSeq);
				longData.put("lstActnStatus", 590L);
				dealActionReqModel.setLongData(longData);
				dealActionReqModel.setIntData(intData);
				dealActionReqModel.setBigDecimalData(bigData);
				collateralService.applyPaymentEffect(dealActionReqModel, collateralModel);

				break;
			case ConstDealType.PB:
				PartBoughtModel partBoughtModel = partBoughtService.getDetail(t.getDealSysSeq());
				paymentModel.setDealBalanceAmt(partBoughtModel.getBalAmount());
				paymentModel.setDealBalanceAmtCV(partBoughtModel.getBalAmountCv());
				longData.clear();
				intData.clear();
				bigData.clear();
				bigData.put("paymentAmt", paymentModel.getPaymentAmt());
				bigData.put("paymentAmtCV", paymentModel.getPaymentAmtCV());
				bigData.put("reduceByAmt", t.getReduceByAmt());
				bigData.put("reduceByAmtCV", t.getReduceByAmtCV());
				longData.put("sysSeq", partBoughtModel.getSysSeq());
				longData.put("dealTypeSysSeq", EnumDealType.PB.getDealTypeSysSeq());
				longData.put("leSysSeq", partBoughtModel.getLeSysSeq());
				longData.put("lstActnStatus", partBoughtModel.getLstActnStatus());
				longData.put("secStatus", partBoughtModel.getSecStatus());
				intData.put("status", partBoughtModel.getStatus());
				intData.put("versionNo", partBoughtModel.getVersionNo());
				intData.put("callFromPayment", 1);
				dealActionReqModel.setLongData(longData);
				dealActionReqModel.setIntData(intData);
				dealActionReqModel.setBigDecimalData(bigData);
				partBoughtService.applyPaymentEffect(dealActionReqModel);
				if (t.getAfterPaymentExpAmtCV().compareTo(new BigDecimal(0.00)) == 0 && pvbIscallFromPaid == false) {
					paid(partBoughtModel.getSysSeq(), EnumDealType.PB, partBoughtModel.getLeSysSeq(),
							partBoughtModel.getVersionNo(),pvbIsCallFromBatch);
				}else
					if (t.getAfterPaymentExpAmtCV().compareTo(new BigDecimal(0.00)) == 0 && pvbIscallFromPaid == true) 
						isZeroBalance[0] =	true;
						

				break;
			case ConstDealType.D:
				System.out.println("PAYMENTDIST : " + t.getDealSysSeq());

				DistributionOptimizedDetailDto bidDealOptzDto = distributionService
						.getDistOptimizedDetailBySysSeq(t.getDealSysSeq());
				distributionService.applyPaymentEffect(bidDealOptzDto.getSysSeq(), EnumDealType.D,
						bidDealOptzDto.getPrntDealSysSeq(), bidDealOptzDto.getPrntDealTypeSysSeq(),
						bidDealOptzDto.getLeSysSeq(), bidDealOptzDto.getVersionNo(), bidDealOptzDto.getLstActnStatus(),
						t.getReduceByAmt(), t.getReduceByAmtCV(), /* callFromPayment */1, /* CallFromMature */ 0);
				break;

			}

		});

		paymentModel.setStatus(EnmSysStatus.Posted.getStatusId());
		Long MtSysSeq = null;
		if (paymentModel.getMaturitySysSeq() != null) {
			MtSysSeq = paymentModel.getMaturitySysSeq();
		}

		int res = paymentService.paymentPosted(paymentSysSeq, paymentModel);
		
		
		if(pvbIsCallFromBatch)
		{
			dealLogger.addSystemLog(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.TRANS_PAYMENT_APP_POST,
					EnmSysStatus.Posted,
					paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq()
						? paymentModel.getTrxSysSeq()
						: paymentModel.getPartBoughtSysSeq(),
						ConstDealType.PP);
			
		}
		else {
		
			dealLogger.add(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.TRANS_PAYMENT_APP_POST,
					EnmSysStatus.Posted,
					paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq()
						? paymentModel.getTrxSysSeq()
						: paymentModel.getPartBoughtSysSeq(),
						ConstDealType.PP);
		}

		if (MtSysSeq != null) {

			maturityScheduleService.updateStatusForDelete(paymentModel.getMaturitySysSeq());
		}

		if(isZeroBalance[0] == true)
			return EnmPrivType.MatureAndPaid;

		return privType;
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void deleteMaturitySchedule() {
		maturityScheduleService.deleteMat(-1L);
	}

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void cancel(Long paymentSysSeq) {

		paymentService.cancel(paymentSysSeq);

	}

	public EnmPrivType checkPrivilleges(PaymentModel paymentModel, List<PaymentEffectModel> payEffectModel,
			boolean checkForDist, boolean pvbIsCallFromBatch) {
		tableID = EnmSysTable.PAYMENT;

		boolean hasDist = true;

		if (payEffectModel != null) {

			List<PaymentEffectModel> temp2 = payEffectModel.stream()
					.filter(t -> (t.getDealTypeSysSeq() == EnumDealType.D.getDealTypeSysSeq()))
					.collect(Collectors.toList());

			if (temp2.size() == 0) {
				hasDist = false;
			}
		} else {
			hasDist = false;
		}

		if (checkForDist && hasDist) {
			return EnmPrivType.INPROCESSDU;
		}

		if (paymentModel.getStatus() == EnmSysStatus.Approved.getStatusId()) {
			if (hasDist) {
				boolean hasDistPriv = checkDistPriv();
				if(pvbIsCallFromBatch)
					hasDistPriv = true;
				return hasDistPriv ? EnmPrivType.APPROVE_AND_POST : EnmPrivType.NONE;
			}
		} else {
			boolean hasDealPriv = checkDealPriv();
			if (hasDealPriv) {
				if (hasDist) {
					boolean hasDistPriv = checkDistPriv();
					if(pvbIsCallFromBatch)
						hasDistPriv = true;
					if (hasDistPriv) {
						return EnmPrivType.APPROVE_AND_POST;
					} else {
						return EnmPrivType.APPROVE;
					}
				} else {
					return EnmPrivType.APPROVE_AND_POST;
				}
			}
		}
		
		if( pvbIsCallFromBatch)
			return EnmPrivType.APPROVE_AND_POST;

		return EnmPrivType.NONE;

	}

	private boolean checkDealPriv() {

		try {

			taskID = EnmSysTask.TRANS_PAYMENT_APP_POST;
			AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	private boolean checkDistPriv() {
		try {
			taskID = EnmSysTask.DIST_PAYMENT_APP_POST;
			AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	// ------------------------------

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
	public EnmPrivType paid(Long pvlTrxSysSeq, EnumDealType pveDealType, Long pvlLeSysSeq, int pviVersionNo,boolean pvbIsCallFromBatch) {

		boolean bResult = false;
		boolean bDualAction = false;
		EnmPrivType retEnmPv = EnmPrivType.MatureAndPaid;
		// taskID = EnmSysTask.Mature_Paid;
		EnmSysStatus enmNextStatus = EnmSysStatus.Paid;

		if (pveDealType.getIntDealTypeSysSeq() == ConstDealType.T) {

			TransactionOptimizedDetailDto objTransDto = transactionService.getTransOptimizedDetail(pvlTrxSysSeq);

			if (objTransDto.getBalAmount().compareTo(new BigDecimal(0.00)) > 0) {

				PaymentModel pm = paymentService.AutoCreatePaymentForPaid(objTransDto.getSysSeq(), EnumDealType.T,
						objTransDto.getBalAmount(), objTransDto.getBalAmountCv(), objTransDto.getCcySysSeq(),
						objTransDto.getCcyRate(),pvbIsCallFromBatch);

				EnmPrivType prv = null;

				prv = distributionService.checkDistExists(pvlTrxSysSeq, pveDealType.getDealTypeSysSeq());

				if (prv != null && prv.getTaskID() == EnmPrivType.INPROCESSDU.getTaskID()) {

					paymentService.updateStatus(pm.getSysSeq(), pm.getVersionNo(), EnmSysTask.ADD,
							EnmSysStatus.Verified);
					return prv;
				}
				List<PaymentEffectModel> paymentEffectModel = paymentEffectMapper
						.PaymentEffectDtosToPaymentEffectModels((getPaymentEffect(pm.getSysSeq())));

				 retEnmPv = approveAndPost(pm.getSysSeq(), paymentEffectModel, null, null, false,pvbIsCallFromBatch, true/*,boolean pvbIscallFromPaid*/);
			}

			List<DistInfoDto> distInfoDto = distributionService.getDistByTransSysSeq(pvlTrxSysSeq);
			distributionService.callPaidActionOnDistFromPayment(distInfoDto,pvbIsCallFromBatch);
			transactionService.updateStatusToPaid(pvlTrxSysSeq, ConstSysStatus.Paid /* objTransDto.getStatus() */,
					ConstSysStatus.Paid/* objTransDto.getStatus() */, objTransDto.getLstActnStatus());
			
			if(retEnmPv == EnmPrivType.MatureAndPaid) {
				if(pvbIsCallFromBatch)
				{
					dealLogger.addSystemLog(pvlTrxSysSeq, EnmSysTable.TRANSACTION, EnmSysTask.Mature_Paid, EnmSysStatus.Paid,
							pvlTrxSysSeq,ConstDealType.T);
				}
				
				else
				{
					dealLogger.add(pvlTrxSysSeq, EnmSysTable.TRANSACTION, EnmSysTask.Mature_Paid, EnmSysStatus.Paid,
							pvlTrxSysSeq,ConstDealType.T);
				}
				System.out.println("==========Start Message Generaion==========");
				TransactionMsgTokenDto transactionMsgTokenDto = transactionRepository
						.findTrxFieldsForGenerateMsg(pvlTrxSysSeq);

				DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();
				transactionService.fillDealTokenValuesDto(dealTokenValuesDto, transactionMsgTokenDto);
				messageService.generateMessage(pvlTrxSysSeq,
						(int) EnumDealType.T.getDealTypeSysSeq(), EnmSysTask.Mature_Paid.getTaskID(),
						enmNextStatus.getStatusId(), dealTokenValuesDto);
				System.out.println("==========End Message Generaion==========");
			}
			return EnmPrivType.MatureAndPaid;

		} else if (pveDealType.getIntDealTypeSysSeq() == ConstDealType.PB) {

			PartBoughtModel pbModel = partBoughtService.getDetail3(pvlTrxSysSeq);
			PartBoughtDetailDto dto = partBoughtService.getPBAmountFromPartBought(pvlTrxSysSeq);
			if (dto.getBalAmount().compareTo(new BigDecimal(0.00)) > 0) {


				PaymentModel pm = paymentService.AutoCreatePaymentForPaid(pbModel.getSysSeq(), EnumDealType.PB,
						dto.getBalAmount(), dto.getBalAmountCv(), pbModel.getCcySysSeq(), pbModel.getCcyRate(),pvbIsCallFromBatch);
				List<PaymentEffectModel> paymentEffectModel = paymentEffectMapper
						.PaymentEffectDtosToPaymentEffectModels((getPaymentEffect(pm.getSysSeq())));
				 retEnmPv  = approveAndPost(pm.getSysSeq(), paymentEffectModel, null, null, false,pvbIsCallFromBatch, true/*,boolean pvbIscallFromPaid*/);
			}

			List<DistInfoDto> distInfoDto = distributionService.getDistByTransSysSeq(pvlTrxSysSeq);
			distributionService.callPaidActionOnDistFromPayment(distInfoDto,pvbIsCallFromBatch);
			partBoughtService.updateStatusToPaid(pbModel);
			if(retEnmPv == EnmPrivType.MatureAndPaid) {
				if(pvbIsCallFromBatch)
				{
					dealLogger.addSystemLog(pvlTrxSysSeq, EnmSysTable.PARTICIPATION, EnmSysTask.Mature_Paid, EnmSysStatus.Paid,
							pvlTrxSysSeq,ConstDealType.PB);
				}
				
				else
				{
					dealLogger.add(pvlTrxSysSeq, EnmSysTable.PARTICIPATION, EnmSysTask.Mature_Paid, EnmSysStatus.Paid,
							pvlTrxSysSeq,ConstDealType.PB);
				}
				System.out.println("==========Start Message Generaion==========");

				// create and fill DealTokenValuesDto

				// PartBoughtModel PBModel2 = getDetail2(objModel.getLongData().get("sysSeq"));
				PartBoughtMsgTokenDto pbMsgTokenDto = partBoughtRepository
						.findPbFieldsForGenerateMsg(pvlTrxSysSeq);
				DealTokenValuesDto dealTokenValuesDto = new DealTokenValuesDto();

				partBoughtService.fillDealTokenValuesDto(dealTokenValuesDto, pbMsgTokenDto);
				messageService.generateMessage(pvlTrxSysSeq,
						(int) EnumDealType.PB.getDealTypeSysSeq(), EnmSysTask.Mature_Paid.getTaskID(),
						enmNextStatus.getStatusId(), dealTokenValuesDto);
				System.out.println("==========End Message Generaion==========");
			}
			return EnmPrivType.MatureAndPaid;
		}

		return EnmPrivType.APPROVE_AND_POST;

	}

	private void vldPaymentApproveAndPost(PaymentModel pymntModel, Boolean isOverriden) {

		List<Integer> unApprovedStatusList = statusModePolicyService
				.getStatusModelPolicyList(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode());

		List<DistributionAmendOptimizedDetailDto> optimizedDistAmends = null;
		List<TransactionAmendmentOptimizedDetailDto> optimizedTransAmends = null;
		List<PartBoughtAmmendmentOptimizedDetailDto> optimizedPartBoughtAmends = null;
		DetailScreenCountsDto dto = null;
		
		if (pymntModel.getDealTypeSysSeq().equals(EnumDealType.T.getDealTypeSysSeq())) {
			dto = transactionService.getDetailScreenCountsTrx(pymntModel.getTrxSysSeq());
//			optimizedDists = distributionService.getDistOptimizedDetailByTrxSysSeqAndStatusList(pymntModel.getTrxSysSeq(), unApprovedStatusList);
			optimizedDistAmends = distributionAmendmentService.getDistAmendOptimizedDetailByTrxSysSeqAndStatusList(
					pymntModel.getTrxSysSeq(), unApprovedStatusList);
			
			optimizedTransAmends = transactionAmendmentService.getTransAmdOptimizedDetailByTrxSysSeqAndStatusList(
					pymntModel.getTrxSysSeq(), unApprovedStatusList);
			
		} else if (pymntModel.getDealTypeSysSeq().equals(EnumDealType.PB.getDealTypeSysSeq())) {
			dto = partBoughtService.getDetailScreenCountsTrxPb(pymntModel.getPartBoughtSysSeq());
//			optimizedDists = distributionService.getDistOptimizedDetailByTrxSysSeqAndStatusList(pymntModel.getPartBoughtSysSeq(), unApprovedStatusList);
			optimizedDistAmends = distributionAmendmentService.getDistAmendOptimizedDetailByTrxPbSysSeqAndStatusList(
					pymntModel.getPartBoughtSysSeq(), unApprovedStatusList);
			optimizedPartBoughtAmends = partBoughtAmmendmentService.getPartBoughtAmdOptimizedDetailByPbSysSeqAndStatusList(pymntModel.getPartBoughtSysSeq(),unApprovedStatusList);
		}
		System.out.println("crashed before  optimizedDistAmends");
		if ( optimizedDistAmends != null &&  optimizedDistAmends.size() > 0 && !isOverriden) {
			Long errorCode = 10L;
			throw new CorrCustomException("payment.VldPaymentNotPostDueToUnAppChild", null, errorCode);
		}
		System.out.println("crashed before  optimizedTransAmends");
		if (optimizedTransAmends != null && optimizedTransAmends.size() > 0) {
			throw new CorrCustomException("payment.VldPaymentNotPostDueToUnAppAmend", null);
		}
		if (optimizedPartBoughtAmends != null && optimizedPartBoughtAmends.size() > 0) {
			throw new CorrCustomException("payment.VldPaymentNotPostDueToUnAppAmend", null);
		}
		
		BigDecimal remainingAmount = dto.getMaxTransAmount();
		BigDecimal subractAmount = BigDecimal.ZERO.add(dto.getCollateralAmountCv());
		subractAmount = subractAmount.add(dto.getGuarantorAmountCv());
		subractAmount = subractAmount.add(dto.getPostedPaymentAmountCv());
		subractAmount = subractAmount.add(dto.getActiveDistAmountCv());
		subractAmount = subractAmount.add(dto.getInProcessPaymentAmountCv());
		subractAmount = subractAmount.add(dto.getInProcessCreditDealAmountCv());
		subractAmount = subractAmount.add(dto.getLinkedCreditDealAmountCv());
		subractAmount = subractAmount.add(dto.getBidInProcessMatSchAmountCv());
//		subractAmount = subractAmount.add(dto.getLinkedCreditDealAmountCv());
		remainingAmount = remainingAmount.subtract(subractAmount);

		if (remainingAmount.compareTo(BigDecimal.ZERO) < 0) {

			throw new CorrCustomException("payment.VldPaymentNotPostDueToUnAppChild", null);
		}

	}

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
	public EnmPrivType recivePayment(MaturityScheduleModel model,boolean pvbIsCallFromBatch) {

		PaymentModel retModel = createPayment(model,pvbIsCallFromBatch);
		System.out.println("payment created for " + model.getSysSeq() + " and payment sysseq = " + retModel);
		PaymentModel bymatu = paymentService.getDetailByMatSysSeq( model.getSysSeq() );
		System.out.println("paymentby get detail by matsysseq and payment sysseq = " + bymatu.getSysSeq());
		//System.out.println("payment with sysseq = "+ retModel.getSysSeq());
		List<PaymentEffectModel> paymentEffectDtos = this.getPaymentEffectDtos(retModel.getSysSeq());
		System.out.println("payment effect found");
		EnmPrivType prv = null;

		prv = distributionService.checkDistExists(
				model.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? model.getTrxSysSeq()
						: model.getPartBoughtSysSeq(),
				model.getDealTypeSysSeq());


			if (prv == null)
					prv = this.checkPrivilleges(retModel, paymentEffectDtos, true,pvbIsCallFromBatch);
		
		System.out.println("after cehcek dist and check priviledge");

		if (prv.getTaskID() == EnmPrivType.INPROCESSDU.getTaskID()) 
		{
			
			maturityScheduleService.updateStatus(model.getSysSeq(), model.getVersionNo(), EnmSysTask.ADD,
					EnmSysStatus.InProcessDU,pvbIsCallFromBatch);
			
			paymentService.updateStatus(retModel.getSysSeq(), retModel.getVersionNo(), EnmSysTask.RECIEVE_PAYMENT,
					EnmSysStatus.Verified,pvbIsCallFromBatch);
			return EnmPrivType.INPROCESSDU;

		} 
		else 
			if (prv.getTaskID() != EnmPrivType.NONE.getTaskID() || pvbIsCallFromBatch ) 
			{
				System.out.println("calling approve and post");
				prv = this.approveAndPost(retModel.getSysSeq(), paymentEffectDtos, retModel, model, false,pvbIsCallFromBatch, false/*,boolean pvbIscallFromPaid*/);

				if (prv.getTaskID() == EnmPrivType.APPROVE_AND_POST.getTaskID()) {
					maturityScheduleService.updateStatus(retModel.getMaturitySysSeq(), retModel.getVersionNo(),
							EnmSysTask.RECIEVE_PAYMENT, EnmSysStatus.Posted,pvbIsCallFromBatch);
					return EnmPrivType.APPROVE_AND_POST;

				}
			} 
			else 
				{
					maturityScheduleService.updateStatus(model.getSysSeq(), model.getVersionNo(), EnmSysTask.ADD,
						EnmSysStatus.InProcessAU,pvbIsCallFromBatch);
				return EnmPrivType.InProcessAU;
				// message = messageSource.getMessage("maturity.paymentRecieve", null, locale);
				}

		return EnmPrivType.InProcessAU;
	}

	private PaymentModel createPayment(MaturityScheduleModel model,boolean pvbIsCallFromBatch) {
		PaymentModel retModel;
		
		retModel = paymentService.getPaymentFromMaturity(model);
		//System.out.println("received payment model");
		retModel = (PaymentModel) paymentService.add(retModel, false,pvbIsCallFromBatch);
		//System.out.println("payment added sucessfully");
		return retModel;
	}
	
	
	public int updatePaymentEffectByTrxSysSeqCcyRevalProcess(Long trxSysSeq , BigDecimal avgRate) {
		return paymentEffectRepository.updatePaymentEffectByTrxSysSeqCcyRevalProcess(trxSysSeq ,avgRate);
	}
	
	
	public int updatePaymentEffectByPbSysSeqCcyRevalProcess(Long partBoughtSysSeq , BigDecimal avgRate) {
		return paymentEffectRepository.updatePaymentEffectByTrxSysSeqCcyRevalProcess(partBoughtSysSeq ,avgRate);
	}
	
	

	// --------------------------

	@Override
	public long getSysSeq(PaymentEffectModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PaymentEffectModel objModel, int s) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getStatus(PaymentEffectModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getVersionNo(PaymentEffectModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVersionNo(PaymentEffectModel objModel, int v) {
		// TODO Auto-generated method stub

	}

}
