package com.corrtec.core.security.policy;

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
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.security.policy.PolicyModel PolicyModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Taimoor Adil
 */
@Service
public class PolicyService extends BaseService<PolicyModel>{
	
	PolicyRepository policyRepository;
	ILoggerService logger;
	
	@Autowired
	public PolicyService(PolicyRepository policyRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(policyRepository, logger);
		tableID = EnmSysTable.COLLATERAL; //Setting base class's TableID / ModuleID for audit logging
		this.policyRepository = policyRepository;
	}

	@Override
	public long getSysSeq(PolicyModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(PolicyModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(PolicyModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(PolicyModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(PolicyModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<PolicyModel> getLookup(int status, Pageable pageable) {

		return policyRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<PolicyModel> getLookup(List<Integer> status, Pageable pageable) {

		return policyRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<PolicyModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return policyRepository.findAllByStatusNotIn(status, pageable);
	}
	
	
}

