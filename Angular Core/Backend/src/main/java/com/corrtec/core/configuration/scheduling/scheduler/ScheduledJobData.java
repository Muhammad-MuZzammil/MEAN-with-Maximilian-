package com.corrtec.core.configuration.scheduling.scheduler;

public class ScheduledJobData {

	private java.util.concurrent.ScheduledFuture<?> scheduledJob;
	private Long scheduleSysSeq;
	private Long processSysSeq;
	private String cronExpression;

	public String getCronExpression() {
		return cronExpression;
	}

	public void setCronExpression(String cronExpression) {
		this.cronExpression = cronExpression;
	}

	public java.util.concurrent.ScheduledFuture<?> getScheduledJob() {
		return scheduledJob;
	}

	public void setScheduledJob(java.util.concurrent.ScheduledFuture<?> scheduledJob) {
		this.scheduledJob = scheduledJob;
	}

	public Long getScheduleSysSeq() {
		return scheduleSysSeq;
	}

	public void setScheduleSysSeq(Long scheduleSysSeq) {
		this.scheduleSysSeq = scheduleSysSeq;
	}

	public Long getProcessSysSeq() {
		return processSysSeq;
	}

	public void setProcessSysSeq(Long processSysSeq) {
		this.processSysSeq = processSysSeq;
	}

}