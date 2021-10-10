package com.corrtec.core.setup.ucrappfor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.setup.applicablefee.ApplicableFeeModel;
import com.corrtec.core.setup.ucr.UCRModel;
import com.corrtec.core.setup.ucr.UCRRepository;

@Service
public class UCRappForService extends BaseService<UCRappForModel> {

	
	UCRappForRepository UCRappForRepository;
	ILoggerService logger;
	
public UCRappForService(UCRappForRepository UCRappForRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(UCRappForRepository, logger);
		//tableID = EnmSysTable.RISK_RATING; //Setting base class's TableID / ModuleID for audit logging
		this.UCRappForRepository = UCRappForRepository;
	}
	




@Override
public long getSysSeq(UCRappForModel objModel) {

	return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
}

@Override
public int getVersionNo(UCRappForModel objModel) {
	
	return -1; //This would return the value of versionNo from the model object)
}

@Override
public void setVersionNo(UCRappForModel objModel, int version) {
	
	// objModel.setVersionNo(version); //This would set the versionNo of the model object)
}

@Override
public void setStatus(UCRappForModel objModel, int status) {
	
	  //This would set the Status of the model object)
}

@Override
public  int getStatus(UCRappForModel objModel)	{
	
	return -1;
};
	
	
}
