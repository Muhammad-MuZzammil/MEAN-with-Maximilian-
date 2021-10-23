package com.corrtec.core.setup.ucr;

public class UCRGridDto {

	private long sysSeq;
	private String ucrCode;
	private String ucrDescr;
	private String statusDescr;
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getUcrCode() {
		return ucrCode;
	}
	public void setUcrCode(String ucrCode) {
		this.ucrCode = ucrCode;
	}
	public String getUcrDescr() {
		return ucrDescr;
	}
	public void setUcrDescr(String ucrDescr) {
		this.ucrDescr = ucrDescr;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public UCRGridDto(long sysSeq, String ucrCode, String ucrDescr, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.ucrCode = ucrCode;
		this.ucrDescr = ucrDescr;
		this.statusDescr = statusDescr;
	}
	public UCRGridDto() {
		
	}
	
	
	
	
	
	
}
