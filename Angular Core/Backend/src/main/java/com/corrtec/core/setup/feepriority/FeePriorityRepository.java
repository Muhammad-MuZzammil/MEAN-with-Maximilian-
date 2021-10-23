package com.corrtec.core.setup.feepriority;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


@Repository
public interface FeePriorityRepository  extends BaseRepository<FeePriorityModel, Long>, CustomizedBaseRepository<FeePriorityModel, Long>{

	
	List<FeePriorityModel> findByparentRowSysSeq(long prdctSysSeq);
}
