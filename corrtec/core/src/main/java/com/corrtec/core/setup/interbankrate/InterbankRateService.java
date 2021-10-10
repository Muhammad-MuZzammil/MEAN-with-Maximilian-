package com.corrtec.core.setup.interbankrate;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.industry.IndustryModel;

/**
 * The service class for the {@link com.corrtec.core.setup.interbankrate.InterbankRateModel InterBankRateModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Muhammad Ali
 */
@Service
public class InterbankRateService extends BaseService<InterbankRateModel> {

	InterbankRateRepository interbankRateRepository;
	ILoggerService logger;
	@Autowired
	public InterbankRateService(InterbankRateRepository interbankRateRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(interbankRateRepository, logger);
		tableID = EnmSysTable.INTER_BANK_RATE; //Setting base class's TableID / ModuleID for audit logging
		this.interbankRateRepository = interbankRateRepository;
	}

	@Override
	public long getSysSeq(InterbankRateModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(InterbankRateModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(InterbankRateModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(InterbankRateModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(InterbankRateModel objModel)	{
		
		return objModel.getStatus() ;
	};
	
}
