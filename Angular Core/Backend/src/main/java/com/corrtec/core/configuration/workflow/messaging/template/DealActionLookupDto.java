package com.corrtec.core.configuration.workflow.messaging.template;

public class DealActionLookupDto {
	private long sysSeq;
	private long dlType;
	private Long taskId;
	private String taskDesc;
	private String dealTypeName;
	
	
	public DealActionLookupDto(long sysSeq, long dlType, Long taskId, String taskDesc, String dealTypeName) {
		super();
		this.sysSeq = sysSeq;
		this.dlType = dlType;
		this.taskId = taskId;
		this.taskDesc = taskDesc;
		this.dealTypeName = dealTypeName;
	}


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public long getDlType() {
		return dlType;
	}


	public void setDlType(long dlType) {
		this.dlType = dlType;
	}


	public Long getTaskId() {
		return taskId;
	}


	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}


	public String getTaskDesc() {
		return taskDesc;
	}


	public void setTaskDesc(String taskDesc) {
		this.taskDesc = taskDesc;
	}


	public String getDealTypeName() {
		return dealTypeName;
	}


	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}

}
