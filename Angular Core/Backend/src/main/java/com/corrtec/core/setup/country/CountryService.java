/**
 * 
 */
package com.corrtec.core.setup.country;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUser;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

import oracle.net.aso.c;

/**
 * @author SGD
 *
 */

@Service
public class CountryService extends BaseService<CountryModel> {

	CountryRepository countryRepository;
	CountryCURepository countryCURepository;
	ILoggerService logger;

	@Autowired
	public CountryService(CountryRepository countryRepository, CountryCURepository countryCURepository,
			@Qualifier("setupLogService") ILoggerService logger) {
		super(countryRepository, logger);
		tableID = EnmSysTable.COUNTRY; // Setting base class's TableID / ModuleID for audit logging
		this.countryRepository = countryRepository;
		this.countryCURepository = countryCURepository;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.COUNTRY, task = EnmSysTask.ADD_CURRENCY)
	public void associateCurrency(long ctrySysSeq, long ccySysSeq) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.ADD_CURRENCY, isTestProfile());
		CountryModel model = getDetail(ctrySysSeq);
		model.setCcySysSeq(ccySysSeq);
		secondaryTaskID = EnmSysTask.ADD_CURRENCY;
		super.update(ctrySysSeq, model);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.COUNTRY, task =
	// EnmSysTask.DELETE_CURRENCY)
	public void dissociateCurrency(long ctrySysSeq, long ccySysSeq) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.DELETE_CURRENCY, isTestProfile());
		CountryModel model = getDetail(ctrySysSeq);
		model.setCcySysSeq(null);
		secondaryTaskID = EnmSysTask.DELETE_CURRENCY;
		super.update(ctrySysSeq, model);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.COUNTRY, task = EnmSysTask.ADD_REGION)
	public void associateRegion(long ctrySysSeq, long regionSysSeq) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.ADD_REGION, isTestProfile());
		CountryModel model = getDetail(ctrySysSeq);
		model.setRegionSysSeq(regionSysSeq);
		secondaryTaskID = EnmSysTask.ADD_REGION;
		super.update(ctrySysSeq, model);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.COUNTRY, task = EnmSysTask.DELETE_REGION)
	public void dissociateRegion(long ctrySysSeq, long regionSysSeq) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.DELETE_REGION, isTestProfile());
		CountryModel model = getDetail(ctrySysSeq);
		model.setRegionSysSeq(null);
		secondaryTaskID = EnmSysTask.DELETE_REGION;
		super.update(ctrySysSeq, model);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.COUNTRY, task = EnmSysTask.MODIFY)
	public CountryModel update(long id, CountryModel objModel) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.MODIFY, isTestProfile());
		return super.update(id, objModel);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void dissociateAllCUs(long ctryId) {

		countryCURepository.deleteByCtrySysSeq(ctryId);
	}

	@Override
	public long getSysSeq(CountryModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
		// object)
	}

	@Override
	public int getVersionNo(CountryModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(CountryModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(CountryModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(CountryModel objModel) {

		return objModel.getStatus();
	};

	// The default method for non-Pageable Grid / list implementation (All records)
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<CountryModel> getAllCountriesByDSRSysSeq(long dSRSysSeq) {

		return countryRepository.findByCtrydsrDsrModelSysSeq(dSRSysSeq);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<CountryModel> getAllCountriesForRegion(long regionId) {

		return countryRepository.findByRegionSysSeq(regionId);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CountryModel> getLookup(int status, Pageable pageable) {

		return countryRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CountryModel> getLookup(List<Integer> status, Pageable pageable) {

		return countryRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CountryModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return countryRepository.findAllByStatusNotIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CountryLookupForCtryLimitDto> getLookupForCtryLimit(List<Long> status, Long legalEntitySysSeq,
			Pageable pageable) {

		// return
		// countryRepository.findAllByStatusInAndCtrycusCuLegalEntitySysSeqEquals(status,
		// legalEntitySysSeq, pageable);
		return countryRepository.findCountriesForLookupFromCtryLimits(status, legalEntitySysSeq, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CountryLookupForCtryLimitDto> getCtryLookupLE(List<Long> status, Long legalEntitySysSeq,
			Pageable pageable) {

		// return
		// countryRepository.findAllByStatusInAndCtrycusCuLegalEntitySysSeqEquals(status,
		// legalEntitySysSeq, pageable);
		return countryRepository.findCountriesForLookup(status, legalEntitySysSeq, pageable);
	}
	
	boolean IsCureencyAssociated(Long ctrySysSeq) {
		boolean bResult = true;
		CountryModel model = countryRepository.findById(ctrySysSeq).get();
		if (model.getCcySysSeq() == null) {
			bResult = false;
			throw new CorrCustomException("country.VldCtryCurrency", null);
		}
		if (model.getRegionSysSeq() == null) {
			bResult = false;
			throw new CorrCustomException("country.VldCtryRegion", null);
		}
		return bResult;
	}
	
	public String getCtryName(Long ctrySysSeq) {
		return countryRepository.getCtryName(ctrySysSeq);
	}

}
