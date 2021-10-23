package com.corrtec.core.configuration.ruleEngine.contingentcondition;


import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.ruleEngine.ruleExecution.RuleEngineExecutorRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;


/**
 * @author m. ali
 *
 */
@Service
public class ContingentConditionUVService  extends LimitBaseService<ContingentConditionUVModel, ContingentConditionModel> {

	@Autowired
	ContingentConditionUVRepository contingentConditionUVRepository;
	ContingentConditionSetUVRepository contingentConditionSetUVRepository;
	ContingentConditionRepository contingentConditionRepository;
	ContingentConditionMapper contingentConditionMapper;
	private RuleEngineExecutorRepository ruleEngineExecutorRepository;
	private ContingentConditionSetRepository contingentConditionSetRepository;

	
	ContingentConditionSetUVService contingentConditionSetUVService;
	private static final HashMap<String, String> conditionOperator;
	
	static {
		conditionOperator = new HashMap<String, String>();
		conditionOperator.put(ConstConditionOps.OPEQUAL, ConstConditionOps.DESCREQUAL);
		conditionOperator.put(ConstConditionOps.OPNOTEQUAL, ConstConditionOps.DESCRNOTEQUAL);
		conditionOperator.put(ConstConditionOps.OPGREATERTHAN, ConstConditionOps.DESCRGREATERTHAN);
		conditionOperator.put(ConstConditionOps.OPGREATERTHANEQUAL, ConstConditionOps.DESCRGREATERTHANEQUAL);
		conditionOperator.put(ConstConditionOps.OPLESSTHAN, ConstConditionOps.DESCRLESSTHANEQUAL);
		conditionOperator.put(ConstConditionOps.OPLESSTHANEQUAL, ConstConditionOps.DESCRLESSTHANEQUAL);
		conditionOperator.put(ConstConditionOps.OPIN, ConstConditionOps.DESCRIN);
	}
	
	
	@Autowired
	public ContingentConditionUVService(ContingentConditionUVRepository contingentConditionUVRepository,
			ContingentConditionRepository contingentConditionRepository,
			ContingentConditionSetRepository contingentConditionSetRepository,
			ContingentConditionMapper contingentConditionMapper, 
			@Qualifier("limitLogService") ILoggerService logger, 
			ContingentConditionSetUVService contingentConditionSetUVService,
			ContingentConditionSetUVRepository contingentConditionSetUVRepository,
			@Qualifier("RuleEngineExecutorRepositoryImpl") RuleEngineExecutorRepository ruleExecutorRepo)

			 
	{
		
		super(contingentConditionUVRepository, contingentConditionRepository, logger);
		this.tableID = EnmSysTable.AGREEMENT_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		
		this.contingentConditionUVRepository = contingentConditionUVRepository;
		this.contingentConditionSetUVRepository = contingentConditionSetUVRepository;
		this.contingentConditionRepository = contingentConditionRepository;
		this.contingentConditionMapper = contingentConditionMapper;
		this.contingentConditionSetUVService = contingentConditionSetUVService;
		this.contingentConditionSetRepository = contingentConditionSetRepository;
		this.ruleEngineExecutorRepository = ruleExecutorRepo;

		
	}
	
