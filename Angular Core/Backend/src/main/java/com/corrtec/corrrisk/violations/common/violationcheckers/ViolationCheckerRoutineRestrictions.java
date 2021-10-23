package com.corrtec.corrrisk.violations.common.violationcheckers;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component(ConstViolationCheckRoutines.RESTRICTIONS_CHECK)
public class ViolationCheckerRoutineRestrictions implements ViolationCheckerRoutine {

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

		if (Optional.ofNullable(limitMasterDto.getLmtGenRestrc()).isPresent()
				&& !(limitMasterDto.getLmtGenRestrc().isEmpty())) {

			checkViolationResultDto.setIsViolation(GlobalConstants.BYTE_TRUE);
			checkViolationResultDto.setIsActorLimitRestrictionsViolations(GlobalConstants.BYTE_TRUE);

		}

		if (Optional.ofNullable(limitMasterDto.getLmtStdRestrc()).isPresent()
				&& !(limitMasterDto.getLmtStdRestrc().isEmpty())) {

			checkViolationResultDto.setIsViolation(GlobalConstants.BYTE_TRUE);
			checkViolationResultDto.setIsActorLimitRestrictionsViolations(GlobalConstants.BYTE_TRUE);

		}

		return checkViolationResultDto;
	}

}
