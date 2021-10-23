package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

public class TodoRecipientsGridDto {
	private long sysSeq;
	private Integer msgTemplateSysSeq;
	private Integer grpSysSeq;
	private String statusDescr;
	
	
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public Integer getMsgTemplateSysSeq() {
		return msgTemplateSysSeq;
	}
	public void setMsgTemplateSysSeq(Integer msgTemplateSysSeq) {
		this.msgTemplateSysSeq = msgTemplateSysSeq;
	}
	public Integer getGrpSysSeq() {
		return grpSysSeq;
	}
	public void setGrpSysSeq(Integer grpSysSeq) {
		this.grpSysSeq = grpSysSeq;
	}
}
