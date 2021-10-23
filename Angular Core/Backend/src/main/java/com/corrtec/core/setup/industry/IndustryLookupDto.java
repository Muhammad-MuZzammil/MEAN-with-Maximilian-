package com.corrtec.core.setup.industry;

public class IndustryLookupDto {

	private long sysSeq;

	private String indCode;

	private String indName;

	private int status;

	private String statusDescr;

	public IndustryLookupDto() {

	}

	public IndustryLookupDto(long sysSeq, String indCode, String indName, int status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.indCode = indCode;
		this.indName = indName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getIndCode() {
		return indCode;
	}

	public void setIndCode(String indCode) {
		this.indCode = indCode;
	}

	public String getIndName() {
		return indName;
	}

	public void setIndName(String indName) {
		this.indName = indName;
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
