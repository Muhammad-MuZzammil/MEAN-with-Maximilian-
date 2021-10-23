/**
 * 
 */
package com.corrtec.core.setup.cityplace;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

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
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.country.CountryRepository;
import com.corrtec.core.setup.cu.CUModel;

/**
 * The service class for the
 * {@link com.corrtec.core.setup.cityplace.CityPlaceModel CityPlace} entity.
 * <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Syed Ghulam Dastagir
 */
@Service
public class CityPlaceService extends BaseService<CityPlaceModel> {

	CityPlaceRepository cityPlaceRepository;
	ILoggerService logger;

	@Autowired
	CountryRepository countryRepository;

	@Autowired
	public CityPlaceService(CityPlaceRepository cityPlaceRepository,
			@Qualifier("setupLogService") ILoggerService logger) {

		super(cityPlaceRepository, logger);
		tableID = EnmSysTable.COUNTRY;
		this.cityPlaceRepository = cityPlaceRepository;
	}

	/**
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param ctryId The numeric sys sequence of the parent country.
	 * @return An list containing the cities data (fetched from the
	 *         {@link com.corrtec.core.setup.cityplace.CityPlaceModel CityPlace}
	 *         entity.
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	// @AuthorizeUser(table=EnmSysTable.COUNTRY, task=EnmSysTask.VIEW)
	public Iterable<CityPlaceModel> getAll(long ctryId) {
		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.VIEW, isTestProfile());
		Iterable<CityPlaceModel> modelObjects = cityPlaceRepository.findByCtrySysSeq(ctryId);

		return modelObjects;

	}

	@Override
	public long getSysSeq(CityPlaceModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(CityPlaceModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(CityPlaceModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(CityPlaceModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(CityPlaceModel objModel) {

		return objModel.getStatus();
	};

	/**
	 * This is the method for ADDING a city / place record into the repository.
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param objModel The model object (containing input data) to be added in the
	 *                 repository.
	 * @return CityPlaceModel The newly entered city / place model object
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public CityPlaceModel add(CityPlaceModel objModel) {
		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD_CITY;
		}
		// TODO - Here secondaryTask needs to be set.
		CityPlaceModel modelObject;
		objModel.setStatus((int) EnmSysStatus.Verified.getStatusId());
		objModel.setVersionNo(0);
		modelObject = cityPlaceRepository.save(objModel);
		
		// fetching the sysSeq of the newly added record
		long sysSeq = this.getSysSeq(modelObject);
		createSetupLog(objModel.getCtrySysSeq());
		Optional<CountryModel> countryModel = countryRepository.findById(objModel.getCtrySysSeq());
		if(countryModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
			
			updateParentStatus(countryModel.get().getSysSeq(), countryModel.get().getVersionNo(), EnmSysTask.MODIFY,
					EnmSysStatus.Modified);
		}

		return modelObject;
	}

	/**
	 * This is the method for deleting a city / place record from a
	 * {@link com.corrtec.core.setup.country.CountryModel Country} entity.
	 * 
	 * @author Syed Ghulam Dastagir
	 * @see com.corrtec.core.base.BaseService#delete(long)
	 */
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long id) {

		tableID = EnmSysTable.COUNTRY;
		taskID = EnmSysTask.DELETE_CITY;
		// TODO - taskID needs to be handled with secondary task.

		super.delete(id);

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long cityplaceid, long ctryid) {

		tableID = EnmSysTable.COUNTRY;
		taskID = EnmSysTask.DELETE_CITY;
		// TODO - taskID needs to be handled with secondary task.

//		super.delete(cityplaceid);
		cityPlaceRepository.deleteById(cityplaceid);
		createSetupLog(ctryid);
		Optional<CountryModel> countryModel = countryRepository.findById(ctryid);
		if(countryModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(countryModel.get().getSysSeq(), countryModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
	}

	/**
	 * Documentation TODO
	 * 
	 * @param pageable    TODO
	 * @param argsPayload TODO
	 * @return TODO
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<CityPlaceModel> getGrid(Pageable pageable, Map<String, Object> argsPayload) {

		taskID = EnmSysTask.VIEW;
		AuthorizeUserAspect.authorizeUser(tableID, taskID);

		Page<CityPlaceModel> modelObjects = cityPlaceRepository.findAll(pageable);

		if (argsPayload.containsKey("ctrySysSeq")) {
			return modelObjects.stream()
					.filter(obj -> obj.getCtrySysSeq() == Long.parseLong(argsPayload.get("ctrySysSeq").toString()))
					.collect(Collectors.toList());
		} else {
			return modelObjects.stream().collect(Collectors.toList());
		}
		// appLogger.info("Record grid has been fetched successfully");
		// return modelObjects;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CityPlaceModel> getLookup(int status, Pageable pageable) {

		return cityPlaceRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CityPlaceModel> getLookup(List<Integer> status, Pageable pageable) {

		return cityPlaceRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CityPlaceModel> getLookup(List<Integer> status, Long ctrySysSeq, Pageable pageable) {

		if (ctrySysSeq == null)
			return cityPlaceRepository.findAllByStatusNotIn(status, pageable);
		else
			return cityPlaceRepository.findAllByStatusNotInAndCtrySysSeqEquals(status, ctrySysSeq, pageable);
	}
	
	
	public CityPlaceModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		CityPlaceModel tretModel = null;
		CountryModel tmodelObject = countryRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = countryRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}

}
