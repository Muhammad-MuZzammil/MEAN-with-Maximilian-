/**
 * 
 */
package com.corrtec.core.configuration.params.sysParams;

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
import com.corrtec.core.exception.CorrCustomException;
//import net.sf.ehcache.CacheManager;

/**
 * @author asad
 *
 */

@Service
public class SysParamsService extends BaseService<SysParamsModel>{
	
	SysParamsRepository sysparamsRepository;
	ILoggerService logger;
	@Autowired
	ParameterVersionRepository parameterVersionRepository;
	
	@Autowired
	public SysParamsService(SysParamsRepository sysparametersRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(sysparametersRepository, logger);
		tableID = EnmSysTable.SYSTEM_PARAMETERS;
		this.sysparamsRepository = sysparametersRepository;
	}

//	@Override
	@Transactional(propagation=Propagation.NOT_SUPPORTED)
	@Cacheable(value = "sysParamCache")
	public SysParamsModel getDetail(long id) {
		
		
//		int size = CacheManager.ALL_CACHE_MANAGERS.get(0)
//				  .getCache("com.corrtec.core.configuration.params.sysParams.SysParamsModel").getSize();
		
		SysParamsModel modelObject = sysparamsRepository.findById(id).orElse(null);
		if(modelObject == null) {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}
		System.out.println("Detail successfully sp");
		return modelObject;
	}
	@CacheEvict(value = "sysParamCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}
	
	@CachePut(value = "sysParamCache")
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysParamsModel update(long id, SysParamsModel objModel) {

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
		if (!sysparamsRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysParamsModel modelObject = sysparamsRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysParameterVersion() + 1;
		parameterVersionModel.setSysParameterVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	public long getDaysPrior()
	{
		return sysparamsRepository.getDueOverDuePrPymnt();
	}

	@Override
	public long getSysSeq(SysParamsModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	
	@Override
	public int getVersionNo(SysParamsModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysParamsModel objModel, int version) {}
	@Override
	public void setStatus(SysParamsModel objModel, int status) {}
	@Override
	public  int getStatus(SysParamsModel objModel)	{return -1;	};		
	
	public void setEmailModelValues(SysParamsModel sysParamsModel) {
		sysParamsModel.setHost("192.168.1.7");
		sysParamsModel.setIsSSL((byte) 0);
		sysParamsModel.setIsTls((byte)1);
		sysParamsModel.setTlsPort(587);
		sysParamsModel.setUsername("muzzammil@corrtec.com");
		sysParamsModel.setPassword("mm12");
		sysParamsModel.setIsAuth((byte)1);
		sysParamsModel.setIsEmailSent((byte)1);
		
	}
}
