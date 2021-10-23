package com.corrtec.core.configuration.businessPolicy.dealActor;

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
import com.corrtec.core.configuration.businessPolicy.dcricrRule.SysDcrIcrRuleModel;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysDealActorService extends BaseService<SysDealActorModel>{
	
	SysDealActorRepository sysDealActorRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysDealActorService(SysDealActorRepository sysDealActorRepository) {
		super(sysDealActorRepository);
		tableID = EnmSysTable.NONE;
		this.sysDealActorRepository = sysDealActorRepository;
	
		
	}


	@Cacheable(value = "actorMetaCache", key = "'SysDealActor'")
	public List<SysDealActorModel> getAll() {
		return sysDealActorRepository.findAll();
	}

	@CachePut(value = "actorMetaCache", key = "'SysDealActor'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysDealActorModel update(long id, SysDealActorModel objModel) {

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
		if (!sysDealActorRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysDealActorModel modelObject = sysDealActorRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysDealActorVersion() + 1;
		parameterVersionModel.setSysDealActorVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysDealActorModel getDetail(long id) {

		
		SysDealActorModel modelObject = dealCommon.getSysDealActorDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	
	
	@Override
	public long getSysSeq(SysDealActorModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysDealActorModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysDealActorModel objModel, int version) {}
	@Override
	public void setStatus(SysDealActorModel objModel, int status) {}
	@Override
	public  int getStatus(SysDealActorModel objModel)	{return -1;	};

}