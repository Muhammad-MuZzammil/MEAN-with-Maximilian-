package com.corrtec.corrrisk.violations.common.violationcheckers;

import org.springframework.stereotype.Component;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component(ConstViolationCheckRoutines.UOL_CHECK)
public class ViolationCheckerRoutineUOL implements ViolationCheckerRoutine {

	@Override
	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor, DAADealActorDetailDto daaDealActorDetailDto,
			ViolationDealDataDto violationDealData) {


		CheckViolationResultDto checkViolationResultDto = new CheckViolationResultDto();
		checkViolationResultDto.setIsViolation(GlobalConstants.BYTE_FALSE);
		return checkViolationResultDto;
	}

}
