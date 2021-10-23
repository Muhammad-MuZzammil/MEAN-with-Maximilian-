package com.corrtec.core.configuration.workflow.messaging.template;

import javax.persistence.Column;
import javax.persistence.Version;

public class MessageTemplateDetailDto {
	private Long sysSeq;
	private Long taskId;
	private String taskDesc;
	private Integer dealActionSysSeq;
	private Integer dealTypeSysSeq;
	private String dealTypeName;
	private String dealTypeCode;
	private String statusDescr;
	private String templateCode;
	private String templateDesc;
	private String msgSubject;
	private String msgDetail;
	private Byte generateEmail;
	private Byte disabled;
	private int status;
	private int versionNo;
	
	
	public Long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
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
	public Integer getDealActionSysSeq() {
		return dealActionSysSeq;
	}
	public void setDealActionSysSeq(Integer dealActionSysSeq) {
		this.dealActionSysSeq = dealActionSysSeq;
	}
	public Integer getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}
	public void setDealTypeSysSeq(Integer dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}
	public String getDealTypeName() {
		return dealTypeName;
	}
	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}
	public String getDealTypeCode() {
		return dealTypeCode;
	}
	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public String getTemplateCode() {
		return templateCode;
	}
	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}
	public String getTemplateDesc() {
		return templateDesc;
	}
	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}
	public String getMsgSubject() {
		return msgSubject;
	}
	public void setMsgSubject(String msgSubject) {
		this.msgSubject = msgSubject;
	}
	public String getMsgDetail() {
		return msgDetail;
	}
	public void setMsgDetail(String msgDetail) {
		this.msgDetail = msgDetail;
	}
	public Byte getGenerateEmail() {
		return generateEmail;
	}
	public void setGenerateEmail(Byte generateEmail) {
		this.generateEmail = generateEmail;
	}
	public Byte getDisabled() {
		return disabled;
	}
	public void setDisabled(Byte disabled) {
		this.disabled = disabled;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	

}
