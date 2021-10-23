package com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule;

import java.util.List;

import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineRepository;

@Service
public class WfLimitCheckRuleService extends BaseService<WfLimitCheckRuleModel> {

	
	WfLimitCheckRuleRepository wfLimitCheckRuleRepository;
	AutoApprovalRoutineRepository autoAppRoutineRepository;
	
	public WfLimitCheckRuleService(WfLimitCheckRuleRepository wfLimitCheckRuleRepository,
			AutoApprovalRoutineRepository autoAppRoutineRepo) {
		
		super(wfLimitCheckRuleRepository);
		
		tableID = EnmSysTable.NONE;
		
		this.wfLimitCheckRuleRepository = wfLimitCheckRuleRepository;
		this.autoAppRoutineRepository = autoAppRoutineRepo;
	
		
	}
		
	
	@Override
	public long getSysSeq(WfLimitCheckRuleModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(WfLimitCheckRuleModel objModel) {return -1;}
	@Override
	public void setVersionNo(WfLimitCheckRuleModel objModel, int version) {}
	@Override
	public void setStatus(WfLimitCheckRuleModel objModel, int status) {}
	@Override
	public  int getStatus(WfLimitCheckRuleModel objModel)	{return -1;	};
	
	public List<WfLimitCheckRuleModel> findLimitCheckRules(Long dealActionSysSeq) {
		return wfLimitCheckRuleRepository.findLimitCheckRules(dealActionSysSeq);
	}

}
