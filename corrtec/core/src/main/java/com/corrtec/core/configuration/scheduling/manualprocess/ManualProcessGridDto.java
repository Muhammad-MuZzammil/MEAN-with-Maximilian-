package com.corrtec.core.configuration.scheduling.manualprocess;

import javax.persistence.Column;

public class ManualProcessGridDto {
	
	private String processCode;
	private String processName;
	private Byte isAllowManual;
	private Long sysSeq;
	private Long processSysSeq;
	private Byte isExecuting;
	private Byte isQueued;
	private Byte isManual;
	private String processStatus;
	
	public ManualProcessGridDto(String processCode, String processName, Byte isAllowManual, Long sysSeq,
			Long processSysSeq, Byte isExecuting, Byte isQueued, Byte isManual) {
		super();
		this.processCode = processCode;
		this.processName = processName;
		this.isAllowManual = isAllowManual;
		this.sysSeq = sysSeq;
		this.processSysSeq = processSysSeq;
		this.isExecuting = isExecuting;
		this.isQueued = isQueued;
		this.isManual = isManual;
		
		
		if(this.isExecuting == null && this.isQueued == null || this.isExecuting == 0 && this.isQueued == 0 ) {
			 this.processStatus = "Stopped";
		}
		else if(this.isQueued == 1) {
			this.processStatus = "Queued";
		}
		else if(this.isExecuting == 1) {
			 this.processStatus = "Running";
		}
		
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

	public Byte getIsAllowManual() {
		return isAllowManual;
	}

	public void setIsAllowManual(Byte isAllowManual) {
		this.isAllowManual = isAllowManual;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getProcessSysSeq() {
		return processSysSeq;
	}

	public void setProcessSysSeq(Long processSysSeq) {
		this.processSysSeq = processSysSeq;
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

	public String getProcessStatus() {
		return processStatus;
	}

	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}

}


