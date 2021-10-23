package com.corrtec.corrrisk.partboughtammendment.violations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;
import com.corrtec.corrrisk.partboughtammendment.violations.ctry.TransPartBoughtAmendCtryLimitViolationService;
import com.corrtec.corrrisk.partboughtammendment.violations.cust.TransPartBoughtAmendCustLimitViolationService;
import com.corrtec.corrrisk.partboughtammendment.violations.pf.TransPartBoughtAmendPfLimitViolationService;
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
public class ViolationsPartBoughtAmend extends
		ViolationsBasePF<DAATransPartBoughtAmendCustModel, CustLimitViolationModel, CustLimitDetailViolationModel, DAATransPartBoughtAmendCtryModel, CtryLimitViolationModel, CtryLimitDetailViolationModel, DAAPartBoughtAmendPfModel, PfLimitViolationModel, PfLimitDetailViolationModel> {

	@Autowired
	public ViolationsPartBoughtAmend(TransPartBoughtAmendCustLimitViolationService custLimitViolationService, 
				TransPartBoughtAmendCtryLimitViolationService ctryLimitViolationService, 
				TransPartBoughtAmendPfLimitViolationService pfLimitViolationService,
				AutoApprovalRoutineRepository autoAppRoutineRepository) {
		
		super(custLimitViolationService, ctryLimitViolationService, pfLimitViolationService, autoAppRoutineRepository);
		
	}

	public boolean checkViolations(ViolationDealInfoDto violationDealInfoDto) {

		DealViolationModel dealViolationModel = new DealViolationModel();
		dealViolationModel.setTrxPbAmendSysSeq(violationDealInfoDto.getDealSysSeq());

		return super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);

	}

}
