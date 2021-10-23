/**
 * 
 */
package com.corrtec.core.setup.riskratingtier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.region.RegionModel;

/**
 * The service class for the {@link com.corrtec.core.setup.riskratingtier.RiskRatingTierModel RiskRatingTierModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Shahid Siddique
 */
@Service
public class RiskRatingTierService extends BaseService<RiskRatingTierModel>{
	
	RiskRatingTierRepository riskratingtierRepository;
	ILoggerService logger;
	
	@Autowired
	public RiskRatingTierService(RiskRatingTierRepository riskratingtierRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(riskratingtierRepository, logger);
		tableID = EnmSysTable.RISK_RATING_TIER; //Setting base class's TableID / ModuleID for audit logging
		this.riskratingtierRepository = riskratingtierRepository;
	}

	@Override
	public long getSysSeq(RiskRatingTierModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(RiskRatingTierModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(RiskRatingTierModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(RiskRatingTierModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(RiskRatingTierModel objModel)	{
		
		return objModel.getStatus() ;
	};
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void dissociateRiskRating(long rrtSysSeq) {
		//taskID = EnmSysTask.DELETE;
		RiskRatingTierRepository.dissociateRiskRating(rrtSysSeq);	
	}


	
}
