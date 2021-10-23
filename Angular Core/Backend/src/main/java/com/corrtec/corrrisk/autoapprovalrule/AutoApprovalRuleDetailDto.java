/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule;

import java.io.Serializable;

/**
 * The Dto for the Auto Approval / STP Rule Master (AUTO_APP_RULE database
 * table). It is to be used in the Upper section of the Auto Approval Detail
 * screen.
 * 
 * @author Asad Sheikh
 * @see com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel
 */

@SuppressWarnings("serial")
public class AutoApprovalRuleDetailDto implements Serializable {

	private Long sysSeq;

	private String autoApprovalRuleCode;

	private String autoApprovalRuleDescr;

	private int priority;

	private int status;

	private String statusDescr;

	private int versionNo;

	private String whereClause;

	private String whereClauseDescr;

	private Long rulModAppSysSeq;

	private String ruleModeAppName;

	private String conditionSetOperator;
	
	public AutoApprovalRuleDetailDto() {
		
	}
	
	public AutoApprovalRuleDetailDto(Long sysSeq, String autoApprovalRuleCode, String autoApprovalRuleDescr,
			int priority, int status, String statusDescr, int versionNo, String whereClause, String whereClauseDescr,
			Long rulModAppSysSeq, String ruleModeAppName, String conditionSetOperator) {
		super();
		this.sysSeq = sysSeq;
		this.autoApprovalRuleCode = autoApprovalRuleCode;
		this.autoApprovalRuleDescr = autoApprovalRuleDescr;
		this.priority = priority;
		this.status = status;
		this.statusDescr = statusDescr;
		this.versionNo = versionNo;
		this.whereClause = whereClause;
		this.whereClauseDescr = whereClauseDescr;
		this.rulModAppSysSeq = rulModAppSysSeq;
		this.ruleModeAppName = ruleModeAppName;
		this.conditionSetOperator = conditionSetOperator;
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

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public String getWhereClause() {
		return whereClause;
	}

	public void setWhereClause(String whereClause) {
		this.whereClause = whereClause;
	}

	public String getWhereClauseDescr() {
		return whereClauseDescr;
	}

	public void setWhereClauseDescr(String whereClauseDescr) {
		this.whereClauseDescr = whereClauseDescr;
	}

	public Long getRulModAppSysSeq() {
		return rulModAppSysSeq;
	}

	public void setRulModAppSysSeq(Long rulModAppSysSeq) {
		this.rulModAppSysSeq = rulModAppSysSeq;
	}

	public String getRuleModeAppName() {
		return ruleModeAppName;
	}

	public void setRuleModeAppName(String ruleModeAppName) {
		this.ruleModeAppName = ruleModeAppName;
	}

	public String getConditionSetOperator() {
		return conditionSetOperator;
	}

	public void setConditionSetOperator(String conditionSetOperator) {
		this.conditionSetOperator = conditionSetOperator;
	}

}
