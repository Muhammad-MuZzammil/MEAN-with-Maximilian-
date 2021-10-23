package com.corrtec.core.configuration.workflow.excesscheck.limitcheckruleexception;

import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;

@Service
public class WfLimitCheckRuleExceptionService extends BaseService<WfLimitCheckRuleExceptionModel> {

	
	WfLimitCheckRuleExceptionRepository wfLimitCheckRuleExceptionRepository;
	
	public WfLimitCheckRuleExceptionService(WfLimitCheckRuleExceptionRepository wfLimitCheckRuleExceptionRepository) {
		super(wfLimitCheckRuleExceptionRepository);
		tableID = EnmSysTable.NONE;
		this.wfLimitCheckRuleExceptionRepository = wfLimitCheckRuleExceptionRepository;
		
	}
	
	
	
	@Override
	public long getSysSeq(WfLimitCheckRuleExceptionModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(WfLimitCheckRuleExceptionModel objModel) {return -1;}
	@Override
	public void setVersionNo(WfLimitCheckRuleExceptionModel objModel, int version) {}
	@Override
	public void setStatus(WfLimitCheckRuleExceptionModel objModel, int status) {}
	@Override
	public  int getStatus(WfLimitCheckRuleExceptionModel objModel)	{return -1;	};

}
