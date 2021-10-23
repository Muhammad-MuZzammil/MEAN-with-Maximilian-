package com.corrtec.springbatch.processes.movelogtohistory;

import java.io.File;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.DefaultBatchConfigurer;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import com.corrtec.springbatch.BaseBatchConfigurer;
import org.springframework.context.annotation.Primary;



@Configuration
//@EnableBatchProcessing
public class MoveLogToHistoryConfiguration{
	
	public final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	@Autowired
	private JobBuilderFactory jobBuilderFactory;

	@Autowired
	private StepBuilderFactory stepBuilderFactory;
	
	
//	@Autowired
//	public BaseBatchConfigurer baseBatchConfigurer;
	@Qualifier("mlhReader")
	@Bean
	public MoveLogToHistoryReader moveLogToHistoryReader() {
		return new MoveLogToHistoryReader();
	}

	@Qualifier("mlhWriter")
	@Bean
	public MoveLogToHistoryWriter moveLogToHistoryWriter() {
		return new MoveLogToHistoryWriter();
	}

	@Qualifier("mlhProcessor")
	@Bean
	public MoveLogToHistoryProcessor moveLogToHistoryProcessor() {
		return new MoveLogToHistoryProcessor();
	}

	@Qualifier("mlhJobExecutionListener")
	@Bean
	public MoveLogToHistoryExecutionListener moveLogToHistoryJobExecutionListener() {
		return new MoveLogToHistoryExecutionListener();
	}
	
	@Qualifier("mlhStepExecutionListener")
	@Bean
	public MoveLogToHistoryStepExececutionListener moveLogToHistoryStepExecutionListener() {
		return new MoveLogToHistoryStepExececutionListener();
	}
	
	@Qualifier("movelogtohistorystep")
	@Bean
	//@Primary
	public Step moveLogToHistoryStep(@Qualifier("mlhReader") MoveLogToHistoryReader moveLogToHistoryReader,@Qualifier("mlhWriter")  MoveLogToHistoryWriter moveLogToHistoryWriter,
			@Qualifier("mlhProcessor") MoveLogToHistoryProcessor moveLogToHistoryProcessor,@Qualifier("mlhStepExecutionListener") MoveLogToHistoryStepExececutionListener moveLogToHistoryStepExececutionListener) {

		TaskletStep mlthstep = stepBuilderFactory.get("movelogtohistory").<File, File>chunk(10).reader(moveLogToHistoryReader)
				.processor(moveLogToHistoryProcessor).writer(moveLogToHistoryWriter).listener(moveLogToHistoryStepExececutionListener).build();
		return mlthstep;
	}
	
	
	@Bean("movelogtohistory")
	public Job moveLogToHistoryJob(@Qualifier("movelogtohistorystep") Step moveLogToHistoryStep,@Qualifier("mlhJobExecutionListener") MoveLogToHistoryExecutionListener moveLogToHistoryExecutionListener) {
		Job mlthjob = jobBuilderFactory.get("movelogtohistory").listener(moveLogToHistoryExecutionListener).flow(moveLogToHistoryStep).end().build();
		return mlthjob;
	}
	


}
