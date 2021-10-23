package com.corrtec.core.configuration.scheduling.scheduler;

public class ProcessScheduleLookupDto {
	private long sysSeq;

	private String processCode;
	
	private String processName;

	public ProcessScheduleLookupDto(long sysSeq, String processCode, String processName) {
		super();
		this.sysSeq = sysSeq;
		this.processCode = processCode;
		this.processName = processName;
	}

	public ProcessScheduleLookupDto() {
		super();
		// TODO Auto-generated constructor stub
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
	
	
	
	
	
}
