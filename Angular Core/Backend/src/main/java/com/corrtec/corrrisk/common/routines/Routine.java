package com.corrtec.corrrisk.common.routines;

import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component
public interface Routine {
	public RoutineResultDto executeRoutine();
}
