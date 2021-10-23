package com.corrtec.springbatch.processes.lgd;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.corrtec.springbatch.DealProcessDto;

@Configuration
public class LgdConfiguration {

	@Autowired
	private JobBuilderFactory jobBuilderFactory;

	@Autowired
	private StepBuilderFactory stepBuilderFactory;
	
	@Qualifier("lgdReader")
	@Bean
	public LgdReader lgdRead() {
		return new LgdReader();
	}
	
	@Qualifier("lgdProcessor")
	@Bean 
	public LgdProcessor lgdProcessor() {
		return new LgdProcessor();
	}
	
	@Qualifier("lgdWriter")
	@Bean 
	public LgdWriter lgdWrite() {
		return new LgdWriter();
	}
	
	
	@Qualifier("lgdJobExecutionListener")
	@Bean
	public LgdExecutionListeners lgdJobExecutionListener() {
		return new LgdExecutionListeners();
	}
	
	@Qualifier("lgdStepExecutionListener")
	@Bean
	public LgdStepExecutionListeners lgdStepExecutionListener() {
		return new LgdStepExecutionListeners();
	}
	
	@Qualifier("lgdStep")
	@Bean
	//@Primary
	public Step lgdStep(@Qualifier("lgdReader") LgdReader lgdReader,@Qualifier("lgdWriter") LgdWriter lgdWriter,@Qualifier("lgdProcessor") LgdProcessor lgdProcessor,
			@Qualifier("lgdStepExecutionListener") LgdStepExecutionListeners lgdStepExecutionListener) {

		TaskletStep lgdStep = stepBuilderFactory.get("lgdStep").<DealProcessDto, DealProcessDto>chunk(1).reader(lgdReader)
				.processor(lgdProcessor).writer(lgdWriter).listener(lgdStepExecutionListener).build();
		return lgdStep;
	}
	
	@Bean("lgdUpdateJob")
	public Job lgdJob(@Qualifier("lgdStep") Step lgdStep,@Qualifier("lgdJobExecutionListener")  LgdExecutionListeners lgdJobExecutionListener) {
		Job lgdJob = jobBuilderFactory.get("lgdJob").listener(lgdJobExecutionListener).flow(lgdStep).end().build();
		return lgdJob;
	}
	
}
