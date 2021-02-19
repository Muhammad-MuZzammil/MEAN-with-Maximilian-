package com.corrtec.springbatch.processes.dealunlockprocess;

import java.util.Iterator;
import java.util.List;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.corrrisk.common.deallock.DealLockService;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.springbatch.BaseItemReader;

@Component
public class DealUnlockReader implements BaseItemReader<Integer>{
	
	
	@Autowired
	private DealLockService dealLockService;
	
	private Integer i_dealCount;
	
	
	@BeforeStep
	public void before(StepExecution stepExecution)
	{
		processAppLogger.info("Fetch Lock Deals.");
		i_dealCount = dealLockService.getDealLockCountForProcess();
		
		processAppLogger.info("Deal count(s) " + i_dealCount +" found for unlock.");
		
	}
	
	@Override
    public Integer read() {
		
		if (i_dealCount == 0)
			return null;
      
   	   i_dealCount = 0;
   	   return i_dealCount;
    }
	
	

}
