package com.corrtec.core.base;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.auditlog.SetupLogModel;
import com.corrtec.core.common.auditlog.SetupLogService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * This is the base class for most Service level operations to be performed in
 * Setup module and in other modules as well. The derived class need not to
 * create special methods for add, update, delete, getAll(), getGrid(),
 * getDetail() operations, unless needed in some special scenarios. <br>
 * <br>
 * <b> Note: </b> <br>
 * If a derived class overrides a method that write / update data into it's
 * repository then the
 * {@link com.corrtec.core.common.auditlog.SetupLogService#add(long, EnmSysTable, EnmSysTask)
 * SetupLogService.add} method must be called / invoked to maintain audit log
 * data.
 * 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.common.EnmSysTable
 * @see com.corrtec.core.common.EnmSysTask
 */

@SuppressWarnings("unused")
@Service
public abstract class BaseService<T> extends BaseObject {

	private BaseRepository<T, Long> baseRepository;
	protected static final Logger appLogger = LoggerFactory.getLogger("corrteccore");
	protected EnmSysTable tableID = null; // Value to be passed from derived / child class upon instantiating
	protected EnmSysTask taskID = null; // EITHER Value to be set in action specific methods OR from the caller
	protected EnmSysTask secondaryTaskID = null; // Used in special scenarios where secondary / child action / task
													// needs to be logged / audited as well
	protected EnmSysStatus statusID = null;
	// Value to be set as "TableID_TaskID" for implementing method level security in
	// BaseService
	private String privilegeID;

	@Autowired
	private Environment env;

	@Autowired
	CurrencyRepository currencyRepository;

	// @Autowired
	protected ILoggerService logger;

	public BaseService() {

	}

	public BaseService(BaseRepository<T, Long> baseRepository) {
		this.baseRepository = baseRepository;
		// this.logger = logger;
	}

	public BaseService(BaseRepository<T, Long> baseRepository, ILoggerService logger) {
		this.baseRepository = baseRepository;
		this.logger = logger;
	}

	/**
	 * @author Asad Sheikh
	 * @param objModel The returned / current model object.
	 * @return The numeric sys sequence of the newly entered / modified model
	 *         object.
	 */
	public abstract long getSysSeq(T objModel);

	/**
	 * @author Shahid Ali
	 * @param objModel The model object containing the sys sequence number.
	 * @param s        The status code (Derived from EnmSysStatus), which needs to
	 *                 be set in the repository for a record.
	 * @see com.corrtec.core.common.EnmSysStatus
	 */
	public abstract void setStatus(T objModel, int s);

	/**
	 * @author Shahid Ali
	 * @param objModel The model object containing the status code (EnmSysStatus
	 *                 code).
	 * @param s        The status code of the current record in the repository.
	 * @see com.corrtec.core.common.EnmSysStatus
	 */

	public abstract int getStatus(T objModel);

	/**
	 * @author Shahid Ali
	 * @param objModel The model object for which version needs to be fetched from
	 *                 the repository.
	 * @return The version number of the current record.
	 */
	public abstract int getVersionNo(T objModel);

	/**
	 * @author Shahid Ali
	 * @param objModel The model object for which version needs to be updated in the
	 *                 repository.
	 * @param v        The new version number to be stored in the repository.
	 */
	public abstract void setVersionNo(T objModel, int v);

	/**
	 * This is the main method for ADDING a new record into the appropriate
	 * repository. Unless, there is a very specific scenario for a particular child
	 * entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method.
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param objModel The model object (containing input data) to be added in the
	 *                 repository.
	 * @return T The newly entered model object
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 */

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public T add(T objModel) {
		System.out.println("------------------------base ----------------------");

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}

		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}

		T modelObject = baseRepository.save(objModel);

		// fetching the sysSeq of the newly added record
		long sysSeq = this.getSysSeq(modelObject);
	
		createSetupLog(sysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record has been added successfully");

		return modelObject;
	}
	
	/**
	 * This is the main method for ADDING a new record into the appropriate
	 * repository. Unless, there is a very specific scenario for a particular child
	 * entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method.
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param objModel The model object (containing input data) to be added in the
	 *                 repository.
	 * @return T The newly entered model object
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 */

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public T add(T objModel, boolean pvbCallFromSystem) {
		System.out.println("------------------------base ----------------------");

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}
		 if( pvbCallFromSystem == false)
			 AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		if (tableID != EnmSysTable.NONE) {
			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
			this.setVersionNo(objModel, 0);
		}

		T modelObject = baseRepository.save(objModel);

		// fetching the sysSeq of the newly added record
		long sysSeq = this.getSysSeq(modelObject);
		createSetupSystemUserLog(sysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record has been added successfully");

		return modelObject;
	}
	
	
	
	

	/**
	 * This is the main method for ADDING a new records into the appropriate
	 * repository. Unless, there is a very specific scenario for a particular child
	 * entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method.
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param objModel The model object (containing input data) to be added in the
	 *                 repository.
	 * @return T The newly entered model object
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 */

