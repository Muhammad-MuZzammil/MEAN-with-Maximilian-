/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.CommonBusinessValidations;
import com.corrtec.corrrisk.common.DAAdealRequestModel;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyModel;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyRepository;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.distribution.DistributionRepository;;

/**
 * Class for performing TRANSACTION RELATED data validations. It extends CommonBusinessValidations common class.
 * Any extended functionality needs to be added (in a new method) or should be overridden.
 * @author Asad Sheikh
 * @see com.corrtec.corrrisk.common.CommonBusinessValidations
 */
@Component
public class TransBusinessValidations extends CommonBusinessValidations{

	/**
	 * 
	 */
	@Autowired
	private StatusModePolicyService statusModePolicyService;
	private DistributionRepository distributionRepository;
	private TransactionRepository transRepository;
	
	@Autowired
	public TransBusinessValidations(StatusModePolicyService statusModePolicyService,
			DistributionRepository distributionRepository,TransactionRepository transRepository) {
		this.statusModePolicyService = statusModePolicyService;
		this.distributionRepository = distributionRepository;
		this.transRepository = transRepository;
		// TODO Auto-generated constructor stub
	}
	

	@Override
	public boolean PerformBusinessValidations(Object modelObject) {
		// TODO Auto-generated method stub
		return true;
	}
	
	
	
