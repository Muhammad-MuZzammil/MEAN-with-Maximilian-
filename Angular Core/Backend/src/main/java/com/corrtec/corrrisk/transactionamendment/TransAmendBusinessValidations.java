package com.corrtec.corrrisk.transactionamendment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.CommonBusinessValidations;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.distamend.DistributionAmendRepository;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.common.DistInfoDto;
import java.util.List;

@Component
public class TransAmendBusinessValidations extends CommonBusinessValidations {

	@Autowired
	private StatusModePolicyService statusModePolicyService;
	private DistributionRepository distributionRepository;
	private TransactionAmendmentRepository transactionAmendmentRepository;
	private DistributionAmendRepository distAmendRepository;
	private SysParamsService sysParamsService;
	private TransactionRepository transRepo;
	
	@Autowired
	public TransAmendBusinessValidations(StatusModePolicyService statusModePolicyService,
			DistributionRepository distributionRepository,
			TransactionAmendmentRepository transactionAmendmentRepository,
			DistributionAmendRepository distAmendRepository,
			SysParamsService sysParamsService, TransactionRepository transRepo) {
		this.statusModePolicyService = statusModePolicyService;
		this.distributionRepository = distributionRepository;
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.distAmendRepository = distAmendRepository;
		this.sysParamsService = sysParamsService;
		this.transRepo = transRepo;

	}

	@Override
	public boolean PerformBusinessValidations(Object modelObject) {
		return false;
	}

	// Validation for Decline actions
	public boolean vldDeclineTransAmend(DAAdealRequestModel objModel,
			TransactionAmendmentOptimizedDetailDto TransAmendOptmDetailDto, long pvlTrxAmendSysSeq) {
		
		TransactionAmendValChecksDto transAmendValCheckdto = transactionAmendmentRepository.getTAValidationChecks(pvlTrxAmendSysSeq);

		/// Release DlDistRequest //////////////
		if (transAmendValCheckdto.getisExistsReqDlDistReqInComplt() == 1) {
			// SHD_A" Comment as SMH send email to add validation (restrict decline if
			// distribution request is not completed against this )
			// this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("transaction.vldDistRequestExistOnDecline", null);
		}

		if (transAmendValCheckdto.getisExistsDlDistReq() == 1) {
			throw new CorrCustomException("transaction.vldDistRequestExistOnDecline", null);
		}
		
		// restrict the action if any Dist found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDist() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistExist", null);
		}

		// we need to put this repo method in common place
//		List<DistInfoDto> distInfoDtos = distributionRepository
//				.findAllDistInfoDtoByTrxAmdSysSeq(objModel.getLongData().get("sysSeq"));
//
//		for (DistInfoDto dist : distInfoDtos) {
//			if (statusModePolicyService.findDealStatusInStatusModePolicy(
//					EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus())) {
//				throw new CorrCustomException("transaction.vldDealActiveDistExistDecline", null);
//			}
//		}

		if (TransAmendOptmDetailDto.getIsResrvLmt() != null && TransAmendOptmDetailDto.getIsResrvLmt().equals(1))
			throw new CorrCustomException("transaction.vldDeclineLmtAlrdyRserve", null);

		if (objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Locked.getStatusId())
			throw new CorrCustomException("transaction.vldDeclineDealAlreadyLocked", null);

		return true;

	}
	public boolean vldReboundTransAmend(DAAdealRequestModel objModel, long pvlTrxAmendSysSeq)
	{
		
		TransactionAmendValChecksDto transAmendValCheckdto = transactionAmendmentRepository.getTAValidationChecks(pvlTrxAmendSysSeq);
		
		/// Release DlDistRequest //////////////
		if (transAmendValCheckdto.getisExistsReqDlDistReqInComplt() == 1) {
					//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("transaction.vldDistRequestExistOnRebound", null);
		}
				
	
		//common validation for Trans and TransAmend
		if(transAmendValCheckdto.getisExistsDlDistReq() == 1) {
			throw new CorrCustomException("transaction.vldDistRequestExistOnRebound", null);
		}
		
		// restrict the action if any Dist found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDist() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistExist", null);
		}
		
//		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxAmdSysSeq(objModel.getLongData().get("sysSeq"));
//		
//		for(DistInfoDto dist : distInfoDtos) {
//			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus()))
//				throw new CorrCustomException("transaction.vldDealActiveDistExistRebound", null);
//		
//		}
		
		// restrict the action if any Dist Amend found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDistAmend() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistAmendExist", null);
		}
		