//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Iterable<T> addAll(List<T> objModel) {
//		System.out.println("------------------------base ----------------------");
//
//		taskID = EnmSysTask.ADD;
//		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
//
////		if (tableID != EnmSysTable.NONE) {
////			this.setStatus(objModel, (int) EnmSysStatus.Entered.getStatusId());
////			this.setVersionNo(objModel, 0);
////		}
////		
//
//		Iterable<T> modelObject = baseRepository.saveAll(objModel);
//
//		// fetching the sysSeq of the newly added record
//		//long sysSeq = this.getSysSeq(modelObject);
//		//createSetupLog(sysSeq);
//
//		appLogger.info("Record has been added successfully");
//
//		return modelObject;
//	}

	/**
	 * This is the main method for UPDATING / MODIFYING a record into the
	 * appropriate repository. Unless, there is a very specific scenario for a
	 * particular child entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method. <br>
	 * Although the Add and Update uses CrudRepository.save() in the background but
	 * the service methods (for add() and update()) have been kept separate for
	 * clarity and for any of the specific checks to be applied before invoking the
	 * CrudRepository.save() method
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param id       The numeric ID of the record to be updated.
	 * @param objModel The model object (containing input data) to be added in the
	 *                 repository.
	 * @return T The newly entered model object
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 */

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public T update(long id, T objModel) {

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
		if (!baseRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);

		////
		T modelObject = baseRepository.save(objModel);

		createSetupLog(id);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

//		if (secondaryTaskID != null) {
//			taskID = secondaryTaskID;
//			createSetupLog(id);
//		}

		appLogger.info("Record has been updated successfully");
		return modelObject;
	}

	/**
	 * This is the main method for fetching a complete list of an entity from the
	 * underlying repository.
	 * 
	 * @author Asad Sheikh
	 * @return Iterable An list containing all entity's record.
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<T> getAll() {

		taskID = EnmSysTask.VIEW;

//		if(tableID != EnmSysTable.SYS_MENU) {
//		    AuthorizeUserAspect.authorizeUser(tableID, taskID);
//		}

		Iterable<T> modelObjects = baseRepository.findAll();
		//appLogger.info("Records have been fetched successfully");
		return modelObjects;

	}

	/**
	 * This is the main method for fetching Grid data from the underlying
	 * repository. The use of pageable facilitates pagination and navigation.
	 * 
	 * @param pageable Contains basic information for the fetching of Grid data from
	 *                 the repository. <br>
	 *                 The controller method must fill-in all the data in the
	 *                 pageable object.
	 * @return A page of records from the repository.
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<T> getGrid(Pageable pageable) {

		taskID = EnmSysTask.VIEW;

//		if(tableID != EnmSysTable.SYS_MENU) {
//		    AuthorizeUserAspect.authorizeUser(tableID, taskID);
//		}

		Page<T> modelObjects = baseRepository.findAll(pageable);

		appLogger.info("Record grid has been fetched successfully");
		return modelObjects;

	}

	/**
	 * This is the default method for fetching the details of a single record from
	 * appropriate repository. <br>
	 * The fetching should be done in a non Transacted mode.
	 * 
	 * @param id The numeric ID of the record being fetched.
	 * @return T Model object (generic type) of the fetched record from the
	 *         repository.
	 * @exception com.corrtec.core.exception.CorrCustomException With
	 *                                                           generic.ResrNotFound
	 *                                                           message id
	 */

	@Transactional(propagation = Propagation.SUPPORTS)
	public T getDetail(long id) {

		// taskID = EnmSysTask.VIEW;
		// AuthorizeUserAspect.authorizeUser(tableID, taskID);

		Optional<T> modelObject = baseRepository.findById(id);
		modelObject.orElseThrow(() -> new CorrCustomException("generic.ResrNotFound", null));

		appLogger.info("Single Record has been fetched successfully");
		return modelObject.get();

	}

	/**
	 * This is the main method for DELETING a record from the appropriate
	 * repository. Unless, there is a very specific scenario for a particular child
	 * entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method. <br>
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param pvlsysSeq    The numeric ID of the record to be deleted from the
	 *                     repository.
	 * @param pviversionNo The current version number of the record (from the UI /
	 *                     Client application)
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 */

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		// ToDo: version checking before deletion
		// ToDo: Check for non existence
		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.DELETE;
		}

		// taskID = EnmSysTask.DELETE;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		baseRepository.deleteById(pvlsysSeq);
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		appLogger.info("Record deleted successfully");
	}

	/**
	 * This is overloaded method of delete(), as it take only one parameter
	 * (pvlsysSeq) <br>
	 * This is used for the DELETION of child objects / entities (where a version
	 * number id not needed). Unless, there is a very specific scenario for a
	 * particular child entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method. <br>
	 * 
	 * @author Syed Ghulam Dastagir
	 * @param pvlsysSeq The numeric ID of the child record to be deleted from the
	 *                  repository.
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq) {
		taskID = EnmSysTask.DELETE;
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		baseRepository.deleteById(pvlsysSeq);
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;
		appLogger.info("Record deleted successfully");
	}

	/**
	 * This method need NOT to be invoked from the derived / child classes. It has
	 * been exposed to derived classes for some unforeseen purposes otherwise if
	 * needed, the caller should directly call
	 * {@link SetupLogService#add(long, EnmSysTable, EnmSysTask)
	 * SetupLogService.add} method instead. <br>
	 * <br>
	 * <b> Note: </b> <br>
	 * Caller must correctly set the following two (protected) variables (tableID
	 * and taskID) of the BaseService, before calling this method.
	 * 
	 * @author Asad Sheikh
	 * @param recordID: The record ID for which the log record needs to be created.
	 **/

	protected void createSetupLog(long recordID) {
		if (tableID == EnmSysTable.NONE)
			return;
		// SetupLogModel setupLogModel;
		logger.add(recordID, tableID, taskID);
	}

	protected void createSetupSystemUserLog(long recordID) {
		if (tableID == EnmSysTable.NONE)
			return;
		// SetupLogModel setupLogModel;
		logger.addSystemUserLog(recordID, tableID, taskID);
	}
	
	/**
	 * This is the main method for ACTIVATE / DEACTIVATE a record into the
	 * appropriate repository. Unless, there is a very specific scenario for a
	 * particular child entity, the BaseService should suffice. <br>
	 * In other words, all the base operations for adding a record, maintaining
	 * audit log, authorization, etc would be done by this method. <br>
	 * 
	 * @author Shahid Ali
	 * @param pvlsysSeq    The numeric ID of the record to be updated in the
	 *                     repository.
	 * @param pviversionNo The current version number of the record (from the UI /
	 *                     Client application)
	 * @param pvestatusId  The target status's id (For example, Activate)
	 * @return T The updated model object.
	 * @see com.corrtec.core.common.auditlog.SetupLogService
	 * 
	 */

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public T updateStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		T tretModel = null;
		T tmodelObject = baseRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == this.getVersionNo(tmodelObject)) {
				this.setStatus(tmodelObject, (int) this.statusID.getStatusId());//
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tretModel = baseRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
	
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public T updateStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId, boolean pvbCallFromSystem ) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		T tretModel = null;
		T tmodelObject = baseRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == this.getVersionNo(tmodelObject)) {
				this.setStatus(tmodelObject, (int) this.statusID.getStatusId());//
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tretModel = baseRepository.save(tmodelObject);
		}
		createSetupSystemUserLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
	
	
	

	public T updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		T tretModel = null;
		T tmodelObject = baseRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == this.getVersionNo(tmodelObject)) {
				if (this.statusID.getStatusId() != 10) {
					this.setStatus(tmodelObject, 20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tretModel = baseRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}

	protected boolean isTestProfile() {
		String[] profiles = env.getActiveProfiles();
		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	protected double calculateCounterValue(double inputValue, double ccyRate) {
		return (inputValue / ccyRate);
	}

	protected double getCurrencyRate(Long ccySysSeq) {
		double ccyRate = 1.0;
		CurrencyModel model = currencyRepository.findBySysSeq(ccySysSeq);
		return ccyRate = model.getAvgRate().doubleValue();
	}

//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
//	public Page<T> getLookup(int status, Pageable pageable) {
//
//		return baseRepository.findAllByStatus(status, pageable);
//	}
//	
//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
//	public Page<T> getLookup(List<Integer> status, Pageable pageable) {
//
//		return baseRepository.findAllByStatusIn(status, pageable);
//	}
//	
//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
//	public Page<T> getLookupExclude(List<Integer> status, Pageable pageable) {
//
//		return baseRepository.findAllByStatusNotIn(status, pageable);
//	}

//public T updateStatus (long pvlsysSeq, int pviversionNo, EnmSysStatus pvestatusId) {
//		
//		statusID= pvestatusId;
//		//taskID = pveTaskId;
//		T tretModel= null;
//		T tmodelObject = baseRepository.findById(pvlsysSeq).orElse(null);
//		if (tmodelObject != null) {
//		if (pviversionNo == this.getVersionNo(tmodelObject))	{
//			this.setStatus(tmodelObject, (int)this.statusID.getStatusId());
//		}
//		else {
//			throw new CorrCustomException("Version Number does not match.",null);			
//		}
//	    tretModel = baseRepository.save(tmodelObject);	   
//		}
//	     createSetupLog(pvlsysSeq);		
//	
//		return tretModel;
//	}

}