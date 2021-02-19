package com.corrtec.springbatch.processes.maturingBidDeals;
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
//@Component("MaturingBidDeals")
public class MaturingBidDealsConfiguration {
	@Autowired
	private JobBuilderFactory bidmatureJobBuilderFactory;
	@Autowired
	private StepBuilderFactory bidmatureStepBuilderFactory;
	
	@Qualifier("bidMatureRead")
	@Bean
	public MaturingBidDealsReader bidMatureRead() {
		return new MaturingBidDealsReader();
	}
	
	@Qualifier("bidMatureProcessor")
	@Bean
	MaturingBidDealsProcessor bidMatureProcessor() {
		return new MaturingBidDealsProcessor();
	}
	
	@Qualifier("bidMatureWrite")
	@Bean MaturingBidDealsWriter bidMatureWrite() {
		return new MaturingBidDealsWriter();
	}
	
	@Qualifier("bidMatureJobExecutionListener")
	@Bean
	public MaturingBidDealsExecutionListeners bidMatureJobExecutionListener() {
		return new MaturingBidDealsExecutionListeners();
	}
	
	@Qualifier("bidMatureStepExecutionListener")
	@Bean
	public MaturingBidDealsStepExecutionListeners bidMatureStepExecutionListener() {
		return new MaturingBidDealsStepExecutionListeners();
	}
	
	@Qualifier("bidmaturitystep")
	@Bean
	public Step bidMatureStep(@Qualifier("bidMatureRead") MaturingBidDealsReader bidMatureRead,@Qualifier("bidMatureWrite") MaturingBidDealsWriter bidMatureWrite,@Qualifier("bidMatureProcessor") MaturingBidDealsProcessor bidMatureProcessor,@Qualifier("bidMatureStepExecutionListener") MaturingBidDealsStepExecutionListeners bidMatureStepExecutionListener) {
		TaskletStep bidMaturestep = bidmatureStepBuilderFactory.get("bidmaturitystep").<DealProcessDto, DealProcessDto>chunk(1).reader(bidMatureRead)
				.processor(bidMatureProcessor).writer(bidMatureWrite).listener(bidMatureStepExecutionListener).build();
		return bidMaturestep;
	}
	
	
	
	@Bean("bidmaturity")
	public Job bidMatureJob(@Qualifier("bidmaturitystep") Step bidMatureStep,@Qualifier("bidMatureJobExecutionListener") MaturingBidDealsExecutionListeners bidMatureStepExecutionListener) {
		Job bidMatureJob = bidmatureJobBuilderFactory.get("bidmaturity").listener(bidMatureStepExecutionListener).flow(bidMatureStep).end().build();
		return bidMatureJob;
	}
	
	
}