package com.corrtec.core.configuration.businessPolicy.actorlimittype;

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
public class SysActorLimitTypeService extends BaseService<SysActorLimitTypeModel> {

	SysActorLimitTypeRepository sysActorLimitTypeRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysActorLimitTypeService(SysActorLimitTypeRepository sysActorLimitTypeRepository) {
		super(sysActorLimitTypeRepository);
		tableID = EnmSysTable.NONE;
		this.sysActorLimitTypeRepository = sysActorLimitTypeRepository;

	}


	@Cacheable(value = "actorMetaCache", key = "'SysActorLimitType'")
	public List<SysActorLimitTypeModel> getAll() {
		return sysActorLimitTypeRepository.findAll();
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysActorLimitTypeModel getDetail(long id) {

		
		SysActorLimitTypeModel modelObject = dealCommon.getSysActorLimitTypeDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}

	@CachePut(value = "actorMetaCache", key = "'SysActorLimitType'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysActorLimitTypeModel update(long id, SysActorLimitTypeModel objModel) {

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
		if (!sysActorLimitTypeRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysActorLimitTypeModel modelObject = sysActorLimitTypeRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysActorLimitTypeVersion() + 1;
		parameterVersionModel.setSysActorLimitTypeVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}

	@CacheEvict(value = "actorMetaCache", allEntries = true)
	public void clearCache() {
		System.out.println("clearCache");
	}
	
	@Override
	public long getSysSeq(SysActorLimitTypeModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(SysActorLimitTypeModel objModel) {
		return -1;
	}

	@Override
	public void setVersionNo(SysActorLimitTypeModel objModel, int version) {
	}

	@Override
	public void setStatus(SysActorLimitTypeModel objModel, int status) {
	}

	@Override
	public int getStatus(SysActorLimitTypeModel objModel) {
		return -1;
	};
}
