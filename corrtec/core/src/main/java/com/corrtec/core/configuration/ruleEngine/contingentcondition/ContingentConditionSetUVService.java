package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitRepository;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVService;
import com.corrtec.core.limits.base.LimitBaseService;

/**
 * @author Asad Sheikh
 *
 */
@Service
public class ContingentConditionSetUVService
		extends LimitBaseService<ContingentConditionSetUVModel, ContingentConditionSetModel> {

	@Autowired
	private ContingentConditionSetUVRepository contingentConditionSetUVRepository;
	private AgreementLimitRepository agreementLimitRepository;
	private ContingentConditionSetRepository contingentConditionSetRepository;
	private ContingentConditionSetMapper contingentConditionSetMapper;
	private ExternalLimitUVRepository externalLmtUVRepository;
	private ExternalLimitUVService externalLimitUVService; 

	@Autowired
	public ContingentConditionSetUVService(ContingentConditionSetUVRepository contingentConditionSetUVRepository,
			ContingentConditionSetRepository contingentConditionSetRepository,
			ContingentConditionSetMapper contingentConditionSetMapper, ExternalLimitUVRepository extLmtRepo,
			AgreementLimitRepository agreementLimitRepository,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo,
			@Qualifier("limitLogService") ILoggerService logger, ExternalLimitUVService externalLimitUVService) {

		super(contingentConditionSetUVRepository, contingentConditionSetRepository, logger);

		this.contingentConditionSetUVRepository = contingentConditionSetUVRepository;
		this.contingentConditionSetRepository = contingentConditionSetRepository;
		this.contingentConditionSetMapper = contingentConditionSetMapper;
		this.externalLmtUVRepository = extLmtRepo;
		this.externalLimitUVService = externalLimitUVService;
		this.agreementLimitRepository =agreementLimitRepository;

		this.tableID = EnmSysTable.AGREEMENT_LIMIT; // Setting base class's TableID / ModuleID for audit logging

	}

	@Override
	public long getSysSeq(ContingentConditionSetUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(ContingentConditionSetUVModel objModel, int s) {

	}

	@Override
	public int getStatus(ContingentConditionSetUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(ContingentConditionSetUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(ContingentConditionSetUVModel objModel, int v) {

	}

	@Override
	public void incrementVersionOfUnverifiedModel(ContingentConditionSetUVModel unverifiedModel) {

	}

	@Override
	public void incrementVersionOfVerifiedModel(ContingentConditionSetModel verifiedModel) {

	}

	@Override
	public void setStatusOfVerifiedModel(ContingentConditionSetModel objModel, int status) {

	}

	@Override
	public Long getSysSeqOfVerifiedModel(ContingentConditionSetModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public ContingentConditionSetModel mapUnverifiedModelToVerifiedModel(
			ContingentConditionSetUVModel unverifiedModel) {
		return contingentConditionSetMapper.contingentConditionSetUVModelToContingentConditionSetModel(unverifiedModel);
	}

	@Override
	public ContingentConditionSetUVModel mapVerifiedModelToUnverifiedModel(ContingentConditionSetModel verifiedModel) {
		return contingentConditionSetMapper.contingentConditionSetModelToContingentConditionSetUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ContingentConditionSetUVModel update(long id, ContingentConditionSetUVModel objModel) {

		secondaryTaskID = EnmSysTask.Modify_Rule_Condition;
		long contingentSysSeq = objModel.getContingentExtSysSeq();

		// After updating a Condition Set, the WHERE Clause Description of the parent
		// record must also be updated.
		updateParentLimitCondDescription(contingentSysSeq);

		// TODO: Missing the WHERE Clause again (just like WHERE CLAUSE Description)
		// Generate the updted Whereclause again
		
		// Generating code and code values for the condition set record.
		generateCodeValue(objModel, contingentSysSeq);
		objModel = super.update(id, objModel);
		
		//This call must be made AFTER the actual action. This is done to update parent status to MODIFIED
//		
		updateParentStatus(objModel.getSysSeq());
	
		return objModel;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ContingentConditionSetUVModel add(ContingentConditionSetUVModel objModel) {

		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		long contingentSysSeq = objModel.getContingentExtSysSeq();

		// After adding a Condition Set, the WHERE Clause Description of the parent
		// record must also be updated.
		updateParentLimitCondDescription(contingentSysSeq);

		// Generating code and code values for the condition set record.
		generateCodeValue(objModel, contingentSysSeq);
		objModel = super.add(objModel);
		
		//This call must be made AFTER the actual action. This is done to update parent status to MODIFIED
		
		updateParentStatus(objModel.getSysSeq());
		
		return objModel;		
	}

	/**
	 * @param objModel
	 * @param contingentSysSeq
	 */
	private void generateCodeValue(ContingentConditionSetUVModel objModel, long contingentSysSeq) {

		ExternalLimitUVModel prntExternalLimit = externalLmtUVRepository.findById(contingentSysSeq).get();

		// Setting hard coded / fixed values for Code, Code Value, and CodeValueDescr
		// columns for the condition set record.
		// It has a fixed hierarchy level therefore, it is okay to use fixed values
		// here.
		objModel.setCode(prntExternalLimit.getCode() + ",CS"); // CS --> Condition Set
		objModel.setCodeValue(prntExternalLimit.getCodeValue() + "," + objModel.getCondSetName());
		objModel.setCodeValueSysSeq(prntExternalLimit.getCodeValueSysSeq() + "," + objModel.getSysSeq());
		objModel.setCodeValueDesc(prntExternalLimit.getCodeValueDesc() + "," + objModel.getCondSetName());

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		secondaryTaskID = EnmSysTask.DELETE_RULE_CONDITION;

		ContingentConditionSetUVModel contingentConditionSetUVModel = contingentConditionSetUVRepository
				.findById(pvlsysSeq).get();
		long contingentSysSeq = contingentConditionSetUVModel.getContingentExtSysSeq();
		
		//This call must be made before the actual action. This is done to update parent status to MODIFIED
		updateParentStatus(pvlsysSeq);
		
		super.delete(pvlsysSeq, pviversionNo + 1);

		// After deleting a Condition Set, the WHERE Clause Description of the parent
		// record must also be updated.
		updateParentLimitCondDescription(contingentSysSeq);
	}

	/*
	 * @Override
	 * 
	 * @Transactional(isolation = Isolation.READ_COMMITTED, propagation =
	 * Propagation.REQUIRED) public Long revertChanges(long sysSeq, int versionNo) {
	 * secondaryTaskID = EnmSysTask.REVERT_RULE_CONDITION; return
	 * super.revertChanges(sysSeq, versionNo); }
	 * 
	 * @Override
	 * 
	 * @Transactional(isolation = Isolation.READ_COMMITTED, propagation =
	 * Propagation.REQUIRED) public Long verifyWithRevertChangesConsideration(long
	 * sysSeq, int versionNo) { secondaryTaskID = EnmSysTask.VERIFY_RULE_CONDITION;
	 * Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq,
	 * versionNo);
	 * 
	 * return returnedSysSeq;
	 * 
	 * }
	 */

	/**
	 * This method updates the overall condition and condition description of a
	 * contingent limit record. It does so by fetching the already stored
	 * (individual) condition and condition description from the repository.
	 * 
	 * @param contingentSysSeq The contingent limit record to be updated.
	 * @author Asad Sheikh
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void updateParentLimitCondDescription(long contingentSysSeq) {

		/*
		 * ContingentConditionLimitUVModel contingentLimitUVModel =
		 * contingentService.getDetail(contingentSysSeq);
		 * List<ContingentConditionSetUVModel> contingentConditionSetUVModels =
		 * contingentConditionSetUVRepository.findAllByContingentLimitModelSysSeq(
		 * contingentSysSeq);
		 * 
		 * String ContingentDescr = ""; int i=0; for(ContingentConditionSetUVModel
		 * condSet : contingentConditionSetUVModels) { //For first condition set, append
		 * an empty string; Otherwise use the next Condition Set's description.
		 * ContingentDescr = ContingentDescr + ((i==0) ? "" : " " +
		 * contingentLimitUVModel.getConditionSetOperator() + " ") +
		 * condSet.getCondDescr(); i++; }
		 * 
		 * ContingentDescr = ((ContingentDescr == "") ? "" : " ( " + ContingentDescr +
		 * " ) "); contingentLimitUVModel.setWhereClauseDescr(ContingentDescr);
		 * 
		 * contingentService.update(contingentSysSeq, contingentLimitUVModel);
		 */

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<ContingentConditionSetUVModel> getGrid(Long sysSeq) {

		List<ContingentConditionSetUVModel> modelObjects = contingentConditionSetUVRepository
				.findAllByContingentExtSysSeq(sysSeq);
		return modelObjects;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<ContingentConditionSetGridDto> getGridAll(Long sysSeq, int fetchType) {

		List<ContingentConditionSetGridDto> gridResult = null;

		// External limit fetch (0)
		if (fetchType == 0) {
			gridResult = contingentConditionSetUVRepository.fetchExtConditionSetByAgreementSysSeq(sysSeq);
		}

		// Internal limit fetch (1)
		// else if (fetchType == 0 ) {
		// gridResult =
		// contingentConditionSetUVRepository.fetchIntConditionSetByAgreementSysSeq(sysSeq);
		// }

		return gridResult;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {

		Optional<ContingentConditionSetModel> verifiedModel = contingentConditionSetRepository.findById(sysSeq);

		if (verifiedModel.isPresent()) {
			Long returnedSysSeq = replaceAndUpdateUnverifiedModelWithVerifiedModel(sysSeq, versionNo,
					verifiedModel.get());
			return returnedSysSeq;
		} else {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}

	}

	private Long replaceAndUpdateUnverifiedModelWithVerifiedModel(long sysSeq, int versionNo,
			ContingentConditionSetModel verifiedModel) {

		Optional<ContingentConditionSetUVModel> unverifiedModel = contingentConditionSetUVRepository.findById(sysSeq);

		if (unverifiedModel.isPresent()) {

			unverifiedModel = Optional.of(mapVerifiedModelToUnverifiedModel(verifiedModel));
			
			unverifiedModel = Optional.of(contingentConditionSetUVRepository.save(unverifiedModel.get()));
			return this.getSysSeq(unverifiedModel.get());

		} else {

			throw new CorrCustomException("generic.ResrNotFound", null);
		}
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {

		// START FROM HERE - IF NO STANDARD LOGIC FOUND (BY SGD) TO DELETE CHILD TENORS THEN
		// CREATE A NATIVE SQL TO FECTH THOSE (V) Condition Sets WHICH ARE NOT FOUND IN (U) TABLES
		// THEN ITERATIVELY DELETE THE V RECORDS BY CALLING V.DELETE METHODS
		
		Optional<ContingentConditionSetUVModel> unverifiedModel = contingentConditionSetUVRepository.findById(sysSeq);
		if (unverifiedModel.isPresent()) {

			unverifiedModel = Optional.of(verifyUnverifiedModel(unverifiedModel.get()));

			ContingentConditionSetModel verifiedModelForUpdate = mapUnverifiedModelToVerifiedModel(
					unverifiedModel.get());
			Long returnedSysSeq = updateAndVerifyVerifiedModel(verifiedModelForUpdate);

			return returnedSysSeq;
		} else {

			throw new CorrCustomException("generic.ResrNotFound", null);
		}

	}

	private ContingentConditionSetUVModel verifyUnverifiedModel(ContingentConditionSetUVModel unverifiedModel) {

		unverifiedModel = contingentConditionSetUVRepository.save(unverifiedModel);
		return unverifiedModel;

	}

	private Long updateAndVerifyVerifiedModel(ContingentConditionSetModel verifiedModelForUpdate) {

		verifiedModelForUpdate = contingentConditionSetRepository.save(verifiedModelForUpdate);
		return this.getSysSeqOfVerifiedModel(verifiedModelForUpdate);
	}
	
	/**
	 * This method updates the parent Record's (i.e Agreement limit's) status to MODIFIED.
	 * <br> It is invoked during ADD / UPDATE / DELETE operation of a Condition Set record.
	 * @param contingentConditionSysSeq The system sequemce of the current CS record being added / updated / deleted.
	 * @return A dummy record containing parent External limit model. (Not to be used here further)
	 */
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	private void updateParentStatus(Long contingentConditionSysSeq) {
				
		AgreementLimitGridDto agreementLimitGridDto = contingentConditionSetUVRepository.fetchParentAgreementByConditionSetSysSeq(contingentConditionSysSeq);
		
		Long agreementSysSeq = agreementLimitGridDto.getSysSeq();
		int agreementVersionNo = agreementLimitGridDto.getVersionNo();
		
		externalLimitUVService.updateParentStatus(agreementSysSeq, agreementVersionNo, EnmSysTask.MODIFY, EnmSysStatus.Modified);
		
	}

}
