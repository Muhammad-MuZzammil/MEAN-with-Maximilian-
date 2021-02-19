package com.corrtec.core.configuration.scheduling.runningprocess;

import com.corrtec.core.common.GlobalConstants;

public class RunningProcessGridDto {
	private Long sysSeq;
	private String scheduleCode;
	private long processSysSeq;
	private String processName;
	private int versionNo;
	private Byte isExecuting;
	private Byte isQueued;
	private Byte isManual;
	private Byte isActionBased;
	private String mode;
	private String processStatus;
	
	
	public RunningProcessGridDto(Long sysSeq,String scheduleCode,long processSysSeq, String processName, int versionNo, Byte isExecuting, Byte isQueued,
			Byte isManual, Byte isActionBased) {
		this.sysSeq = sysSeq;
		this.scheduleCode = scheduleCode;
		this.processSysSeq = processSysSeq;
		this.processName = processName;
		this.versionNo = versionNo;
		this.isExecuting = isExecuting;
		this.isQueued = isQueued;
		this.isManual = isManual;
		this.isActionBased = isActionBased;
		
		
		if(this.isExecuting == 1) {
			this.processStatus = "Running";
		}
		else if(this.isQueued == 1) {
			this.processStatus = "Queued";
		}
		
		
		
		if(this.isManual == GlobalConstants.BYTE_FALSE && this.isActionBased == GlobalConstants.BYTE_FALSE) {
			this.mode = "Scheduled";
		}
		else if(this.isManual == GlobalConstants.BYTE_TRUE && this.isActionBased == GlobalConstants.BYTE_FALSE) {
			this.mode = "Manual";
			this.scheduleCode = "";
		}
		else if(this.isManual == GlobalConstants.BYTE_FALSE && this.isActionBased == GlobalConstants.BYTE_TRUE) {
			this.mode = "On Action Based";
			this.scheduleCode = "";
		}

	}
	
	
	public Long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getScheduleCode() {
		return scheduleCode;
	}
	public void setScheduleCode(String scheduleCode) {
		this.scheduleCode = scheduleCode;
	}
	public long getProcessSysSeq() {
		return processSysSeq;
	}
	public void setProcessSysSeq(long processSysSeq) {
		this.processSysSeq = processSysSeq;
	}
	public String getProcessName() {
		return processName;
	}
	public void setProcessName(String processName) {
		this.processName = processName;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	public String getMode() {
		return mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	public String getProcessStatus() {
		return processStatus;
	}
	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}
	public Byte getIsExecuting() {
		return isExecuting;
	}
	public void setIsExecuting(Byte isExecuting) {
		this.isExecuting = isExecuting;
	}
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
	public Byte getIsActionBased() {
		return isActionBased;
	}
	public void setIsActionBased(Byte isActionBased) {
		this.isActionBased = isActionBased;
	}
}
