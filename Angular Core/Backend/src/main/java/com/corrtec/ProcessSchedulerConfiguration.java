package com.corrtec;

import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.Trigger;
import org.springframework.scheduling.TriggerContext;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.common.auditlog.SetupLogService;
import com.corrtec.core.configuration.scheduling.manualprocess.ManualProcessService;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleService;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduledJobData;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.springbatch.springBatchService;

import net.redhogs.cronparser.CronExpressionDescriptor;

@Configuration
@EnableScheduling
@EnableAsync
public class ProcessSchedulerConfiguration implements SchedulingConfigurer {

	private ScheduleModel scheduleModel;

	ThreadPoolTaskScheduler threadPoolTaskScheduler;

	// java.util.concurrent.ScheduledFuture<?> manualJob;

	@Autowired
	private springBatchService springBatchService;

	@Autowired
	private ScheduleService schedulerService;
	
	
	@Autowired
	private SetupLogService setupLogService;

	@Autowired
	private ManualProcessService manualProcessService;

	private TaskScheduler taskScheduler;
	private Map<Long, ScheduledJobData> mapScheduledJobs = new HashMap<>();
	private Map<Long, ScheduledJobData> mapManualProcessJobs = new HashMap<>();

//	public void refreshTheScheduledJobs() {
//		for (Long key : scheduledJobs.keySet()) {
//			scheduledJobs.get(key).getScheduledJob().cancel(true);
//			scheduleJob(taskScheduler, scheduledJobs, scheduledJobs.get(key).getScheduleSysSeq(),
//					scheduledJobs.get(key).getProcessSysSeq(), scheduledJobs.get(key).getCronExpression());
//		}
//	}

//	public void refreshSingleScheduledJob(Long scheduleSysSeq) {
//		System.out.println(scheduleSysSeq + "scheduleSysSeq");
//		scheduledJobs.get(scheduleSysSeq).getScheduledJob().cancel(true);
//		scheduleJob(taskScheduler, scheduledJobs, scheduledJobs.get(scheduleSysSeq).getScheduleSysSeq(),
//				scheduledJobs.get(scheduleSysSeq).getProcessSysSeq(),
//				scheduledJobs.get(scheduleSysSeq).getCronExpression());
//	}
	public void cancelSchedulerFromRunningProcess(Long scheduleSysSeq) {
		System.out.println("SAad");
		if (!mapScheduledJobs.isEmpty() && mapScheduledJobs.containsKey(scheduleSysSeq)) {

			threadPoolTaskScheduler.setRemoveOnCancelPolicy(true);
			mapScheduledJobs.get(scheduleSysSeq).getScheduledJob().cancel(true);
			scheduleJob(taskScheduler, mapScheduledJobs, scheduleSysSeq, mapScheduledJobs.get(scheduleSysSeq).getProcessSysSeq(), mapScheduledJobs.get(scheduleSysSeq).getCronExpression());
		}
	}

	public void cancelScheduler(Long scheduleSysSeq) {
		System.out.println("SAad");
		if (!mapScheduledJobs.isEmpty() && mapScheduledJobs.containsKey(scheduleSysSeq)) {

			threadPoolTaskScheduler.setRemoveOnCancelPolicy(true);
			mapScheduledJobs.get(scheduleSysSeq).getScheduledJob().cancel(true);
		}
	}

