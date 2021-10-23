package com.corrtec.springbatch.processes.paymentreceive;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class PaymentReceiveExecutionListeners  implements JobExecutionListener{

private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");

	
	
	@Override
	public void beforeJob(JobExecution jobExecution) {
		
		processAppLogger.info("PAYMENT RECEIVE JOB HAS STARTED ON " + new Date());
		
	}

	@Override
	public void afterJob(JobExecution jobExecution) {

		processAppLogger.info("PAYMENT RECEIVE JOB COMPLETED ON " + new Date());
		processAppLogger.info("--------------------------------------------------------------------");
		processAppLogger.info("--------------------------------------------------------------------");

		
	}


}
