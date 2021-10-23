package com.corrtec.core.configuration.businessPolicy.limitCategory;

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
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysLimitCategoryService extends BaseService<SysLimitCategoryModel>{
	
	SysLimitCategoryRepository sysLimitCategoryRepository;
	ParameterVersionRepository parameterVersionRepository;
	@Autowired
	DealCommon dealCommon;
	public SysLimitCategoryService(SysLimitCategoryRepository sysLimitCategoryRepository) {
		super(sysLimitCategoryRepository);
		tableID = EnmSysTable.NONE;
		this.sysLimitCategoryRepository = sysLimitCategoryRepository;
	
		
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysLimitCategoryModel getDetail(long id) {

		SysLimitCategoryModel modelObject = dealCommon.getSysLimitCategoryDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	@Cacheable(value = "limitMetaCache", key = "'limitCategory'")
	public List<SysLimitCategoryModel> getAll() {
		return sysLimitCategoryRepository.findAll();
	}
	@CacheEvict(value = "limitMetaCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}

	@CachePut(value = "limitMetaCache", key = "'limitCategory'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysLimitCategoryModel update(long id, SysLimitCategoryModel objModel) {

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
		if (!sysLimitCategoryRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysLimitCategoryModel modelObject = sysLimitCategoryRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getLimitCategoryVersion() + 1;
		parameterVersionModel.setLimitCategoryVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	@Override
	public long getSysSeq(SysLimitCategoryModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysLimitCategoryModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysLimitCategoryModel objModel, int version) {}
	@Override
	public void setStatus(SysLimitCategoryModel objModel, int status) {}
	@Override
	public  int getStatus(SysLimitCategoryModel objModel)	{return -1;	};
}
