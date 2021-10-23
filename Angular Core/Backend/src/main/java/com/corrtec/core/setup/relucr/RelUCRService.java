package com.corrtec.core.setup.relucr;

import java.util.List;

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
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;
import com.corrtec.core.setup.ucr.UCRModel;

/**
 * @author Osama
 *
 */

@Service
public class RelUCRService extends BaseService<RelUCRModel> {
	
	RelUCRRepository relucrRepository ;
	ILoggerService logger;
	
	@Autowired
	public RelUCRService(RelUCRRepository relucrRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(relucrRepository,logger);
		tableID = EnmSysTable.RISK_RATING_TIER; //Setting base class's TableID / ModuleID for audit logging
		this.relucrRepository = relucrRepository;
	}

	
	@Override
	public long getSysSeq(RelUCRModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setStatus(RelUCRModel objModel, int s) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getStatus(RelUCRModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getVersionNo(RelUCRModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVersionNo(RelUCRModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long id) {
		
		
		tableID = EnmSysTable.RISK_RATING_TIER;
		taskID = EnmSysTask.DELETE_RISK_RATING;
		//TODO - taskID needs to be handled with secondary task.
		relucrRepository.deleteByUcrSysSeq(id);
		

	}
	
	
	public List<RelUCRModel> getByRiskRatingId(long id) {
		List<RelUCRModel> modelObjects = relucrRepository.findAllByrecSeq(id);
		return modelObjects;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public RelUCRModel add(RelUCRModel objModel) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.ADD_RISK_RATING, isTestProfile());
		//TODO - Here secondaryTask needs to be set.
		secondaryTaskID = EnmSysTask.ADD_RISK_RATING;
		RelUCRModel modelObject = super.add(objModel);

				return modelObject;
	}

}
