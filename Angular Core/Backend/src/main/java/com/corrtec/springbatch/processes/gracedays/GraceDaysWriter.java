package com.corrtec.springbatch.processes.gracedays;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionRepository;

import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.springbatch.BaseItemWriter;

public class GraceDaysWriter  implements BaseItemWriter<DistributionModel> {

	@Autowired
    private DistributionRepository respository;
	
	
	@Override
	public void write(List<? extends DistributionModel> items) throws Exception {
		processAppLogger.info("WRITE ALL TO DATABASE STARTED");
		respository.saveAll(items);
		processAppLogger.info("WRITE ALL TO DATABASE ENDED");
		
	}

}
