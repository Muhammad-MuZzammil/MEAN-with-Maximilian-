/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.EnmPfConditionType;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetUVModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleRepository;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleService;

/**
 * @author asadsheikh
 *
 */
@Service
public class AutoApprovalConditionSetService extends BaseService<AutoApprovalConditionSetModel> {

	@Autowired
	AutoApprovalConditionSetRepository autoApprovalConditionSetRepository;
	AutoApprovalConditionRepository autoApprovalConditionRepository;
	AutoApprovalConditionMapper autoApprovalConditionMapper;
	AutoApprovalRuleService autoApprovalRuleService;
	
	@Autowired
	AutoApprovalRuleRepository autoApprovalRuleRepository;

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
	public AutoApprovalConditionSetService(AutoApprovalRuleService autoApprovalRuleService,
			AutoApprovalConditionRepository autoApprovalConditionRepository,
			AutoApprovalConditionMapper autoApprovalConditionMapper,
			@Qualifier("setupLogService") ILoggerService logger,
			AutoApprovalConditionSetRepository autoApprovalConditionSetRepository)

	{

		super(autoApprovalConditionSetRepository, logger);

		this.tableID = EnmSysTable.AUTO_APPROVAL; // Setting base class's TableID / ModuleID for audit logging

		this.autoApprovalRuleService = autoApprovalRuleService;
		this.autoApprovalConditionSetRepository = autoApprovalConditionSetRepository;
		this.autoApprovalConditionRepository = autoApprovalConditionRepository;
		this.autoApprovalConditionMapper = autoApprovalConditionMapper;

	}

	@Override
	public long getSysSeq(AutoApprovalConditionSetModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(AutoApprovalConditionSetModel objModel, int s) {

	}

	@Override
	public int getStatus(AutoApprovalConditionSetModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(AutoApprovalConditionSetModel objModel) {

		return 0;
	}

	@Override
	public void setVersionNo(AutoApprovalConditionSetModel objModel, int v) {

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AutoApprovalConditionSetModel update(long id, AutoApprovalConditionSetModel objModel) {
		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(objModel.getAutoApprovalRuleSysSeq());
if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
	
	updateParentStatus(autoApprovalRuleModel.get().getSysSeq(), autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY,
			EnmSysStatus.Modified);
}
		secondaryTaskID = EnmSysTask.Modify_Rule_Condition; //Secondary task for logging.
		return super.update(id, objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AutoApprovalConditionSetModel add(AutoApprovalConditionSetModel objModel) {
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;
		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(objModel.getAutoApprovalRuleSysSeq());
		if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
			
			updateParentStatus(autoApprovalRuleModel.get().getSysSeq(), autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY,
					EnmSysStatus.Modified);
		}
		return super.add(objModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {

		secondaryTaskID = EnmSysTask.DELETE_RULE_CONDITION;

		AutoApprovalConditionSetModel autoApprovalConditionSetUVModel = autoApprovalConditionSetRepository
				.findById(pvlsysSeq).get();
		long autoApprovalSysSeq = autoApprovalConditionSetUVModel.getAutoApprovalRuleSysSeq();

		// IMPORTANT NOTE:The specific call
		// autoApprovalConditionSetUVRepository.delete() might NOT be needed at all
		// because, the super.delete() handles authorization and logging as well, and is
		// used all across
		// the system, including the cblimit and ctrylimit as well.

		super.delete(pvlsysSeq, pviversionNo + 1);
		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(autoApprovalConditionSetUVModel.getAutoApprovalRuleSysSeq());
		if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
			
			updateParentStatus(autoApprovalRuleModel.get().getSysSeq(), autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY,
					EnmSysStatus.Modified);
		}
		// After deleting a Condition Set, the WHERE Clause Description of the parent
		// record must also be updated.
		updateAutoApprovalConditionDescription(autoApprovalSysSeq);
	}

	/**
	 * This method updates the overall condition and condition description of a
	 * portfolio limit record. It does so by fetching the already stored
	 * (individual) condition and condition description from the repository.
	 * 
	 * @param autoApprovalSysSeq The portfolio limit record to be updated.
	 * @author Asad Sheikh
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void updateAutoApprovalConditionDescription(long autoApprovalSysSeq) {

		AutoApprovalRuleModel autoApprovalRuleUVModel = autoApprovalRuleService.getDetail(autoApprovalSysSeq);
		List<AutoApprovalConditionSetModel> autoApprovalConditionSetModels = autoApprovalConditionSetRepository
				.findAllByAutoApprovalRuleSysSeq(autoApprovalSysSeq);

		String AutoApprovalDescr = "";
		int i = 0;
		for (AutoApprovalConditionSetModel condSet : autoApprovalConditionSetModels) {
			// For first condition set, append an empty string; Otherwise use the next
			// Condition Set's description.
			AutoApprovalDescr = AutoApprovalDescr
					+ ((i == 0) ? "" : " " + autoApprovalRuleUVModel.getConditionSetOperator() + " ")
					+ condSet.getCondDescr();
			i++;
		}

		AutoApprovalDescr = ((AutoApprovalDescr == "") ? "" : " ( " + AutoApprovalDescr + " ) ");
		autoApprovalRuleUVModel.setWhereClauseDescr(AutoApprovalDescr);

		autoApprovalRuleService.update(autoApprovalSysSeq, autoApprovalRuleUVModel);

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<AutoApprovalConditionSetModel> getGrid(Long sysSeq) {

		List<AutoApprovalConditionSetModel> modelObjects = autoApprovalConditionSetRepository
				.findAllByAutoApprovalRuleSysSeq(sysSeq);
		return modelObjects;
	}
	
	public AutoApprovalConditionSetModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		AutoApprovalConditionSetModel tretModel = null;
		AutoApprovalRuleModel tmodelObject = autoApprovalRuleRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = autoApprovalRuleRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
	


}
