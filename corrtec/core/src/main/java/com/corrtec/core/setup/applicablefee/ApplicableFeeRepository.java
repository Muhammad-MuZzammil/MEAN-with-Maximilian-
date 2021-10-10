package com.corrtec.core.setup.applicablefee;

import java.util.List;

//import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


@Repository
public interface ApplicableFeeRepository  extends BaseRepository<ApplicableFeeModel, Long>, CustomizedBaseRepository<ApplicableFeeModel, Long> {

	List<ApplicableFeeModel> findByrecSysSeq(long prdctSysSeq);
	
}
