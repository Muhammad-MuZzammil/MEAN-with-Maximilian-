package com.corrtec.core.configuration.businessPolicy.limitHierarchy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.dealaction.DealCommon;


@Service
public class SysLimitHierarchyService extends BaseService<SysLimitHierarchyModel>{
	
	SysLimitHierarchyRepository sysLimitHierarchyRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysLimitHierarchyService(SysLimitHierarchyRepository sysLimitHierarchyRepository) {
		super(sysLimitHierarchyRepository);
		tableID = EnmSysTable.NONE;
		this.sysLimitHierarchyRepository = sysLimitHierarchyRepository;
	
		
	}


	@Transactional(propagation = Propagation.SUPPORTS)
	public SysLimitHierarchyModel getDetail(long id) {

		
		SysLimitHierarchyModel modelObject = dealCommon.getSysLimitHierarchyDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	@Cacheable(value = "limitMetaCache", key = "'limitHierarchy'")
	public List<SysLimitHierarchyModel> getAll() {
		return sysLimitHierarchyRepository.findAll();
	}
	@CacheEvict(value = "limitMetaCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}

	@CachePut(value = "limitMetaCache", key = "'limitHierarchy'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysLimitHierarchyModel update(long id, SysLimitHierarchyModel objModel) {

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
		if (!sysLimitHierarchyRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysLimitHierarchyModel modelObject = sysLimitHierarchyRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getLimitHierarchyVersion() + 1;
		parameterVersionModel.setLimitHierarchyVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<SysLimitHierarchyModel> getDetailByLmtTypeSysSeq(Long pvsLmtTypeSysseq) {

		return sysLimitHierarchyRepository.findByLmtTypeSysSeqOrderByLmtHrchyOrderAsc(pvsLmtTypeSysseq);
	}
	
	
	
	@Override
	public long getSysSeq(SysLimitHierarchyModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysLimitHierarchyModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysLimitHierarchyModel objModel, int version) {}
	@Override
	public void setStatus(SysLimitHierarchyModel objModel, int status) {}
	@Override
	public  int getStatus(SysLimitHierarchyModel objModel)	{return -1;	};
}
