package com.corrtec.springbatch.processes.gracedays;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class GraceDaysExecutionListeners implements JobExecutionListener {

	private static final Logger processAppLogger = LoggerFactory.getLogger("ProcessLog");
	
	@Override
	public void beforeJob(JobExecution jobExecution) {
		System.out.println("STARTING THE JOB");
		processAppLogger.info("CANCEL DEALS JOB HAS STARTED ON " + new Date());
		
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		System.out.println("THE JOB HAS ENDED");
		processAppLogger.info("CANCEL DEALS JOB ENDED ON " + new Date());
		
	}

}

