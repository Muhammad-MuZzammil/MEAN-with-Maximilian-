package com.corrtec.core.security.policy;

/**
 * This is the Dto for the Grid Screen of the security entity 'Security Policy' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Taimoor Adil
 * @see com.corrtec.core.security.policy.PolicyModel
 */
public class PolicyGridDto {
	
	private long sysSeq;

	private String policyCode;

	private String policyName;

	private String statusDescr;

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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
		

}
