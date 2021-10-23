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
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionUVModel;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleRepository;

@Service
public class AutoApprovalConditionService extends BaseService<AutoApprovalConditionModel> {
	@Autowired
	AutoApprovalRuleRepository autoApprovalRuleRepository;
//@Autowired
//AutoApprovalConditionSetRepository autoApprovalConditionSetRepository;
	@Autowired

	AutoApprovalConditionSetRepository autoApprovalConditionSetRepository;
	AutoApprovalConditionRepository autoApprovalConditionRepository;
	AutoApprovalConditionMapper autoApprovalConditionMapper;

	AutoApprovalConditionSetService autoApprovalConditionSetService;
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
	public AutoApprovalConditionService(AutoApprovalConditionRepository autoApprovalConditionRepository,
			AutoApprovalConditionMapper autoApprovalConditionMapper,
			@Qualifier("setupLogService") ILoggerService logger,
			AutoApprovalConditionSetService autoApprovalConditionSetService,
			AutoApprovalConditionSetRepository autoApprovalConditionSetRepository,
			AutoApprovalRuleRepository autoApprovalRuleRepository)

	{

		super(autoApprovalConditionRepository, logger);

		this.tableID = EnmSysTable.AUTO_APPROVAL; // Setting base class's TableID / ModuleID for audit logging
		this.autoApprovalConditionRepository = autoApprovalConditionRepository;
		this.autoApprovalConditionSetRepository = autoApprovalConditionSetRepository;
		this.autoApprovalConditionMapper = autoApprovalConditionMapper;
		this.autoApprovalConditionSetService = autoApprovalConditionSetService;
		this.autoApprovalRuleRepository =autoApprovalRuleRepository;
	}

