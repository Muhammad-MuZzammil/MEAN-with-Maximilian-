package com.corrtec.core.configuration.businessPolicy.dcricrRule;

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
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysDcrIcrRuleService extends BaseService<SysDcrIcrRuleModel>{
	
	SysDcrIcrRuleRepository sysDcrIcrRuleRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysDcrIcrRuleService(SysDcrIcrRuleRepository sysDcrIcrRuleRepository) {
		super(sysDcrIcrRuleRepository);
		tableID = EnmSysTable.NONE;
		this.sysDcrIcrRuleRepository = sysDcrIcrRuleRepository;
	
		
	}


	@Cacheable(value = "actorMetaCache", key = "'SysDcrIcrRule'")
	public List<SysDcrIcrRuleModel> getAll() {
		return sysDcrIcrRuleRepository.findAll();
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysDcrIcrRuleModel getDetail(long id) {

		
		SysDcrIcrRuleModel modelObject = dealCommon.getSysDcrIcrRuleDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}

	@CachePut(value = "actorMetaCache", key = "'SysDcrIcrRule'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysDcrIcrRuleModel update(long id, SysDcrIcrRuleModel objModel) {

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
		if (!sysDcrIcrRuleRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysDcrIcrRuleModel modelObject = sysDcrIcrRuleRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysDcrIcrRuleVersion() + 1;
		parameterVersionModel.setSysDcrIcrRuleVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	
	@Override
	public long getSysSeq(SysDcrIcrRuleModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysDcrIcrRuleModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysDcrIcrRuleModel objModel, int version) {}
	@Override
	public void setStatus(SysDcrIcrRuleModel objModel, int status) {}
	@Override
	public  int getStatus(SysDcrIcrRuleModel objModel)	{return -1;	};
	

}