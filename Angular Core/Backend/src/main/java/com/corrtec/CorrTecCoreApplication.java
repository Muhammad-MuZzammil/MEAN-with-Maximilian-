package com.corrtec;

import java.util.Locale;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorMvcAutoConfiguration;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.corrtec.core.common.parameterVersion.ParameterVersionService;
//import com.corrtec.springbatch.BaseBatchConfigurer;

@SpringBootApplication
@EnableBatchProcessing
//@EnableCaching
//@ComponentScan(basePackages = "com.corrtec")
@EnableAutoConfiguration(exclude = {ErrorMvcAutoConfiguration.class})
public class CorrTecCoreApplication extends SpringBootServletInitializer{

	
	
	 @Override
	    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
	        return application.sources(CorrTecCoreApplication.class);
	    }
	 public static void main(String[] args)  {
		 ConfigurableApplicationContext context = SpringApplication.run(CorrTecCoreApplication.class, args);
		 context.getBean(ParameterVersionService.class).getCachedOnStart();
//		 context.getBean(BaseBatchConfigurer.class);
		}


	
	/*
	 * @Bean public CacheManager cacheManager() { // At the moment, only one cache
	 * is foreseen (named CorrRiskCache). // This will hold most of the cacheable
	 * items of the application (for now) // But more cache would be added (as and
	 * when needed in the future) return new
	 * ConcurrentMapCacheManager("CorrriskCache"); }
	 * 
	 */

	@Bean
	public MessageSource messageSource() {
		ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
		messageSource.setBasename("classpath:messages");
		messageSource.setCacheSeconds(3600); // reload messages every one hour
		return messageSource;
	}

	@Bean
	public LocaleResolver localeResolver() {
		SessionLocaleResolver localeResolver = new SessionLocaleResolver();

		// ToDo: Set the Default locale if none is provided from the client
		localeResolver.setDefaultLocale(Locale.ENGLISH);

		return localeResolver;
	}

	@Bean
	public LocalValidatorFactoryBean getValidator() {
		LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
		bean.setValidationMessageSource(messageSource());
		return bean;
	}
//	@Bean
//	public PlatformTransactionManager platformTransactionManager() {
//		JtaTransactionManager tm =  new JtaTransactionManager();
//		tm.setAllowCustomIsolationLevels(true);
//		
//		return tm;
//	}
}

@Configuration
class localeConfigurer implements WebMvcConfigurer {

	// ToDo: Need to revisit how to extract User's Locale and use it in Spring Boot
	@Bean
	public LocaleChangeInterceptor localeChangeInterceptor() {
		LocaleChangeInterceptor lci = new LocaleChangeInterceptor();
		lci.setParamName("lang");

		return lci;
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(localeChangeInterceptor());
	}

}

/*
 * @Configuration
 * 
 * @EnableGlobalMethodSecurity(prePostEnabled=true, securedEnabled=true) class
 * CustomPermissionEvaluatorWebSecurityConfig extends
 * GlobalMethodSecurityConfiguration {
 * 
 * }
 */
