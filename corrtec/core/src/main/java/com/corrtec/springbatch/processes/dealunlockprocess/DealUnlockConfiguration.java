package com.corrtec.springbatch.processes.dealunlockprocess;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.DefaultBatchConfigurer;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import com.corrtec.corrrisk.distribution.DistributionModel;
//import com.corrtec.springbatch.BaseBatchConfigurer;
import com.corrtec.springbatch.processes.cancelprocess.CancelExecutionListeners;
import com.corrtec.springbatch.processes.gracedays.GraceDaysExecutionListeners;
import com.corrtec.springbatch.processes.gracedays.GraceDaysProcessor;
import com.corrtec.springbatch.processes.gracedays.GraceDaysReader;
import com.corrtec.springbatch.processes.gracedays.GraceDaysStepExecutionListeners;
import com.corrtec.springbatch.processes.gracedays.GraceDaysWriter;
@Configuration
//@EnableBatchProcessing
public class DealUnlockConfiguration /*extends DefaultBatchConfigurer*/{
	
	
//	@Autowired
//	private BaseBatchConfigurer baseBatchConfigurer;
	
	@Autowired
	private JobBuilderFactory jobBuilderFactory;
	@Autowired
	private StepBuilderFactory stepBuilderFactory;
	
	@Qualifier("duReader")
	@Bean
	public DealUnlockReader duReader() {
		return new DealUnlockReader();
	}
	
	@Qualifier("duWriter")
	@Bean
	public DealUnlockWriter duWriter() {
		return new DealUnlockWriter();
	}
	@Qualifier("duProcessor")
	@Bean
	public DealUnlockProcessor duProcessor() {
		return new DealUnlockProcessor();
	}
	@Qualifier("dujobExecutionListener")
	@Bean
	public DealUnlockExecutionListners dujobExecutionListener() {
		return new DealUnlockExecutionListners();
	}
	
	@Qualifier("dustepExecutionListener")
	@Bean
	public DealUnlockStepExecutionListners dustepExecutionListener() {
		return new DealUnlockStepExecutionListners();
	}
	
	
	
	
	
	
	
	
	
	
	@Qualifier("dealunlockstep")
	@Bean
//	@Primary
//	@StepScope
	public Step dealUnlockStep(@Qualifier("duReader") DealUnlockReader reader,@Qualifier("duWriter")  DealUnlockWriter writer,
			@Qualifier("duProcessor") ItemProcessor<? super Integer, ? extends Integer> processor,@Qualifier("dustepExecutionListener") DealUnlockStepExecutionListners stepExecutionListener) {
//		TaskletStep step = baseBatchConfigurer.stepBuilderFactory.get("dealUnlockStep").<Integer,Integer>chunk(10).reader(reader)
//				.processor(processor).writer(writer).listener(stepExecutionListener).build();
		TaskletStep deallockstep = stepBuilderFactory.get("dealUnlockStep").<Integer,Integer>chunk(10).reader(reader)
				.processor(processor).writer(writer).listener(stepExecutionListener).build();
		return deallockstep;
	}
	
	
	
	
	@Bean("dealUnlockJob")
	public Job dealUnlockJob(@Qualifier("dealunlockstep") Step dealUnlockStep,@Qualifier("dujobExecutionListener") DealUnlockExecutionListners jobExecutionListener) {
		//Job job = baseBatchConfigurer.jobBuilderFactory.get("dealUnlockJob").listener(jobExecutionListener).flow(dealUnlockStep).end().build();
		Job deallockjob = jobBuilderFactory.get("dealUnlockJob").listener(jobExecutionListener).flow(dealUnlockStep).end().build();
		return deallockjob;
	}
	
	
	
	
}