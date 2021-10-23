package com.corrtec.core.setup.compliance.dsr;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.AuthorizeUser;
import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * The service class for the
 * {@link com.corrtec.core.setup.compliance.dsr.DSRCtryModel DSRCtryModel}
 * entity. <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author M. Asad Ghouri
 * @see com.corrtec.core.setup.compliance.dsr.DSRService
 */
@Service
public class DSRCtryService extends BaseService<DSRCtryModel> {

	// ------------------ private property ------------------ //
	private DSRCtryRepository dsrCtryRepository;
	ILoggerService logger;
	
	@Autowired
	DSRRepository dSRRepository;
	
	// ------------------ constructor ------------------ //
	@Autowired
	public DSRCtryService(DSRCtryRepository dsrCtryRepository, @Qualifier("setupLogService") ILoggerService logger) {

		super(dsrCtryRepository, logger);

		tableID = EnmSysTable.SHIELDING_RESTRICTIONS;

		this.dsrCtryRepository = dsrCtryRepository;

	}

	/**
	 * This method associates a country with a Deal Shielding Restriction (in the model {@link com.corrtec.core.setup.compliance.dsr.DSRCtryModel DSRCtryModel}
	 * @param ctrySysSeq The country sys sequence to be added.
	 * @param dsrSysSeq The DSR sys sequence of the target DSR record.
	 * @return The newly added DSRCtryModel entity.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.SHIELDING_RESTRICTIONS, task =
	// EnmSysTask.ADD_COUNTRY)
	public DSRCtryModel associateCtry(long ctrySysSeq, long dsrSysSeq) {

		AuthorizeUserAspect.authorizeUser(tableID, EnmSysTask.ADD_COUNTRY, isTestProfile());
		DSRCtryModel dsrctrymodel = new DSRCtryModel();

		dsrctrymodel.setCtrySysSeq(ctrySysSeq);
		dsrctrymodel.setRestrSysSeq(dsrSysSeq);

		DSRCtryModel retModel = super.add(dsrctrymodel);
		Optional<DSRModel> dsrModel = dSRRepository.findById(dsrSysSeq);
		if(dsrModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(dsrSysSeq, dsrModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return retModel;
	}

	/**
	 * This method deletes / dis-associate a country with a Deal Shielding Restriction (in the model {@link com.corrtec.core.setup.compliance.dsr.DSRCtryModel DSRCtryModel} 
	 * @param ctrySysSeq The country sys sequence to be deleted.
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	// @AuthorizeUser(table = EnmSysTable.SHIELDING_RESTRICTIONS, task =
	// EnmSysTask.DELETE_COUNTRY)
	public void dissociateCtry(long ctryId, long dsrSysSeq) {

		dsrCtryRepository.deleteByCtrySysSeq(ctryId);
		Optional<DSRModel> dsrModel = dSRRepository.findById(dsrSysSeq);
		if(dsrModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(dsrSysSeq, dsrModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
	}

	@Override
	public long getSysSeq(DSRCtryModel objModel) {

		return objModel.getRstrctCtrySysSeq();

	}

	@Override
	public void setStatus(DSRCtryModel objModel, int s) {

	}

	@Override
	public int getVersionNo(DSRCtryModel objModel) {

		return 0;

	}

	@Override
	public void setVersionNo(DSRCtryModel objModel, int version) {

	}

	@Override
	public int getStatus(DSRCtryModel objModel) {

		return -1;
	};
	
	public DSRCtryModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		DSRCtryModel tretModel = null;
		DSRModel tmodelObject = dSRRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = dSRRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
}
