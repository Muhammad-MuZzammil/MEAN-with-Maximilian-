package com.corrtec.corrrisk.violations.common.violationcheckers;

import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Component(ConstViolationCheckRoutines.TENOR_EXCESS)
public class ViolationCheckerRoutineTenorExcess implements ViolationCheckerRoutine {

	@Override
	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor, DAADealActorDetailDto daaDealActorDetailDto,
			ViolationDealDataDto violationDealData) {

		CheckViolationResultDto violationResult = new CheckViolationResultDto();
		if (daaDealActorDetailDto.getLimitDetailDto().getLmtEntitySysSeq() == EnumLimitEntity.TN
				.getLimitEntitySysSeq()) {
			Long tenorExcess = violationDealInfoDto.getDealTenor()
					- Long.parseLong(daaDealActorDetailDto.getLimitDetailDto().getLmtKey());

			if (tenorExcess > 0) {
				violationResult.setIsLimitTenorExcessViolation(GlobalConstants.BYTE_TRUE);
				violationResult.setTenorExcess(tenorExcess);
				violationResult.setIsViolation(GlobalConstants.BYTE_TRUE);
			}
		}
		return violationResult;
	}

}
