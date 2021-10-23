/**
 * 
 */
package com.corrtec.core.setup.customergroup;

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
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.setup.customergroup.CustomerGroupModel CustomerGroupModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Taimoor Adil
 */
@Service
public class CustomerGroupService extends BaseService<CustomerGroupModel>{
	
	CustomerGroupRepository customergroupRepository;
	ILoggerService logger;
	
	@Autowired
	public CustomerGroupService(CustomerGroupRepository customergroupRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(customergroupRepository, logger);
		tableID = EnmSysTable.CUSTOMER_GROUP; //Setting base class's TableID / ModuleID for audit logging
		this.customergroupRepository = customergroupRepository;
	}

	@Override
	public long getSysSeq(CustomerGroupModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	@Override
	public int getVersionNo(CustomerGroupModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(CustomerGroupModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(CustomerGroupModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(CustomerGroupModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CustomerGroupModel> getLookup(int status, Pageable pageable) {

		return customergroupRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CustomerGroupModel> getLookup(List<Integer> status, Pageable pageable) {

		return customergroupRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CustomerGroupModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return customergroupRepository.findAllByStatusNotIn(status, pageable);
	}
}
