package com.corrtec.core.setup.interbankrate;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface InterbankRateRepository extends BaseRepository<InterbankRateModel, Long>, CustomizedBaseRepository<InterbankRateModel, Long>{

}


