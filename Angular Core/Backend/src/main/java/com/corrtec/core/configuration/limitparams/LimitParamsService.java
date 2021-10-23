/**
 * 
 */
package com.corrtec.core.configuration.limitparams;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.parameterVersion.ParameterVersionModel;
import com.corrtec.core.common.parameterVersion.ParameterVersionRepository;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.customergroup.CustomerGroupModel;
//import net.sf.ehcache.CacheManager;

/**
 * @author sgd
 *
 */

@Service
public class LimitParamsService extends BaseService<LimitParamsModel>{
	
	LimitParamsRepository limitparamsRepository;
	ILoggerService logger;

	@Autowired
	ParameterVersionRepository parameterVersionRepository;
	@Autowired
	public LimitParamsService(LimitParamsRepository limitparametersRepository,@Qualifier("setupLogService") ILoggerService logger) {
		
		super(limitparametersRepository,logger);
		tableID = EnmSysTable.LIMIT_PARAMETERS;
		this.limitparamsRepository = limitparametersRepository;
	}
	
	@CacheEvict(value = "lmtParamCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}

	@Override
	@Transactional(propagation=Propagation.NOT_SUPPORTED)
	@Cacheable(value = "lmtParamCache")
	public LimitParamsModel getDetail(long id) {
		
		
		/*
		 * int size = CacheManager.ALL_CACHE_MANAGERS.get(0)
		 * .getCache("com.corrtec.core.configuration.params.sysParams.SysParamsModel").
		 * getSize();
		 */		
		
		LimitParamsModel modelObject = limitparamsRepository.findById(id).orElse(null);
		if(modelObject == null) {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}
				
		return modelObject;
	}

	@Override
	public long getSysSeq(LimitParamsModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	
	@Override
	public int getVersionNo(LimitParamsModel objModel) {return -1;}
	@Override
	public void setVersionNo(LimitParamsModel objModel, int version) {}
	@Override
	public void setStatus(LimitParamsModel objModel, int status) {}
	@Override
	public  int getStatus(LimitParamsModel objModel)	{return -1;	};
	
	@CachePut(value = "lmtParamCache")
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public LimitParamsModel update(long id, LimitParamsModel objModel) {

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.println("Inside Base Class");
		System.out.println(this.getStatus(objModel));
		
		System.out.println(tableID);
		System.out.println(taskID);
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		System.out.println("Inside Base Class");
		System.out.println(this.getStatus(objModel));

		if (this.getStatus(objModel) != EnmSysStatus.Entered.getStatusIdInt()) {
			this.setStatus(objModel, EnmSysStatus.Modified.getStatusIdInt());
		}
		System.out.println(this.getStatus(objModel));
		if (!limitparamsRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		LimitParamsModel modelObject = limitparamsRepository.save(objModel);

		createSetupLog(id);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

//		if (secondaryTaskID != null) {
//			taskID = secondaryTaskID;
//			createSetupLog(id);
//		}

		appLogger.info("Record has been updated successfully");
		ParameterVersionModel parameterVersionModel = parameterVersionRepository.findBySysSeq(1L);
		int limitPolicyVersion = parameterVersionModel.getLimitPolicyVersion() + 1;
		parameterVersionModel.setLimitPolicyVersion(limitPolicyVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
}
