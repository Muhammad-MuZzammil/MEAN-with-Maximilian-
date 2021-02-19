package com.corrtec.corrrisk.violations.common.violationcheckers;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component(ConstViolationCheckRoutines.EXPIRY_CHECK)
public class ViolationCheckerRoutineExpiredLimits implements ViolationCheckerRoutine {

	@Override
	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor,
			DAADealActorDetailDto daaDealActorDetailDto, ViolationDealDataDto violationDealData) {

		CheckViolationResultDto checkViolationResultDto = new CheckViolationResultDto();

		LimitMasterDto limitMasterDto = actor.getDaaDealActorDetails().stream().findFirst()
				.orElseThrow(
						() -> new CorrCustomException("lc.NoDAADetailRowExists",
								new String[] { String.valueOf(actor.getActorTypeSysSeq()),
										String.valueOf(actor.getActorSysSeq()) }))
				.getLimitDetailDto().getLimitMasterDto();

		if (Optional.ofNullable(limitMasterDto.getExpireOn()).isPresent()) {
			LocalDate expiryDate = CommonComputations.convertToLocalDate(limitMasterDto.getExpireOn());
			LocalDate currentDate = LocalDate.now();

			if (ChronoUnit.DAYS.between(currentDate, expiryDate) < 0) {
				checkViolationResultDto.setIsViolation(GlobalConstants.BYTE_TRUE);
				checkViolationResultDto.setIsActorLimitExpiryViolation(GlobalConstants.BYTE_TRUE);
				checkViolationResultDto.setActorLimitExpiry(new Date());
			}
		}

		return checkViolationResultDto;
	}

}
