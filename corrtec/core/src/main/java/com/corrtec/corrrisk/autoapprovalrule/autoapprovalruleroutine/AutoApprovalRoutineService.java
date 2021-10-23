/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition.AutoApprovalConditionModel;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition.AutoApprovalConditionRepository;

/**
 * @author asadsheikh
 *
 */

@Service
public class AutoApprovalRoutineService extends BaseService<AutoApprovalRoutineModel> {

	@Autowired
	private AutoApprovalRoutineRepository autoApprovalRoutineRepository;

	@Autowired
	public AutoApprovalRoutineService(AutoApprovalRoutineRepository autoAppRoutineRepository,
			@Qualifier("setupLogService") ILoggerService logger)

	{

		super(autoAppRoutineRepository, logger);

		this.tableID = EnmSysTable.AUTO_APPROVAL; // Setting base class's TableID / ModuleID for audit logging
		this.autoApprovalRoutineRepository = autoAppRoutineRepository;

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AutoApprovalRoutineModel add(AutoApprovalRoutineModel modelObj) {
		
		secondaryTaskID = EnmSysTask.ADD_ROUTINE;
		AutoApprovalRoutineModel autoApprovalRoutineModel = super.add(modelObj);

		return autoApprovalRoutineModel;

	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Iterable<AutoApprovalRoutineModel> addMultipleRoutines(Iterable<AutoApprovalRoutineModel> modelObj,
			long autoApprovalRuleSysSeq) {
		
		secondaryTaskID = EnmSysTask.ADD_ROUTINE;
		
		//First deleting all existing routine associations
		autoApprovalRoutineRepository.deleteByAutoApprovalRuleSysSeq(autoApprovalRuleSysSeq);
		
		//Adding all model objects at once (all routines to be added once)
		Iterable<AutoApprovalRoutineModel> retObjModels = autoApprovalRoutineRepository.saveAll(modelObj);

		return retObjModels;

	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlRoutinesysSeq, int pviversionNo) {
		
		secondaryTaskID = EnmSysTask.DELETE_ROUTINE;

		
		super.delete(pvlRoutinesysSeq, pviversionNo);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<AutoApprovalRoutineModel> getGrid(Long sysSeq) {

		List<AutoApprovalRoutineModel> modelObjects = autoApprovalRoutineRepository.findAllByAutoApprovalRuleSysSeq(sysSeq);
		
		return modelObjects;
	}
	
	@Override
	public long getSysSeq(AutoApprovalRoutineModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(AutoApprovalRoutineModel objModel, int s) {

	}

	@Override
	public int getStatus(AutoApprovalRoutineModel objModel) {

		return 0;
	}

	@Override
	public int getVersionNo(AutoApprovalRoutineModel objModel) {

		return 0;
	}

	@Override
	public void setVersionNo(AutoApprovalRoutineModel objModel, int v) {

	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteByAutoApprovalRuleIdAndRoutineId(long id, long routineId) {
		
		autoApprovalRoutineRepository.deleteByAutoApprovalRuleSysSeqAndWfLimitCheckRoutineSysSeq(id,routineId);
		
	}

}
