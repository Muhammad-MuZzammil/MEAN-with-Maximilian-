package com.corrtec.springbatch.processes.movelogtohistory;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.beans.factory.annotation.Autowired;

public class MoveLogToHistoryExecutionListener implements JobExecutionListener {

//	@Autowired
//	MoveToHistoryService moveToHistoryService;
	
	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Override
	public void beforeJob(JobExecution jobExecution) {
		// try {
		//   		Thread.sleep(20000);
		//   	} catch (InterruptedException e) {
		//   		// TODO Auto-generated catch block
		//   		e.printStackTrace();
		//   	}
		System.out.println("Running Schedule job"+ new Date());
		System.out.println("Running Schedule job"+ new Date());
		processAppLogger.info("MOVE PROCESS LOG TO HISTORY JOB HAS STARTED ON " + new Date());
		//moveToHistoryService.getSysParamsModel();
		
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		
		processAppLogger.info("MOVE PROCESS LOG TO HISTORY JOB HAS COMPLETED ON " + new Date());
		processAppLogger.info("--------------------------------------------------------------------");
		processAppLogger.info("--------------------------------------------------------------------");
	}

}
