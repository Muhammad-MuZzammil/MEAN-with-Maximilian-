package com.corrtec;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CorrJobs {
	public String cron = "";
	
	@Value("${cronJob}")
	private String cronJob;
	
	
//   @Scheduled(cron = "*/1 * * * * *")
//	@Scheduled(cron = "#{@getCronValue}")
//   @Async
   public void cronJobSch1() {
      SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
      Date now = new Date();
      String strDate = sdf.format(now);
      System.out.println("I am Scheduler1:: " + strDate);
      
    
      
   }
   
//   @Scheduled(cron = "*/2 * * * * *")
//   @Scheduled(cron = "#{@getCronValue}")
//   @Async
   public void cronJobSch2() {
	   job2();
//	      SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
//	      Date now = new Date();
//	      String strDate = sdf.format(now);
//	      System.out.println("Scheduler2:: " + strDate);
//	      

	   }
   
//   @Async
   public void job2() {
	      SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
	      Date now = new Date();
	      String strDate = sdf.format(now);
//	    
//	    
	   }
   
   @Bean
   public String getCronValue()
   {	
	   if(cron == cronJob) {
		   
		   return cron;
	   }else {
		   return cron = cronJob;
	   }
//       return cronRepo.findOne("cron").getCronValue();
   }
}