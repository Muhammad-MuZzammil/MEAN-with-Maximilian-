package com.corrtec.core.setup.applicablefee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;





@Service
public class ApplicableFeeService  extends BaseService<ApplicableFeeModel> {

	ApplicableFeeRepository applicableFeeRepository;
	ILoggerService logger;
	
	@Autowired
	public ApplicableFeeService(ApplicableFeeRepository applicableFeeRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(applicableFeeRepository,logger);
	   tableID = EnmSysTable.PRODUCT;
		this.applicableFeeRepository=applicableFeeRepository;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<ApplicableFeeModel> getAll(long prdctId) {

		tableID = EnmSysTable.PRODUCT; //Setting base class's TableID / ModuleID for audit logging		
		Iterable<ApplicableFeeModel> modelObjects = applicableFeeRepository.findByrecSysSeq(prdctId);

		return modelObjects;

	}
	
	@Override
	public long getSysSeq(ApplicableFeeModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(ApplicableFeeModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(ApplicableFeeModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(ApplicableFeeModel objModel, int status) {
		
		  //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(ApplicableFeeModel objModel)	{
		
		return -1;
	};
	
}
