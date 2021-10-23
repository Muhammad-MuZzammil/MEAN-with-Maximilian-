/**
 * 
 */
package com.corrtec.core.setup.standardcomment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;

/**
 * The service class for the {@link com.corrtec.core.setup.standardcomment.StandardCommentModel StandardCommentModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Zeeshan Ali
 */
@Service
public class StandardCommentService extends BaseService<StandardCommentModel>{
	
	StandardCommentRepository standardCommentRepository;
	ILoggerService logger;
	
	@Autowired
	public StandardCommentService(StandardCommentRepository standardCommentRepository,  @Qualifier("setupLogService") ILoggerService logger) {
		
		super(standardCommentRepository, logger);
		tableID = EnmSysTable.STANDARD_COMMENTS; //Setting base class's TableID / ModuleID for audit logging
		this.standardCommentRepository = standardCommentRepository;
	}

	@Override
	public long getSysSeq(StandardCommentModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	@Override
	public int getVersionNo(StandardCommentModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(StandardCommentModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(StandardCommentModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(StandardCommentModel objModel)	{
		
		return objModel.getStatus() ;
	};
	
}
