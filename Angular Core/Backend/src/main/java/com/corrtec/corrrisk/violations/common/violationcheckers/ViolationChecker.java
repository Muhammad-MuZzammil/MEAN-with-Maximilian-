package com.corrtec.corrrisk.violations.common.violationcheckers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component
public class ViolationChecker {

	Map<String, ViolationCheckerRoutine> violationCheckerRoutines;
	

	@Autowired
	public ViolationChecker(Map<String, ViolationCheckerRoutine> violationCheckerRoutines) {
		this.violationCheckerRoutines = violationCheckerRoutines;
	
	}

	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor, DAADealActorDetailDto daaDealActorDetailDto,
			ViolationDealDataDto violationDealData) {
		
		
		
		return violationCheckerRoutines.get(String.valueOf(wfLimitCheckRuleModels.getLcRoutineSysSeq()))
				.checkViolation(violationDealInfoDto, wfLimitCheckRuleModels, actor, daaDealActorDetailDto, violationDealData);
	}

}
