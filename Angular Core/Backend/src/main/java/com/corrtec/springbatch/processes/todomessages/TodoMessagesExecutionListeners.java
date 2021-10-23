package com.corrtec.springbatch.processes.todomessages;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class TodoMessagesExecutionListeners implements JobExecutionListener {

	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");

	@Override
	public void beforeJob(JobExecution jobExecution) {
		processAppLogger.info("TODO-MESSAGES UPDATE JOB HAS STARTED ON " + new Date());
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		processAppLogger.info("TODO-MESSAGES UPDATE JOB COMPLETED ON " + new Date());
		processAppLogger.info("--------------------------------------------------------------------");
		processAppLogger.info("--------------------------------------------------------------------");
	}
}
