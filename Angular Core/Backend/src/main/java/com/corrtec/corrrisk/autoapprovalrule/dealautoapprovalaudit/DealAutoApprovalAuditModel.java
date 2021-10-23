/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.dealautoapprovalaudit;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * This is the model object for the DB table (CorrRiskAdmin.AUTO_APP_RULE_DEAL_LNK).
 * It stores the audit for the deals which have been approved under an auto approval / stp rule.
 * @author asadsheikh
 * @see com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel
 */

@Entity
@Table(schema = "corrriskadmin", name = "AUTO_APP_RULE_DEAL_LNK")
public class DealAutoApprovalAuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DEAL_AUTO_APP_RULE_SYS_SEQ", precision = 10, scale = 0)
	private long sysSeq;
	
	@Column(name = "DL_TYPE_SYS_SEQ", precision = 10, scale = 0)
	private long dealTypeSysSeq;
	
	@Column(name = "DL_SYS_SEQ", precision = 10, scale = 0)
	private long dealSysSeq;
	
	@Column(name = "AUTO_APP_RULE_SYS_SEQ", precision = 10, scale = 0)
	private long autoApprovalRuleSysSeq;
	
	@Column(name = "AUTO_APP_RULE_CODE", length = 16)
	private String autoApprovalRuleCode;
	
	@Column(name = "AUTO_APP_RULE_DESC", length = 500)
	private String autoApprovalRuleDescr;
	
	@Column(name = "ACTION_DATE")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	private Date actionDate;
	
	@Column(name = "WHERE_CLAUSE", length = 1000)
	private String whereClause;
	
	@Column(name = "WHERE_CLAUSE_DESCR", length = 4000)
	private String whereClauseDescr;
	
	@Column(name = "ROUTINE_LIST_CODES", length = 100)
	private String routinesListCodes;
	
	@Column(name = "ROUTINE_LIST_DESCR", length = 500)
	private String routinesListNames;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public long getAutoApprovalRuleSysSeq() {
		return autoApprovalRuleSysSeq;
	}

	public void setAutoApprovalRuleSysSeq(long autoApprovalRuleSysSeq) {
		this.autoApprovalRuleSysSeq = autoApprovalRuleSysSeq;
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

	public Date getActionDate() {
		return actionDate;
	}

	public void setActionDate(Date actionDate) {
		this.actionDate = actionDate;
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

	public String getRoutinesListCodes() {
		return routinesListCodes;
	}

	public void setRoutinesListCodes(String routinesListCodes) {
		this.routinesListCodes = routinesListCodes;
	}

	public String getRoutinesListNames() {
		return routinesListNames;
	}

	public void setRoutinesListNames(String routinesListNames) {
		this.routinesListNames = routinesListNames;
	}
	
}
