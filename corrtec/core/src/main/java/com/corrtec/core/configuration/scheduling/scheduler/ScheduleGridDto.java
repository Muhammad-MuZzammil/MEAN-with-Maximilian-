package com.corrtec.core.configuration.scheduling.scheduler;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ScheduleGridDto {
	
	private long sysSeq;
	
	private long processSysSeq;
	
	private String processCode;
	
	private String processName;
	
	private String scheduleCode;
	
	private String scheduleName;

	private String cronExpression;
	
	private String readableCron;

	private Byte isExecuting;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date lastExecution;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date nextExecution;

	private int versionNo;
	
	private long status;

	private String statusDescr;
	
	
	
	

	public ScheduleGridDto(long sysSeq, long processSysSeq, String processCode, String processName, String scheduleCode,
			String scheduleName, String cronExpression, String readableCron, Byte isExecuting, Date lastExecution,
			Date nextExecution, int versionNo, long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.processSysSeq = processSysSeq;
		this.processCode = processCode;
		this.processName = processName;
		this.scheduleCode = scheduleCode;
		this.scheduleName = scheduleName;
		this.cronExpression = cronExpression;
		this.readableCron = readableCron;
		this.isExecuting = isExecuting;
		this.lastExecution = lastExecution;
		this.nextExecution = nextExecution;
		this.versionNo = versionNo;
		this.status = status;
		this.statusDescr = statusDescr;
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

	public String getReadableCron() {
		return readableCron;
	}

	public void setReadableCron(String readableCron) {
		this.readableCron = readableCron;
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

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	
	
	
	

	
}
