/**
 * 
 */
package com.corrtec.core.setup.legalentity;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.interbankrate.InterbankRateModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.setup.legalentity.LegalEntityModel LegalEntityModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Shahid Ali
 */
@Service
public class LegalEntityService extends BaseService<LegalEntityModel>{
	
	LegalEntityRepository legalentityRepository;
	ILoggerService logger;
	
	@Autowired
	public LegalEntityService(LegalEntityRepository legalentityRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(legalentityRepository, logger);
		tableID = EnmSysTable.LEGAL_ENTITY; //Setting base class's TableID / ModuleID for audit logging
		this.legalentityRepository = legalentityRepository;
	}

	@Override
	public long getSysSeq(LegalEntityModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(LegalEntityModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(LegalEntityModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(LegalEntityModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(LegalEntityModel objModel)	{
		
		return objModel.getStatus() ;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LegalEntityModel> getLookup(int status, Pageable pageable) {

		return legalentityRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LegalEntityModel> getLookup(List<Integer> status, Pageable pageable) {

		return legalentityRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LegalEntityModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return legalentityRepository.findAllByStatusNotIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LegalEntityForLimitDto> getLookupForLimit(List<Long> status, Long ctrySysSeq, Pageable pageable) {
		
		return legalentityRepository.findLegalEntitiesForLookupFromLimit(status, ctrySysSeq, pageable);
	}

	
}
