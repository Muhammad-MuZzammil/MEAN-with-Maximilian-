/**
 * 
 */
package com.corrtec.core.setup.lgd;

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

/**
 * The service class for the {@link com.corrtec.core.setup.lgd.LGDModel LGDModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Mohammad Arsalan
 */
@Service
public class LGDService extends BaseService<LGDModel>{
	
	LGDRepository lgdRepository;
	ILoggerService logger;
	
	@Autowired
	public LGDService(LGDRepository lgdRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(lgdRepository, logger);
		tableID = EnmSysTable.LOSS_GIVEN_DEFAULT; //Setting base class's TableID / ModuleID for audit logging
		this.lgdRepository = lgdRepository;
	}

	@Override
	public long getSysSeq(LGDModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	@Override
	public int getVersionNo(LGDModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(LGDModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(LGDModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(LGDModel objModel)	{
		
		return objModel.getStatus() ;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LGDModel> getLookup(int status, Pageable pageable) {

		return lgdRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LGDModel> getLookup(List<Integer> status, Pageable pageable) {

		return lgdRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<LGDModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return lgdRepository.findAllByStatusNotIn(status, pageable);
	}
	
}
