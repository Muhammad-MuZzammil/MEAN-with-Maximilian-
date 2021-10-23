package com.corrtec.core.configuration.process;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ProcessDto implements Serializable {

	private long sysSeq;

	private String processCode;

	private String processName;

	private Integer isEODProcess;

	private Integer isEnable;

	private Integer isOnVerify;

	private Integer retryAttempt;
	
	

	public ProcessDto() {
		super();
	}

	public ProcessDto(long sysSeq, String processCode, String processName, Integer isEODProcess, Integer isEnable,
			Integer isOnVerify, Integer retryAttemp) {
		super();
		this.sysSeq = sysSeq;
		this.processCode = processCode;
		this.processName = processName;
		this.isEODProcess = isEODProcess;
		this.isEnable = isEnable;
		this.isOnVerify = isOnVerify;
		this.retryAttempt = retryAttemp;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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

	public Integer getIsEODProcess() {
		return isEODProcess;
	}

	public void setIsEODProcess(Integer isEODProcess) {
		this.isEODProcess = isEODProcess;
	}

	public Integer getIsEnable() {
		return isEnable;
	}

	public void setIsEnable(Integer isEnable) {
		this.isEnable = isEnable;
	}

	public Integer getIsOnVerify() {
		return isOnVerify;
	}

	public void setIsOnVerify(Integer isOnVerify) {
		this.isOnVerify = isOnVerify;
	}

	public Integer getRetryAttemp() {
		return retryAttempt;
	}

	public void setRetryAttemp(Integer retryAttemp) {
		this.retryAttempt = retryAttemp;
	}
	
	
}
