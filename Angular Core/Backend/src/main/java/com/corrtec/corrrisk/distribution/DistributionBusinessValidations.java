/**
 * 
 */
package com.corrtec.corrrisk.distribution;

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
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentRepository;;

/**
 * Class for performing Distribution RELATED data validations. It extends CommonBusinessValidations common class.
 * Any extended functionality needs to be added (in a new method) or should be overridden.
 * @author Syed Maqsood Hafeez
 * @see com.corrtec.corrrisk.common.CommonBusinessValidations
 */
@Component
public class DistributionBusinessValidations extends CommonBusinessValidations{

	/**
	 * 
	 */
	
	private StatusModePolicyRepository statusModePolicyRepository;
	private StatusModePolicyService statusModePolicyService;
	private DistributionRepository distributionRepository;
	private TransactionRepository transRepository;
	private TransactionAmendmentRepository transactionAmendmentRepository;
	private PartBoughtAmmendmentRepository partBoughtAmmendmentRepository;
	private PartBoughtRepository pbRepository;
	
	@Autowired
	public DistributionBusinessValidations(StatusModePolicyRepository statusModePolicyRepository,
			DistributionRepository distributionRepository,
			TransactionRepository transRepository,
			PartBoughtRepository pbRepository,
			TransactionAmendmentRepository transactionAmendmentRepository,
			PartBoughtAmmendmentRepository partBoughtAmmendmentRepository,
			StatusModePolicyService statusModePolicyService
			) {
		this.statusModePolicyRepository = statusModePolicyRepository;
		this.distributionRepository = distributionRepository;
		this.transRepository = transRepository;
		this.pbRepository = pbRepository;
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.partBoughtAmmendmentRepository = partBoughtAmmendmentRepository;
		this.statusModePolicyService = statusModePolicyService;
		// TODO Auto-generated constructor stub
	}
	

	@Override
	public boolean PerformBusinessValidations(Object modelObject) {
		// TODO Auto-generated method stub
		return true;
	}

	public boolean vldPullbackDist(DistributionOptimizedDetailDto pvoOptDto) {
		
		if(pvoOptDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckLmtAlrdyRserve", null);
		
		if(pvoOptDto.getLstActnStatus() == EnmSysStatus.Locked.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlreadyLocked", null);
		
		if(pvoOptDto.getLstActnStatus() == EnmSysStatus.First_Approve.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlReadyFirstApprove", null);
		
		if(pvoOptDto.getLstActnStatus() == EnmSysStatus.First_Decline.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlreadyFirstDecline", null);
		
		if(pvoOptDto.getLstActnStatus() == EnmSysStatus.Rebounded.getStatusId())
			throw new CorrCustomException("distribution.vldPullbckDealAlreadyRebounded", null);
		
		return true;
	}
	
	public void vldCancelBidDist(DistributionOptimizedDetailDto objDistDto)
	{

		BigDecimal value = BigDecimal.ZERO;
		value = value.add(objDistDto.getBidInprocessAmountCv().add(objDistDto.getBidDetchAmountCv()));
		if(value.compareTo(BigDecimal.ZERO) > 0 && objDistDto.getIsBidDeal().intValue() == 0)
		{
			throw new CorrCustomException("distribution.vldBidDistCancel", null);
		}
	}
	
	public void vldReserveLimit(DAAdealRequestModel objModel)
	{
		DistributionModel distModel = distributionRepository.findById(objModel.getLongData().get("sysSeq")).get();
		if(distModel.getIsResrvLmt().intValue() == 1)
		{
			throw new CorrCustomException("distribution.vldReserveLimit", null);
		}
	}
	
	public void vldBookDist(DistributionOptimizedDetailDto objDistDto)
	{
		Long prntDealStatus = -1L;
		if(objDistDto.getPrntDealTypeSysSeq().equals(EnumDealType.T.getDealTypeSysSeq()))
		{
			prntDealStatus = (long) (transRepository.getTransOptimizedDetail(objDistDto.getPrntDealSysSeq())).getStatus();
		}
		else
		{
			prntDealStatus = (long) (pbRepository.getPartBoughtOptimizedDetail(objDistDto.getPrntDealSysSeq())).getStatus();
		}
		
		if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.BookedDeals.getStatusModePolicyCode(),prntDealStatus.intValue()))
		{
			
			return;
		}
		
		throw new CorrCustomException("distribution.prntStatusEror", null);
	}
	
	public void vldApproveDist(DAAdealRequestModel objModel)
	{
		String prntDlType = objModel.getStringData().get("prntDlType");
		String dealType = "T";
		Long prntDealSysSeq = objModel.getLongData().get("prntDealSysSeq");
		Long prntDealStatus = -1L;
		Integer isBidDeal = objModel.getIntData().get("isBidDeal");
		
		if(prntDlType.equals(dealType))
		{
			prntDealStatus = (long) (transRepository.findById(prntDealSysSeq).get().getStatus());
		}
		else
		{
			prntDealStatus = (long) (pbRepository.findById(prntDealSysSeq).get().getStatus());
		}
		
		if(isBidDeal == 1)
		{
			return;
		}
		
		if(statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ApproveAndBookedDeals.getStatusModePolicyCode(),prntDealStatus.intValue()))
		{
			return;
		}
		
		throw new CorrCustomException("distribution.prntStatusErorApprove", null);
		
	}
	
	
	
	public EnmPrivType vldPaymentRecieve(long pvlSysSeq,List<DistInfoDto> dto)
	{
		
		for(DistInfoDto dist : dto) {
			if (statusModePolicyService.findDealStatusInStatusModePolicy(EnumStatusModePolicy.ActiveDeals.getStatusModePolicyCode(), dist.getStatus())) {
				return EnmPrivType.INPROCESSDU;
			}
		}
		return null;
	}
	
	
	public boolean vldDeclineDist(DistributionOptimizedDetailDto objDto) {
		
		if(objDto.getLstActnStatus() == EnmSysStatus.Reserve_Limit.getStatusId())
			throw new CorrCustomException("distribution.vldDeclineLmtAlrdyRserve", null);
		return true;
	}


	public void vldAmountExcess(DistributionModel objModel) {
		
		DetailScreenCountsDto dto = null;
		Long prntDealSysSeq = -1l;
		
		
		if(objModel.getPrntDlType().toLowerCase().equals("t"))
		{
			dto = transRepository.getDetailScreenCountsTrx(objModel.getTrxSysSeq()); 
		}
		else if(objModel.getPrntDlType().toLowerCase().equals("ta"))
		{
			prntDealSysSeq = (long) (transactionAmendmentRepository.getTransAmdOptimizedDetail(objModel.getTrxAmdSysSeq())).getParentTrxSysSeq();
			
			dto = transactionAmendmentRepository.getDetailScreenCountsTrxAmd(objModel.getTrxAmdSysSeq(),prntDealSysSeq); 
		}
		else if(objModel.getPrntDlType().toLowerCase().equals("pba"))
		{
			prntDealSysSeq = (long) (partBoughtAmmendmentRepository.getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(objModel.getTrxPbAmdSysSeq())).getParentPbSysSeq();
			
			dto = partBoughtAmmendmentRepository.getDetailScreenCountsTrxPbAmd(objModel.getTrxPbAmdSysSeq(),prntDealSysSeq); 
		}
		
		else {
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
		
		if(remainingAmount.compareTo(objModel.getBalAmount()) < 0)
		{
			throw new CorrCustomException("distribution.vldExcessAmount", null);
		}
		
		
	}

}