	public boolean vldReboundTrans(DAAdealRequestModel objModel)
	{
		/// Release DlDistRequest //////////////
		if (transRepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
					//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("transaction.vldDistRequestExistOnRebound", null);
		}
				
		if(transRepository.isDlDistReqExists(objModel.getLongData().get("sysSeq"))) {
			throw new CorrCustomException("transaction.vldDistRequestExistOnDecline", null);
		}
		
		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
		
		for(DistInfoDto dist : distInfoDtos) {
			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus()))
				throw new CorrCustomException("transaction.vldDealActiveDistExistRebound", null);
		
		}
		
		return true;
	}
	
	public boolean vldCreditSave(TransactionModel objModel) {
		
		DetailScreenCountsDto dto = transRepository.getDetailScreenCountsTrx(objModel.getBidTrxSysSeq());
		
		BigDecimal bidNetAmountCv = getNetAmountFromDetailCountDto(dto);
		
		if(objModel.getMaxTrxAmountCv().compareTo(bidNetAmountCv) > 0)
		{
			throw new CorrCustomException("transaction.vldCrdAmountExceeds", null);
		}
		
		
		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getBidTrxSysSeq());
		
		
		for(DistInfoDto dist : distInfoDtos) {
			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnApprovedDeals4NewDist.getStatusModePolicyCode(), dist.getStatus()))
				throw new CorrCustomException("transaction.vldCrdTransUnAppDistExists", null);
		}
		
		
		return true;
	}
	
	public boolean vldPullbackTrans(DAAdealRequestModel objModel,TransactionOptimizedDetailDto TransOptmDetailDto ) {
		
		/// Release DlDistRequest //////////////
		if (transRepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
			//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("transaction.vldDistRequestExistOnPullback", null);
		}
		
		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
		
		
		for(DistInfoDto dist : distInfoDtos) {
			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus()))
				throw new CorrCustomException("transaction.vldDealActiveDistExistPullback", null);
		}
	
		if( TransOptmDetailDto.getIsResrvLmt() != null &&  TransOptmDetailDto.getIsResrvLmt().equals(1))
			throw new CorrCustomException("transaction.vldPullbckLmtAlrdyRserve", null);
		
		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Locked.getStatusId())
			throw new CorrCustomException("transaction.vldPullbckDealAlreadyLocked", null);
		
		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.First_Approve.getStatusId())
			throw new CorrCustomException("transaction.vldPullbckDealAlReadyFirstApprove", null);
		
		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.First_Decline.getStatusId())
			throw new CorrCustomException("transaction.vldPullbckDealAlreadyFirstDecline", null);
		
		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Rebounded.getStatusId())
			throw new CorrCustomException("transaction.vldPullbckDealAlreadyRebounded", null);
		return true;
		
	}
	
	public boolean vldDeclineTrans(DAAdealRequestModel objModel, TransactionOptimizedDetailDto TransOptmDetailDto ) {
		
		/// Release DlDistRequest //////////////
		if (transRepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
			//SHD_A"  Comment as SMH send email to add validation (restrict decline if distribution request is not completed against this )
			//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("transaction.vldDistRequestExistOnDecline", null);
		}
		
		if(transRepository.isDlDistReqExists(objModel.getLongData().get("sysSeq"))) {
			throw new CorrCustomException("transaction.vldDistRequestExistOnDecline", null);
		}

		
		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
			
		for(DistInfoDto dist : distInfoDtos) {
			if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus())) {
				throw new CorrCustomException("transaction.vldDealActiveDistExistDecline", null);
			}
		}
	
		if( TransOptmDetailDto.getIsResrvLmt() != null &&  TransOptmDetailDto.getIsResrvLmt().equals(1))
			throw new CorrCustomException("transaction.vldDeclineLmtAlrdyRserve", null);
		
		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Locked.getStatusId())
			throw new CorrCustomException("transaction.vldDeclineDealAlreadyLocked", null);
		
		return true;
		
	
	}
	
	public boolean vldCancelTrans(DAAdealRequestModel objModel, TransactionOptimizedDetailDto TransOptmDetailDto ) {
		
		DetailScreenCountsDto  countDto = transRepository.getDetailScreenCountsTrx(TransOptmDetailDto.getSysSeq());
		
		if(countDto.getInProcessPaymentCount() > 0)
		{
			throw new CorrCustomException("transaction.vldDealInProcessPaymentExist", null);
		}
		
		if(countDto.getInProcessCreditDealAmountCv().compareTo(BigDecimal.ZERO) > 0) {
			throw new CorrCustomException("transaction.vldDealCancelCreditExist", null);
		}
		

		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(TransOptmDetailDto.getSysSeq());

		for(DistInfoDto dist : distInfoDtos) {
			
			if(TransOptmDetailDto.getIsBidDeal() != null &&  TransOptmDetailDto.getIsBidDeal().equals(0) )
			{
				
				if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus())) {
					System.out.println("call for nor reservation required ActiveDeals");
					throw new CorrCustomException("transaction.vldDealActiveDistExistCancel", null);
				}
				
			}else if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus())) 
					{
						System.out.println("call for nor reservation reguired UnapprovedDeals");
						throw new CorrCustomException("transaction.vldDealActiveDistExistCancel", null);
					}
		}

		if (TransOptmDetailDto.getLstActnStatus() == EnmSysStatus.Locked.getStatusId())
			throw new CorrCustomException("transaction.vldCancelDealAlreadyLocked", null);

		return true;

	}
	
	
	public boolean  vldReserveTrans(DAAdealRequestModel objModel,TransactionOptimizedDetailDto transModel) {

		if (transModel.getIsResrvLmt() == 1) {
			throw new CorrCustomException("transaction.vldDealAlreadyReserved", null);
			}
		
		
		return true;
		
	}
	
	public boolean vldApproveTrans(DAAdealRequestModel objModel,TransactionOptimizedDetailDto transOptzdModel) {

		
		if (transRepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
			throw new  CorrCustomException("transaction.vldDistRequestsAreNotCompleted", null);
		}
		
		if(transOptzdModel.getBidTrxSysSeq() != null && transOptzdModel.getIsDetached().equals(0))
		{
			List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
			
			for(DistInfoDto dist : distInfoDtos) {
				if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnSubmitedCreditDeals.getStatusModePolicyCode(), dist.getStatus())) {
					throw new CorrCustomException("transaction.VldCreditApproveImpossibleUnSubmitedDist", null);
				}
			}
			
			DetailScreenCountsDto creditScreenDto = transRepository.getDetailScreenCountsTrx(objModel.getLongData().get("sysSeq"));
			DetailScreenCountsDto BidScreenDto = transRepository.getDetailScreenCountsTrx(transOptzdModel.getBidTrxSysSeq());
			
			
			//BigDecimal remainingAmount = BidScreenDto.getMaxTransAmount();
			BigDecimal bidNetAmt = BidScreenDto.getMaxTransAmount().subtract(BidScreenDto.getCollateralAmountCv().add(BidScreenDto.getGuarantorAmountCv()).add(BidScreenDto.getPostedPaymentAmountCv())
										.add(BidScreenDto.getActiveDistAmountCv()).add(BidScreenDto.getInProcessPaymentAmountCv()).add(BidScreenDto.getInProcessCreditDealAmountCv())	
										.add(BidScreenDto.getLinkedCreditDealAmountCv()).add(BidScreenDto.getBidInProcessMatSchAmountCv())).add(transOptzdModel.getBalAmountCv()) ;


			BigDecimal creditNetAmt = creditScreenDto.getBalanceAmountCv().subtract(creditScreenDto.getCollateralAmountCv().add(creditScreenDto.getGuarantorAmountCv()).add(creditScreenDto.getPostedPaymentAmountCv())
					.add(creditScreenDto.getActiveDistAmountCv()).add(creditScreenDto.getInProcessPaymentAmountCv()).add(creditScreenDto.getInProcessCreditDealAmountCv())	
					.add(creditScreenDto.getLinkedCreditDealAmountCv()).add(creditScreenDto.getBidInProcessMatSchAmountCv())) ;
			
			
			if(bidNetAmt.compareTo(creditNetAmt) < 0)
			{
				throw new CorrCustomException("payment.VldPaymentNotPostDueToUnAppChild", null);
			}
			
			
			
		}
		
		
		return true;
	}	
	
	
	public boolean vldPaidTrans(DAAdealRequestModel objModel) {
		
		TransactionOptimizedDetailDto TransOptmDetailDto = transRepository
				.getTransOptimizedDetail(objModel.getLongData().get("sysSeq"));
		
		if(TransOptmDetailDto.getIsBidDeal() != null && TransOptmDetailDto.getIsBidDeal().equals(1) && TransOptmDetailDto.getBidInprocessAmountCv().compareTo(BigDecimal.ZERO) > 0 )
		{
			throw new CorrCustomException("transaction.vldCannotCancelOrMatureDueToCreditExists", null);
			
		}
		

		
		
//		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
//			
//		for(DistInfoDto dist : distInfoDtos) {
//			List<StatusModePolicyModel> StatusModPlcy =  statusModePolicyRepository.getDetailByStatusModeAndStatus(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus());
//			if(StatusModPlcy != null)
//				throw new CorrCustomException("transaction.vldDealActiveDistExistDecline", null);
//		}
		return true;
	}
	
	public BigDecimal getNetAmountFromDetailCountDto(DetailScreenCountsDto dto)
	{
		BigDecimal dealNetAmt = dto.getMaxTransAmount().subtract(dto.getCollateralAmountCv().add(dto.getGuarantorAmountCv()).add(dto.getPostedPaymentAmountCv())
				.add(dto.getActiveDistAmountCv()).add(dto.getInProcessPaymentAmountCv()).add(dto.getInProcessCreditDealAmountCv())	
				.add(dto.getLinkedCreditDealAmountCv()).add(dto.getBidInProcessMatSchAmountCv()));
		
		return  dealNetAmt;
	}
	
}


