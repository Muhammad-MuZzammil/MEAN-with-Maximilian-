package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

public class TodoRecipientDto {


	private long sysSeq;
	private Integer msgTemplateSysSeq;	
	private Integer grpSysSeq;
	private String statusDescr;
	private String groupCode;
	private String groupName;
	
	public TodoRecipientDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public TodoRecipientDto(long sysSeq, Integer msgTemplateSysSeq, Integer grpSysSeq, String statusDescr,
			String groupCode, String groupName) {
		super();
		this.sysSeq = sysSeq;
		this.msgTemplateSysSeq = msgTemplateSysSeq;
		this.grpSysSeq = grpSysSeq;
		this.statusDescr = statusDescr;
		this.groupCode = groupCode;
		this.groupName = groupName;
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
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public String getGroupCode() {
		return groupCode;
	}
	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	
	
	
}
