package com.corrtec.core.setup.currency;

import java.math.BigDecimal;

public class CurrencyLookupDto {

	private long sysSeq;

	private String ccyCode;

	private String ccyName;

	private Long status;
	
	private BigDecimal avgRate;
	
	private String statusDescr;
	
	public CurrencyLookupDto() {

	}
	
	
	
	public BigDecimal getAvgRate() {
		return avgRate;
	}



	public void setAvgRate(BigDecimal avgRate) {
		this.avgRate = avgRate;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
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



	public CurrencyLookupDto(long sysSeq, String ccyCode, String ccyName, Long status, BigDecimal avgRate,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.ccyCode = ccyCode;
		this.ccyName = ccyName;
		this.status = status;
		this.avgRate = avgRate;
		this.statusDescr = statusDescr;
	}

	
	

}
