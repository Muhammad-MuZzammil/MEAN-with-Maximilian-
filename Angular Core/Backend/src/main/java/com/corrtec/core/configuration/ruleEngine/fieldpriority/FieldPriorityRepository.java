package com.corrtec.core.configuration.ruleEngine.fieldpriority;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.ruleEngine.fieldpriority.FieldPriorityModel;

@Repository
public interface  FieldPriorityRepository extends BaseRepository<FieldPriorityModel,Long>,CustomizedBaseRepository<FieldPriorityModel, Long>{

}