	public void scheduleANewJob(long scheduleSysSeq, long processSysSeq, String cronExpression) {

		scheduleJob(taskScheduler, mapScheduledJobs, scheduleSysSeq, processSysSeq, cronExpression);

	}

//	public void reloadScheduler(Long scheduleSysSeq) {
//		scheduleJob(taskScheduler, scheduledJobs, scheduledJobs.get(scheduleSysSeq).getScheduleSysSeq(),
//				scheduledJobs.get(scheduleSysSeq).getProcessSysSeq(),
//				scheduledJobs.get(scheduleSysSeq).getCronExpression());
//
//	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void scheduleJob(TaskScheduler taskScheduler, Map<Long, ScheduledJobData> scheduledJobs, long scheduleSysSeq,
			long processSysSeq, String cronExpression) {

		
		
		java.util.concurrent.ScheduledFuture<?> scheduledJob = taskScheduler.schedule(new Runnable() {
			@Override
			public void run() {
				setupLogService.getLogTimeGMT();
				System.out.println("=================AUTO PROCESS STARTED================= " + new Date());
				Date date = java.util.Calendar.getInstance().getTime();

				ScheduleModel scheduleModel = schedulerService.findDetailById(scheduleSysSeq);

				scheduleModel.setIsExecuting(GlobalConstants.BYTE_TRUE);
				scheduleModel.setIsQueued(GlobalConstants.BYTE_FALSE);
				scheduleModel.setLastExecution(date);
				schedulerService.updateScheduleOnExecution(scheduleModel);

				springBatchService.executeJob((int) processSysSeq);
				try {
					Thread.sleep(30000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				setupLogService.getLogTimeGMT();
				scheduleModel.setIsExecuting(GlobalConstants.BYTE_FALSE);
				scheduleModel.setVersionNo(scheduleModel.getVersionNo() + 1);
				scheduleModel = schedulerService.updateScheduleOnExecution(scheduleModel);
				System.out.println("=================AUTO PROCESS ENDED================= " + new Date());
			}
		}, new Trigger() {

			@Override
			public Date nextExecutionTime(TriggerContext triggerContext) {
				setupLogService.getLogTimeGMT();
//				TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
//			scheduleModel = schedulerService.getSchedulerDetail(scheduleSysSeq);
				ScheduleModel scheduleModel = schedulerService.findDetailById(scheduleSysSeq);
				CronTrigger trigger = new CronTrigger(cronExpression);
				System.out.println("nextExecutionTime" + trigger.nextExecutionTime(triggerContext));
				Date nextExecutionTime = trigger.nextExecutionTime(triggerContext);

								
				// [[[testing purpose -- issue no. 2 identified by muzammil
//				if(scheduleModel.getNextExecution()!=null) {
//				scheduleModel.setIsQueued(GlobalConstants.BYTE_TRUE);
//				}
				
				// testing purpose]]]]

				scheduleModel.setNextExecution(nextExecutionTime);
				
				try {
					String desc = CronExpressionDescriptor.getDescription(scheduleModel.getCronExpression());
					scheduleModel.setReadableCron(desc);
					System.out.println("CronExpressionDescriptor" + desc);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				schedulerService.updateScheduleOnExecution(scheduleModel);
				return nextExecutionTime;
			}
		});
		
		
		
		ScheduledJobData scheduledJobData = new ScheduledJobData();
		scheduledJobData.setScheduleSysSeq(scheduleSysSeq);
		scheduledJobData.setProcessSysSeq(processSysSeq);
		scheduledJobData.setScheduledJob(scheduledJob);
		scheduledJobData.setCronExpression(cronExpression);
		mapScheduledJobs.put(scheduleSysSeq, scheduledJobData);
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void executeManualProcess(Long scheduleSysSeq, Long processSysSeq, JobParametersBuilder parameters) {

//		manualJob.ca
		java.util.concurrent.ScheduledFuture<?> manualJob = this.taskScheduler.schedule(new Runnable() {
			@Override
			public void run() {
				
				System.out.println("=================MANUAL PROCESS STARTED================= " + new Date());
				System.out.println("processSysSeq" + processSysSeq + new Date());
				Date date = java.util.Calendar.getInstance().getTime();
				System.out.println("scheduleModel2================>" + scheduleSysSeq);
				// ScheduleModel scheduleModel =
				// schedulerService.findDetailById(scheduleSysSeq);
				ScheduleModel scheduleModel = schedulerService.getScheduleModel(scheduleSysSeq);
				long queueOfTasks = threadPoolTaskScheduler.getScheduledThreadPoolExecutor().getQueue().size();
				scheduleModel.setIsQueued(GlobalConstants.BYTE_FALSE);
				scheduleModel.setIsExecuting(GlobalConstants.BYTE_TRUE);
				scheduleModel.setLastExecution(date);
				schedulerService.updateScheduleOnExecution(scheduleModel);

//				ScheduleModel randomScheduleModel = manualProcessService.addSchedulerRecordInDB();

				//springBatchService.executeJob(processSysSeq.intValue());
				
				System.out.println("schedule Tasks lists BEFORE   : " + queueOfTasks);
				
				springBatchService.executeJobWithParameters(processSysSeq.intValue(), parameters);
				
				 try {
						Thread.sleep(30000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				if (mapManualProcessJobs.containsKey(scheduleSysSeq)
						&& !mapManualProcessJobs.get(scheduleSysSeq).getScheduledJob().isCancelled()) {
					
					
					
					scheduleModel.setIsExecuting(GlobalConstants.BYTE_FALSE);
					scheduleModel.setVersionNo(scheduleModel.getVersionNo() + 1);
					scheduleModel = schedulerService.updateScheduleOnExecution(scheduleModel);
					
//					System.out.println("IsCancelled before: " + manualJob.isCancelled());

//					threadPoolTaskScheduler.setRemoveOnCancelPolicy(true);
//					manualJob.cancel(true);
//					schedulerService.deleteRandomRowInSysProcessScheduler(scheduleSysSeq);
					


					stopManualProcess(scheduleSysSeq);
					System.out.println("schedule Tasks lists AFTER  : " + queueOfTasks);
				}
				// get queue of task to check that how many tasks are in
				// threadPoolTaskScheduler.
//				Queue<Runnable> queueOfTasks = threadPoolTaskScheduler.getScheduledThreadPoolExecutor().getQueue(); 



//				System.out.println("IsCancelled after : " + manualJob.isCancelled());
//				System.out.println("schedule Tasks lists AFTER  : " + queueOfTasks.size());
				System.out.println("=================MANUAL PROCESS ENDED================= " + new Date());

			}
		}, java.util.Calendar.getInstance().getTime());

		ScheduledJobData scheduledJobData = new ScheduledJobData();
		scheduledJobData.setScheduleSysSeq(scheduleSysSeq);
		scheduledJobData.setProcessSysSeq(processSysSeq);
		scheduledJobData.setScheduledJob(manualJob);
		scheduledJobData.setCronExpression("");
		mapManualProcessJobs.put(scheduleSysSeq, scheduledJobData);

	}

	
	public boolean isItScheduledProcess(Long scheduleSysSeq) {
		if (mapManualProcessJobs.containsKey(scheduleSysSeq)) {

			return true;
			
		} else if (mapScheduledJobs.containsKey(scheduleSysSeq)) {

			return false;
			
		} else {
			throw new CorrCustomException("runningProcess.unknownProcess", null);
		}
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void stopManualProcess(Long scheduleSysSeq) {
//		ScheduleModel scheduleModel = schedulerService.findDetailById(scheduleSysSeq);

		if (scheduleSysSeq == null) {
			throw new CorrCustomException("manualProcess.notInRunningState", null);
		}

		if (!mapManualProcessJobs.isEmpty() && mapManualProcessJobs.containsKey(scheduleSysSeq)
				&& !mapManualProcessJobs.get(scheduleSysSeq).getScheduledJob().isCancelled()) {

//			if(!mapManualProcessJobs.get(scheduleSysSeq).getScheduledJob().isCancelled()) {
			threadPoolTaskScheduler.setRemoveOnCancelPolicy(true);
			mapManualProcessJobs.get(scheduleSysSeq).getScheduledJob().cancel(true);
			mapManualProcessJobs.remove(scheduleSysSeq);
			schedulerService.deleteRandomRowInSysProcessScheduler(scheduleSysSeq);
		}

//		if (this.manualJob != null) {
//			if (!this.manualJob.isDone() && !this.manualJob.isCancelled()) {
//				
////				scheduleModel.setIsExecuting(GlobalConstants.BYTE_FALSE);
////				scheduleModel.setVersionNo(scheduleModel.getVersionNo() + 1);
////				scheduleModel = schedulerService.updateScheduleOnExecution(scheduleModel);
//				
//				threadPoolTaskScheduler.setRemoveOnCancelPolicy(true);
//				this.manualJob.cancel(true);
//
//				schedulerService.deleteRandomRowInSysProcessScheduler(scheduleSysSeq);
//			}
//			else if (this.manualJob.isCancelled()) {
//				throw new CorrCustomException("manualProcess.cannotStopManualProcess", null);
//			}
//		} else {
//			// TODO: handle exception
//			throw new CorrCustomException("manualProcess.cannotStopManualProcess", null);
//		}

	}

	@Override
	public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {

		// ThreadPoolTaskScheduler threadPoolTaskScheduler = new
		// ThreadPoolTaskScheduler();
		threadPoolTaskScheduler = new ThreadPoolTaskScheduler();
		threadPoolTaskScheduler.setPoolSize(1);
		threadPoolTaskScheduler.setThreadNamePrefix("corrisk-scheduler");
		threadPoolTaskScheduler.initialize();
//		threadPoolTaskScheduler.getScheduledExecutor().getQueue;
		List<ScheduleModel> scheduleModels = schedulerService.getVerifiedSchedules();
		for (ScheduleModel schedule : scheduleModels) {
			scheduleJob(threadPoolTaskScheduler, mapScheduledJobs, schedule.getSysSeq(), schedule.getProcessSysSeq(),
					schedule.getCronExpression());
		}

		this.taskScheduler = threadPoolTaskScheduler;
		taskRegistrar.setTaskScheduler(threadPoolTaskScheduler);

	}

}
