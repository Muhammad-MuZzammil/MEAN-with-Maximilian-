package com.corrtec.corrrisk.autoapprovalrule;

import java.io.Serializable;

/**
 * The Dto for the Auto Approval / STP Rule Grid (AUTO_APP_RULE database table).
 * It is to be used in the Grid section of the Auto Approval Module.
 * 
 * @author Asad Sheikh
 * @see com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel
 */

@SuppressWarnings("serial")
public class AutoApprovalRuleGridDto implements Serializable {

	private Long sysSeq;

	private String autoApprovalRuleCode;

	private String autoApprovalRuleDescr;

	private int priority;

	private int status;

	private String statusDescr;

	public AutoApprovalRuleGridDto() {
		
	}
	
	public AutoApprovalRuleGridDto(Long sysSeq, String autoApprovalRuleCode, String autoApprovalRuleDescr, int priority,
			int status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.autoApprovalRuleCode = autoApprovalRuleCode;
		this.autoApprovalRuleDescr = autoApprovalRuleDescr;
		this.priority = priority;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getAutoApprovalRuleCode() {
		return autoApprovalRuleCode;
	}

	public void setAutoApprovalRuleCode(String autoApprovalRuleCode) {
		this.autoApprovalRuleCode = autoApprovalRuleCode;
	}

	public String getAutoApprovalRuleDescr() {
		return autoApprovalRuleDescr;
	}

	public void setAutoApprovalRuleDescr(String autoApprovalRuleDescr) {
		this.autoApprovalRuleDescr = autoApprovalRuleDescr;
	}

	public int getPriority() {
		return priority;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

}
