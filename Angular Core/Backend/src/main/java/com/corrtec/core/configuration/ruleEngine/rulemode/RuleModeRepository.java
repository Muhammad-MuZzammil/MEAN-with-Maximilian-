package com.corrtec.core.configuration.ruleEngine.rulemode;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface RuleModeRepository extends BaseRepository<RuleModeModel,Long>,CustomizedBaseRepository<RuleModeModel, Long>{

}
