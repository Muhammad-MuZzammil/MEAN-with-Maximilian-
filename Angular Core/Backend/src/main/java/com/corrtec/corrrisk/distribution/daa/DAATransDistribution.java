package com.corrtec.corrrisk.distribution.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABaseAgreement;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgr;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrDetailModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtry;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryExposureModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCust;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustDetailModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureModel;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistribution extends
		DAABaseAgreement<DAATransDistributionCustModel, DAATransDistributionCustDetailModel, DAATransDistributionCustExposureModel, DAATransDistributionCtryModel, DAATransDistributionCtryDetailModel, DAATransDistributionCtryExposureModel, DAATransDistributionAgrModel, DAATransDistributionAgrDetailModel, DAATransDistributionAgrExposureModel> {

	@Autowired
	public DAATransDistribution(DAATransDistributionCust daaTransDistributionCust,
			DAATransDistributionCtry daaTransDistributionCtry, DAATransDistributionAgr daaTransDistributionAgr) {
		super(daaTransDistributionCust, daaTransDistributionCtry, daaTransDistributionAgr);

	}

}
