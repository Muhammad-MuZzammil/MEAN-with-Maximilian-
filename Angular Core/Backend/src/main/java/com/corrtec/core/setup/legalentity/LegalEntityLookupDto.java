package com.corrtec.core.setup.legalentity;

public class LegalEntityLookupDto {
	
	private long sysSeq;

	private String leCode;

	private String leName;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public LegalEntityLookupDto(long sysSeq, String leCode, String leName, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	private Long status;
	
	private String statusDescr;
	
	public LegalEntityLookupDto() {
		
	}
	
	
}
