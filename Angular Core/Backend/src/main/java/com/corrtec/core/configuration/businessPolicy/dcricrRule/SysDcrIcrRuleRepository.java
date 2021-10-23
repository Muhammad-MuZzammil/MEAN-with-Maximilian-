package com.corrtec.core.configuration.businessPolicy.dcricrRule;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface SysDcrIcrRuleRepository extends BaseRepository<SysDcrIcrRuleModel,Long>,CustomizedBaseRepository<SysDcrIcrRuleModel, Long>{

	List<SysDcrIcrRuleModel> findAll();
}




