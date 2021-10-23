package com.corrtec.core.configuration.businessPolicy.limitBlockingRule;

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
public class SysLimitBlockingRuleService extends BaseService<SysLimitBlockingRuleModel> {

	SysLimitBlockingRuleRepository sysLimitBlockingRuleRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysLimitBlockingRuleService(SysLimitBlockingRuleRepository sysLimitBlockingRuleRepository) {
		super(sysLimitBlockingRuleRepository);
		tableID = EnmSysTable.NONE;
		this.sysLimitBlockingRuleRepository = sysLimitBlockingRuleRepository;

	}
	@Cacheable(value = "limitMetaCache", key = "'limitBlockingRule'")
	public List<SysLimitBlockingRuleModel> getAll() {
		return sysLimitBlockingRuleRepository.findAll();
	}
	@CacheEvict(value = "limitMetaCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}

	@CachePut(value = "limitMetaCache", key = "'limitBlockingRule'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysLimitBlockingRuleModel update(long id, SysLimitBlockingRuleModel objModel) {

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
		if (!sysLimitBlockingRuleRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysLimitBlockingRuleModel modelObject = sysLimitBlockingRuleRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getLimitBlockingRuleVersion() + 1;
		parameterVersionModel.setLimitBlockingRuleVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysLimitBlockingRuleModel getDetail(long id) {

		
		SysLimitBlockingRuleModel modelObject = dealCommon.getSysLimitBlockingRuleDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	@Override
	public long getSysSeq(SysLimitBlockingRuleModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(SysLimitBlockingRuleModel objModel) {
		return -1;
	}

	@Override
	public void setVersionNo(SysLimitBlockingRuleModel objModel, int version) {
	}

	@Override
	public void setStatus(SysLimitBlockingRuleModel objModel, int status) {
	}

	@Override
	public int getStatus(SysLimitBlockingRuleModel objModel) {
		return -1;
	}
}
