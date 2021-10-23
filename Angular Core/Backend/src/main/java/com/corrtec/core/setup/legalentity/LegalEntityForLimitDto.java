package com.corrtec.core.setup.legalentity;

public class LegalEntityForLimitDto {

	private long sysSeq;

	private String leCode;

	private String leName;
	
	private long cuSysSeq;
	
	private String cuCode;
	
	private String cuName;
	
	private Long status;
	
	private String statusDescr;

	public LegalEntityForLimitDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	



	public LegalEntityForLimitDto(long sysSeq, String leCode, String leName, long cuSysSeq, String cuCode,
			String cuName, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.status = status;
		this.statusDescr = statusDescr;
	}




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

	public long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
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
