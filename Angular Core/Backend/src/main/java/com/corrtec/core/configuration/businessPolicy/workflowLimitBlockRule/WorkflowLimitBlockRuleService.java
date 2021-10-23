package com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;

@Service
public class WorkflowLimitBlockRuleService extends BaseService<WorkflowLimitBlockRuleModel>{

	WorkflowLimitBlockRuleRepository workFlowDealLimitBlockRuleRepository;
	@Autowired
	public WorkflowLimitBlockRuleService(WorkflowLimitBlockRuleRepository workFlowDealLimitBlockRuleRepository) {
		super(workFlowDealLimitBlockRuleRepository);
//		tableID = EnmSysTable.WF_DL_LMT_BLK_RULE;
		tableID = EnmSysTable.NONE;
		this.workFlowDealLimitBlockRuleRepository = workFlowDealLimitBlockRuleRepository;
	}

	@Override
	public long getSysSeq(WorkflowLimitBlockRuleModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setStatus(WorkflowLimitBlockRuleModel objModel, int s) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getStatus(WorkflowLimitBlockRuleModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getVersionNo(WorkflowLimitBlockRuleModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVersionNo(WorkflowLimitBlockRuleModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}

}
