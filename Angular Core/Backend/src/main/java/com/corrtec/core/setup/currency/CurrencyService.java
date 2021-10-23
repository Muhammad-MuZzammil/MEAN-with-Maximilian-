/**
 * 
 */
package com.corrtec.core.setup.currency;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUser;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.setup.currency.CurrencyModel CurrencyModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Taimoor Adil
 */
@Service
public class CurrencyService extends BaseService<CurrencyModel> {

	CurrencyRepository currencyRepository;
	ILoggerService logger;
	
	@Autowired
	public CurrencyService(CurrencyRepository currencyRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(currencyRepository, logger);
		tableID = EnmSysTable.CURRENCY; // Setting base class's TableID / ModuleID for audit logging
		this.currencyRepository = currencyRepository;
	}

	/**
	 * This method fetches all currencies for a country record, from the {@link com.corrtec.core.setup.currency.CurrencyModel CurrencyModel}
	 * using the repository. 
	 * @author Syed Ghulam Dastagir
	 * @param ctryId The country sys sequence for which data needs to be fetched.
	 * @return A list containing all currencies for a country.
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	//@AuthorizeUser(table=EnmSysTable.CURRENCY, task=EnmSysTask.VIEW)
	public Iterable<CurrencyModel> getAll(long ctryId) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.VIEW, isTestProfile());
		Iterable<CurrencyModel> modelObjects = currencyRepository.findByCountriesSysSeq(ctryId);

		return modelObjects;

	}
	
	
	public int updateLstProcessRate(long ccySysSeq, BigDecimal avgRate) {
		return currencyRepository.updateLstProcessRate(ccySysSeq,avgRate);
	}

	@Override
	public long getSysSeq(CurrencyModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	@Override
	public int getVersionNo(CurrencyModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(CurrencyModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(CurrencyModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(CurrencyModel objModel)	{
		
		return objModel.getStatus() ;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CurrencyModel> getLookup(int status, Pageable pageable) {

		return currencyRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CurrencyModel> getLookup(List<Integer> status, Pageable pageable) {

		return currencyRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CurrencyModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return currencyRepository.findAllByStatusNotIn(status, pageable);
	}
	
	public boolean checkAvgRate(CurrencyModel model) {
		boolean bResult = false;
		if(model.getAvgRate().compareTo(new BigDecimal(0.0001)) < 0)
		{
			throw new CorrCustomException("currency.checkAvgRate", null);
		}
		else {
			bResult = true;
		}
		return bResult;
	}
}
