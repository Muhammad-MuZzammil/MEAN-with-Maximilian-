package com.corrtec.core.setup.counterpartytype;

public class CounterPartyTypeLookupDto {
	private long sysSeq;

	private String cptypeCode;

	private String cptypeName;

	private Long status;
	
	private String statusDescr;

	public CounterPartyTypeLookupDto()
	{
		
	}
	
	public CounterPartyTypeLookupDto(long sysSeq, String cptypeCode, String cptypeName, Long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.cptypeCode = cptypeCode;
		this.cptypeName = cptypeName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCptypeCode() {
		return cptypeCode;
	}

	public void setCptypeCode(String cptypeCode) {
		this.cptypeCode = cptypeCode;
	}

	public String getCptypeName() {
		return cptypeName;
	}

	public void setCptypeName(String cptypeName) {
		this.cptypeName = cptypeName;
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
