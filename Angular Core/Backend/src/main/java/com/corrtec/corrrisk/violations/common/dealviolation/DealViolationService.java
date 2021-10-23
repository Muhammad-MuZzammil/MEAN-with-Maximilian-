package com.corrtec.corrrisk.violations.common.dealviolation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.configuration.workflow.wfDealActionService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.dealaction.DealCommon;
import com.corrtec.corrrisk.distribution.violations.ViolationsDist;
import com.corrtec.corrrisk.partbought.violations.ViolationsPartBought;
import com.corrtec.corrrisk.partboughtammendment.violations.ViolationsPartBoughtAmend;
import com.corrtec.corrrisk.transaction.violations.ViolationsTrans;
import com.corrtec.corrrisk.transactionamendment.violations.ViolationsTransAmend;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitDetailViolationRepository;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitDetailViolationRepository;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationRepository;
import com.corrtec.corrrisk.violations.common.dtos.AppViolationsDto;
import com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Service
public class DealViolationService {

	private CustLimitViolationRepository custLimitViolationRepository;
	private CtryLimitViolationRepository ctryLimitViolationRepository;
	private CustLimitDetailViolationRepository custDetailLimitViolationRepository;
	private CtryLimitDetailViolationRepository ctryDetailLimitViolationRepository;
	private DealViolationRepository dealViolationRepository;
	private ViolationsTrans violationsTrans;
	private ViolationsDist violationsDist;
	private ViolationsPartBought violationsPartBought;
	private ViolationsTransAmend violationsTransAmend;
	private ViolationsPartBoughtAmend violationsPartBoughtAmend;
	private wfDealActionService dealActionService;
	private DealCommon dealCommon;
	
	public DealViolationService(CustLimitViolationRepository custLimitViolationRepository,
			CtryLimitViolationRepository ctryLimitViolationRepository,
			CustLimitDetailViolationRepository custDetailLimitViolationRepository,
			CtryLimitDetailViolationRepository ctryDetailLimitViolationRepository,
			DealViolationRepository dealViolationRepository, ViolationsTrans violationsTrans,
			wfDealActionService dealActionService, ViolationsDist violationsDist,
			ViolationsPartBought violationsPartBought, 
			DealCommon dealCommon, ViolationsTransAmend violationsTransAmend, ViolationsPartBoughtAmend violationsPartBoughtAmend) {

		this.custLimitViolationRepository = custLimitViolationRepository;
		this.ctryLimitViolationRepository = ctryLimitViolationRepository;
		this.custDetailLimitViolationRepository = custDetailLimitViolationRepository;
		this.ctryDetailLimitViolationRepository = ctryDetailLimitViolationRepository;
		this.dealViolationRepository = dealViolationRepository;
		this.violationsTrans = violationsTrans;
		this.dealActionService = dealActionService;
		this.violationsDist = violationsDist;
		this.violationsPartBought = violationsPartBought;
		this.violationsTransAmend=violationsTransAmend;
		this.violationsPartBoughtAmend=violationsPartBoughtAmend;
		this.dealCommon = dealCommon;
	}

	public List<CommittedLimitsDetailDto> getCommittedLimitsAll(Long violationSysSeq) {

		List<CommittedLimitsDetailDto> committedLimitsDetailDtos = custLimitViolationRepository
				.getCommittedLimitsAll(violationSysSeq);
		committedLimitsDetailDtos.addAll(ctryLimitViolationRepository.getCommittedLimitsAll(violationSysSeq));
		return committedLimitsDetailDtos;
	}

	public List<CommittedLimitsDetailDto> getCommittedLimitsDetail(Long violationSysSeq, Long actorTypeSysSeq) {

		List<CommittedLimitsDetailDto> committedLimitsDetailDto = null;

		if (actorTypeSysSeq == EnumActorType.CP.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.CUST.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.PCP.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GCP.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GCUST.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GPCP.getActorTypeSysSeq()) {

			committedLimitsDetailDto = custLimitViolationRepository.getCommittedLimitsDetail(violationSysSeq,
					actorTypeSysSeq);

		} else if (actorTypeSysSeq == EnumActorType.DCR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.ICR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.ICR2.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GDCR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GICR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GICR2.getActorTypeSysSeq()) {

			committedLimitsDetailDto = ctryLimitViolationRepository.getCommittedLimitsDetail(violationSysSeq,
					actorTypeSysSeq);
		} else {
			throw new CorrCustomException("lc.unrecognized-actortype",
					new String[] { String.valueOf(actorTypeSysSeq) });
		}

		return committedLimitsDetailDto;
	}

	public List<RestrictionsDetailDto> getRestrictionsAll(Long violationSysSeq) {

		List<RestrictionsDetailDto> committedLimitsDetailDtos = custLimitViolationRepository
				.getRestrictionsAll(violationSysSeq);
		committedLimitsDetailDtos.addAll(ctryLimitViolationRepository.getRestrictionsAll(violationSysSeq));
		return committedLimitsDetailDtos;
	}