//		List<DistInfoDto> distAmdInfoDtos = distAmendRepository.findAllDistAmendInfoDtoByTrxAmdSysSeq(objModel.getLongData().get("sysSeq"));
//		
//		for(DistInfoDto distAmd : distAmdInfoDtos) {
//			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), distAmd.getStatus()))
//				throw new CorrCustomException("transAmd.vldDealActiveDistExistRebound", null);
//		
//		}
		
		return true;
	}

	public boolean  vldReserveTransAmend(DAAdealRequestModel objModel,TransactionAmendmentOptimizedDetailDto transAmendModel) {

		if (transAmendModel.getIsResrvLmt() == 1) {
			throw new CorrCustomException("transAmd.vldDealAlreadyReserved", null);
			}
		
		
		return true;
		
	}
	
	public boolean vldApproveTransAmend(DAAdealRequestModel objModel, TransactionAmendmentOptimizedDetailDto optmTransAmndDto, long pvlTrxAmendSysSeq)
	{
		
		TransactionAmendValChecksDto transAmendValCheckdto = transactionAmendmentRepository.getTAValidationChecks(pvlTrxAmendSysSeq);
		
		/// Release DlDistRequest //////////////
		if (transAmendValCheckdto.getisExistsReqDlDistReqInComplt() == 1) {
					//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("transaction.vldDistRequestExistOnRebound", null);
		}
		
		SysParamsModel sysParam =  sysParamsService.getDetail(1);
		
		if(sysParam.getRestrictAmendApprovalIfUnAppPaymentExists() == 1)
		{
			
//			DetailScreenCountsDto isPaymentInProcessCountExist = transRepo
//					.getDetailScreenCountsTrx(optmTransAmndDto.getParentTrxSysSeq());
//
//			if (isPaymentInProcessCountExist.getInProcessPaymentCount() > 1) {
//				throw new CorrCustomException("transAmd.vldUnapprovedPaymentLinked", null);
//			}
			
			if(transAmendValCheckdto.getisExistsInProcessPayment() > 1) {
				 throw new CorrCustomException("transAmd.vldUnapprovedPaymentLinked", null);
			}
			
		}
		
		// restrict the action if any Dist found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDist() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistExist", null);
		}
		
//		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxAmdSysSeq(objModel.getLongData().get("sysSeq"));
//		
//		for(DistInfoDto dist : distInfoDtos) {
//			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus()))
//				throw new CorrCustomException("transaction.vldDealActiveDistExistRebound", null);
//		
//		}
		
		// restrict the action if any Dist Amend found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDistAmend() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistAmendExist", null);
		}
		
		
//		List<DistInfoDto> distAmdInfoDtos = distAmendRepository.findAllDistAmendInfoDtoByTrxAmdSysSeq(objModel.getLongData().get("sysSeq"));
//		
//		for(DistInfoDto distAmd : distAmdInfoDtos) {
//			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), distAmd.getStatus()))
//				throw new CorrCustomException("transAmd.vldDealActiveDistExistRebound", null);
//		
//		}
		return true;
	}

	
	public boolean  vldCancelTransAmend(long pvlTrxAmendSysSeq) {

		
		TransactionAmendValChecksDto transAmendValCheckdto = transactionAmendmentRepository.getTAValidationChecks(pvlTrxAmendSysSeq);
	
		// Validation to restrict cancelling deak if any Payment Exists
		if (transAmendValCheckdto.getisExistsInProcessPayment() == 1) {
			throw new CorrCustomException("transAmd.vldInProcessPaymentExist", null);
		}
		
		
		//restrict the action if any Dist found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDist() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistExist", null);
		}

		//restrict the action if any Dist Amend found in ActiveDeal Status
		if (transAmendValCheckdto.getIsExistsActiveStatusDistAmend() == 1) {
			throw new CorrCustomException("transAmd.vldActiveDistAmendExist", null);
		}
		
		return true;
		
	}

	public boolean  vldBookTransAmend(long pvlTrxAmendSysSeq) {

		
		TransactionAmendValChecksDto transAmendValCheckdto = transactionAmendmentRepository.getTAValidationChecks(pvlTrxAmendSysSeq);
	
		// Validation to restrict cancelling deak if any Payment Exists
		if (transAmendValCheckdto.getIsExistsPreBookedTrans() == 1) {
			throw new CorrCustomException("transAmd.vldPreBookTransExist", null);
		}
		
				
		return true;
		
	}
	

	
}
