package com.corrtec.springbatch;

import java.util.Date;
import java.util.Map;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.NoSuchJobException;
import org.springframework.batch.core.launch.NoSuchJobExecutionException;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class springBatchService {
	
	public String getCronExpression() {
		return "*/5 * * * * *";
	}
	
	@Autowired
	ConfigurableApplicationContext appCtx;
	
	@Autowired
	JobLauncher jobLauncher;
	
	@Autowired
	@Qualifier("dealUnlockJob")
	Job dealUnlockJob;
	
	@Autowired
	@Qualifier("cancelJob")
	Job cancelJob;
	
	@Autowired
	@Qualifier("movelogtohistory")
	Job movelogtohistory;
	
	@Autowired
	@Qualifier("gracedays")
	Job gracedays;
	
	
	
	@Autowired
	@Qualifier("bidmaturity")
	Job bidmaturity;
	
	@Autowired
	@Qualifier("paymentreceivejob")
	Job paymentreceive;
	
	@Autowired
	@Qualifier("ccyreval")
	Job ccyreval;
	
	@Autowired
	@Qualifier("lgdUpdateJob")
	Job lgdUpdate;

	@Autowired
	@Qualifier("todoMessagesJob")
	Job todoMessagesJob;
	
	
	private Job getJobObject(int JobConstant) {
		
		switch(JobConstant)
		{
		
			case ConstSysProcess.ConstPaymentReceiveJob:
				return paymentreceive;
				
			case ConstSysProcess.ConstDealCancelJob :
				return cancelJob;
			
			case ConstSysProcess.ConstMoveProcessLogToHistoryJob:
				return movelogtohistory;
			
			case ConstSysProcess.ConstGraceDaysJob:
				return gracedays;
			
			case ConstSysProcess.ConstDealUnLockJob:
				return dealUnlockJob;
				
			case ConstSysProcess.ConstCurrencyRevalJob:
				return ccyreval;
				
			case ConstSysProcess.ConstBidMatureJob:
				return bidmaturity;
			
			case ConstSysProcess.ConstLgdUpdateJob:
				return lgdUpdate;
				
			case ConstSysProcess.ConstTodoMessagesJob:
				return todoMessagesJob;
				
			default:
				return dealUnlockJob;
				
		}
		
	}
	
	public void executeJob(int JobConstant) {
		try {
			
			jobLauncher.run(getJobObject(JobConstant),  new JobParametersBuilder().addLong("time", new Date().getTime()).toJobParameters());
		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
				| JobParametersInvalidException e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
	}

	public void executeJobWithParameters(int JobConstant, JobParametersBuilder params) {
		try {
			
			jobLauncher.run(getJobObject(JobConstant),  params.addLong("time", new Date().getTime()).toJobParameters());
		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
				| JobParametersInvalidException e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
	}
	
	
	public void executeCancelJob() {
		try {
			jobLauncher.run(cancelJob,  new JobParametersBuilder().addLong("time", new Date().getTime()).toJobParameters());
		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
				| JobParametersInvalidException e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
	}
	
	public void graceDaysJob() {
		try {
			jobLauncher.run(gracedays, new JobParametersBuilder().addLong("time", new Date().getTime()).toJobParameters());
		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
				| JobParametersInvalidException e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
	}
	
	public boolean resumeWorkflow(long executionId) {
		System.out.println("STARTED RESTART FOR EXECUTION ID :" + executionId);
	    JobOperator jobOperator = (JobOperator) appCtx.getBean("jobOperator");
	    try {
			executionId = jobOperator.restart(executionId);
		} catch (JobInstanceAlreadyCompleteException | NoSuchJobExecutionException | NoSuchJobException
				| JobRestartException | JobParametersInvalidException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	    System.out.println("NEW EXECUTION ID :" + executionId);
	    return true ;
	}

}
