package com.corrtec.core.setup.applicant;

public class ApplicantLookupDto {

	private Long sysSeq;

	private String appCode;

	private String appName;

	private int status;

	private String statusDescr;

	public ApplicantLookupDto() {

	}

	public ApplicantLookupDto(Long sysSeq, String appCode, String appName, int status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.appCode = appCode;
		this.appName = appName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getAppCode() {
		return appCode;
	}

	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
}
