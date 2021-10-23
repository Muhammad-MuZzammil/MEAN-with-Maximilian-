package com.corrtec.core.configuration.workflow.messaging.template;

public class TokenLookupDto {
	private Long sysSeq;
	private String tokenCode;
	private String tokenDescr;
	private String statusDescr;

	public TokenLookupDto(Long sysSeq, String tokenCode, String tokenDescr, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.tokenCode = tokenCode;
		this.tokenDescr = tokenDescr;
		this.statusDescr = statusDescr;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getTokenCode() {
		return tokenCode;
	}

	public void setTokenCode(String tokenCode) {
		this.tokenCode = tokenCode;
	}

	public String getTokenDescr() {
		return tokenDescr;
	}

	public void setTokenDescr(String tokenDescr) {
		this.tokenDescr = tokenDescr;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

}
