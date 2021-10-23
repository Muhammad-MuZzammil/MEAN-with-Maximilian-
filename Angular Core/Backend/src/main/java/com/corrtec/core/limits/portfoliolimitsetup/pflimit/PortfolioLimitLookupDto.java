package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

public class PortfolioLimitLookupDto {

	private long sysSeq;

	private String portfolioCode;
	
	private String portfolioName;
	
	private long status;
	
	private String statusDescr;

	
	
	
	public PortfolioLimitLookupDto(long sysSeq, String portfolioCode, String portfolioName, long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.portfolioCode = portfolioCode;
		this.portfolioName = portfolioName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getPortfolioCode() {
		return portfolioCode;
	}

	public void setPortfolioCode(String portfolioCode) {
		this.portfolioCode = portfolioCode;
	}

	public String getPortfolioName() {
		return portfolioName;
	}

	public void setPortfolioName(String portfolioName) {
		this.portfolioName = portfolioName;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	
	
	
}
