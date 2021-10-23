package com.corrtec.corrrisk.common;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ApprovalDetailDto {
	
	private Long dealSysSeq;
	
	// first approver
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	private Date firstApprDate;
	
	private Long firstApprUserSysSeq;
	private String firstApprUsername;
	
	// second approver
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	private Date secndApprDate;
	
	private Long secndApprUserSysSeq;
	private String secndApprUsername;

	public ApprovalDetailDto() {
		
	}
	
	public ApprovalDetailDto(Long dealSysSeq, Date firstApprDate, Long firstApprUserSysSeq,
			String firstApprUsername, Date secndApprDate, Long secndApprUserSysSeq, String secndApprUsername) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.firstApprDate = firstApprDate;
		this.firstApprUserSysSeq = firstApprUserSysSeq;
		this.firstApprUsername = firstApprUsername;
		this.secndApprDate = secndApprDate;
		this.secndApprUserSysSeq = secndApprUserSysSeq;
		this.secndApprUsername = secndApprUsername;
	}

	public Long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public Date getFirstApprDate() {
		return firstApprDate;
	}

	public void setFirstApprDate(Date firstApprDate) {
		this.firstApprDate = firstApprDate;
	}

	public Long getFirstApprUserSysSeq() {
		return firstApprUserSysSeq;
	}

	public void setFirstApprUserSysSeq(Long firstApprUserSysSeq) {
		this.firstApprUserSysSeq = firstApprUserSysSeq;
	}

	public String getFirstApprUsername() {
		return firstApprUsername;
	}

	public void setFirstApprUsername(String firstApprUsername) {
		this.firstApprUsername = firstApprUsername;
	}

	public Date getSecndApprDate() {
		return secndApprDate;
	}

	public void setSecndApprDate(Date secndApprDate) {
		this.secndApprDate = secndApprDate;
	}

	public Long getSecndApprUserSysSeq() {
		return secndApprUserSysSeq;
	}

	public void setSecndApprUserSysSeq(Long secndApprUserSysSeq) {
		this.secndApprUserSysSeq = secndApprUserSysSeq;
	}

	public String getSecndApprUsername() {
		return secndApprUsername;
	}

	public void setSecndApprUsername(String secndApprUsername) {
		this.secndApprUsername = secndApprUsername;
	}
}
