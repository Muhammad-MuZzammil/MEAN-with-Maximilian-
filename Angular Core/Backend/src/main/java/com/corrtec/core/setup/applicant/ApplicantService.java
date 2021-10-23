/**
 * 
 */
package com.corrtec.core.setup.applicant;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.auditlog.SetupLogService;
import com.corrtec.core.setup.counterparty.CounterPartyGridDto;
import com.corrtec.core.setup.goods.GoodsModel;

/**
 * The service class for the {@link com.corrtec.core.setup.applicant.ApplicantModel Applicant} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Asad Sheikh
 */
@Service
public class ApplicantService extends BaseService<ApplicantModel>{

	ApplicantRepository appRepository;
	ILoggerService logger;
	
	@Autowired
	public ApplicantService(ApplicantRepository appRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(appRepository, logger);
		this.tableID = EnmSysTable.APPLICANT; // Setting base class's TableID / ModuleID for audit logging
		this.appRepository = appRepository;
		
	}

	@Override
	public long getSysSeq(ApplicantModel objModel) {
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}

	@Override
	public int getVersionNo(ApplicantModel objModel) {		
		return objModel.getVersionNo(); //This would return the version number from the model object)
	}

	@Override
	public void setVersionNo(ApplicantModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(ApplicantModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}

	@Override
	public  int getStatus(ApplicantModel objModel)	{
		
		return objModel.getStatus() ;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ApplicantModel> getLookup(int status, Pageable pageable) {

		return appRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ApplicantModel> getLookup(List<Integer> status, Pageable pageable) {

		return appRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ApplicantModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return appRepository.findAllByStatusNotIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<ApplicantLookupDto> getlookupOperations(Long siteSysSeq) {
	List<Integer> listOfStatusToFilterData = new ArrayList<Integer>(Arrays.asList(10,0));
		
		
		return appRepository.findSiteBySiteSysSeqAndGlobal(siteSysSeq, listOfStatusToFilterData);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ApplicantGridDto> getAppGrid(Pageable pageable) {

		EnmSysTask taskID = EnmSysTask.VIEW;
		Page<ApplicantGridDto> modelObjects = null;
		modelObjects = appRepository.getAppGrid( pageable);
		return modelObjects;
	}
	
}
