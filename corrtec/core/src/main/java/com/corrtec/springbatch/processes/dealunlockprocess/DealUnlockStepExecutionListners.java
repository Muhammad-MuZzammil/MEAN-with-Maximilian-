package com.corrtec.springbatch.processes.dealunlockprocess;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import com.corrtec.core.exception.CorrCustomException;

@Component
public class DealUnlockStepExecutionListners implements StepExecutionListener{
	
	
	
	@Autowired
	private MessageSource messageSource;
	
	private static final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Override
	public void beforeStep(StepExecution stepExecution) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ExitStatus afterStep(StepExecution stepExecution) {
		
		if(stepExecution.getFailureExceptions() != null) {
			List<Throwable> erorList = stepExecution.getFailureExceptions();
			for (Throwable throwable : erorList) {
				if (throwable instanceof CorrCustomException) {
					CorrCustomException e = (CorrCustomException) throwable;
				System.out.println("STEP EXECUTION EROR : " + messageSource.getMessage(e.getCode(),null ,Locale.ENGLISH));
				processAppLogger.error("FROM PROCESS : " + "STEP EXECUTION EROR : " + messageSource.getMessage(e.getCode(),null ,Locale.ENGLISH));
				return ExitStatus.FAILED;
			}
				}
		}
		return ExitStatus.COMPLETED;
	}

}
