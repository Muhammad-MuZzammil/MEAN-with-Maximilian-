package com.corrtec.springbatch.processes.gracedays;

import java.util.Iterator;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.springbatch.BaseItemReader;

public class GraceDaysReader implements BaseItemReader<DistributionModel> {
	
	
	
	@Autowired
	private DistributionRepository distRepository;
	private Iterator<DistributionModel> transactionIterator;
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
		processAppLogger.info("FETCH ALL TRANSACTION STARTED");
		transactionIterator = distRepository.findAll().iterator();
		processAppLogger.info("FETCH ALL TRANSACTION ENDED");
    }
	
	@Override
    public DistributionModel read() {
        if (transactionIterator != null && transactionIterator.hasNext()) {
        	processAppLogger.info("FETCHED NEXT TRANSACTION FROM ITERATOR");
            return transactionIterator.next();
        } else {
            return null;
        }
    }
	
	

}
