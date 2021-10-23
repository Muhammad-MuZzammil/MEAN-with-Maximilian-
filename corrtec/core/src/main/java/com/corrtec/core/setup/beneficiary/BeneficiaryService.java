/**
 * 
 */
package com.corrtec.core.setup.beneficiary;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.applicant.ApplicantGridDto;
import com.corrtec.core.setup.applicant.ApplicantLookupDto;
import com.corrtec.core.setup.applicant.ApplicantModel;

/**
 * The service class for the
 * {@link com.corrtec.core.setup.beneficiary.BeneficiaryModel Beneficiary}
 * entity. <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Asad Sheikh
 */
@Service
public class BeneficiaryService extends BaseService<BeneficiaryModel> {

	BeneficiaryRepository beneRepository;
	ILoggerService logger;

	@Autowired
	public BeneficiaryService(BeneficiaryRepository beneRepository,
			@Qualifier("setupLogService") ILoggerService logger) {
		super(beneRepository, logger);
		this.tableID = EnmSysTable.BENEFICIARY; // Setting base class's TableID / ModuleID for audit logging
		this.beneRepository = beneRepository;
	}

	@Override
	public long getSysSeq(BeneficiaryModel objModel) {
		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(BeneficiaryModel objModel) {
		return objModel.getVersionNo(); // This would return the version number from the model object)
	}

	@Override
	public void setVersionNo(BeneficiaryModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(BeneficiaryModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(BeneficiaryModel objModel) {

		return objModel.getStatus();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<BeneficiaryModel> getLookup(int status, Pageable pageable) {

		return beneRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<BeneficiaryModel> getLookup(List<Integer> status, Pageable pageable) {

		return beneRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<BeneficiaryModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return beneRepository.findAllByStatusNotIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<BeneficiaryLookupDto> getlookupOperations(Long siteSysSeq) {
		List<Integer> listOfStatusToFilterData = new ArrayList<Integer>(Arrays.asList(10,0));

		return beneRepository.findSiteBySiteSysSeqAndGlobal(siteSysSeq,listOfStatusToFilterData);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<BeneficiaryGridDto> getBeneGrid(Pageable pageable) {

		EnmSysTask taskID = EnmSysTask.VIEW;
		Page<BeneficiaryGridDto> modelObjects = null;
		modelObjects = beneRepository.getBeneGrid( pageable);
		return modelObjects;
	}

}
