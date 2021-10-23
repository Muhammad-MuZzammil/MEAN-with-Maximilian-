package com.corrtec.springbatch.processes.paymentreceive;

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
import org.springframework.stereotype.Component;

import com.corrtec.springbatch.DealProcessDto;

@Configuration
//@Component("PaymentReceive")
public class PaymentReceiveConfiguration {

	@Autowired
	private JobBuilderFactory jobBuilderFactory;

	@Autowired
	private StepBuilderFactory stepBuilderFactory;
	
	@Qualifier("paymentReceiveRead")
	@Bean
	public PaymentReceiveReader paymentReceiveRead() {
		return new PaymentReceiveReader();
	}
	
	@Qualifier("paymentReceiveProcessor")
	@Bean 
	public PaymentReceiveProcessor paymentReceiveProcessor() {
		return new PaymentReceiveProcessor();
	}
	
	@Qualifier("paymentReceiveWrite")
	@Bean 
	public PaymentReceiveWriter paymentReceiveWrite() {
		return new PaymentReceiveWriter();
	}
	
	
	@Qualifier("prJobExecutionListener")
	@Bean
	public PaymentReceiveExecutionListeners paymentReceiveJobExecutionListener() {
		return new PaymentReceiveExecutionListeners();
	}
	
	@Qualifier("prStepExecutionListener")
	@Bean
	public PaymentReceiveStepExecutionListeners paymentReceiveStepExecutionListener() {
		return new PaymentReceiveStepExecutionListeners();
	}
	
	@Qualifier("paymentreceivestep")
	@Bean
	//@Primary
	public Step paymentReceiveStep(@Qualifier("paymentReceiveRead") PaymentReceiveReader prReader,@Qualifier("paymentReceiveWrite") PaymentReceiveWriter prWriter,@Qualifier("paymentReceiveProcessor") PaymentReceiveProcessor prProcessor,
			@Qualifier("prStepExecutionListener") PaymentReceiveStepExecutionListeners prStepExecutionListener) {

		TaskletStep paymentReceivestep = stepBuilderFactory.get("paymentreceivestep").<DealProcessDto, DealProcessDto>chunk(1).reader(prReader)
				.processor(prProcessor).writer(prWriter).listener(prStepExecutionListener).build();
		return paymentReceivestep;
	}
	
	@Bean("paymentreceivejob")
	public Job paymentReceiveJob(@Qualifier("paymentreceivestep") Step paymentReceiveStep,@Qualifier("prJobExecutionListener")  PaymentReceiveExecutionListeners prJobExecutionListener) {
		Job paymentReceiveJob = jobBuilderFactory.get("paymentreceivejob").listener(prJobExecutionListener).flow(paymentReceiveStep).end().build();
		return paymentReceiveJob;
	}
	
	
	//@Bean("paymentreceivestep")
	
	
	
	
	
	
	

	
	
}
