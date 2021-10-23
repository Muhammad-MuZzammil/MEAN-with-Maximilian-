package com.corrtec.core.security.policy;

public class PolicyLookupDto {
	private long sysSeq;

	private String policyCode;

	private String policyName;

	private Long status;
	
	private String statusDescr;
	
	public PolicyLookupDto()
	{
		
	}
	public PolicyLookupDto(long sysSeq, String policyCode, String policyName, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.policyCode = policyCode;
		this.policyName = policyName;
		this.status = status;
		this.statusDescr = statusDescr;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getPolicyCode() {
		return policyCode;
	}
	public void setPolicyCode(String policyCode) {
		this.policyCode = policyCode;
	}
	public String getPolicyName() {
		return policyName;
	}
	public void setPolicyName(String policyName) {
		this.policyName = policyName;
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
