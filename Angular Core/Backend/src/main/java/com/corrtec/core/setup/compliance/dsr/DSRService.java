package com.corrtec.core.setup.compliance.dsr;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;


/**
 * The service class for the {@link com.corrtec.core.setup.compliance.dsr.DSRModel DSRModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author M. Asad Ghouri
 */
@Service
public class DSRService extends BaseService<DSRModel> {
    
    // ------------------ private property ------------------ //
    private DSRRepository dsrRepository;
    ILoggerService logger;
    
    // ------------------ constructor ------------------ //
    @Autowired
    public DSRService(DSRRepository dsrRepository, @Qualifier("setupLogService") ILoggerService logger) {
	
	super(dsrRepository, logger);
	
	tableID = EnmSysTable.SHIELDING_RESTRICTIONS;
	
	this.dsrRepository = dsrRepository;
    
    }
    
    // ------------------ implemented methods of BaseService(abstract Class) ------------------ //
    @Override
    public long getSysSeq(DSRModel objModel) {
	
	return objModel.getSysSeq();
    
    }

    @Override
    public void setStatus(DSRModel objModel, int status) {
	
	objModel.setStatus(status);
    
    }

    @Override
    public int getVersionNo(DSRModel objModel) {
	
	return objModel.getVersionNo();
    
    }

    @Override
    public void setVersionNo(DSRModel objModel, int version) {
	
	objModel.setVersionNo(version);
    
    }
    
    @Override
	public  int getStatus(DSRModel objModel)	{
		
		return objModel.getStatus() ;
	};
    
  
}
