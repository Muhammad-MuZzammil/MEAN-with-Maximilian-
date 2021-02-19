package com.corrtec.core.setup.counterparty;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.transaction.TransactionGridDto;

/**
 * The service class for the {@link com.corrtec.core.setup.counterparty.CounterPartyModel CounterPartyModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Natesh Kumar
 */
@Service
public class CounterPartyService extends BaseService<CounterPartyModel>{
	
	CounterPartyRepository cpRepository;
	ILoggerService logger;
	private LimitParamsService limitParamsService;
	private static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	@Autowired
	public CounterPartyService(CounterPartyRepository cpRepository , LimitParamsService limitParamsService, @Qualifier("setupLogService") ILoggerService logger) {
		super(cpRepository, logger);
		this.cpRepository = cpRepository;
		this.limitParamsService = limitParamsService;
		tableID = EnmSysTable.COUNTERPARTY; 
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<CounterPartyModel> getAllById(long cbTierId) {

		tableID = EnmSysTable.REGION; //Setting base class's TableID / ModuleID for audit logging		
		Iterable<CounterPartyModel> modelObjects = cpRepository.findBycbtierModelSysSeq(cbTierId);

		return modelObjects;

	}
	
	@Override
	public long getSysSeq(CounterPartyModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(CounterPartyModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(CounterPartyModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(CounterPartyModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(CounterPartyModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyModel> getLookup(int status, Pageable pageable) {

		return cpRepository.findAllByStatus(status, pageable);
	}
	
//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
//	public Page<CounterPartyModel> getLookup(List<Integer> status, Pageable pageable) {
//
//		return cpRepository.findAllByStatusIn(status, pageable);
//	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CounterPartyLookupForCBLimitDto> getLookupForCBLimit(List<Long> status, Long legalEntitySysSeq, Pageable pageable) {

		LimitParamsModel limitParamsModel = limitParamsService.getDetail(1L);
		
		List<String> cbtypesAllowed = Arrays.asList("HO");
		if(limitParamsModel.getIs_allow_br_lmt()==1) {
			cbtypesAllowed = Arrays.asList("HO", "BR");
		} 
		
		return cpRepository.findCBsForLookupFromCtryLimits(status, legalEntitySysSeq, cbtypesAllowed, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CounterPartyLookupForCBLimitDto> getCBUnderwriterLookup(Pageable pageable) {

	
		return cpRepository.cbUnderwriterLookup( pageable);
	}

	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CounterPartyModel update(long id, CounterPartyModel objModel) {

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (this.getStatus(objModel) != EnmSysStatus.Entered.getStatusIdInt()) {
			this.setStatus(objModel, EnmSysStatus.Modified.getStatusIdInt());
		}

		if (!cpRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		CounterPartyModel modelObject = cpRepository.save(objModel);
		//update child object
		updateCpChildObjects(modelObject);
		createSetupLog(id);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record has been updated successfully");
		return modelObject;
	}
	
	
	
	//@Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void updateCpChildObjects(CounterPartyModel cpModel) {
	System.out.println("------>>IN SERVICE>>>>-----------");
    cpRepository.updateChildCBsWithParentCBs(cpModel.getSysSeq(), cpModel.getCbtierSysSeq(), cpModel.getCptSysSeq(), cpModel.getUcrSysSeq(), cpModel.getCustgrpSysSeq());
    	
    }
	
	
	public Page<CounterPartyModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return cpRepository.findAllByStatusNotIn(status, pageable);
	}
	
	public Page<CounterPartyLookupDto> findCBLookupExlcude(List<Long> status, Pageable pageable) {

		
		System.out.println("sarladang internal limit");
		return cpRepository.findCBLookupExlcude(status, pageable);
	}
	
	public Page<CounterPartyLookupDto> findCBLookupExlcudeCtryLe(List<Long> status, Long legalEntitySysSeq, Pageable pageable) {

		return cpRepository.findCBLookupExlcudeCtryLe(status, legalEntitySysSeq,pageable);
	}
	
	public List<CounterPartyLookupDto> getLookupForDist(List<Long> status, Long legalEntitySysSeq, Integer is_Insurer , Integer is_Gntr, Integer is_Participation,  Pageable pageable) {

		return cpRepository.findCBLookupForDist(status, legalEntitySysSeq, is_Insurer, is_Gntr, is_Participation, pageable);
		//return cpRepository.findCBLookupForDist(status, legalEntitySysSeq, is_Insurer, is_Gntr, is_Participation,  pageable);
	}
	
	public String getCBName(Long cbSysSeq) {
		return cpRepository.getCBName(cbSysSeq);
	}
	
	
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyGridDto> getCBGrid(Pageable pageable) {

		EnmSysTask taskID = EnmSysTask.VIEW;
		Page<CounterPartyGridDto> modelObjects = null;
		modelObjects = cpRepository.getCBGrid( pageable);
		return modelObjects;
	}
}
