package com.corrtec.corrrisk.violations.common.dtos;

import java.util.Date;

public class AppViolationsDto {

	private Long dealViolationSysSeq;
	private Long dealSysSeq;
	private String contRefNo;
	private String dealStatus;
	private String user;
	private Date appDate;
	private String comments;
	private Byte isExtApprover;
	private String externalComments;

	public AppViolationsDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AppViolationsDto(Long dealViolationSysSeq, Long dealSysSeq, String contRefNo, String dealStatus, String user,
			Date appDate, String comments, Byte isExtApprover, String externalComments) {
		super();
		this.dealViolationSysSeq = dealViolationSysSeq;
		this.dealSysSeq = dealSysSeq;
		this.contRefNo = contRefNo;
		this.dealStatus = dealStatus;
		this.user = user;
		this.appDate = appDate;
		this.comments = comments;
		this.isExtApprover = isExtApprover;
		this.externalComments = externalComments;
	}

	public Long getDealViolationSysSeq() {
		return dealViolationSysSeq;
	}

	public void setDealViolationSysSeq(Long dealViolationSysSeq) {
		this.dealViolationSysSeq = dealViolationSysSeq;
	}

	public Long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public String getContRefNo() {
		return contRefNo;
	}

	public void setContRefNo(String contRefNo) {
		this.contRefNo = contRefNo;
	}

	public String getDealStatus() {
		return dealStatus;
	}

	public void setDealStatus(String dealStatus) {
		this.dealStatus = dealStatus;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public Date getAppDate() {
		return appDate;
	}

	public void setAppDate(Date appDate) {
		this.appDate = appDate;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Byte getIsExtApprover() {
		return isExtApprover;
	}

	public void setIsExtApprover(Byte isExtApprover) {
		this.isExtApprover = isExtApprover;
	}

	public String getExternalComments() {
		return externalComments;
	}

	public void setExternalComments(String externalComments) {
		this.externalComments = externalComments;
	}
	
	
}
