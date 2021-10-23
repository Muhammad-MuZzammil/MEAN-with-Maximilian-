package com.corrtec.core.configuration.businessPolicy.actortype;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysActortypeService extends BaseService<SysActortypeModel>{
	
	SysActortypeRepository sysDealtypeRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysActortypeService(SysActortypeRepository sysDealtypeRepository) {
		super(sysDealtypeRepository);
		tableID = EnmSysTable.NONE;
		this.sysDealtypeRepository = sysDealtypeRepository;
	
		
	}


	@Cacheable(value = "actorMetaCache", key = "'SysActortype'")
	public List<SysActortypeModel> getAll() {
		return sysDealtypeRepository.findAll();
	}
	@Transactional(propagation = Propagation.SUPPORTS)
	public SysActortypeModel getDetail(long id) {

		
		SysActortypeModel modelObject = dealCommon.getSysActortypeDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}

	@CachePut(value = "actorMetaCache", key = "'SysActortype'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysActortypeModel update(long id, SysActortypeModel objModel) {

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
		SysActortypeModel modelObject = sysDealtypeRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysActortypeVersion() + 1;
		parameterVersionModel.setSysActortypeVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	
	@Override
	public long getSysSeq(SysActortypeModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysActortypeModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysActortypeModel objModel, int version) {}
	@Override
	public void setStatus(SysActortypeModel objModel, int status) {}
	@Override
	public  int getStatus(SysActortypeModel objModel)	{return -1;	};
	

}