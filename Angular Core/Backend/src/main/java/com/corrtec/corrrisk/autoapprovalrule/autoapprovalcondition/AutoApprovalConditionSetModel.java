package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.corrtec.core.base.BaseModel;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel;

/**
 * @author Asad Sheikh
 *
 */
@Entity
@Table(name = "AUTO_APP_RULE_COND_SET", schema = "corrriskadmin",
uniqueConstraints = {
		@UniqueConstraint(
				columnNames = { "CONDSET_NAME", "AUTO_APP_RULE_SYS_SEQ"  },
				name = "AUTO_APP_RULE_COND_SET_UN"
				)
		})
public class AutoApprovalConditionSetModel extends BaseModel {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "AUTO_APP_COND_SET_SYS_SEQ")
	private Long sysSeq;

	/* Relationship with PORTFOLIOLIMIT */
	@Column(name = "AUTO_APP_RULE_SYS_SEQ")
	private Long autoApprovalRuleSysSeq;

	@Column(name = "COND_RELATON")
	private String condOperator;

	@Column(name = "IS_EX")
	private Integer isExclusive;

	@Column(name = "COND_DESCR")
	private String condDescr;

	@Column(name = "CONDSET_NAME")
	private String condSetName;

	@Column(name = "CONDSET_COMMENTS")
	private String condSetComments;

	@ManyToOne(optional = true)
	@JoinColumn(name = "AUTO_APP_RULE_SYS_SEQ", referencedColumnName = "AUTO_APP_RULE_SYS_SEQ", insertable = false, updatable = false)
	private AutoApprovalRuleModel autoApprovalRuleModel;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCondOperator() {
		return condOperator;
	}

	public void setCondOperator(String condOperator) {
		this.condOperator = condOperator;
	}

	public Integer getIsExclusive() {
		return isExclusive;
	}

	public void setIsExclusive(Integer isExclusive) {
		this.isExclusive = isExclusive;
	}

	public String getCondDescr() {
		return condDescr;
	}

	public void setCondDescr(String condDescr) {
		this.condDescr = condDescr;
	}

	public Long getAutoApprovalRuleSysSeq() {
		return autoApprovalRuleSysSeq;
	}

	public void setAutoApprovalRuleSysSeq(Long autoApprovalRuleSysSeq) {
		this.autoApprovalRuleSysSeq = autoApprovalRuleSysSeq;
	}

	public AutoApprovalRuleModel getAutoApprovalRuleModel() {
		return autoApprovalRuleModel;
	}

	public void setAutoApprovalRuleModel(AutoApprovalRuleModel autoApprovalRuleModel) {
		this.autoApprovalRuleModel = autoApprovalRuleModel;
	}

	public String getCondSetName() {
		return condSetName;
	}

	public void setCondSetName(String condSetName) {
		this.condSetName = condSetName;
	}

	public String getCondSetComments() {
		return condSetComments;
	}

	public void setCondSetComments(String condSetComments) {
		this.condSetComments = condSetComments;
	}

}
