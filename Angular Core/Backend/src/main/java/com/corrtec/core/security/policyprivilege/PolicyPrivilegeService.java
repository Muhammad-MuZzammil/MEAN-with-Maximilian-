package com.corrtec.core.security.policyprivilege;




import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.common.menu.MenuModel;
import com.corrtec.core.security.groupprivilege.GroupPrivilegeModel;

/**
 * @author TAB
 *
 */
@Service
public class PolicyPrivilegeService extends BaseService<PolicyPrivilegeModel>{
	
	PolicyPrivilegeRepository policyPrivilegeRepository;
	ILoggerService logger;
	
	@Autowired
	public PolicyPrivilegeService(PolicyPrivilegeRepository policyPrivilegeRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(policyPrivilegeRepository, logger);
		tableID = EnmSysTable.COLLATERAL; //Setting base class's TableID / ModuleID for audit logging
		this.policyPrivilegeRepository = policyPrivilegeRepository;
	}

	@Override
	public long getSysSeq(PolicyPrivilegeModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(PolicyPrivilegeModel objModel) {
		
		return 0; //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(PolicyPrivilegeModel objModel, int version) {
		
		 
	}
	
	@Override
	public void setStatus(PolicyPrivilegeModel objModel, int status) {
		
		 
	}
	
	
	@Override
	public  int getStatus(PolicyPrivilegeModel objModel)	{return -1;	};
	
}

