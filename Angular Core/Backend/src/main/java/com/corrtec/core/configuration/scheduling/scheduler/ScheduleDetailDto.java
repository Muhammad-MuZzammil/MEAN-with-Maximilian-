package com.corrtec.core.configuration.scheduling.scheduler;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ScheduleDetailDto {
	
	private long sysSeq;
	
	private long processSysSeq;

	private String processCode;
	
	private String processName;
	
	private String scheduleCode;
	
	private String scheduleName;

	private String cronExpression;
	
	private String readableCron;

	private Byte isExecuting;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd hh:mm:ss")
	private Date lastExecution;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd hh:mm:ss")
	private Date nextExecution;

	private int versionNo;
	
	private int status;
	
	private String statusDescr;
	private Byte isManual;
	private Byte isActionBased;
	private Byte isQueued;
	
	
	
	

	public Byte getIsQueued() {
		return isQueued;
	}

	public void setIsQueued(Byte isQueued) {
		this.isQueued = isQueued;
	}

	public Byte getIsManual() {
		return isManual;
	}

	public void setIsManual(Byte isManual) {
		this.isManual = isManual;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getProcessSysSeq() {
		return processSysSeq;
	}

	public void setProcessSysSeq(long processSysSeq) {
		this.processSysSeq = processSysSeq;
	}

	public String getScheduleCode() {
		return scheduleCode;
	}

	public void setScheduleCode(String scheduleCode) {
		this.scheduleCode = scheduleCode;
	}

	public String getScheduleName() {
		return scheduleName;
	}

	public void setScheduleName(String scheduleName) {
		this.scheduleName = scheduleName;
	}

	public String getCronExpression() {
		return cronExpression;
	}

	public void setCronExpression(String cronExpression) {
		this.cronExpression = cronExpression;
	}

	public Byte getIsExecuting() {
		return isExecuting;
	}

	public void setIsExecuting(Byte isExecuting) {
		this.isExecuting = isExecuting;
	}

	public Date getLastExecution() {
		return lastExecution;
	}

	public void setLastExecution(Date lastExecution) {
		this.lastExecution = lastExecution;
	}

	public Date getNextExecution() {
		return nextExecution;
	}

	public void setNextExecution(Date nextExecution) {
		this.nextExecution = nextExecution;
	}

	public String getReadableCron() {
		return readableCron;
	}

	public void setReadableCron(String readableCron) {
		this.readableCron = readableCron;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public String getProcessCode() {
		return processCode;
	}

	public void setProcessCode(String processCode) {
		this.processCode = processCode;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public Byte getIsActionBased() {
		return isActionBased;
	}

	public void setIsActionBased(Byte isActionBased) {
		this.isActionBased = isActionBased;
	}

	

	
	
}
