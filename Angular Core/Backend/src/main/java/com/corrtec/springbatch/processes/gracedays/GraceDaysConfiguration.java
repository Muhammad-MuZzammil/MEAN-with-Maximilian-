package com.corrtec.springbatch.processes.gracedays;
import javax.sql.DataSource;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.DefaultBatchConfigurer;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.launch.support.SimpleJobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.repository.support.JobRepositoryFactoryBean;
import org.springframework.batch.core.repository.support.MapJobRepositoryFactoryBean;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.support.transaction.ResourcelessTransactionManager;
//import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
//import org.springframework.batch.item.database.JdbcBatchItemWriter;
//import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
//import org.springframework.batch.item.file.FlatFileItemReader;
//import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
//import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.context.annotation.Bean;
import com.corrtec.corrrisk.distribution.DistributionModel;
//import com.corrtec.springbatch.BaseBatchConfigurer;
import org.springframework.transaction.PlatformTransactionManager;
@Configuration
//@EnableBatchProcessing
public class GraceDaysConfiguration /*extends DefaultBatchConfigurer*/ {
	
	@Autowired
	private JobBuilderFactory jobBuilderFactory;
	@Autowired
	private StepBuilderFactory stepBuilderFactory;
	
	@Qualifier("dgReader")
	@Bean
	public GraceDaysReader dgReader() {
		return new GraceDaysReader();
	}
	@Qualifier("gdWriter")
	@Bean
	public GraceDaysWriter gdWriter() {
		return new GraceDaysWriter();
	}
	@Qualifier("gdProcessor")
	@Bean
	public GraceDaysProcessor gdProcessor() {
		return new GraceDaysProcessor();
	}
	@Qualifier("gdjobExecutionListener")
	@Bean
	public GraceDaysExecutionListeners gdjobExecutionListener() {
		return new GraceDaysExecutionListeners();
	}
	
	@Qualifier("gdstepExecutionListener")
	@Bean
	public GraceDaysStepExecutionListeners gdstepExecutionListener() {
		return new GraceDaysStepExecutionListeners();
	}
	
	//@Primary
//	@StepScope
	@Qualifier("gracedaysstep")
	@Bean
	public Step paymentrecievestep(@Qualifier("dgReader") GraceDaysReader reader,@Qualifier("gdWriter")  GraceDaysWriter writer,
			@Qualifier("gdProcessor") ItemProcessor<? super DistributionModel, ? extends DistributionModel> processor,
			@Qualifier("gdstepExecutionListener") GraceDaysStepExecutionListeners stepExecutionListener) {
		TaskletStep gracestep = stepBuilderFactory.get("gracedaysstep").<com.corrtec.corrrisk.distribution.DistributionModel, DistributionModel>chunk(10).reader(reader)
				.processor(processor).writer(writer).listener(stepExecutionListener).build();
		return gracestep;
	}
	
	
	@Bean("gracedays")
	public Job paymentrecievejob(@Qualifier("gracedaysstep") Step step,@Qualifier("gdjobExecutionListener")  GraceDaysExecutionListeners jobExecutionListener) {
		Job gracejob = jobBuilderFactory.get("gracedays").listener(jobExecutionListener).flow(step).end().build();
		return gracejob;
	}
	
//	@Bean
//	public JobLauncher jobLauncher() throws Exception {
//		SimpleJobLauncher jobLauncher = new SimpleJobLauncher();
//		jobLauncher.setJobRepository(createJobRepository());
//		jobLauncher.setTaskExecutor(new SimpleAsyncTaskExecutor());
//		jobLauncher.afterPropertiesSet();
//		return jobLauncher;
//	}
}