	@Override
	public long getSysSeq(ContingentConditionUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(ContingentConditionUVModel objModel, int s) {
		
	}

	@Override
	public int getStatus(ContingentConditionUVModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(ContingentConditionUVModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(ContingentConditionUVModel objModel, int v) {
		
	}

	@Override
	public void incrementVersionOfUnverifiedModel(ContingentConditionUVModel unverifiedModel) {
		
	}

	@Override
	public void incrementVersionOfVerifiedModel(ContingentConditionModel verifiedModel) {
		
	}

	@Override
	public void setStatusOfVerifiedModel(ContingentConditionModel objModel, int status) {
		
	}

	@Override
	public Long getSysSeqOfVerifiedModel(ContingentConditionModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public ContingentConditionModel mapUnverifiedModelToVerifiedModel(ContingentConditionUVModel unverifiedModel) {
		return contingentConditionMapper.contingentConditionUVModelToContingentConditionModel(unverifiedModel);
	}

	@Override
	public ContingentConditionUVModel mapVerifiedModelToUnverifiedModel(ContingentConditionModel verifiedModel) {
		return contingentConditionMapper.contingentConditionModelToContingentConditionUVModel(verifiedModel);
	}

	
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ContingentConditionUVModel update(long id, ContingentConditionUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ContingentConditionUVModel add(ContingentConditionUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		
		objModel.setCondDescription(getConditionDescr(objModel));
		ContingentConditionUVModel contingentConditionUVModel = super.add(objModel);
		long condSetSysSeq = 0; 
		condSetSysSeq = objModel.getCondSetSysSeq();

		updateConditionDescription(condSetSysSeq);
	
		GenerateAndUpdateConditionUVOnlyWhereClause(condSetSysSeq);
		
		return contingentConditionUVModel;
		/////////////////////////////////////////////////
		
		////////////////////////////////////////////////////////

		
	}
	
	/**
	 * This method updates the overall condition set description of a Condition Set record.
	 * It does so by fetching the already stored (individual) condition description from the repository.
	 * It also invoke another method to update the overall Porfolio limit's where clause description. 
	 * @param condSetSysSeq The condition set to be updated.
	 * @author Asad Sheikh
	 * @see ContingentConditionUVService#updateContingentConditionDescription(long)
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void updateConditionDescription(long condSetSysSeq) {
		
		ContingentConditionSetUVModel contingentConditionSetUVModel = contingentConditionSetUVService.getDetail(condSetSysSeq);
		List<ContingentConditionUVModel> contingentConditionUVModels = getGrid(condSetSysSeq);
		
		String CondSetDescr="";
		int i=0;
		for(ContingentConditionUVModel cond : contingentConditionUVModels) {
			//if(!(cond.getCondDescription()==null || cond.getCondDescription()=="")) {
				CondSetDescr = CondSetDescr + ((i==0) ? "" : " " + contingentConditionSetUVModel.getCondOperator() + " ") +  cond.getCondDescription();
				i++;
			//}
		}
		CondSetDescr =   ((CondSetDescr=="") ? "" : " ( " + CondSetDescr + " ) ");
		CondSetDescr =   ((CondSetDescr=="") ? "" : (contingentConditionSetUVModel.getIsExclusive() == 1 ) ? " NOT " + CondSetDescr : CondSetDescr  );
		
		//Updating the condDescr and WhereClauseDescr fields
		contingentConditionSetUVModel.setCondDescr(CondSetDescr);
				
		contingentConditionSetUVService.update(contingentConditionSetUVModel.getSysSeq(), contingentConditionSetUVModel);

		//Updates the parent Contingent limit's where clause description 
		contingentConditionSetUVService.updateParentLimitCondDescription(contingentConditionSetUVModel.getContingentExtSysSeq());
	
	}
	
	
	
	private String getConditionDescr(ContingentConditionUVModel model) {
		
		//////////////////////////////////////////////////////////////////////////////
		////////////////MAKING CONDITION DESCRIPTION/////////////////////////////////
		//////////////////////////////////////////////////////////////////////////////
		String sCondDescr = "";

		// // // // FIELD VS FIELD // // // //
		if(model.getCondType() == EnmUWConditionType.FIELDVSFIELD.getConditionType())
		{
			sCondDescr = model.getLeftFieldCaption() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "") + conditionOperator.get(model.getCompareOperator()) + " " + model.getRightFieldCaption();
			
		}
		// // // // FIELD VS VALUE // // // //
		else if(model.getCondType() == EnmUWConditionType.FIELDVSVALUE.getConditionType())
		{
			sCondDescr = model.getLeftFieldCaption() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "") + conditionOperator.get(model.getCompareOperator()) + " " + model.getCompareValueDescription();
		}
		// // // // DIFF. BETWEEN // // // //
		else if(model.getCondType() ==  EnmUWConditionType.DIFFBETWEEN.getConditionType())
		{
			sCondDescr = model.getLeftFieldCaption() + " Diff. " + model.getRightFieldCaption() + " " + model.getCompareValueDescription() + " " +  ((model.getIsExclusive() == 1) ? " NOT " : "") + conditionOperator.get(model.getCompareOperator()) + " " + model.getCompareValueForDiff(); 
		}
	
		return sCondDescr;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		secondaryTaskID = EnmSysTask.DELETE_RULE_CONDITION;
		
		long condSetSysSeq = 0; 
		
		ContingentConditionUVModel contingentConditionUVModel = super.getDetail(pvlsysSeq);
		condSetSysSeq = contingentConditionUVModel.getCondSetSysSeq();
				
		super.delete(pvlsysSeq, pviversionNo);

		updateConditionDescription(condSetSysSeq);
		
		GenerateAndUpdateConditionUVOnlyWhereClause(condSetSysSeq);
	}

	/*
		@Override
		@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
		public Long revertChanges(long sysSeq, int versionNo) {
			secondaryTaskID = EnmSysTask.REVERT_RULE_CONDITION;
			return super.revertChanges(sysSeq, versionNo);
		}
	
		@Override
		@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
		public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
			secondaryTaskID = EnmSysTask.VERIFY_RULE_CONDITION;
			Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
	
			return returnedSysSeq;
	
		}
	*/

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<ContingentConditionUVModel> getGrid(Long sysSeq) {
	
	
		List<ContingentConditionUVModel> modelObjects = contingentConditionUVRepository.findAllByCondSetSysSeq(sysSeq);
		return modelObjects;
	}

	private void GenerateAndUpdateConditionSetBothUAndVWhereClause(long conditionSetUVSysSeq) {
		
		String whereClause = ruleEngineExecutorRepository.GenerateContingentWhereClause(conditionSetUVSysSeq);
		
		@SuppressWarnings("unused")
		int retUV =  contingentConditionSetUVRepository.updateContingentConditionSetUVWhereClause(conditionSetUVSysSeq, whereClause);
		@SuppressWarnings("unused")
		int ret =  contingentConditionSetRepository.updateContingentConditionSetWhereClause(conditionSetUVSysSeq, whereClause);
		
	}
	
	private void GenerateAndUpdateConditionUVOnlyWhereClause(long conditionSetUVSysSeq) {
		
		String whereClause = ruleEngineExecutorRepository.GenerateContingentWhereClause(conditionSetUVSysSeq);
		
		@SuppressWarnings("unused")
		int retUV =  contingentConditionSetUVRepository.updateContingentConditionSetUVWhereClause(conditionSetUVSysSeq, whereClause);
		
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {

		Optional<ContingentConditionModel> verifiedModel = contingentConditionRepository.findById(sysSeq);

		if (verifiedModel.isPresent()) {
			Long returnedSysSeq = replaceAndUpdateUnverifiedModelWithVerifiedModel(sysSeq, versionNo,
					verifiedModel.get());
			return returnedSysSeq;
		} else {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}

	}

	private Long replaceAndUpdateUnverifiedModelWithVerifiedModel(long sysSeq, int versionNo,
			ContingentConditionModel verifiedModel) {

		Optional<ContingentConditionUVModel> unverifiedModel = contingentConditionUVRepository.findById(sysSeq);

		if (unverifiedModel.isPresent()) {

			unverifiedModel = Optional.of(mapVerifiedModelToUnverifiedModel(verifiedModel));
			
			unverifiedModel = Optional.of(contingentConditionUVRepository.save(unverifiedModel.get()));
			return this.getSysSeq(unverifiedModel.get());

		} else {

			throw new CorrCustomException("generic.ResrNotFound", null);
		}
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {

		Optional<ContingentConditionUVModel> unverifiedModel = contingentConditionUVRepository.findById(sysSeq);
		if (unverifiedModel.isPresent()) {

			unverifiedModel = Optional.of(verifyUnverifiedModel(unverifiedModel.get()));

			ContingentConditionModel verifiedModelForUpdate = mapUnverifiedModelToVerifiedModel(
					unverifiedModel.get());
			Long returnedSysSeq = updateAndVerifyVerifiedModel(verifiedModelForUpdate);

			return returnedSysSeq;
		} else {

			throw new CorrCustomException("generic.ResrNotFound", null);
		}

	}

	private ContingentConditionUVModel verifyUnverifiedModel(ContingentConditionUVModel unverifiedModel) {

		unverifiedModel = contingentConditionUVRepository.save(unverifiedModel);
		return unverifiedModel;

	}

	private Long updateAndVerifyVerifiedModel(ContingentConditionModel verifiedModelForUpdate) {

		verifiedModelForUpdate = contingentConditionRepository.save(verifiedModelForUpdate);
		return this.getSysSeqOfVerifiedModel(verifiedModelForUpdate);
	}
	
}


