package com.corrtec.corrrisk.partboughtammendment;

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
import com.corrtec.corrrisk.distamend.DistributionAmendRepository;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;

/**
 * @author ammar
 *
 */
@Component
public class PartBoughtAmmendmentBusinessValidations extends CommonBusinessValidations{

	public PartBoughtAmmendmentBusinessValidations()
	{
		
	}
	
	
	@Autowired
	private StatusModePolicyService statusModePolicyService;
	private DistributionRepository distributionRepository;
	private DistributionAmendRepository distAmendRepository;
	private PartBoughtAmmendmentRepository partBoughtAmmendmentRepositoryepository;
	
	@Autowired
	public PartBoughtAmmendmentBusinessValidations(StatusModePolicyService statusModePolicyService,
			DistributionRepository distributionRepository,PartBoughtAmmendmentRepository partBoughtAmmendmentRepositoryepository,
			DistributionAmendRepository distAmendRepository) {
		this.statusModePolicyService = statusModePolicyService;
		this.distributionRepository = distributionRepository;
		this.partBoughtAmmendmentRepositoryepository = partBoughtAmmendmentRepositoryepository;
		this.distAmendRepository= distAmendRepository;
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean PerformBusinessValidations(Object modelObject) {
		// TODO Auto-generated method stub
		return false;
	}
	
	public boolean vldCreditSave(PartBoughtAmmendmentModel objModel) {
		
		DetailScreenCountsDto dto = partBoughtAmmendmentRepositoryepository.getDetailScreenCountsTrxPbAmd(objModel.getBidTrxSysSeq(),0l);
		
		BigDecimal bidNetAmountCv = getNetAmountFromDetailCountDto(dto);
		
		if(objModel.getPurchaseAmount().compareTo(bidNetAmountCv) > 0)
		{
			throw new CorrCustomException("partBought.vldCrdAmountExceeds", null);
		}
	
	
		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxPbSysSeq(objModel.getBidTrxSysSeq());
		
		
		for(DistInfoDto dist : distInfoDtos) {
			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnApprovedDeals4NewDist.getStatusModePolicyCode(), dist.getStatus()))
				throw new CorrCustomException("partBought.vldCrdTransUnAppDistExists", null);
		}
		
		
		return true;
	}
	
	private BigDecimal getNetAmountFromDetailCountDto(DetailScreenCountsDto dto) {
		BigDecimal dealNetAmt = dto.getMaxTransAmountCv().subtract((dto.getPostedPaymentAmountCv())
				.add(dto.getActiveDistAmountCv()).add(dto.getInProcessPaymentAmountCv()).add(dto.getInProcessCreditDealAmountCv())	
				.add(dto.getLinkedCreditDealAmountCv()).add(dto.getBidInProcessMatSchAmountCv()));
		return dealNetAmt;
	}

	public boolean vldReboundPartBought(DAAdealRequestModel objModel)
	{
		
		if (partBoughtAmmendmentRepositoryepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
			//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
			throw new CorrCustomException("partBought.vldDistRequestExistOnRebound", null);
		}
		
		if(partBoughtAmmendmentRepositoryepository.isDlDistReqExists(objModel.getLongData().get("sysSeq"))) {
			throw new CorrCustomException("partBought.vldDistRequestExistOnRebound", null);
		}
		
		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxPbAmdSysSeq(objModel.getLongData().get("sysSeq"));
		
		for(DistInfoDto dist : distInfoDtos) {
			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus()))
				throw new CorrCustomException("partBought.vldDealActiveDistExistRebound", null);
		}
		
		List<DistInfoDto> distAmdInfoDtos = distAmendRepository.findAllDistAmendInfoDtoByTrxPbAmdSysSeq(objModel.getLongData().get("sysSeq"));
		
		for(DistInfoDto distAmd : distAmdInfoDtos) {
			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), distAmd.getStatus()))
				throw new CorrCustomException("partBoughtAmd.vldDealActiveDistExistRebound", null);
		}
		return true;
		
		
	}
	
//	public boolean vldPullbackPartBought(DAAdealRequestModel objModel,PartBoughtOptimizedDetailDto partBoughtOptmDetailDto ) {
//		
//		/// Release DlDistRequest //////////////
//		if (partBoughtAmmendmentRepositoryepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
//			//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
//			throw new CorrCustomException("partBought.vldDistRequestExistOnPullback", null);
//		}
//		
//		
//		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxPbSysSeq(objModel.getLongData().get("sysSeq"));
//		
//		for(DistInfoDto dist : distInfoDtos) {
//			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus()))
//				throw new CorrCustomException("partBought.vldDealActiveDistExistPullback", null);
//		}
//		
//		if( partBoughtOptmDetailDto.getIsResrvLmt() != null &&  partBoughtOptmDetailDto.getIsResrvLmt().equals(1))
//			throw new CorrCustomException("partBought.vldPullbckLmtAlrdyRserve", null);
//		
//		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Locked.getStatusId())
//			throw new CorrCustomException("partBought.vldPullbckDealAlreadyLocked", null);
//		
//		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.First_Approve.getStatusId())
//			throw new CorrCustomException("partBought.vldPullbckDealAlReadyFirstApprove", null);
//		
//		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.First_Decline.getStatusId())
//			throw new CorrCustomException("partBought.vldPullbckDealAlreadyFirstDecline", null);
//		
//		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Rebounded.getStatusId())
//			throw new CorrCustomException("partBought.vldPullbckDealAlreadyRebounded", null);
//		
//		return true;
//	}
	
