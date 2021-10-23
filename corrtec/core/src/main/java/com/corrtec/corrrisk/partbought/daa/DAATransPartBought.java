package com.corrtec.corrrisk.partbought.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABasePF;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtry;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryDetailModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCust;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustDetailModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPf;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPartBought extends
		DAABasePF<DAATransPartBoughtCustModel, DAATransPartBoughtCustDetailModel, DAATransPartBoughtCustExposureModel, DAATransPartBoughtCtryModel, DAATransPartBoughtCtryDetailModel, DAATransPartBoughtCtryExposureModel, DAAPartBoughtPfModel, DAAPartBoughtPfDetailModel, DAAPartBoughtPfExposureModel> {

	@Autowired
	public DAATransPartBought(DAATransPartBoughtCust daaTransPartBoughtCust,
			DAATransPartBoughtCtry daaTransPartBoughtCtry, DAAPartBoughtPf dAAPartBoughtPf) {
		super(daaTransPartBoughtCust, daaTransPartBoughtCtry, dAAPartBoughtPf);

	}

}
