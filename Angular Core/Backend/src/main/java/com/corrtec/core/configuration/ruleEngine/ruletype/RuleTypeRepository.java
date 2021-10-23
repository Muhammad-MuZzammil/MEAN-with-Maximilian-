package com.corrtec.core.configuration.ruleEngine.ruletype;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


@Repository
public interface RuleTypeRepository extends BaseRepository<RuleTypeModel,Long>,CustomizedBaseRepository<RuleTypeModel, Long>{

}




