package com.corrtec.springbatch.processes.todomessages;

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
public class TodoMessagesConfiguration {

	@Autowired
	private JobBuilderFactory jobBuilderFactory;

	@Autowired
	private StepBuilderFactory stepBuilderFactory;
	
	@Qualifier("todoMessagesReader")
	@Bean
	public TodoMessagesReader todoMessagesRead() {
		return new TodoMessagesReader();
	}
	
	@Qualifier("todoMessagesProcessor")
	@Bean 
	public TodoMessagesProcessor todoMessagesProcessor() {
		return new TodoMessagesProcessor();
	}
	
	@Qualifier("todoMessagesWriter")
	@Bean 
	public TodoMessagesWriter todoMessagesWrite() {
		return new TodoMessagesWriter();
	}
	
	
	@Qualifier("todoMessagesJobExecutionListener")
	@Bean
	public TodoMessagesExecutionListeners todoMessagesJobExecutionListener() {
		return new TodoMessagesExecutionListeners();
	}
	
	@Qualifier("todoMessagesStepExecutionListener")
	@Bean
	public TodoMessagesStepExecutionListeners todoMessagesStepExecutionListener() {
		return new TodoMessagesStepExecutionListeners();
	}
	
	@Qualifier("todoMessagesStep")
	@Bean
	//@Primary
	public Step todoMessagesStep(@Qualifier("todoMessagesReader") TodoMessagesReader todoMessagesReader,@Qualifier("todoMessagesWriter") TodoMessagesWriter todoMessagesWriter,@Qualifier("todoMessagesProcessor") TodoMessagesProcessor todoMessagesProcessor,
			@Qualifier("todoMessagesStepExecutionListener") TodoMessagesStepExecutionListeners todoMessagesStepExecutionListener) {

		TaskletStep todoMessagesStep = stepBuilderFactory.get("todoMessagesStep").<DealProcessDto, DealProcessDto>chunk(1).reader(todoMessagesReader)
				.processor(todoMessagesProcessor).writer(todoMessagesWriter).listener(todoMessagesStepExecutionListener).build();
		return todoMessagesStep;
	}
	
	@Bean("todoMessagesJob")
	public Job todoMessagesJob(@Qualifier("todoMessagesStep") Step todoMessagesStep,@Qualifier("todoMessagesJobExecutionListener")  TodoMessagesExecutionListeners todoMessagesJobExecutionListener) {
		Job todoMessagesJob = jobBuilderFactory.get("todoMessagesJob").listener(todoMessagesJobExecutionListener).flow(todoMessagesStep).end().build();
		return todoMessagesJob;
	}
	
}
