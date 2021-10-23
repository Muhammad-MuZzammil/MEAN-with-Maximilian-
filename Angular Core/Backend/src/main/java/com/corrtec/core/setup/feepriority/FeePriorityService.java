package com.corrtec.core.setup.feepriority;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.applicablefee.ApplicableFeeModel;
import com.corrtec.core.setup.applicablefee.ApplicableFeeRepository;

@Service
public class FeePriorityService  extends BaseService<FeePriorityModel>{

	FeePriorityRepository feePriorityRepository;
	ILoggerService logger;
	
	@Autowired
	public FeePriorityService(FeePriorityRepository feePriorityRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(feePriorityRepository, logger);
		tableID = EnmSysTable.PRODUCT;
		this.feePriorityRepository=feePriorityRepository;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Iterable<FeePriorityModel> getAll(long prdctId) {

		tableID = EnmSysTable.PRODUCT; //Setting base class's TableID / ModuleID for audit logging		
		Iterable<FeePriorityModel> modelObjects = feePriorityRepository.findByparentRowSysSeq(prdctId);

		return modelObjects;

	}
	
	@Override
	public long getSysSeq(FeePriorityModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(FeePriorityModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(FeePriorityModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(FeePriorityModel objModel, int status) {
		
		  //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(FeePriorityModel objModel)	{
		
		return -1;
	};
}
