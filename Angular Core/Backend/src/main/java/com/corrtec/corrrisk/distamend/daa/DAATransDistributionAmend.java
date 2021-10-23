package com.corrtec.corrrisk.distamend.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABaseAgreement;
import com.corrtec.corrrisk.distamend.daa.agr.DAATransDistributionAmendAgr;
import com.corrtec.corrrisk.distamend.daa.agr.DAATransDistributionAmendAgrDetailModel;
import com.corrtec.corrrisk.distamend.daa.agr.DAATransDistributionAmendAgrExposureModel;
import com.corrtec.corrrisk.distamend.daa.agr.DAATransDistributionAmendAgrModel;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtry;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryDetailModel;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryExposureModel;
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryModel;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCust;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCustDetailModel;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCustExposureModel;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionAmend extends
		DAABaseAgreement<DAATransDistributionAmendCustModel, DAATransDistributionAmendCustDetailModel, DAATransDistributionAmendCustExposureModel, DAATransDistributionAmendCtryModel, DAATransDistributionAmendCtryDetailModel, DAATransDistributionAmendCtryExposureModel, DAATransDistributionAmendAgrModel, DAATransDistributionAmendAgrDetailModel, DAATransDistributionAmendAgrExposureModel> {

	@Autowired
	public DAATransDistributionAmend(DAATransDistributionAmendCust daaTransDistributionAmendCust,
			DAATransDistributionAmendCtry daaTransDistributionAmendCtry, DAATransDistributionAmendAgr daaTransDistributionAmendAgr) {
		super(daaTransDistributionAmendCust, daaTransDistributionAmendCtry, daaTransDistributionAmendAgr);

	}

}
