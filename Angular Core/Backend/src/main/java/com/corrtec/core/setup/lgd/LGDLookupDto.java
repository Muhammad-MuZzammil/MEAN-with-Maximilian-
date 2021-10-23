package com.corrtec.core.setup.lgd;

public class LGDLookupDto {

	private long sysSeq;

	private String lgdCode;

	private String lgdName;

	private Long status;
	
	private String statusDescr;
	
	private String cuCode;
	
	private String cuName;
	
	
	public LGDLookupDto()
	{
		
	}


	public LGDLookupDto(long sysSeq, String lgdCode, String lgdName,String cuCode, String cuName, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.lgdCode = lgdCode;
		this.lgdName = lgdName;
		this.status = status;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.statusDescr = statusDescr;
	}


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public String getLgdCode() {
		return lgdCode;
	}


	public void setLgdCode(String lgdCode) {
		this.lgdCode = lgdCode;
	}


	public String getLgdName() {
		return lgdName;
	}


	public void setLgdName(String lgdName) {
		this.lgdName = lgdName;
	}
	
	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}
	
	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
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
}
	
	