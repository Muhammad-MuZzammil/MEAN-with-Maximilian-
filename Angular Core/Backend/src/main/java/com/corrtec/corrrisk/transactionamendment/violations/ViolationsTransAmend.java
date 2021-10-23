package com.corrtec.corrrisk.transactionamendment.violations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;
import com.corrtec.corrrisk.transactionamendment.violations.ctry.TransAmendCtryLimitViolationService;
import com.corrtec.corrrisk.transactionamendment.violations.cust.TransAmendCustLimitViolationService;
import com.corrtec.corrrisk.transactionamendment.violations.pf.TransAmendPfLimitViolationService;
import com.corrtec.corrrisk.violations.common.ViolationsBasePF;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationModel;
import com.corrtec.corrrisk.violations.common.cust.CustLimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;
import com.corrtec.corrrisk.violations.common.pf.PfLimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class ViolationsTransAmend extends
		ViolationsBasePF<DAATransAmendCustModel, CustLimitViolationModel, CustLimitDetailViolationModel, DAATransAmendCtryModel, CtryLimitViolationModel, CtryLimitDetailViolationModel, DAATransAmendPfModel, PfLimitViolationModel, PfLimitDetailViolationModel> {

	@Autowired
	public ViolationsTransAmend(TransAmendCustLimitViolationService custLimitViolationService, 
			TransAmendCtryLimitViolationService ctryLimitViolationService, 
			TransAmendPfLimitViolationService pfLimitViolationService,
			AutoApprovalRoutineRepository autoAppRoutineRepository) {
		
		super(custLimitViolationService, ctryLimitViolationService, pfLimitViolationService, autoAppRoutineRepository);
		
	}

	public boolean checkViolations(ViolationDealInfoDto violationDealInfoDto) {

		DealViolationModel dealViolationModel = new DealViolationModel();
		dealViolationModel.setTrxAmendSysSeq(violationDealInfoDto.getDealSysSeq());

		return super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);

	}

}
