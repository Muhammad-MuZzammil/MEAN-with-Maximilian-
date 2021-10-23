/**
 * 
 */
package com.corrtec.core.setup.counterpartytype;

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
import com.corrtec.core.setup.counterpartytier.CounterPartyTierModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.setup.counterpartytype.CounterPartyTypeModel CounterPartyTypeModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Natesh Kumar
 */
@Service
public class CounterPartyTypeService extends BaseService<CounterPartyTypeModel>{
	
	CounterPartyTypeRepository counterPartyTypeRepository;
	ILoggerService logger;
	
	
	@Autowired
	public CounterPartyTypeService(CounterPartyTypeRepository counterPartyTypeRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(counterPartyTypeRepository, logger);
		tableID = EnmSysTable.COUNTERPARTY_TYPE; //Setting base class's TableID / ModuleID for audit logging
		this.counterPartyTypeRepository = counterPartyTypeRepository;
	}

	@Override
	public long getSysSeq(CounterPartyTypeModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(CounterPartyTypeModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(CounterPartyTypeModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(CounterPartyTypeModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(CounterPartyTypeModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyTypeModel> getLookup(int status, Pageable pageable) {

		return counterPartyTypeRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyTypeModel> getLookup(List<Integer> status, Pageable pageable) {

		return counterPartyTypeRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyTypeModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return counterPartyTypeRepository.findAllByStatusNotIn(status, pageable);
	}
}
