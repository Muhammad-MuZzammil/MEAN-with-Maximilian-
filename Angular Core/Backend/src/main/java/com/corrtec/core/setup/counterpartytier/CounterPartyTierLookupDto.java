package com.corrtec.core.setup.counterpartytier;

public class CounterPartyTierLookupDto {
	private long sysSeq;

	private String cptierCode;

	private String cptierName;

	private Long status;
	
	private String statusDescr;

	public CounterPartyTierLookupDto()
	{
		
	}
	
	public CounterPartyTierLookupDto(long sysSeq, String cptierCode, String cptierName, Long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.cptierCode = cptierCode;
		this.cptierName = cptierName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCptierCode() {
		return cptierCode;
	}

	public void setCptierCode(String cptierCode) {
		this.cptierCode = cptierCode;
	}

	public String getCptierName() {
		return cptierName;
	}

	public void setCptierName(String cptierName) {
		this.cptierName = cptierName;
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
