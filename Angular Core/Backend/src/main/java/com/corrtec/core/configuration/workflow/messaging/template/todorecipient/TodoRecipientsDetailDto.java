package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

import javax.persistence.Column;

public class TodoRecipientsDetailDto {
	private long sysSeq;
	private Integer msgTemplateSysSeq;	
	private Integer grpSysSeq;
	private String statusDescr;
//	private String groupCode;
//	private String groupName;
//	
//	
//	public String getGroupName() {
//		return groupName;
//	}
//	public void setGroupName(String groupName) {
//		this.groupName = groupName;
//	}
//	public String getGroupCode() {
//		return groupCode;
//	}
//	public void setGroupCode(String groupCode) {
//		this.groupCode = groupCode;
//	}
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
