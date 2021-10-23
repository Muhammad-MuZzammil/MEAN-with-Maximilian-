package com.corrtec.core.configuration.businessPolicy.dealExpFormula;

import java.util.List;
import java.util.stream.Collectors;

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
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.dealaction.DealCommon;

@Service
public class SysDealExpFormulaService extends BaseService<SysDealExpFormulaModel>{
	
	SysDealExpFormulaRepository sysDealExpFormulaRepository;
	ParameterVersionRepository parameterVersionRepository;

	@Autowired
	DealCommon dealCommon;
	public SysDealExpFormulaService(SysDealExpFormulaRepository sysDealExpFormulaRepository) {
		super(sysDealExpFormulaRepository);
		tableID = EnmSysTable.NONE;
		this.sysDealExpFormulaRepository = sysDealExpFormulaRepository;
	
		
	}
	
	public List<SysDealExpFormulaModel> findExpFormulaByDealType(long dealtypeSysSeq) {
		
		return sysDealExpFormulaRepository.findExpFormulaByDealTypeSysSeq(dealtypeSysSeq);
	}
	
	public SysDealExpFormulaModel getGrossRow(List<SysDealExpFormulaModel> pvoModel, byte bIsGross) {
	   return (SysDealExpFormulaModel) pvoModel.stream()
			   .filter(t -> t.getIsForGrossLmt() == bIsGross)
			   .collect(Collectors.toList());
	}
		
	public long getExpoFormulaSysSeqByIsGrossLimit(List<SysDealExpFormulaModel> pvoModel, byte bIsGross) {
	   return ((List<SysDealExpFormulaModel>) pvoModel.stream()
			   .filter(t -> t.getIsForGrossLmt() == bIsGross)
			   .collect(Collectors.toList())).get(0).getSysSeq();
	}
	


	@Cacheable(value = "actorMetaCache", key = "'SysDealExpFormula'")
	public List<SysDealExpFormulaModel> getAll() {
		return sysDealExpFormulaRepository.findAll();
	}

	@CachePut(value = "actorMetaCache", key = "'SysDealExpFormula'")
    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public SysDealExpFormulaModel update(long id, SysDealExpFormulaModel objModel) {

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
		if (!sysDealExpFormulaRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		SysDealExpFormulaModel modelObject = sysDealExpFormulaRepository.save(objModel);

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
		int sysParameterVersion = parameterVersionModel.getSysDealExpFormulaVersion() + 1;
		parameterVersionModel.setSysDealExpFormulaVersion(sysParameterVersion);
		parameterVersionRepository.save(parameterVersionModel);
		return modelObject;
	}

	@Transactional(propagation = Propagation.SUPPORTS)
	public SysDealExpFormulaModel getDetail(long id) {

		
		SysDealExpFormulaModel modelObject = dealCommon.getSysDealExpFormulaDetail(id);
		if (modelObject != null) {
			System.out.println("Single Record has been fetched successfully");
			return modelObject;
		} else
			throw new CorrCustomException("generic.ResrNotFound", null);

	}
	
	@Override
	public long getSysSeq(SysDealExpFormulaModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	
	
	@Override
	public int getVersionNo(SysDealExpFormulaModel objModel) {return -1;}
	@Override
	public void setVersionNo(SysDealExpFormulaModel objModel, int version) {}
	@Override
	public void setStatus(SysDealExpFormulaModel objModel, int status) {}
	@Override
	public  int getStatus(SysDealExpFormulaModel objModel)	{return -1;	};
}
