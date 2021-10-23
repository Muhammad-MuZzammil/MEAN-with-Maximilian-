package com.corrtec.corrrisk.transaction.violations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;
import com.corrtec.corrrisk.transaction.violations.ctry.TransCtryLimitViolationService;
import com.corrtec.corrrisk.transaction.violations.cust.TransCustLimitViolationService;
import com.corrtec.corrrisk.transaction.violations.pf.TransPfLimitViolationService;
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
public class ViolationsTrans extends
		ViolationsBasePF<DAATransCustModel, CustLimitViolationModel, CustLimitDetailViolationModel, DAATransCtryModel, CtryLimitViolationModel, CtryLimitDetailViolationModel, DAATransPfModel, PfLimitViolationModel, PfLimitDetailViolationModel> {

	@Autowired
	public ViolationsTrans(TransCustLimitViolationService custLimitViolationService, 
			TransCtryLimitViolationService ctryLimitViolationService, 
			TransPfLimitViolationService pfLimitViolationService,
			AutoApprovalRoutineRepository autoAppRoutineRepository) {
		
		super(custLimitViolationService, ctryLimitViolationService, pfLimitViolationService, autoAppRoutineRepository);
		
	}

	public boolean checkViolations(ViolationDealInfoDto violationDealInfoDto) {

		DealViolationModel dealViolationModel = new DealViolationModel();
		dealViolationModel.setTrxSysSeq(violationDealInfoDto.getDealSysSeq());

		return super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);

	}

}
