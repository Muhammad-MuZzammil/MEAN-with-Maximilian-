package com.corrtec.corrrisk.distribution.violations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustModel;
import com.corrtec.corrrisk.distribution.violations.ctry.TransDistributionCtryLimitViolationService;
import com.corrtec.corrrisk.distribution.violations.cust.TransDistributionCustLimitViolationService;
import com.corrtec.corrrisk.violations.common.ViolationsBase;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationModel;
import com.corrtec.corrrisk.violations.common.cust.CustLimitDetailViolationModel;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;
import com.corrtec.corrrisk.violations.common.dtos.ViolationDealInfoDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class ViolationsDist extends
		ViolationsBase<DAATransDistributionCustModel, CustLimitViolationModel, CustLimitDetailViolationModel, DAATransDistributionCtryModel, CtryLimitViolationModel, CtryLimitDetailViolationModel> {

	@Autowired
	public ViolationsDist(TransDistributionCustLimitViolationService custLimitViolationService,
			TransDistributionCtryLimitViolationService ctryLimitViolationService,
			AutoApprovalRoutineRepository autoAppRoutineRepository) {
		
		super(custLimitViolationService, ctryLimitViolationService, autoAppRoutineRepository);

	}

	public boolean checkViolations(ViolationDealInfoDto violationDealInfoDto) {

		DealViolationModel dealViolationModel = new DealViolationModel();
		dealViolationModel.setTrxDistSysSeq(violationDealInfoDto.getDealSysSeq());
		return super.checkAndSaveViolations(violationDealInfoDto, dealViolationModel);

	}

}