//	public boolean vldDeclinePartBought(DAAdealRequestModel objModel,PartBoughtOptimizedDetailDto partBoughtOptmDetailDto ) {
//		
//		
//		/// Release DlDistRequest //////////////
//		if (partBoughtAmmendmentRepositoryepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
//			//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
//			throw new CorrCustomException("partBought.vldDistRequestExistOnDecline", null);
//		}
//		
//		/// Release DlDistRequest //////////////
//		if (partBoughtAmmendmentRepositoryepository.isDlDistReqExists(objModel.getLongData().get("sysSeq"))) {
//			//this.dlDistRequestService.releaseDlDistReqstWithoutChangeStatusOfDeal(objModel.getLongData().get("sysSeq"));
//			throw new CorrCustomException("partBought.vldDistRequestExistOnDecline", null);
//		}
//		
//		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxPbSysSeq(objModel.getLongData().get("sysSeq"));
//		
//		for(DistInfoDto dist : distInfoDtos) {
////			List<StatusModePolicyModel> StatusModPlcy =  ;
//			if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus()))
//				throw new CorrCustomException("partBought.vldDealActiveDistExistDecline", null);
//		}
//		
//		if( partBoughtOptmDetailDto.getIsResrvLmt() != null &&  partBoughtOptmDetailDto.getIsResrvLmt().equals(1))
//			throw new CorrCustomException("partBought.vldDeclineLmtAlrdyRserve", null);
//		
//		if(objModel.getLongData().get("lstActnStatus") == EnmSysStatus.Locked.getStatusId())
//			throw new CorrCustomException("partBought.vldDeclineDealAlreadyLocked", null);
//		
//		return true;
//	}
	
	
	
