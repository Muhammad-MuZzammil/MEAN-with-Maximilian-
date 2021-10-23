package com.corrtec.corrrisk.violations.common.violationcheckers;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailService;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.corrrisk.common.ConstActorType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component(ConstViolationCheckRoutines.AMT_EXCESS)
public class ViolationCheckerRoutineAmountExcess implements ViolationCheckerRoutine {

	private CBLimitDetailService cbLimitDetailService;
	private CtryLimitDetailService ctryLimitDetailService;
	private PortfolioLimitDetailService portfolioLimitDetailService;

	@Autowired
	public ViolationCheckerRoutineAmountExcess(CBLimitDetailService cbLimitDetailService,
			CtryLimitDetailService ctryLimitDetailService, PortfolioLimitDetailService portfolioLimitDetailService) {
		this.cbLimitDetailService = cbLimitDetailService;
		this.ctryLimitDetailService = ctryLimitDetailService;
		this.portfolioLimitDetailService = portfolioLimitDetailService;
	}

	@Override
	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor,
			DAADealActorDetailDto daaDealActorDetailDto, ViolationDealDataDto violationDealData) {

		Long userCUSysSeq = violationDealInfoDto.getUserCUSysSeq();
		System.out.println("LV-THRESHOLD: userCUSysSeq: " + userCUSysSeq);

		DAADealActorExposureDto daaDealActorExposureDto = violationDealData.getDAADealActorExposureMap()
				.get(actor.getActorTypeSysSeq() + "." + daaDealActorDetailDto.getLimitTypeSysSeq());
		BigDecimal exposureAmtCV = daaDealActorExposureDto.getIsGross().equals(GlobalConstants.BYTE_TRUE)
				? daaDealActorExposureDto.getGrossExpAmtCV()
				: daaDealActorExposureDto.getNetExpAmtCV();

		exposureAmtCV = getExposureAmtInCaseOfAmendment(violationDealInfoDto, actor, daaDealActorDetailDto,
				violationDealData, exposureAmtCV);

		BigDecimal excessAmtCV = BigDecimal.ZERO;

		boolean isThresholdApplicable = false;
		switch ((int) actor.getActorTypeSysSeq()) {
		case ConstActorType.CP:
		case ConstActorType.CUST:
		case ConstActorType.PCP:
		case ConstActorType.GCP:
		case ConstActorType.GCUST:
		case ConstActorType.GPCP:
			excessAmtCV = calculateAmoutExcessCBLimit(daaDealActorDetailDto, daaDealActorExposureDto, exposureAmtCV,
					userCUSysSeq);
			isThresholdApplicable = true;

			break;
		case ConstActorType.DCR:
		case ConstActorType.ICR:
		case ConstActorType.ICR2:
		case ConstActorType.GDCR:
		case ConstActorType.GICR:
		case ConstActorType.GICR2:
			excessAmtCV = calculateAmoutExcessCtryLimit(daaDealActorDetailDto, daaDealActorExposureDto, exposureAmtCV,
					userCUSysSeq);
			isThresholdApplicable = true;
			break;

		case ConstActorType.CAP:
			excessAmtCV = calculateAmoutExcessPfLimit(daaDealActorDetailDto, daaDealActorExposureDto, exposureAmtCV);
			isThresholdApplicable = false;
			break;

		}

		CheckViolationResultDto violationResult = setCheckViolationResultDto(daaDealActorDetailDto, userCUSysSeq,
				excessAmtCV, isThresholdApplicable);
		
		return violationResult;
	}

	private CheckViolationResultDto setCheckViolationResultDto(DAADealActorDetailDto daaDealActorDetailDto,
			Long userCUSysSeq, BigDecimal excessAmtCV, boolean isThresholdApplicable) {
		CheckViolationResultDto violationResult = new CheckViolationResultDto();

		if (excessAmtCV.doubleValue() < 0) {
			violationResult.setIsViolation(GlobalConstants.BYTE_TRUE);
			violationResult.setIsLimitAmountExcessViolation(GlobalConstants.BYTE_TRUE);
			violationResult.setExcesAmountCV(excessAmtCV.abs());

			Long lmtCUSysSeq = daaDealActorDetailDto.getLimitDetailDto().getLimitMasterDto().getCuSysSeq();
			System.out.println("LV-THRESHOLD: lmtCUSysSeq: " + lmtCUSysSeq);
			if (isThresholdApplicable && !lmtCUSysSeq.equals(userCUSysSeq)) {
				violationResult.setIsThresholdExcessViolation(GlobalConstants.BYTE_TRUE);
				violationResult.setThresholdExcessAmountCV(excessAmtCV.abs());
			}

		}
		return violationResult;
	}

	private BigDecimal getExposureAmtInCaseOfAmendment(ViolationDealInfoDto violationDealInfoDto, DAADealActorDto actor,
			DAADealActorDetailDto daaDealActorDetailDto, ViolationDealDataDto violationDealData,
			BigDecimal exposureAmtCV) {
		if (violationDealInfoDto.getDealType().equals((long) ConstDealType.TA)
				|| violationDealInfoDto.getDealType().equals((long) ConstDealType.PBA)
				|| violationDealInfoDto.getDealType().equals((long) ConstDealType.DA)) {
			if (daaDealActorDetailDto.getIsLimitChange() == GlobalConstants.BYTE_FALSE) {

				DAADealActorExposureDto parentDaaDealActorExposureDto = violationDealData
						.getParentViolationDealDataDto().getDAADealActorExposureMap()
						.get(actor.getActorTypeSysSeq() + "." + daaDealActorDetailDto.getLimitTypeSysSeq());
				BigDecimal parentExposureAmtCV = parentDaaDealActorExposureDto.getIsGross()
						.equals(GlobalConstants.BYTE_TRUE) ? parentDaaDealActorExposureDto.getGrossExpAmtCV()
								: parentDaaDealActorExposureDto.getNetExpAmtCV();

				exposureAmtCV = exposureAmtCV.subtract(parentExposureAmtCV).max(BigDecimal.ZERO);
			}
		}
		return exposureAmtCV;
	}

	private BigDecimal calculateAmoutExcessCBLimit(DAADealActorDetailDto daaDealActorDetailDto,
			DAADealActorExposureDto daaDealActorExposureDto, BigDecimal exposureAmtCV, Long userCUSysSeq) {
		CBLimitDetailModel cbLimitDetailModel = new CBLimitDetailModel();

		Long lmtCUSysSeq = daaDealActorDetailDto.getLimitDetailDto().getLimitMasterDto().getCuSysSeq();

		cbLimitDetailModel
				.setTotalAllocCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getTotalAllocCV()));
		cbLimitDetailModel.setBlkAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getBlkAmtCV()));
		cbLimitDetailModel.setBorrowAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getBorrowAmtCV()));
		cbLimitDetailModel.setUtlzAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getUtlzAmtCV()));
		cbLimitDetailModel.setMtgAmtCv(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getMtgAmtCV()));
		cbLimitDetailModel.setAvailableReserveAmtCV(
				ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getAvailableReserveAmtCV()));

		BigDecimal availableAmtCV;

		if (!lmtCUSysSeq.equals(userCUSysSeq)) {
			BigDecimal thresholdPercent = daaDealActorDetailDto.getLimitDetailDto().getThersholdPercnt() == null
					? BigDecimal.valueOf(100.0)
					: daaDealActorDetailDto.getLimitDetailDto().getThersholdPercnt();
			availableAmtCV = cbLimitDetailService.calculateAvailableAmtCVWithThresholdPercent(cbLimitDetailModel,
					daaDealActorExposureDto.getAvailabilityCalcFormula().intValue(), thresholdPercent);

		} else {
			availableAmtCV = cbLimitDetailService.calculateAvailableAmtCV(cbLimitDetailModel,
					daaDealActorExposureDto.getAvailabilityCalcFormula().intValue());

		}

		return availableAmtCV.subtract(exposureAmtCV);

	}

	private BigDecimal calculateAmoutExcessCtryLimit(DAADealActorDetailDto daaDealActorDetailDto,
			DAADealActorExposureDto daaDealActorExposureDto, BigDecimal exposureAmtCV, Long userCUSysSeq) {
		CtryLimitDetailModel ctryLimitDetailModel = new CtryLimitDetailModel();

		Long lmtCUSysSeq = daaDealActorDetailDto.getLimitDetailDto().getLimitMasterDto().getCuSysSeq();

		ctryLimitDetailModel
				.setTotalAllocCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getTotalAllocCV()));
		ctryLimitDetailModel.setBlkAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getBlkAmtCV()));
		ctryLimitDetailModel
				.setBorrowAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getBorrowAmtCV()));
		ctryLimitDetailModel.setUtlzAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getUtlzAmtCV()));
		ctryLimitDetailModel.setMtgAmtCv(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getMtgAmtCV()));
		ctryLimitDetailModel.setAvailableReserveAmtCV(
				ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getAvailableReserveAmtCV()));

		BigDecimal availableAmtCV;

		if (!lmtCUSysSeq.equals(userCUSysSeq)) {
			BigDecimal thresholdPercent = daaDealActorDetailDto.getLimitDetailDto().getThersholdPercnt() == null
					? BigDecimal.valueOf(100.0)
					: daaDealActorDetailDto.getLimitDetailDto().getThersholdPercnt();
			availableAmtCV = ctryLimitDetailService.calculateAvailableAmtCVWithThresholdPercent(ctryLimitDetailModel,
					daaDealActorExposureDto.getAvailabilityCalcFormula().intValue(), thresholdPercent);

		} else {
			availableAmtCV = ctryLimitDetailService.calculateAvailableAmtCV(ctryLimitDetailModel,
					daaDealActorExposureDto.getAvailabilityCalcFormula().intValue());

		}

		return availableAmtCV.subtract(exposureAmtCV);

	}

	private BigDecimal calculateAmoutExcessPfLimit(DAADealActorDetailDto daaDealActorDetailDto,
			DAADealActorExposureDto daaDealActorExposureDto, BigDecimal exposureAmtCV) {
		PortfolioLimitDetailModel portfolioLimitDetailModel = new PortfolioLimitDetailModel();
		portfolioLimitDetailModel
				.setTotalAllocCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getTotalAllocCV()));
		portfolioLimitDetailModel
				.setBlkAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getBlkAmtCV()));
		portfolioLimitDetailModel
				.setUtlzAmtCV(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getUtlzAmtCV()));
		portfolioLimitDetailModel
				.setMtgAmtCv(ifNullReturnZero(daaDealActorDetailDto.getLimitDetailDto().getMtgAmtCV()));
		BigDecimal availableAmtCV = portfolioLimitDetailService.calculateAvailableAmtCV(portfolioLimitDetailModel,
				daaDealActorExposureDto.getAvailabilityCalcFormula().intValue());
		return availableAmtCV.subtract(exposureAmtCV);
	}

	private BigDecimal ifNullReturnZero(BigDecimal value) {

		return (value == null) ? BigDecimal.ZERO : value;

	}
}
