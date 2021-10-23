package com.corrtec.corrrisk.violations.common.violationcheckers;

import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component
public interface ViolationCheckerRoutine {
	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor, DAADealActorDetailDto daaDealActorDetailDto,
			ViolationDealDataDto violationDealData);
}
