package com.corrtec.core.configuration.businessPolicy.limitBlockingRule;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


@Repository
public interface SysLimitBlockingRuleRepository extends BaseRepository<SysLimitBlockingRuleModel,Long>,CustomizedBaseRepository<SysLimitBlockingRuleModel, Long>{
	
	List<SysLimitBlockingRuleModel> findAll();
}