	public List<RestrictionsDetailDto> getRestrictionsDetail(Long violationSysSeq, Long actorTypeSysSeq) {

		List<RestrictionsDetailDto> restrictionsDetailDto = null;

		if (actorTypeSysSeq == EnumActorType.CP.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.CUST.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.PCP.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GCP.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GCUST.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GPCP.getActorTypeSysSeq()) {

			restrictionsDetailDto = custLimitViolationRepository.getRestrictionsDetail(violationSysSeq,
					actorTypeSysSeq);

		} else if (actorTypeSysSeq == EnumActorType.DCR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.ICR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.ICR2.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GDCR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GICR.getActorTypeSysSeq()
				|| actorTypeSysSeq == EnumActorType.GICR2.getActorTypeSysSeq()) {

			restrictionsDetailDto = ctryLimitViolationRepository.getRestrictionsDetail(violationSysSeq,
					actorTypeSysSeq);
		} else {
			throw new CorrCustomException("lc.unrecognized-actortype",
					new String[] { String.valueOf(actorTypeSysSeq) });
		}

		return restrictionsDetailDto;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteViolations(long dealViolationSysSeq) {

		custDetailLimitViolationRepository.deleteByDealViolationCustLimitModelDealViolationSysSeq(dealViolationSysSeq);
		ctryDetailLimitViolationRepository.deleteByDealViolationCtryLimitModelDealViolationSysSeq(dealViolationSysSeq);
		custLimitViolationRepository.deleteByDealViolationSysSeq(dealViolationSysSeq);
		ctryLimitViolationRepository.deleteByDealViolationSysSeq(dealViolationSysSeq);
		dealViolationRepository.deleteById(dealViolationSysSeq);
	}

	public boolean executeLimitCheckingWorkflow(EnumDealType dealType, Long fromStatus, Long toStatus,
			ViolationDealInfoDto violationDealInfoDto) {

		Long dealActionSysSeq = dealCommon.getDealActionSysSeq(fromStatus, toStatus,
				dealType.getDealTypeSysSeq());

		if (dealActionSysSeq == null) {
			return false;
		}
		violationDealInfoDto.setDealActionSysSeq(dealActionSysSeq);
		violationDealInfoDto.setDealStatus(toStatus);
		

		boolean isViolation = false;

		switch ((int) dealType.getDealTypeSysSeq()) {
		case ConstDealType.T:
			isViolation = violationsTrans.checkViolations(violationDealInfoDto);
			break;
		case ConstDealType.D:
			isViolation = violationsDist.checkViolations(violationDealInfoDto);
			break;
		case ConstDealType.PB:
			isViolation = violationsPartBought.checkViolations(violationDealInfoDto);
			break;
		case ConstDealType.TA:
			isViolation = violationsTransAmend.checkViolations(violationDealInfoDto);
			break;
		case ConstDealType.PBA:
			isViolation = violationsPartBoughtAmend.checkViolations(violationDealInfoDto);
			break;
			
		default:
			break;
		}

		return isViolation;
	}

	public List<AppViolationsDto> getTransAppViolations(long dealSysSeq) {
		List<Long> statusList = new ArrayList<>();
		statusList.add(EnmSysStatus.First_Approve.getStatusId());

		List<AppViolationsDto> appViolationsDtos = dealViolationRepository.getTransAppViolations(dealSysSeq);
//		Optional<AppViolationsDto> appViolationsDto= appViolationsDtos.stream().findFirst();
//		if(appViolationsDto.isPresent()) {
//			appViolationsDtos.clear();
//			appViolationsDtos.add(appViolationsDto.get());
//		}
		return appViolationsDtos;

	}
	
	public List<AppViolationsDto> getPartBoughtAppViolations(long dealSysSeq) {
		List<Long> statusList = new ArrayList<>();
		statusList.add(EnmSysStatus.First_Approve.getStatusId());

		List<AppViolationsDto> appViolationsDtos = dealViolationRepository.getPartBoughtAppViolations(dealSysSeq);
		return appViolationsDtos;
	}
	
	public List<AppViolationsDto> getDistAppViolations(long dealSysSeq) {
		List<Long> statusList = new ArrayList<>();
		statusList.add(EnmSysStatus.First_Approve.getStatusId());

		List<AppViolationsDto> appViolationsDtos = dealViolationRepository.getDistAppViolations(dealSysSeq);
		return appViolationsDtos;
	}
	
	public List<AppViolationsDto> getTransAmendAppViolations(long dealSysSeq) {
		List<Long> statusList = new ArrayList<>();
		statusList.add(EnmSysStatus.First_Approve.getStatusId());

		List<AppViolationsDto> appViolationsDtos = dealViolationRepository.getTransAmendAppViolations(dealSysSeq);
		return appViolationsDtos;

	}
	
	public List<AppViolationsDto> getPartBoughtAmendAppViolations(long dealSysSeq) {
		List<Long> statusList = new ArrayList<>();
		statusList.add(EnmSysStatus.First_Approve.getStatusId());

		List<AppViolationsDto> appViolationsDtos = dealViolationRepository.getPartBoughtAmendAppViolations(dealSysSeq);
		return appViolationsDtos;
	}

}
