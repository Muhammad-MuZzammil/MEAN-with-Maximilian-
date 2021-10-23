package com.corrtec.corrrisk.transaction.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABasePF;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtry;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCust;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustDetailModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPf;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATrans extends
		DAABasePF<DAATransCustModel, DAATransCustDetailModel, DAATransCustExposureModel, DAATransCtryModel, DAATransCtryDetailModel, DAATransCtryExposureModel, DAATransPfModel, DAATransPfDetailModel, DAATransPfExposureModel> {

	@Autowired
	public DAATrans(DAATransCust daaTransCust, DAATransCtry daaTransCtry, DAATransPf daaTransPf) {
		super(daaTransCust, daaTransCtry, daaTransPf);

	}

}
