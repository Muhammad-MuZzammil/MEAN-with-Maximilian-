/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckroutine.WfLimitCheckRoutineModel;
import com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/*
**
* @author Asad Sheikh
* This is the master class file for the auto approval / stp routine.
* @see com.corrtec.core.configuration.ruleEngine.rulemodeappfor.RuleModeAppForModel
*/

@Entity
@Table(schema = "corrriskadmin", name = "AUTO_APP_RULE_ROUTINE")
public class AutoApprovalRoutineModel extends BaseModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "AUTO_APP_RULE_RT_SYS_SEQ", precision = 10, scale = 0)
	private long sysSeq;

	@Column(name = "AUTO_APP_RULE_SYS_SEQ", precision = 10, scale = 0)
	private long autoApprovalRuleSysSeq;

	@Column(name = "LC_ROUTINE_SYS_SEQ", precision = 10, scale = 0)
	private long wfLimitCheckRoutineSysSeq;

	@JsonIgnore
	@ManyToOne(optional = true)
	@JoinColumn(name = "AUTO_APP_RULE_SYS_SEQ", referencedColumnName = "AUTO_APP_RULE_SYS_SEQ", insertable = false, updatable = false)
	private AutoApprovalRuleModel autoAppRuleModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "LC_ROUTINE_SYS_SEQ", referencedColumnName = "LC_ROUTINE_SYS_SEQ", insertable = false, updatable = false)
	private WfLimitCheckRoutineModel wfLimitCheckRoutineModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getAutoApprovalRuleSysSeq() {
		return autoApprovalRuleSysSeq;
	}

	public void setAutoApprovalRuleSysSeq(long autoApprovalRuleSysSeq) {
		this.autoApprovalRuleSysSeq = autoApprovalRuleSysSeq;
	}

	public long getWfLimitCheckRoutineSysSeq() {
		return wfLimitCheckRoutineSysSeq;
	}

	public void setWfLimitCheckRoutineSysSeq(long wfLimitCheckRoutineSysSeq) {
		this.wfLimitCheckRoutineSysSeq = wfLimitCheckRoutineSysSeq;
	}

	public AutoApprovalRuleModel getAutoAppRuleModel() {
		return autoAppRuleModel;
	}

	public void setAutoAppRuleModel(AutoApprovalRuleModel autoAppRuleModel) {
		this.autoAppRuleModel = autoAppRuleModel;
	}

	public WfLimitCheckRoutineModel getWfLimitCheckRoutineModel() {
		return wfLimitCheckRoutineModel;
	}

	public void setWfLimitCheckRoutineModel(WfLimitCheckRoutineModel wfLimitCheckRoutineModel) {
		this.wfLimitCheckRoutineModel = wfLimitCheckRoutineModel;
	}

}