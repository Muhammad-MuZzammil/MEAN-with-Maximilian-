package com.corrtec.corrrisk.messaging.common.email;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class FailedEmailGridDto {
	private long sysSeq;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date dateStamp;
	private String dealInfo;
	private String smtpErrorMsg;

	public FailedEmailGridDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FailedEmailGridDto(long sysSeq, Date dateStamp, String dealInfo, String smtpErrorMsg) {
		super();
		this.sysSeq = sysSeq;
		this.dateStamp = dateStamp;
		this.dealInfo = dealInfo;
		this.smtpErrorMsg = smtpErrorMsg;
	}

	
	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Date getDateStamp() {
		return dateStamp;
	}

	public void setDateStamp(Date dateStamp) {
		this.dateStamp = dateStamp;
	}

	public String getDealInfo() {
		return dealInfo;
	}

	public void setDealInfo(String dealInfo) {
		this.dealInfo = dealInfo;
	}

	public String getSmtpErrorMsg() {
		return smtpErrorMsg;
	}

	public void setSmtpErrorMsg(String smtpErrorMsg) {
		this.smtpErrorMsg = smtpErrorMsg;
	}

	
	
}
