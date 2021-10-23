package com.corrtec.corrrisk.partbought.violations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;
import com.corrtec.corrrisk.partbought.violations.ctry.TransPartBoughtCtryLimitViolationService;
import com.corrtec.corrrisk.partbought.violations.cust.TransPartBoughtCustLimitViolationService;
import com.corrtec.corrrisk.partbought.violations.pf.TransPartBoughtPfLimitViolationService;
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
public class ViolationsPartBought extends
		ViolationsBasePF<DAATransPartBoughtCustModel, CustLimitViolationModel, CustLimitDetailViolationModel, DAATransPartBoughtCtryModel, CtryLimitViolationModel, CtryLimitDetailViolationModel, DAAPartBoughtPfModel, PfLimitViolationModel, PfLimitDetailViolationModel> {

	@Autowired
	public ViolationsPartBought(TransPartBoughtCustLimitViolationService custLimitViolationService, 
				TransPartBoughtCtryLimitViolationService ctryLimitViolationService, 
				TransPartBoughtPfLimitViolationService pfLimitViolationService,
				AutoApprovalRoutineRepository autoAppRoutineRepository) {
		
		super(custLimitViolationService, ctryLimitViolationService, pfLimitViolationService, autoAppRoutineRepository);
		
	}

	public boolean checkViolations(ViolationDealInfoDto violationDealInfoDto) {

		DealViolationModel dealViolationModel = new DealViolationModel();
		dealViolationModel.setTrxPbSysSeq(violationDealInfoDto.getDealSysSeq());

		return super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);

	}

}
