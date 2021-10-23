package com.corrtec.core.configuration.businessPolicy.limitEntity;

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
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysLimitEntityService extends BaseService<SysLimitEntityModel>{
	
	SysLimitEntityRepository sysLimitEntityRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysLimitEntityService(SysLimitEntityRepository sysLimitEntityRepository) {
		super(sysLimitEntityRepository);
		tableID = EnmSysTable.NONE;
		this.sysLimitEntityRepository = sysLimitEntityRepository;
	
		
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysLimitEntityModel getDetail(long id) {

		
		SysLimitEntityModel modelObject = dealCommon.getSysLimitEntityDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}

	@Cacheable(value = "limitMetaCache", key = "'limitEntity'")
	public List<SysLimitEntityModel> getAll() {
		return sysLimitEntityRepository.findAll();
	}
	@CacheEvict(value = "limitMetaCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}

	@CachePut(value = "limitMetaCache", key = "'limitEntity'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysLimitEntityModel update(long id, SysLimitEntityModel objModel) {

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
		if (!sysLimitEntityRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysLimitEntityModel modelObject = sysLimitEntityRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getLimitEntityVersion() + 1;
		parameterVersionModel.setLimitEntityVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	
	@Override
	public long getSysSeq(SysLimitEntityModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public SysLimitEntityModel getDetailByLmtEntityCode(String pvslmtEntityCode) {

		return sysLimitEntityRepository.findByLmtEntityCode(pvslmtEntityCode);
	}
	
	
	@Override
	public int getVersionNo(SysLimitEntityModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysLimitEntityModel objModel, int version) {}
	@Override
	public void setStatus(SysLimitEntityModel objModel, int status) {}
	@Override
	public  int getStatus(SysLimitEntityModel objModel)	{return -1;	};
}
