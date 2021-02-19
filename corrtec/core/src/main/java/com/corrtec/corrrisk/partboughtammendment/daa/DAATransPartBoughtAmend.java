package com.corrtec.corrrisk.partboughtammendment.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABasePF;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtry;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCust;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPf;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfDetailModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel;
import com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPartBoughtAmend extends
		DAABasePF<DAATransPartBoughtAmendCustModel, DAATransPartBoughtAmendCustDetailModel, DAATransPartBoughtAmendCustExposureModel, DAATransPartBoughtAmendCtryModel, DAATransPartBoughtAmendCtryDetailModel, DAATransPartBoughtAmendCtryExposureModel, DAAPartBoughtAmendPfModel, DAAPartBoughtAmendPfDetailModel, DAAPartBoughtAmendPfExposureModel> {

	@Autowired
	public DAATransPartBoughtAmend(DAATransPartBoughtAmendCust daaTransPartBoughtAmendCust,
			DAATransPartBoughtAmendCtry daaTransPartBoughtAmendCtry, DAAPartBoughtAmendPf dAAPartBoughtAmendPf) {
		super(daaTransPartBoughtAmendCust, daaTransPartBoughtAmendCtry, dAAPartBoughtAmendPf);

	}

}