	@Override
	public long getSysSeq(AutoApprovalConditionModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(AutoApprovalConditionModel objModel, int s) {

	}

	@Override
	public int getStatus(AutoApprovalConditionModel objModel) {
		return 0;
	}

	@Override
	public int getVersionNo(AutoApprovalConditionModel objModel) {
		return 0;
	}

	@Override
	public void setVersionNo(AutoApprovalConditionModel objModel, int v) {

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AutoApprovalConditionModel add(AutoApprovalConditionModel objModel) {
		
		secondaryTaskID = EnmSysTask.ADD_RULE_CONDITION;

		objModel.setCondDescription(getConditionDescr(objModel));
		Optional<AutoApprovalConditionSetModel> autoApprovalConditionSetModel = autoApprovalConditionSetRepository.findById(objModel.getCondSetSysSeq());
		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(autoApprovalConditionSetModel.get().getAutoApprovalRuleSysSeq());
		if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(autoApprovalRuleModel.get().getSysSeq(), autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		AutoApprovalConditionModel autoApprovalConditionModel = super.add(objModel);
		long condSetSysSeq = 0;
		condSetSysSeq = objModel.getCondSetSysSeq();

		updateConditionDescription(condSetSysSeq);

		return autoApprovalConditionModel;

	}

	/**
	 * This method updates the overall condition set description of a Condition Set
	 * record. It does so by fetching the already stored (individual) condition
	 * description from the repository. It also invoke another method to update the
	 * overall Porfolio limit's where clause description.
	 * 
	 * @param condSetSysSeq The condition set to be updated.
	 * @author Asad Sheikh
	 * @see AutoApprovalConditionService#updateAutoApprovalConditionDescription(long)
	 */
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)
	public void updateConditionDescription(long condSetSysSeq) {

		
	  AutoApprovalConditionSetModel autoApprovalConditionSetModel = autoApprovalConditionSetService.getDetail(condSetSysSeq);
	  
	  List<AutoApprovalConditionModel> autoApprovalConditionModels = getGrid(condSetSysSeq);
	  
	  String CondSetDescr="";
	  
	  int i=0;
	  for(AutoApprovalConditionModel cond : autoApprovalConditionModels) {
		//if(!(cond.getCondDescription()==null || cond.getCondDescription()=="")) {
			CondSetDescr = CondSetDescr + ((i==0) ? "" : " " + autoApprovalConditionSetModel.getCondOperator() + " ") +  cond.getCondDescription();
			i++;
		//}
	  }
	
	  CondSetDescr =   ((CondSetDescr=="") ? "" : " ( " + CondSetDescr + " ) ");
	  CondSetDescr =   ((CondSetDescr=="") ? "" : (autoApprovalConditionSetModel.getIsExclusive() == 1 ) ? " NOT " + CondSetDescr : CondSetDescr  );
	
	  autoApprovalConditionSetModel.setCondDescr(CondSetDescr);
	
	  //Update the condition set's Where clause description
	  autoApprovalConditionSetService.update(autoApprovalConditionSetModel.getSysSeq(), autoApprovalConditionSetModel);
	  
	  // Updates the parent Auto Approval / STP record's where clause description
	  autoApprovalConditionSetService.updateAutoApprovalConditionDescription(autoApprovalConditionSetModel.getAutoApprovalRuleSysSeq());
		 
	}

	private String getConditionDescr(AutoApprovalConditionModel model) {

		//////////////////////////////////////////////////////////////////////////////
		//////////////// MAKING CONDITION DESCRIPTION/////////////////////////////////
		//////////////////////////////////////////////////////////////////////////////
		String sCondDescr = "";

		// // // // FIELD VS FIELD // // // //
		if (model.getCondType() == EnmAutoAppRuleConditionType.FIELDVSFIELD.getConditionType()) {
			sCondDescr = model.getLeftFieldCaption() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "")
					+ conditionOperator.get(model.getCompareOperator()) + " " + model.getRightFieldCaption();

		}
		// // // // FIELD VS VALUE // // // //
		else if (model.getCondType() == EnmAutoAppRuleConditionType.FIELDVSVALUE.getConditionType()) {
			sCondDescr = model.getLeftFieldCaption() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "")
					+ conditionOperator.get(model.getCompareOperator()) + " " + model.getCompareValueDescription();
		}
		// // // // DIFF. BETWEEN // // // //
		else if (model.getCondType() == EnmAutoAppRuleConditionType.DIFFBETWEEN.getConditionType()) {
			sCondDescr = model.getLeftFieldCaption() + " Diff. " + model.getRightFieldCaption() + " "
					+ model.getCompareValueDescription() + " " + ((model.getIsExclusive() == 1) ? " NOT " : "")
					+ conditionOperator.get(model.getCompareOperator()) + " " + model.getCompareValueForDiff();
		}

		return sCondDescr;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		
		secondaryTaskID = EnmSysTask.DELETE_RULE_CONDITION;

		long condSetSysSeq = 0;
		AutoApprovalConditionModel autoApprovalConditionModel = super.getDetail(pvlsysSeq);
		condSetSysSeq = autoApprovalConditionModel.getCondSetSysSeq();

		//Optional<AutoApprovalConditionModel> autoApprovalConditionModel2 = autoApprovalConditionRepository
		//		.findById(pvlsysSeq);

		Optional<AutoApprovalConditionSetModel> autoApprovalConditionSetModel = autoApprovalConditionSetRepository.findById(autoApprovalConditionModel.getCondSetSysSeq());
		Optional<AutoApprovalRuleModel> autoApprovalRuleModel = autoApprovalRuleRepository.findById(autoApprovalConditionSetModel.get().getAutoApprovalRuleSysSeq());
		if(autoApprovalRuleModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(autoApprovalRuleModel.get().getSysSeq(), autoApprovalRuleModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		super.delete(pvlsysSeq, pviversionNo);

		updateConditionDescription(condSetSysSeq);
		
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<AutoApprovalConditionModel> getGrid(Long sysSeq) {

		List<AutoApprovalConditionModel> modelObjects = autoApprovalConditionRepository
			.findAllByCondSetSysSeq(sysSeq);
		
		return modelObjects;
	}
	
	public AutoApprovalConditionModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		AutoApprovalConditionModel tretModel = null;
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