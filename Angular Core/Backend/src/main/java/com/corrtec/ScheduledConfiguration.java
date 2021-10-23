//package com.corrtec;
//import java.text.ParseException;
//import java.util.Date;
//
//import org.springframework.batch.core.Job;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.scheduling.TaskScheduler;
//import org.springframework.scheduling.Trigger;
//import org.springframework.scheduling.TriggerContext;
//import org.springframework.scheduling.annotation.EnableAsync;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.annotation.SchedulingConfigurer;
//import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
//import org.springframework.scheduling.config.ScheduledTaskRegistrar;
//import org.springframework.scheduling.support.CronTrigger;
//
//import com.corrtec.core.setup.scheduler.SchedulerModel;
//import com.corrtec.core.setup.scheduler.SchedulerService;
//import com.corrtec.springbatch.springBatchService;
//
//import net.redhogs.cronparser.CronExpressionDescriptor;
//
//@Configuration
//@EnableScheduling
//@EnableAsync
//public class ScheduledConfiguration implements SchedulingConfigurer {
//	public String cron = "";
//
//	@Value("${cronJob}")
//	private String cronJob;
//	
////	@Autowired
//	private SchedulerModel schedulerModel;
//	
////	@Autowired
////	@Qualifier("schedulerModel")
////	SchedulerModel schedulerModel;
//	
//	@Autowired
//	private springBatchService springBatchService;
////	private CorrJobs corrJobs;
//
//	@Autowired
//	private SchedulerService schedulerService;
//
//	private int i = 0;
//	
//	private TaskScheduler taskScheduler;
//	private java.util.concurrent.ScheduledFuture<?> job1;
//	private java.util.concurrent.ScheduledFuture<?> job2;
//	private java.util.concurrent.ScheduledFuture<?> job3;
//
//	public void refreshTheSchedule() {
//		if(job1 != null ) {
//			job1.cancel(true);
////			job1(taskScheduler);
//			TriggerJobs(taskScheduler,job1,1);
//		}
//		
//		if(job2 != null ) {
//			job2.cancel(true);
////			job2(taskScheduler);
//			TriggerJobs(taskScheduler,job2,2);
//		}
//	}
//	
//
//	
//	public void TriggerJobs(TaskScheduler scheduler,java.util.concurrent.ScheduledFuture<?> jobs, long schedulerSysSeq) {
//		
//		jobs = scheduler.schedule(new Runnable() {
//		@Override
//		public void run() {
//			springBatchService.executeCancelJob();
//
//		}
//	}, new Trigger() {
//
//		@Override
//		public Date nextExecutionTime(TriggerContext triggerContext) {
////	        String cron = cronConfig();
//
//			 schedulerModel = schedulerService.getSchedulerDetail(schedulerSysSeq);
////	        log.info(cron);
//
//			System.out.println("CRON" + schedulerModel.getCronExpression());
//
//			
//			CronTrigger trigger = new CronTrigger(schedulerModel.getCronExpression());
//
//			Date nextExec = trigger.nextExecutionTime(triggerContext);
//			System.out.println("nextExec" + nextExec);
//
//			try {
//				String desc = CronExpressionDescriptor.getDescription(schedulerModel.getCronExpression());
//				System.out.println("CronExpressionDescriptor" + desc);
//			} catch (ParseException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			return nextExec;
//		}
//	});
//	}
////	private void job1(TaskScheduler scheduler) {
////		job1 = scheduler.schedule(new Runnable() {
////			@Override
////			public void run() {
////				springBatchService.executeCancelJob();
////
////			}
////		}, new Trigger() {
////
////			@Override
////			public Date nextExecutionTime(TriggerContext triggerContext) {
//////                String cron = cronConfig();
////				SchedulerModel schedulerModel1 = schedulerService.getSchedulerDetail(1);
////             
////				CronTrigger trigger = new CronTrigger(schedulerModel1.getCronExpression());
////				
////				Date nextExec = trigger.nextExecutionTime(triggerContext);
////				System.out.println("nextExec" + nextExec);
////
////				try {
////					String desc = CronExpressionDescriptor.getDescription(schedulerModel1.getCronExpression());
////					System.out.println("CronExpressionDescriptor" + desc);
////				} catch (ParseException e) {
////					// TODO Auto-generated catch block
////					System.out.println("INVALID Cron Expression");
////					e.printStackTrace();
////				}
////				return nextExec;
////			}
////		});		
////	}
////	
////	private void job2(TaskScheduler scheduler) {
////		job2 = scheduler.schedule(new Runnable() {
////			@Override
////			public void run() {
////				springBatchService.executeCancelJob();
////
////			}
////		}, new Trigger() {
////
////			@Override
////			public Date nextExecutionTime(TriggerContext triggerContext) {
//////                String cron = cronConfig();
////
////				SchedulerModel schedulerModel2 = schedulerService.getSchedulerDetail(2);
//////                log.info(cron);
////
////				System.out.println("CRON" + schedulerModel2.getCronExpression());
////
////				;
////				CronTrigger trigger = new CronTrigger(schedulerModel2.getCronExpression());
////
////				Date nextExec = trigger.nextExecutionTime(triggerContext);
////				System.out.println("nextExec" + nextExec);
////
////				try {
////					String desc = CronExpressionDescriptor.getDescription(schedulerModel2.getCronExpression());
////					System.out.println("CronExpressionDescriptor" + desc);
////				} catch (ParseException e) {
////					// TODO Auto-generated catch block
////					e.printStackTrace();
////				}
////				return nextExec;
////			}
////		});
////
////	}
////	private void job3(TaskScheduler scheduler) {
////		
////		job2 = scheduler.schedule(new Runnable() {
////			@Override
////			public void run() {
////				springBatchService.executeCancelJob();
////
////			}
////		}, new Trigger() {
////
////			@Override
////			public Date nextExecutionTime(TriggerContext triggerContext) {
//////                String cron = cronConfig();
////
////				SchedulerModel schedulerModel3 = schedulerService.getSchedulerDetail(3);
//////                log.info(cron);
////
////				System.out.println("CRON" + schedulerModel3.getCronExpression());
////
////				;
////				CronTrigger trigger = new CronTrigger(schedulerModel3.getCronExpression());
////
////				Date nextExec = trigger.nextExecutionTime(triggerContext);
////				System.out.println("nextExec" + nextExec);
////
////				try {
////					String desc = CronExpressionDescriptor.getDescription(schedulerModel3.getCronExpression());
////					System.out.println("CronExpressionDescriptor" + desc);
////				} catch (ParseException e) {
////					// TODO Auto-generated catch block
////					e.printStackTrace();
////				}
////				return nextExec;
////			}
////		});
////
////	}
//
//	
//	@Override
//	public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
//		// TODO Auto-generated method stub
//
////		for(ScheduledTask task : taskRegistrar.getScheduledTasks()) {
////			task.cancel();
////			
////		}
//		ThreadPoolTaskScheduler threadPoolTaskScheduler = new ThreadPoolTaskScheduler();
//		threadPoolTaskScheduler.setPoolSize(5);
//		threadPoolTaskScheduler.setThreadNamePrefix("corrisk-scheduler");
//		threadPoolTaskScheduler.initialize();
////		job1(threadPoolTaskScheduler);
////		job2(threadPoolTaskScheduler);
////		job3(threadPoolTaskScheduler);
//		TriggerJobs(threadPoolTaskScheduler,job1,1);
//		TriggerJobs(threadPoolTaskScheduler,job2,2);
//		TriggerJobs(threadPoolTaskScheduler,job3,3);
//		this.taskScheduler = threadPoolTaskScheduler;
//		taskRegistrar.setTaskScheduler(threadPoolTaskScheduler);
//		///taskRegistrar.getScheduler().schedule(task, trigger)
//
//	}
//
//
//
//
//}
