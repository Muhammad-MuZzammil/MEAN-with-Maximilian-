//package com.corrtec.springbatch;
//
//import javax.sql.DataSource;
//import javax.transaction.TransactionManager;
//
//import org.springframework.batch.core.configuration.JobRegistry;
//import org.springframework.batch.core.configuration.annotation.DefaultBatchConfigurer;
//import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
//import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
//import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
//import org.springframework.batch.core.configuration.support.MapJobRegistry;
//import org.springframework.batch.core.explore.JobExplorer;
//import org.springframework.batch.core.explore.support.JobExplorerFactoryBean;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.batch.core.launch.JobOperator;
//import org.springframework.batch.core.launch.support.SimpleJobOperator;
////import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.repository.support.JobRepositoryFactoryBean;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Primary;
//import org.springframework.data.transaction.ChainedTransactionManager;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.orm.jpa.JpaTransactionManager;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.PlatformTransactionManager;
//
//
//@Component
////@EnableBatchProcessing
//public class BaseBatchConfigurer extends DefaultBatchConfigurer/* implements BatchConfigurer */ {
//
//	@Autowired
//	public JobBuilderFactory jobBuilderFactory;
//
//	@Autowired
//	public StepBuilderFactory stepBuilderFactory;
//	
//	@Autowired
//	private DataSource dataSource;
//
//	@Autowired
//	private PlatformTransactionManager transactionManager;
//	
//	
////	@Bean
////	PlatformTransactionManager chainTxManager() {
////	  ChainedTransactionManager txManager =  new ChainedTransactionManager(transactionManager);
////	  return txManager;
////	}
//	
////	@Bean
////	   public PlatformTransactionManager transactionManager(){
////	      JpaTransactionManager transactionManager  = new JpaTransactionManager();
////	      transactionManager.setEntityManagerFactory(  entityManagerFactoryBean().getObject() );
////	      return transactionManager;
////	   }
////	
////	@Bean(name = "txManager")
////	public PlatformTransactionManager txManager() {
////		return new DataSourceTransactionManager(dataSource);
////	}
////
//
//
////	@Autowired(required = false)
////	public void setDataSource(DataSource dataSource) {
////		System.out.println("Inside set datasource");
////		if(this.dataSource == null) {
////			System.out.println("datasource is null" + dataSource.toString());
////			this.dataSource = dataSource;
////		}
////
////		if(getTransactionManager() == null) {
////			this.transactionManager = new DataSourceTransactionManager(this.dataSource);
////		}
////	}
//
////	@Autowired
////    private PlatformTransactionManager transactionManager;
//
//	// private JobRepository jobRepository;
//
////	@Autowired
////    private JobLauncher jobLauncher;
//
////	@Autowired
////    private JobExplorer jobExplorer;
//
////	 private PlatformTransactionManager transactionManager(){
////	       return new ResourcelessTransactionManager();
////	 }
//
////	public BaseBatchConfigurer(DataSource dataSource) {
////		setDataSource(dataSource);
////	}
//
////    public PlatformTransactionManager getTransactionManager() {
////    	return new ResourcelessTransactionManager();
////    }
//
////    @Override
////    public JobLauncher getJobLauncher() {
////        return this.jobLauncher;
////    }
//
////    @Override
////    public JobExplorer getJobExplorer() throws Exception {
////        return this.jobExplorer;
////    }
//
////	@Override
////	public JobRepository getJobRepository() throws Exception {
////		// TODO Auto-generated method stub
////		return null;
////	}
//
////	@Bean
////	@Primary
////	public JobRegistry jobRegistry(){
////		return new MapJobRegistry();
////	}
//
////   
////	@Bean
////	@Primary
////	public JobOperator jobOperator(final JobLauncher jobLauncher, final JobRepository jobRepository,
////			final JobRegistry jobRegistry, final JobExplorer jobExplorer) {
////		final SimpleJobOperator jobOperator = new SimpleJobOperator();
////		jobOperator.setJobLauncher(jobLauncher);
////		jobOperator.setJobRepository(jobRepository);
////		jobOperator.setJobRegistry(jobRegistry)l;
////		jobOperator.setJobExplorer(jobExplorer);
////		return jobOperator;
////	}
//
////	@Override
////	public JobExplorer createJobExplorer() throws Exception {
////		final JobExplorerFactoryBean bean = new JobExplorerFactoryBean();
////		bean.setDataSource(dataSource);
////		bean.setTablePrefix("SHD.BATCH_");
////		bean.setJdbcOperations(new JdbcTemplate(dataSource));
////		bean.afterPropertiesSet();
////		return bean.getObject();
////	}
//
////	@Override
////	public JobRepository createJobRepository() {
////		try {
////			System.out.println("GetJpbRepository");
////			JobRepositoryFactoryBean factory = new JobRepositoryFactoryBean();
////			factory.setDataSource(dataSource);
////			factory.setTransactionManager(transactionManager);
////			factory.setIsolationLevelForCreate("ISOLATION_READ_COMMITTED");
////			factory.setTablePrefix("SHD.BATCH_");
////			factory.setMaxVarCharLength(1200);
////			System.out.println("returnJpbRepository");
////			return factory.getObject();
////		} catch (Exception e) {
////			return null;
////		}
////	}
//
//}
