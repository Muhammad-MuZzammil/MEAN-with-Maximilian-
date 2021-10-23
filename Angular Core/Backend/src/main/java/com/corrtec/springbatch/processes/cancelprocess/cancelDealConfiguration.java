package com.corrtec.springbatch.processes.cancelprocess;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Bean;
import com.corrtec.springbatch.DealProcessDto;
@Configuration
public class cancelDealConfiguration  {
	
	@Autowired
	private JobBuilderFactory cancelDealjobBuilderFactory;
	@Autowired
	private StepBuilderFactory cancelDealstepBuilderFactory;
	
//	@Autowired
//	private CancelDealReader cancelDealReader;
//	
	@Qualifier("cnReader")
	@Bean
	public CancelDealReader cnReader() {
		return new CancelDealReader();
	}
	@Qualifier("cdwriter")
	@Bean
	public CancelDealWriter cdwriter() {
		return new CancelDealWriter();
	}
	@Qualifier("cdProcessor")
	@Bean
	public CancelDealProcessor cdProcessor() {
		return new CancelDealProcessor();
	}
	@Qualifier("cdJobExecutionListener")
	@Bean
	public CancelExecutionListeners cdJobExecutionListener() {
		return new CancelExecutionListeners();
	}
	
	@Qualifier("cdStepExecutionListener")
	@Bean
	public CancelStepExecutionListeners cdStepExecutionListener() {
		return new CancelStepExecutionListeners();
	}
	
	@Qualifier("canceldealstep")
	@Bean
	//@Primary
	public Step cancelDealstep(@Qualifier("cnReader") CancelDealReader cdReader,@Qualifier("cdwriter")  CancelDealWriter cdWriter,@Qualifier("cdProcessor")  CancelDealProcessor cdProcessor,@Qualifier("cdStepExecutionListener")  CancelStepExecutionListeners cdStepExecutionListener) {
		TaskletStep cdStep = cancelDealstepBuilderFactory.get("cancelJobstep").<DealProcessDto, DealProcessDto>chunk(1).reader(cdReader)
				.processor(cdProcessor).writer(cdWriter).listener(cdStepExecutionListener).build();
		return cdStep;
	}
	
	@Bean("cancelJob")
	public Job cancelDealjob(@Qualifier("canceldealstep") Step bidmaturitystep,@Qualifier("cdJobExecutionListener") CancelExecutionListeners cdJobExecutionListener) {
		Job cdJob = cancelDealjobBuilderFactory.get("cancelJob").listener(cdJobExecutionListener).flow(bidmaturitystep).end().build();
		return cdJob;
	}
	
}