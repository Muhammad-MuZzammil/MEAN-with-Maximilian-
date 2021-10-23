package com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule;

import org.springframework.stereotype.Repository;
import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface WorkflowLimitBlockRuleRepository
		extends BaseRepository<WorkflowLimitBlockRuleModel, Long>, CustomizedBaseRepository<WorkflowLimitBlockRuleModel, Long> {

}
