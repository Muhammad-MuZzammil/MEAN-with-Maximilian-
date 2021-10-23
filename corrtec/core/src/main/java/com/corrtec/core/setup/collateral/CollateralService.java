/**
 * 
 */
package com.corrtec.core.setup.collateral;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.clienttype.ClientTypeModel;

/**
 * The service class for the
 * {@link com.corrtec.core.setup.collateral.CollateralModel Collateral} entity.
 * <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Syed Ghulam Dastagir
 */
@Service
public class CollateralService extends BaseService<CollateralModel> {

	CollateralRepository collateralRepository;
	ILoggerService logger;
	
	@Autowired
	public CollateralService(CollateralRepository collateralRepository , @Qualifier("setupLogService") ILoggerService logger) {

		super(collateralRepository, logger);
		tableID = EnmSysTable.COLLATERAL; // Setting base class's TableID / ModuleID for audit logging
		this.collateralRepository = collateralRepository;
	}

	@Override
	public long getSysSeq(CollateralModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(CollateralModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(CollateralModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(CollateralModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(CollateralModel objModel) {

		return objModel.getStatus();
	}

	public Page<CollateralModel> getLookupExclude(List<Integer> lookupstatuses, Pageable pageable) {
		// TODO Auto-generated method stub
		return collateralRepository.findAllByStatusNotIn(lookupstatuses, pageable);
	};

}
