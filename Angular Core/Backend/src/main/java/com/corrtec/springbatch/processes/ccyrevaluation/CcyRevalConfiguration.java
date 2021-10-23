package com.corrtec.springbatch.processes.ccyrevaluation;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.springbatch.DealProcessDto;
import com.corrtec.springbatch.processes.cancelprocess.CancelDealProcessor;
import com.corrtec.springbatch.processes.cancelprocess.CancelDealReader;
import com.corrtec.springbatch.processes.cancelprocess.CancelDealWriter;
import com.corrtec.springbatch.processes.cancelprocess.CancelStepExecutionListeners;

@Configuration
public class CcyRevalConfiguration {
	
	@Autowired
	private JobBuilderFactory ccyRevalJobBuilderFactory;
	
	@Autowired
	private StepBuilderFactory ccyRevalStepBuilderFactory;
	
	@Qualifier("ccyRevalReader")
	@Bean
	public CcyRevalReader ccyRevalReader() {
		return new CcyRevalReader();
	}
	
	@Qualifier("ccyRevalWriter")
	@Bean
	public CcyRevalWriter ccyRevalWriter() {
		return new CcyRevalWriter();
	}
	
	@Qualifier("ccyRevalProcessor")
	@Bean
	public CcyRevalProcessor ccyRevalProcessor() {
		return new CcyRevalProcessor();
	}

	@Qualifier("ccyRevalExecutionListeners")
	@Bean
	public CcyRevalExecutionListeners ccyRevalExecutionListeners() {
		return new CcyRevalExecutionListeners();
	}
	
	@Qualifier("ccyRevalStepExecutionListeners")
	@Bean
	public CcyRevalStepExecutionListeners ccyRevalStepExecutionListeners() {
		return new CcyRevalStepExecutionListeners();
	}
	
	//@Primary
	@Qualifier("ccyrevalstep")
	@Bean
	public Step ccyRevalStep(@Qualifier("ccyRevalReader") CcyRevalReader ccyRevalReader,@Qualifier("ccyRevalWriter") CcyRevalWriter ccyRevalWriter,
			@Qualifier("ccyRevalProcessor") CcyRevalProcessor ccyRevalProcessor,@Qualifier("ccyRevalStepExecutionListeners") CcyRevalStepExecutionListeners ccyRevalStepExecutionListeners) {
		TaskletStep ccyRevalStep =  ccyRevalStepBuilderFactory.get("ccyrevalstep").<CurrencyModel, CurrencyModel>chunk(1).reader(ccyRevalReader)
			.processor(ccyRevalProcessor).writer(ccyRevalWriter).listener(ccyRevalStepExecutionListeners).build();
			return ccyRevalStep;
		}
	
	
	@Bean("ccyreval")
	public Job ccyRevalJob(@Qualifier("ccyrevalstep") Step step,@Qualifier("ccyRevalExecutionListeners") CcyRevalExecutionListeners ccyExecutionListeners) {
		Job ccyRevalJob = ccyRevalJobBuilderFactory.get("ccyreval").listener(ccyExecutionListeners).flow(step).end().build();
		return ccyRevalJob;
	}
	
	
	
}
