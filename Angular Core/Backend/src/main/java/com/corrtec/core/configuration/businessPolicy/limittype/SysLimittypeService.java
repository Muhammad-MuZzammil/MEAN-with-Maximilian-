package com.corrtec.core.configuration.businessPolicy.limittype;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
import com.corrtec.core.configuration.businessPolicy.limitHierarchy.SysLimitHierarchyModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto;
import com.corrtec.corrrisk.dealaction.DealCommon;

@Service
public class SysLimittypeService extends BaseService<SysLimittypeModel>{
	
	SysLimittypeRepository sysLimittypeRepository;
	ParameterVersionRepository parameterVersionRepository;
	@Autowired
	DealCommon dealCommon;
	
	public SysLimittypeService(SysLimittypeRepository sysLimittypeRepository) {
		super(sysLimittypeRepository);
		tableID = EnmSysTable.NONE;
		this.sysLimittypeRepository = sysLimittypeRepository;
	
		
	}
	
	public Page<SysLimittypeModel>	getGrid(Pageable pageable,Long pvlLmtCategorySysSeq){
		
		if (pvlLmtCategorySysSeq ==  null)
			return super.getGrid(pageable);
		else
			return sysLimittypeRepository.findAllByLmtCatSysSeq(pageable,pvlLmtCategorySysSeq);
		
		
	}


	@Cacheable(value = "limitMetaCache", key = "'limitType'")
	public List<SysLimittypeModel> getAll() {
		return sysLimittypeRepository.findAll();
	}
	@CacheEvict(value = "limitMetaCache", allEntries = true)
	public void clearCache()
	{
		System.out.println("clearCache");
	}

	@CachePut(value = "limitMetaCache", key = "'limitType'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysLimittypeModel update(long id, SysLimittypeModel objModel) {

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
		if (!sysLimittypeRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysLimittypeModel modelObject = sysLimittypeRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getLimitTypeVersion() + 1;
		parameterVersionModel.setLimitTypeVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<SysLimittypeLookupDto> getListCtry() {

		List<SysLimittypeLookupDto> modelObjects = sysLimittypeRepository.getListCtry();
		return modelObjects;

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<SysLimittypeLookupDto> getListCust() {

		List<SysLimittypeLookupDto> modelObjects = sysLimittypeRepository.getListCust();
		return modelObjects;

	}	

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysLimittypeModel getDetail(long id) {

		
		SysLimittypeModel modelObject = dealCommon.getSysLimittypeDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	public List<SysLimittypeModel> getMandataryLimitsByCatagory(Long pvlLmtCatSysSeq)
	{
		List<SysLimittypeModel> syslmtmodel = sysLimittypeRepository.findAllByLmtCatSysSeqAndIsMandatoryLmt(pvlLmtCatSysSeq,(byte) 1);
//		syslmtmodel.forEach(t->{
//			System.out.println(t.getLmtTypeCode());
//		});
		
		return syslmtmodel;
		//return sysLimittypeRepository.findAllByLmtCatSysSeqAndIsMandstoryLmtTrue(pvlLmtCatSysSeq);
		
	}
	
	
	
	@Override
	public long getSysSeq(SysLimittypeModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SysLimittypeModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysLimittypeModel objModel, int version) {}
	@Override
	public void setStatus(SysLimittypeModel objModel, int status) {}
	@Override
	public  int getStatus(SysLimittypeModel objModel)	{return -1;	};
}
