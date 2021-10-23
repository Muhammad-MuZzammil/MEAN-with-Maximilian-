/**
 * 
 */
package com.corrtec.corrrisk.distamend;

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
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyRepository;
import com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyService;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.transaction.TransactionRepository;;

/**
 * Class for performing Distribution RELATED data validations. It extends
 * CommonBusinessValidations common class. Any extended functionality needs to
 * be added (in a new method) or should be overridden.
 * 
 * @author Syed Maqsood Hafeez
 * @see com.corrtec.corrrisk.common.CommonBusinessValidations
 */
@Component
public class DistributionAmendBusinessValidations extends CommonBusinessValidations {

	/**
	 * 
	 */

	private StatusModePolicyRepository statusModePolicyRepository;
	private StatusModePolicyService statusModePolicyService;
	private DistributionAmendRepository distributionAmendRepository;
	private TransactionRepository transRepository;
	private PartBoughtRepository pbRepository;

	@Autowired
	public DistributionAmendBusinessValidations(StatusModePolicyRepository statusModePolicyRepository,
			DistributionAmendRepository distributionAmendRepository, TransactionRepository transRepository,
			PartBoughtRepository pbRepository, StatusModePolicyService statusModePolicyService) {
		this.statusModePolicyRepository = statusModePolicyRepository;
		this.distributionAmendRepository = distributionAmendRepository;
		this.transRepository = transRepository;
		this.pbRepository = pbRepository;
		this.statusModePolicyService = statusModePolicyService;
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean PerformBusinessValidations(Object modelObject) {
		// TODO Auto-generated method stub
		return true;
	}

	public boolean vldPullbackDist(DistributionAmendOptimizedDetailDto pvoOptDto) {

		if (pvoOptDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckLmtAlrdyRserve", null);

		if (pvoOptDto.getLstActnStatus() == EnmSysStatus.Locked.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlreadyLocked", null);

		if (pvoOptDto.getLstActnStatus() == EnmSysStatus.First_Approve.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlReadyFirstApprove", null);

		if (pvoOptDto.getLstActnStatus() == EnmSysStatus.First_Decline.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlreadyFirstDecline", null);

		if (pvoOptDto.getLstActnStatus() == EnmSysStatus.Rebounded.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlreadyRebounded", null);

		return true;
	}

	public void vldCancelBidDist(DistributionAmendOptimizedDetailDto objDistAmendDto) {

		BigDecimal value = BigDecimal.ZERO;
		value = value.add(objDistAmendDto.getBidInprocessAmountCv().add(objDistAmendDto.getBidDetchAmountCv()));
		if (value.compareTo(BigDecimal.ZERO) > 0 && objDistAmendDto.getIsBidDeal().intValue() == 0) {
			throw new CorrCustomException("distribution.vldBidDistCancel", null);
		}
	}

	public void vldReserveLimit(DAAdealRequestModel objModel) {
		DistributionAmendModel distModel = distributionAmendRepository.findById(objModel.getLongData().get("sysSeq"))
				.get();
		if (distModel.getIsResrvLmt().intValue() == 1) {
			throw new CorrCustomException("distribution.vldReserveLimit", null);
		}
	}

	public void vldBookDist(DistributionAmendOptimizedDetailDto objDistAmendDto) {
		Long prntDealStatus = -1L;
		if (objDistAmendDto.getPrntDealTypeSysSeq().equals(EnumDealType.T.getDealTypeSysSeq())) {
			prntDealStatus = (long) (transRepository.getTransOptimizedDetail(objDistAmendDto.getPrntDealSysSeq()))
					.getStatus();
		} else {
			prntDealStatus = (long) (pbRepository.getPartBoughtOptimizedDetail(objDistAmendDto.getPrntDealSysSeq()))
					.getStatus();
		}

		if (statusModePolicyService.findDealStatusInStatusModePolicy(
				EnumStatusModePolicy.BookedDeals.getStatusModePolicyCode(), prntDealStatus.intValue())) {

			return;
		}

		throw new CorrCustomException("distribution.prntStatusEror", null);
	}

	public void vldApproveDist(DAAdealRequestModel objModel) {
		String prntDlType = objModel.getStringData().get("prntDlType");
		String dealType = "T";
		Long prntDealSysSeq = objModel.getLongData().get("prntDealSysSeq");
		Long prntDealStatus = -1L;
		Integer isBidDeal = objModel.getIntData().get("isBidDeal");

		if (prntDlType.equals(dealType)) {
			prntDealStatus = (long) (transRepository.findById(prntDealSysSeq).get().getStatus());
		} else {
			prntDealStatus = (long) (pbRepository.findById(prntDealSysSeq).get().getStatus());
		}

		if (isBidDeal == 1) {
			return;
		}

		if (statusModePolicyService.findDealStatusInStatusModePolicy(
				EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode(), prntDealStatus.intValue())) {
			return;
		}

		throw new CorrCustomException("distribution.prntStatusErorApprove", null);

	}

	public EnmPrivType vldPaymentRecieve(long pvlSysSeq, List<DistInfoDto> dto) {

		for (DistInfoDto dist : dto) {
			if (statusModePolicyService.findDealStatusInStatusModePolicy(
					EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus())) {
				return EnmPrivType.INPROCESSDU;
			}
		}
		return null;
	}

	public boolean vldDeclineDist(DistributionAmendOptimizedDetailDto objDto) {

		if (objDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId())
			throw new CorrCustomException("distribution.vldDeclineLmtAlrdyRserve", null);
		return true;
	}

	public void vldAmountExcess(DistributionAmendModel objModel) {

		DetailScreenCountsDto dto = null;

		if (objModel.getPrntDlType().toLowerCase().equals("t")) {
			dto = transRepository.getDetailScreenCountsTrx(objModel.getTrxSysSeq());
		} else {
			dto = pbRepository.getDetailScreenCountsTrxPb(objModel.getTrxPbSysSeq());
		}

		BigDecimal remainingAmount = dto.getMaxTransAmount();
		BigDecimal subractAmount = BigDecimal.ZERO.add(dto.getCollateralAmountCv());
		subractAmount = subractAmount.add(dto.getGuarantorAmountCv());
		subractAmount = subractAmount.add(dto.getPostedPaymentAmountCv());
		subractAmount = subractAmount.add(dto.getActiveDistAmountCv());
		subractAmount = subractAmount.add(dto.getInProcessPaymentAmountCv());
		subractAmount = subractAmount.add(dto.getInProcessCreditDealAmountCv());
		subractAmount = subractAmount.add(dto.getLinkedCreditDealAmountCv());
		remainingAmount = remainingAmount.subtract(subractAmount);

		if (remainingAmount.compareTo(objModel.getBalAmount()) < 0) {
			throw new CorrCustomException("distribution.vldExcessAmount", null);
		}

	}

}
