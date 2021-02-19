package com.corrtec.springbatch.processes.lgd;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class LgdExecutionListeners implements JobExecutionListener {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");

	@Override
	public void beforeJob(JobExecution jobExecution) {
		processAppLogger.info("LGD UPDATE JOB HAS STARTED ON " + new Date());
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		processAppLogger.info("LGD UPDATE JOB COMPLETED ON " + new Date());
		processAppLogger.info("--------------------------------------------------------------------");
		processAppLogger.info("--------------------------------------------------------------------");
	}
}
