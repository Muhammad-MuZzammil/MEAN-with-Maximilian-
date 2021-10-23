package com.corrtec.corrrisk.violations.common.dealviolation;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckruleexception.WfLimitCheckRuleExceptionModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.routines.RoutineContext;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.LimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.LimitMasterViolationModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;
import com.corrtec.corrrisk.violations.common.dtos.RuleExceptionResultDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.violations.common.violationcheckers.CheckViolationResultDto;
import com.corrtec.corrrisk.violations.common.violationcheckers.ViolationChecker;

@Service
public abstract class DealViolationBaseService<T extends DAADealActorModel, U extends LimitMasterViolationModel, V extends LimitDetailViolationModel> {

	@Autowired
	ViolationChecker violationChecker;

	@Autowired
	RoutineContext routineContext;

	public DealViolationBaseService() {

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public DealViolationModel checkViolations(ViolationDealInfoDto violationDealInfoDto,
			DealViolationModel dealViolationModel, List<WfLimitCheckRuleModel> wfLimitCheckRuleModels) {

		ViolationDealDataDto violationDealData = loadDealData(violationDealInfoDto);
		dealViolationModel = performViolationChecks(violationDealInfoDto, wfLimitCheckRuleModels,
				filterByActorType(violationDealData), dealViolationModel);

		return dealViolationModel;
	}

	public void overrideViolations(ViolationDealInfoDto violationDealInfoDto) {

		//
	}

	private DealViolationModel performViolationChecks(ViolationDealInfoDto violationDealInfoDto,
			List<WfLimitCheckRuleModel> wfLimitCheckRuleModels, ViolationDealDataDto violationDealData,
			DealViolationModel dealViolationModel) {

		///// Fetching the IsReport Flag value for Restrictions Routine to apply on all
		///// the master level violations. /////
		Optional<WfLimitCheckRuleModel> ruleForRestrictions = wfLimitCheckRuleModels.stream()
				.filter(p -> p.getWfLmtCheckRoutine().getLcRoutineCode().compareToIgnoreCase("RESTRICTIONS_CHECK") == 0
						&& p.getWfLmtCheckRoutine().getIsOwnsIsReportFlag().equals(GlobalConstants.BYTE_TRUE))
				.findFirst();

		Byte isRestrictionsIsReport = GlobalConstants.BYTE_FALSE;

		if (ruleForRestrictions.isPresent()) {
			isRestrictionsIsReport = ruleForRestrictions.get().getIsReport();
		} else {
			isRestrictionsIsReport = GlobalConstants.BYTE_FALSE;
		}

		///// Fetching the IsReport Flag value for AmountExcess Routine to apply on all
		///// the detail level violations. /////
		Optional<WfLimitCheckRuleModel> ruleForAmountExcess = wfLimitCheckRuleModels.stream()
				.filter(p -> p.getWfLmtCheckRoutine().getLcRoutineCode().compareToIgnoreCase("AMT_EXCESS") == 0
						&& p.getWfLmtCheckRoutine().getIsOwnsIsReportFlag().equals(GlobalConstants.BYTE_TRUE))
				.findFirst();

		Byte isAmountExcessIsReport = GlobalConstants.BYTE_FALSE;

		if (ruleForRestrictions.isPresent()) {
			isAmountExcessIsReport = ruleForAmountExcess.get().getIsReport();
		} else {
			isAmountExcessIsReport = GlobalConstants.BYTE_FALSE;
		}

		for (WfLimitCheckRuleModel rule : wfLimitCheckRuleModels) {

			List<DAADealActorDto> actors = violationDealData.getDaaDealActorDtos().stream().distinct()
					.collect(Collectors.toList());

			for (DAADealActorDto actor : actors) {
				if (!isSkipLimitCheckingForActor(rule, actor).getIsSkipLimitChecking()) {
					dealViolationModel = checkViolationsForLimitMasterLevel(violationDealInfoDto, violationDealData,
							actor, rule, dealViolationModel, isRestrictionsIsReport, isAmountExcessIsReport);
				}

			}
		}
		return dealViolationModel;
	}

	private DealViolationModel checkViolationsForLimitMasterLevel(ViolationDealInfoDto violationDealInfoDto,
			ViolationDealDataDto violationDealData, DAADealActorDto actor, WfLimitCheckRuleModel rule,
			DealViolationModel dealViolationModel, Byte isRestrictionsIsReport, Byte isAmountExcessIsReport)
			throws CorrCustomException {

		LimitMasterDto limitMasterDto = actor.getDaaDealActorDetails().stream().findFirst()
				.orElseThrow(
						() -> new CorrCustomException("lc.NoDAADetailRowExists",
								new String[] { String.valueOf(actor.getActorTypeSysSeq()),
										String.valueOf(actor.getActorSysSeq()) }))
				.getLimitDetailDto().getLimitMasterDto();

		if (isLimitMasterLevelViolationCheck(rule.getLcRoutineSysSeq())) {

			CheckViolationResultDto limitMasterViolation = violationChecker.checkViolation(violationDealInfoDto, rule,
					actor, null, violationDealData);

			if (limitMasterViolation.getIsViolation().equals(GlobalConstants.BYTE_TRUE)) {

				dealViolationModel = createOrUpdateLimitMasterViolation(limitMasterViolation, dealViolationModel, actor,
						limitMasterDto, rule, isRestrictionsIsReport);
			}

		} else if (isLimitDetailLevelViolationCheck(rule.getLcRoutineSysSeq())) {

			dealViolationModel = checkViolationsForLimitDetailLevel(violationDealInfoDto, violationDealData, actor,
					rule, dealViolationModel, limitMasterDto, isAmountExcessIsReport);
		} else {

			throw new CorrCustomException("lc.lcRoutineUnrecognized", new String[] {
					String.valueOf(rule.getLcRoutineSysSeq()), rule.getWfLmtCheckRoutine().getLcRoutineCode() });

		}

		return dealViolationModel;
	}

	private DealViolationModel checkViolationsForLimitDetailLevel(ViolationDealInfoDto violationDealInfoDto,
			ViolationDealDataDto violationDealData, DAADealActorDto actor, WfLimitCheckRuleModel rule,
			DealViolationModel dealViolationModel, LimitMasterDto limitMasterDto, Byte isAmountExcessIsReport) {

		List<LimitDetailDto> limitDetailDtos = actor.getDaaDealActorDetails().stream()
				.map(row -> row.getLimitDetailDto()).collect(Collectors.toList());

		for (DAADealActorDetailDto detail : actor.getDaaDealActorDetails()) {
			if (!isSkipLimitCheckingForLimitDetail(rule, actor, detail).getIsSkipLimitChecking()) {
				CheckViolationResultDto limitDetailViolation = violationChecker.checkViolation(violationDealInfoDto,
						rule, actor, detail, violationDealData);

				if (limitDetailViolation.getIsViolation().equals(GlobalConstants.BYTE_TRUE)) {

					dealViolationModel = createOrUpdateLimitDetailViolation(detail.getLimitDetailDto(),
							limitDetailViolation, dealViolationModel, actor, limitMasterDto, limitDetailDtos, rule,
							isAmountExcessIsReport);
				}
			}

		}

		removeUnnecessaryParentsHierarchy(actor, dealViolationModel, limitMasterDto);

		return dealViolationModel;
	}

	protected String getLimitTypeCodeOrCodeValue(String codeOrCodeValue) {

		return codeOrCodeValue.substring(0,
				codeOrCodeValue.indexOf(',') == -1 ? codeOrCodeValue.length() : codeOrCodeValue.indexOf(','));
	}

	private boolean isLimitDetailLevelViolationCheck(Integer routineSysSeq) {
		return (String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.AMT_EXCESS)
				|| String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.TENOR_EXCESS));
	}

	private boolean isLimitMasterLevelViolationCheck(Integer routineSysSeq) {
		return (String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.STATUS_CHECK)
				|| String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.EXPIRY_CHECK)
				|| String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.RESTRICTIONS_CHECK)
				|| String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.ISRESTRICTED_CHECK)
				|| String.valueOf(routineSysSeq).equals(ConstViolationCheckRoutines.UOL_CHECK));
	}

	private RuleExceptionResultDto isSkipLimitCheckingForActor(WfLimitCheckRuleModel rule, DAADealActorDto actor) {

		Optional<WfLimitCheckRuleExceptionModel> exception = rule.getWfLmtCheckRuleExceptions().stream()
				.filter(p -> p.getDealActor().getActorTypeSysSeq() == actor.getActorTypeSysSeq()).findFirst();

		RuleExceptionResultDto ruleExceptionResultDto = new RuleExceptionResultDto();

		if (exception.isPresent() && exception.get().getLmtTypeSysSeq() == null) {

			Long routineSysSeq = exception.get().getBoolExcRoutineSysSeq();
			if (routineSysSeq != null && !routineContext.executeRoutine(routineSysSeq).getIsTrue()) {
				ruleExceptionResultDto.setIsSkipLimitChecking(true);
			} else {
				ruleExceptionResultDto.setIsReport((byte) rule.getIsReport());
			}
		}

		return ruleExceptionResultDto;
	}

	private RuleExceptionResultDto isSkipLimitCheckingForLimitDetail(WfLimitCheckRuleModel rule, DAADealActorDto actor,
			DAADealActorDetailDto detail) {

		Optional<WfLimitCheckRuleExceptionModel> exception = rule.getWfLmtCheckRuleExceptions().stream()
				.filter(p -> p.getDealActor().getActorTypeSysSeq() == actor.getActorTypeSysSeq()
						&& (p.getLmtTypeSysSeq() == null || p.getLmtTypeSysSeq() == detail.getLimitTypeSysSeq()))
				.findFirst();

		RuleExceptionResultDto ruleExceptionResultDto = new RuleExceptionResultDto();

		if (exception.isPresent()) {

			Long routineSysSeq = exception.get().getBoolExcRoutineSysSeq();

			if (routineSysSeq != null && !routineContext.executeRoutine(routineSysSeq).getIsTrue()) {
				ruleExceptionResultDto.setIsSkipLimitChecking(true);
			} else {
				ruleExceptionResultDto.setIsReport((byte) rule.getIsReport());
			}
		}

		return ruleExceptionResultDto;
	}

	public abstract ViolationDealDataDto loadDealData(ViolationDealInfoDto violationDealInfoDto);

	public abstract ViolationDealDataDto filterByActorType(ViolationDealDataDto violationDealDataDto);

	public abstract DealViolationModel createOrUpdateLimitMasterViolation(CheckViolationResultDto limitViolation,
			DealViolationModel dealViolationModel, DAADealActorDto actor, LimitMasterDto limitMasterDto,
			WfLimitCheckRuleModel rule, Byte isRestrictionsIsReport);

	public abstract DealViolationModel createOrUpdateLimitDetailViolation(LimitDetailDto limitDetailDto,
			CheckViolationResultDto limitViolation, DealViolationModel dealViolationModel, DAADealActorDto actor,
			LimitMasterDto limitMasterDto, List<LimitDetailDto> limitDetailDtos, WfLimitCheckRuleModel rule,
			Byte isAmountExcessIsReport);

	public abstract void removeUnnecessaryParentsHierarchy(DAADealActorDto actor, DealViolationModel dealViolationModel,
			LimitMasterDto limitMasterDto);

}
