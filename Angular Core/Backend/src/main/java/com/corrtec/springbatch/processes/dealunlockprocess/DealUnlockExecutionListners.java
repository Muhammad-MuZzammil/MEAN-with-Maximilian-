package com.corrtec.springbatch.processes.dealunlockprocess;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class DealUnlockExecutionListners implements JobExecutionListener{
	
	
	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Override
	public void beforeJob(JobExecution jobExecution) {
		
		processAppLogger.info("DEALUNLOCK JOB HAS STARTED ON " + new Date());
		
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		
		processAppLogger.info("DealUnlock JOB HAS BEEN COMPLETED ON " + new Date());
		processAppLogger.info("--------------------------------------------------------------------");
		processAppLogger.info("--------------------------------------------------------------------");
	}
	

}
