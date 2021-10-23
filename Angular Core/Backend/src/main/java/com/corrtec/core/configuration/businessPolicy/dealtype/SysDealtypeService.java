package com.corrtec.core.configuration.businessPolicy.dealtype;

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
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysDealtypeService extends BaseService<SysDealtypeModel>{
	
	SysDealtypeRepository sysDealtypeRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysDealtypeService(SysDealtypeRepository sysDealtypeRepository) {
		super(sysDealtypeRepository);
		tableID = EnmSysTable.NONE;
		this.sysDealtypeRepository = sysDealtypeRepository;
	
		
	}


	@Cacheable(value = "actorMetaCache", key = "'SysDealtype'")
	public List<SysDealtypeModel> getAll() {
		return sysDealtypeRepository.findAll();
	}

	@CacheEvict(value = "actorMetaCache", allEntries = true)
	public void clearCache() {
		System.out.println("clearCache");
	}

	@CachePut(value = "actorMetaCache", key = "'SysDealtype'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysDealtypeModel update(long id, SysDealtypeModel objModel) {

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
		if (!sysDealtypeRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysDealtypeModel modelObject = sysDealtypeRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysDealtypeVersion() + 1;
		parameterVersionModel.setSysDealtypeVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysDealtypeModel getDetail(long id) {

		
		SysDealtypeModel modelObject = dealCommon.getSysDealtypeDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	
	
	@Override
	public long getSysSeq(SysDealtypeModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysDealtypeModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysDealtypeModel objModel, int version) {}
	@Override
	public void setStatus(SysDealtypeModel objModel, int status) {}
	@Override
	public  int getStatus(SysDealtypeModel objModel)	{return -1;	};

}