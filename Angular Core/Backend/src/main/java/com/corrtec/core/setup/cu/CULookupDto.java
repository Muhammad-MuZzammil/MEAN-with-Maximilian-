package com.corrtec.core.setup.cu;

public class CULookupDto {

	
	private long sysSeq;
	
	private String cuCode;
	
	private String cuName;
	
	private String statusDescr;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public CULookupDto() {}
	
	public CULookupDto(long sysSeq, String cuCode, String cuName, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.statusDescr = statusDescr;
	}

	

	
	
	
}
