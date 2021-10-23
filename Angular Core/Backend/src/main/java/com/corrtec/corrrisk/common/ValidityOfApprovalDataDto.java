package com.corrtec.corrrisk.common;

import java.util.Date;

public class ValidityOfApprovalDataDto {
	
	private Long dealSysSeq;
	
	private Date appValDate;
	
	private int versionNo;
	
	private String statusDescr;

	public ValidityOfApprovalDataDto()
	{
		
	}

	public ValidityOfApprovalDataDto(Long dealSysSeq, Date appValDate, int versionNo, String statusDescr) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.appValDate = appValDate;
		this.versionNo = versionNo;
		this.statusDescr = statusDescr;
	}

	public Long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public Date getAppValDate() {
		return appValDate;
	}

	public void setAppValDate(Date appValDate) {
		this.appValDate = appValDate;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	
	
	
	
}
