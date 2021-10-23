package com.corrtec.corrrisk.transactionamendment.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABasePF;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtry;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCust;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPf;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfDetailModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransAmend extends
		DAABasePF<DAATransAmendCustModel, DAATransAmendCustDetailModel, DAATransAmendCustExposureModel, DAATransAmendCtryModel, DAATransAmendCtryDetailModel, DAATransAmendCtryExposureModel, DAATransAmendPfModel, DAATransAmendPfDetailModel, DAATransAmendPfExposureModel> {

	private DAATransAmendCust daaTransAmendCust;
	private DAATransAmendCtry daaTransAmendCtry;
	private DAATransAmendPf daaTransAmendPf;
	
	@Autowired
	public DAATransAmend(DAATransAmendCust daaTransAmendCust, DAATransAmendCtry daaTransAmendCtry, DAATransAmendPf daaTransAmendPf) {
		super(daaTransAmendCust, daaTransAmendCtry, daaTransAmendPf);
		this.daaTransAmendCust = daaTransAmendCust;
		this.daaTransAmendCtry = daaTransAmendCtry;
		this.daaTransAmendPf = daaTransAmendPf;

	}
	
	public void updateAndBlockDistEffects(DAADealInfoDto daaDealInfoDto) {
		//SHD_A (DistEXP TAG)
		
		daaTransAmendCust.updateDistEffectForTACust(daaDealInfoDto);
		daaTransAmendCtry.updateDistEffectForTACtry(daaDealInfoDto);
		daaTransAmendPf.updateDistEffectForTAPf(daaDealInfoDto);
		
	}

}
