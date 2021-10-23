package com.corrtec.corrrisk.violations.common.violationcheckers;

import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitDetailBaseService;
import com.corrtec.corrrisk.violations.common.ConstViolationCheckRoutines;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitMasterDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealDataDto;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

@Component(ConstViolationCheckRoutines.ISRESTRICTED_CHECK)
public class ViolationCheckerRoutineIsRestricted implements ViolationCheckerRoutine {

	@Override
	public CheckViolationResultDto checkViolation(ViolationDealInfoDto violationDealInfoDto,
			WfLimitCheckRuleModel wfLimitCheckRuleModels, DAADealActorDto actor, DAADealActorDetailDto daaDealActorDetailDto,
			ViolationDealDataDto violationDealData) {


		CheckViolationResultDto checkViolationResultDto = new CheckViolationResultDto();

		LimitMasterDto limitMasterDto = actor.getDaaDealActorDetails().stream().findFirst()
				.orElseThrow(
						() -> new CorrCustomException("lc.NoDAADetailRowExists",
								new String[] { String.valueOf(actor.getActorTypeSysSeq()),
										String.valueOf(actor.getActorSysSeq()) }))
				.getLimitDetailDto().getLimitMasterDto();

		if(limitMasterDto.getIsRestrict()==GlobalConstants.BYTE_TRUE) {
			checkViolationResultDto.setIsViolation(GlobalConstants.BYTE_TRUE);
			checkViolationResultDto.setIsActorLimitIsRestrictedViolation(GlobalConstants.BYTE_TRUE);
			//checkViolationResultDto.setActorLimitStatus((long)limitMasterDto.getStatus());
		}

		return checkViolationResultDto;
	}

}
