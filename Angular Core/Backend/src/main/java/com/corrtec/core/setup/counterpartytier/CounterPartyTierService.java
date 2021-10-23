/**
 * 
 */
package com.corrtec.core.setup.counterpartytier;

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
import com.corrtec.core.setup.collateral.CollateralModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.setup.counterpartytier.CounterPartyTierModel CounterPartyTierModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Natesh Kumar
 */
@Service
public class CounterPartyTierService extends BaseService<CounterPartyTierModel>{
	
	CounterPartyTierRepository counterPartyTierRepository;
	ILoggerService logger;
	
	@Autowired
	public CounterPartyTierService(CounterPartyTierRepository counterPartyTierRepository , @Qualifier("setupLogService") ILoggerService logger) {
		
		super(counterPartyTierRepository, logger);
		tableID = EnmSysTable.COUNTERPARTY_TIER; //Setting base class's TableID / ModuleID for audit logging
		this.counterPartyTierRepository = counterPartyTierRepository;
	}

	@Override
	public long getSysSeq(CounterPartyTierModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(CounterPartyTierModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(CounterPartyTierModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(CounterPartyTierModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(CounterPartyTierModel objModel)	{
		
		return objModel.getStatus() ;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<CounterPartyTierModel> getAllCounterPartiesForCounterPartyTier(long cbId) {

		return counterPartyTierRepository.findBycbModelSysSeq(cbId);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyTierModel> getLookup(int status, Pageable pageable) {

		return counterPartyTierRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyTierModel> getLookup(List<Integer> status, Pageable pageable) {

		return counterPartyTierRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CounterPartyTierModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return counterPartyTierRepository.findAllByStatusNotIn(status, pageable);
	}
}
