package com.corrtec.core.setup.clienttype;

public class ClientTypeLookupDto {
	private long sysSeq;

	private String ctCode;

	private String ctName;

	private int status;

	private String statusDescr;

	public ClientTypeLookupDto() {

	}

	public ClientTypeLookupDto(long sysSeq, String ctCode, String ctName, int status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.ctCode = ctCode;
		this.ctName = ctName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCtCode() {
		return ctCode;
	}

	public void setCtCode(String ctCode) {
		this.ctCode = ctCode;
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

	public String getCtName() {
		return ctName;
	}

	public void setCtName(String ctName) {
		this.ctName = ctName;
	}

}