//	public boolean vldCancelPartBought(DAAdealRequestModel objModel, PartBoughtOptimizedDetailDto partBoughtOptmDetailDto ) {
//		
//		
//		
//		
//		DetailScreenCountsDto  countDto = partBoughtAmmendmentRepositoryepository.getDetailScreenCountsTrxPb(partBoughtOptmDetailDto.getSysSeq());
//		
//		if(countDto.getInProcessPaymentCount() > 0)
//		{
//			throw new CorrCustomException("partBought.vldDealInProcessPaymentExist", null);
//		}
//		
//		if(countDto.getInProcessCreditDealAmountCv().compareTo(BigDecimal.ZERO) > 0) {
//			throw new CorrCustomException("partBought.vldDealCancelCreditExist", null);
//		}
//		
//
//		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(partBoughtOptmDetailDto.getSysSeq());
//
//		for(DistInfoDto dist : distInfoDtos) {
//			
//			if(partBoughtOptmDetailDto.getIsBidDeal() != null &&  partBoughtOptmDetailDto.getIsBidDeal().equals(0) )
//			{
//				
//				if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus())) {
//					throw new CorrCustomException("partBought.vldDealActiveDistExistDecline", null);
//				}
//				
//			}else if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus())) 
//					{
//
//						throw new CorrCustomException("partBought.vldDealActiveDistExistCancel", null);
//					}
//		}
//
//
//		if (partBoughtOptmDetailDto.getLstActnStatus() == EnmSysStatus.Locked.getStatusId())
//			throw new CorrCustomException("partBought.vldCancelDealAlreadyLocked", null);
//
//		return true;
//
//	}
//
//	
//	
//	public boolean  vldReservePartBought(DAAdealRequestModel objModel,PartBoughtOptimizedDetailDto pbModel) {
//
//		if (pbModel.getIsResrvLmt() == 1) {
//			throw new CorrCustomException("partBought.vldDealAlreadyReserved", null);
//			}
//		
//		
//		return true;
//		
//	}
//	
//	
//	public boolean vldApprovePartBought(DAAdealRequestModel objModel,PartBoughtOptimizedDetailDto pbModel) {
//
//		
//		if (partBoughtAmmendmentRepositoryepository.isRequiredDlDistReqInCompltExists(objModel.getLongData().get("sysSeq"))) {
//			throw new  CorrCustomException("partBought.vldDistRequestsAreNotCompleted", null);
//		}
//		
//		if(pbModel.getBidTrxSysSeq() != null && pbModel.getIsDetached().equals(0))
//		{
//			List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
//			
//			for(DistInfoDto dist : distInfoDtos) {
//				if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.UnSubmitedCreditDeals.getStatusModePolicyCode(), dist.getStatus())) {
//					throw new CorrCustomException("partBought.VldCreditApproveImpossibleUnSubmitedDist", null);
//				}
//			}
//			
//			PartBoughtOptimizedDetailDto pbBidOpt = partBoughtAmmendmentRepositoryepository.getPartBoughtOptimizedDetail(pbModel.getBidTrxSysSeq());
//			DetailScreenCountsDto creditScreenDto = partBoughtAmmendmentRepositoryepository.getDetailScreenCountsTrxPb(objModel.getLongData().get("sysSeq"));
//			DetailScreenCountsDto BidScreenDto = partBoughtAmmendmentRepositoryepository.getDetailScreenCountsTrxPb(pbModel.getBidTrxSysSeq());
//			
//			
//			//BigDecimal remainingAmount = BidScreenDto.getMaxTransAmount();
//			BigDecimal bidNetAmt = pbBidOpt.getPurchaseAmountCv().subtract((BidScreenDto.getPostedPaymentAmountCv())
//										.add(BidScreenDto.getActiveDistAmountCv()).add(BidScreenDto.getInProcessPaymentAmountCv()).add(BidScreenDto.getInProcessCreditDealAmountCv())	
//										.add(BidScreenDto.getLinkedCreditDealAmountCv()).add(BidScreenDto.getBidInProcessMatSchAmountCv())).add(pbModel.getPurchaseAmountCv()) ;
//			
//			//System.out.println(" bid purchase amount = " + pbBidOpt.getPurchaseAmountCv() + " posted payment amt = " + BidScreenDto.getPostedPaymentAmountCv() + " active dist amt = "+ BidScreenDto.getActiveDistAmountCv() + " in process payment amt = " + BidScreenDto.getInProcessPaymentAmountCv() + " in process credit " + BidScreenDto.getInProcessCreditDealAmountCv() + " linked credit amt =" + BidScreenDto.getLinkedCreditDealAmountCv() + " maturity schedule =  " + BidScreenDto.getBidInProcessMatSchAmountCv()  );
//
//
//			BigDecimal creditNetAmt = pbModel.getPurchaseAmountCv().subtract(creditScreenDto.getCollateralAmountCv().add(creditScreenDto.getGuarantorAmountCv()).add(creditScreenDto.getPostedPaymentAmountCv())
//					.add(creditScreenDto.getActiveDistAmountCv()).add(creditScreenDto.getInProcessPaymentAmountCv()).add(creditScreenDto.getInProcessCreditDealAmountCv())	
//					.add(creditScreenDto.getLinkedCreditDealAmountCv()).add(creditScreenDto.getBidInProcessMatSchAmountCv())) ;
//			
//			//System.out.println("bid Net Amount= " + bidNetAmt + " Credit Net Amount = " +  creditNetAmt + " Compare Result = " + bidNetAmt.compareTo(creditNetAmt) );
//			if(bidNetAmt.compareTo(creditNetAmt) < 0)
//			{
//				throw new CorrCustomException("payment.VldPaymentNotPostDueToUnAppChild", null);
//			}
//			
//		}
//		
//		
//		return true;
//	}	
//	
//	
//	
//	public boolean vldPaidTrans(DAAdealRequestModel objModel) {
//		
//		PartBoughtOptimizedDetailDto PbOptmDetailDto = partBoughtAmmendmentRepositoryepository
//				.getPartBoughtOptimizedDetail(objModel.getLongData().get("sysSeq"));
//		
//		if(PbOptmDetailDto.getIsBidDeal() != null && PbOptmDetailDto.getIsBidDeal().equals(1) && PbOptmDetailDto.getBidInprocessAmountCv().compareTo(BigDecimal.ZERO) > 0 )
//		{
//			throw new CorrCustomException("transaction.vldCannotCancelOrMatureDueToCreditExists", null);
//			
//		}
//		
//
//		
//		
////		List<DistInfoDto> distInfoDtos = distributionRepository.findAllDistInfoDtoByTrxSysSeq(objModel.getLongData().get("sysSeq"));
////			
////		for(DistInfoDto dist : distInfoDtos) {
////			List<StatusModePolicyModel> StatusModPlcy =  statusModePolicyRepository.getDetailByStatusModeAndStatus(EnumStatusModePolicy.UnapprovedDeals.getStatusModePolicyCode(), dist.getStatus());
////			if(StatusModPlcy != null)
////				throw new CorrCustomException("transaction.vldDealActiveDistExistDecline", null);
////		}
//		return true;
//	}
//	
	
	

}
