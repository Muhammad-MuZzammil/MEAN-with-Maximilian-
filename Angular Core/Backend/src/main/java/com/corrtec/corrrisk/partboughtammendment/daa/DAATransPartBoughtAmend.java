package com.corrtec.corrrisk.partboughtammendment.daa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.daa.common.DAABasePF;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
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
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtry;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCust;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPf;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPartBoughtAmend extends
		DAABasePF<DAATransPartBoughtAmendCustModel, DAATransPartBoughtAmendCustDetailModel, DAATransPartBoughtAmendCustExposureModel, DAATransPartBoughtAmendCtryModel, DAATransPartBoughtAmendCtryDetailModel, DAATransPartBoughtAmendCtryExposureModel, DAAPartBoughtAmendPfModel, DAAPartBoughtAmendPfDetailModel, DAAPartBoughtAmendPfExposureModel> {

	private DAATransPartBoughtAmendCust daaPartBoughtAmendCust;
	private DAATransPartBoughtAmendCtry daaPartBoughtAmendCtry;
	private DAAPartBoughtAmendPf daaPartBoughtAmendPf;
	
	@Autowired
	public DAATransPartBoughtAmend(DAATransPartBoughtAmendCust daaTransPartBoughtAmendCust,
			DAATransPartBoughtAmendCtry daaTransPartBoughtAmendCtry, DAAPartBoughtAmendPf dAAPartBoughtAmendPf,
			DAATransPartBoughtAmendCust daaPartBoughtAmendCust,DAATransPartBoughtAmendCtry daaPartBoughtAmendCtry,
			DAAPartBoughtAmendPf daaPartBoughtAmendPf) {
		super(daaTransPartBoughtAmendCust, daaTransPartBoughtAmendCtry, dAAPartBoughtAmendPf);
		this.daaPartBoughtAmendCust = daaPartBoughtAmendCust;
		this.daaPartBoughtAmendCtry = daaPartBoughtAmendCtry;
		this.daaPartBoughtAmendPf = daaPartBoughtAmendPf;

	}
	
	public void updateAndBlockDistEffects(DAADealInfoDto daaDealInfoDto) {
		//SHD_A (DistEXP TAG)
		
		daaPartBoughtAmendCust.updateDistEffectForPBACust(daaDealInfoDto);
		daaPartBoughtAmendCtry.updateDistEffectForPBACtry(daaDealInfoDto);
		daaPartBoughtAmendPf.updateDistEffectForPBAPf(daaDealInfoDto);
		
	}
	

}
