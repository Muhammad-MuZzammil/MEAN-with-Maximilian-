package com.corrtec.core.configuration.businessPolicy.limittypeDisplay;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.corrtec.core.common.parameterVersion.ParameterVersionModel;
import com.corrtec.core.common.parameterVersion.ParameterVersionRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;

@Service
public class LimittypeDisplayService  extends BaseService<LimittypeDisplayModel>{
	
	LimittypeDisplayRepository limitTypeDisplayRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public LimittypeDisplayService(LimittypeDisplayRepository limitTypeDisplayRepository) {
		super(limitTypeDisplayRepository);
		tableID = EnmSysTable.NONE; // Setting base class's TableID / ModuleID for audit logging
		this.limitTypeDisplayRepository = limitTypeDisplayRepository;
	
		
	}

	@Cacheable(value = "limitMetaCache", key = "'limitTypeDisplay'")
	public List<LimittypeDisplayModel> getAll() {
		return limitTypeDisplayRepository.findAll();
	}

	@CacheEvict(value = "limitMetaCache", allEntries = true)
	public void clearCache() {
		System.out.println("clearCache");
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public LimittypeDisplayModel getDetail(long id) {

		LimittypeDisplayModel modelObject = dealCommon.getLimittypeDisplayDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}

	@CachePut(value = "limitMetaCache", key = "'limitTypeDisplay'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public LimittypeDisplayModel update(long id, LimittypeDisplayModel objModel) {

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
		if (!limitTypeDisplayRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		LimittypeDisplayModel modelObject = limitTypeDisplayRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getLimitTypeDisplayVersion() + 1;
		parameterVersionModel.setLimitTypeDisplayVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	
	@Override
	public long getSysSeq(LimittypeDisplayModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(LimittypeDisplayModel objModel) {return -1;}
	@Override
	public void setVersionNo(LimittypeDisplayModel objModel, int version) {}
	@Override
	public void setStatus(LimittypeDisplayModel objModel, int status) {}
	@Override
	public  int getStatus(LimittypeDisplayModel objModel)	{return -1;	}


}
	
