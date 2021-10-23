package com.corrtec.core.configuration.businessPolicy.limittypeDisplay;

import java.util.List;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;



public interface LimittypeDisplayRepository  extends BaseRepository<LimittypeDisplayModel,Long>,CustomizedBaseRepository<LimittypeDisplayModel, Long>{
	List<LimittypeDisplayModel> findAll();
}


