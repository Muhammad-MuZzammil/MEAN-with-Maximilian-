package com.corrtec.corrrisk.violations.common;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationBaseService;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Component
public class ViolationsBasePF<T extends DAADealActorModel, U extends LimitMasterViolationModel, V extends LimitDetailViolationModel, X extends DAADealActorModel, Y extends LimitMasterViolationModel, Z extends LimitDetailViolationModel, PF1 extends DAADealActorModel, PF2 extends LimitMasterViolationModel, PF3 extends LimitDetailViolationModel>
		extends ViolationsBase<T, U, V, X, Y, Z> {

	private DealViolationBaseService<PF1, PF2, PF3> pfLimitViolationService;

	public ViolationsBasePF() {

	}

	public ViolationsBasePF(DealViolationBaseService<T, U, V> custLimitViolationService,
			DealViolationBaseService<X, Y, Z> ctryLimitViolationService,
			DealViolationBaseService<PF1, PF2, PF3> pfLimitViolationService,
			AutoApprovalRoutineRepository autoAppRoutineRepository) {

		super(custLimitViolationService, ctryLimitViolationService, autoAppRoutineRepository);
		this.pfLimitViolationService = pfLimitViolationService;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public boolean checkAndSaveViolations(ViolationDealInfoDto violationDealInfoDto,
			DealViolationModel dealViolationModel) {

		List<WfLimitCheckRuleModel> wfLimitCheckRuleModels = wfLimitCheckRuleService
				.findLimitCheckRules(violationDealInfoDto.getDealActionSysSeq());

		dealViolationModel.setApprComments(violationDealInfoDto.getComments());
		dealViolationModel.setActionDate(new Date());
		dealViolationModel.setDealActionSysSeq(violationDealInfoDto.getDealActionSysSeq());
		dealViolationModel.setDealAmount(violationDealInfoDto.getDealAmt());
		dealViolationModel.setDealAmountCv(violationDealInfoDto.getDealAmtCV());
		dealViolationModel.setDealBalAmount(violationDealInfoDto.getDealBalanceAmt());
		dealViolationModel.setDealBalAmountCv(violationDealInfoDto.getDealBalanceAmtCV());
		dealViolationModel.setDealCcySysSeq(violationDealInfoDto.getDealCcySysSeq());
		dealViolationModel.setDealContrRefNo(violationDealInfoDto.getDealContrRefNo());
		dealViolationModel.setDealMatDate(violationDealInfoDto.getDealMatDate());
		dealViolationModel.setDealStartDate(violationDealInfoDto.getDealStartDate());
		dealViolationModel.setDealStatus(violationDealInfoDto.getDealStatus());
		dealViolationModel.setUserSysSeq(violationDealInfoDto.getUserSysSeq());
		dealViolationModel.setIsExtAppr(violationDealInfoDto.getIsExternalApproval());
		dealViolationModel.setExtApprComments(violationDealInfoDto.getExtApprComments());
		dealViolationModel.setIsOverride(violationDealInfoDto.getIsOverride());
		dealViolationModel.setIsReport(violationDealInfoDto.getIsReport());

		dealViolationModel = this.pfLimitViolationService.checkViolations(violationDealInfoDto, dealViolationModel,
				wfLimitCheckRuleModels);

		boolean isViolationsExist = super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);

		return isViolationsExist;
	}

}
