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
extends ViolationsBase<T,U,V,X,Y,Z> {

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
		System.out.println("LV-APPROVE wfLimitCheckRuleModels: "+ wfLimitCheckRuleModels);
		
		System.out.println("LV-APPROVE violationDealInfoDto: " + violationDealInfoDto);
		System.out.println("LV-APPROVE violationDealInfoDto:getDealContrRefNo " + violationDealInfoDto.getDealContrRefNo());
		// set properties for dealViolationModel.
		dealViolationModel.setApprComments(violationDealInfoDto.getComments());
		System.out.println("LV-APPROVE CHECK 1: ");
		dealViolationModel.setActionDate(new Date());
		System.out.println("LV-APPROVE CHECK 2: ");
		dealViolationModel.setDealActionSysSeq(violationDealInfoDto.getDealActionSysSeq());
		System.out.println("LV-APPROVE CHECK 3: ");
		dealViolationModel.setDealAmount(violationDealInfoDto.getDealAmt());
		System.out.println("LV-APPROVE CHECK 4: ");
		dealViolationModel.setDealAmountCv(violationDealInfoDto.getDealAmtCV());
		System.out.println("LV-APPROVE CHECK 5: ");
		dealViolationModel.setDealBalAmount(violationDealInfoDto.getDealBalanceAmt());
		System.out.println("LV-APPROVE CHECK 6: ");
		dealViolationModel.setDealBalAmountCv(violationDealInfoDto.getDealBalanceAmtCV());
		System.out.println("LV-APPROVE CHECK 7: ");
		dealViolationModel.setDealCcySysSeq(violationDealInfoDto.getDealCcySysSeq());
		System.out.println("LV-APPROVE CHECK 8: ");
		dealViolationModel.setDealContrRefNo(violationDealInfoDto.getDealContrRefNo());
		System.out.println("LV-APPROVE CHECK 9: ");
		dealViolationModel.setDealMatDate(violationDealInfoDto.getDealMatDate());
		System.out.println("LV-APPROVE CHECK 10: ");
		dealViolationModel.setDealStartDate(violationDealInfoDto.getDealStartDate());
		System.out.println("LV-APPROVE CHECK 11: ");
		dealViolationModel.setDealStatus(violationDealInfoDto.getDealStatus());
		System.out.println("LV-APPROVE CHECK 12: ");
		dealViolationModel.setUserSysSeq(violationDealInfoDto.getUserSysSeq());
		System.out.println("LV-APPROVE CHECK 13: ");
		dealViolationModel.setIsExtAppr(violationDealInfoDto.getIsExternalApproval());
		System.out.println("LV-APPROVE CHECK 14: ");
		dealViolationModel.setExtApprComments(violationDealInfoDto.getExtApprComments());
		System.out.println("LV-APPROVE CHECK 15: ");
		dealViolationModel.setIsOverride(violationDealInfoDto.getIsOverride());
		System.out.println("LV-APPROVE CHECK 16: ");
		dealViolationModel.setIsReport(violationDealInfoDto.getIsReport());
		System.out.println("LV-APPROVE CHECK 17: ");

		System.out.println("LV-APPROVE CHECK 18: ");
		
		dealViolationModel = this.pfLimitViolationService.checkViolations(violationDealInfoDto, dealViolationModel,
				wfLimitCheckRuleModels);

		System.out.println("LV-APPROVE CHECK 19: ");
		boolean isViolationsExist = super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);
		
		System.out.println("LV-APPROVE CHECK 20: ");
		return isViolationsExist;
	}



}
