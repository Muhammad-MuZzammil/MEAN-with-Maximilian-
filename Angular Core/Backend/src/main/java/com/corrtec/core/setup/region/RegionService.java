/**
 * 
 */
package com.corrtec.core.setup.region;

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
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.producttype.ProductTypeModel;

/**
 * The service class for the {@link com.corrtec.core.setup.region.RegionModel RegionModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Syed Ghulam Dastagir 
 */
@Service
public class RegionService extends BaseService<RegionModel>{
	
	RegionRepository regionRepository;
	ILoggerService logger;
	
	@Autowired
	public RegionService(RegionRepository regionRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(regionRepository, logger);
		tableID = EnmSysTable.REGION; //Setting base class's TableID / ModuleID for audit logging
		this.regionRepository = regionRepository;
	}
	
	// ToDo: Need to revisit later whether to use SUPPORTS not NOT SUPPORTED
	// @Transactional(isolation=Isolation.READ_COMMITTED,
	// propagation=Propagation.SUPPORTS)

	// The default method for non-Pageable Grid / list implementation (All records)
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<RegionModel> getAll(long ctryId) {

		tableID = EnmSysTable.REGION; //Setting base class's TableID / ModuleID for audit logging		
		Iterable<RegionModel> modelObjects = regionRepository.findByCountriesSysSeq(ctryId);

		return modelObjects;

	}

	@Override
	public long getSysSeq(RegionModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	@Override
	public int getVersionNo(RegionModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(RegionModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(RegionModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(RegionModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<RegionModel> getLookup(int status, Pageable pageable) {

		return regionRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<RegionModel> getLookup(List<Integer> status, Pageable pageable) {

		return regionRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<RegionModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return regionRepository.findAllByStatusNotIn(status, pageable);
	
}
}
