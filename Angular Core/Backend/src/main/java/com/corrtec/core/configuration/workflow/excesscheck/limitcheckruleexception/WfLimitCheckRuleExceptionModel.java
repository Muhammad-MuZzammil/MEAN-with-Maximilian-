/**
 * 
 */
package com.corrtec.core.configuration.workflow.excesscheck.limitcheckruleexception;


import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;



/**
 * The persistent class for the WF_LC_RULE_EXCEPTIONS database table.
 * 
 */

// Records in this table serve the purpose of skipping the limit checking 
// for specific actors and limitType combinations. 
// Columns IS_REPORT and IS_CHECK_INCR_EXP were removed as they are not needed at this level.

@Entity
@Table(schema = "crlmtmeta", name="WF_LC_RULE_EXCEPTIONS")
public class WfLimitCheckRuleExceptionModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="WF_LC_RULE_EXC_SYS_SEQ", unique=true, nullable=false, precision=10)
	private long sysSeq;

	@Column(name="BOOL_EXC_ROUTINE_SYS_SEQ", precision=10)
	private Long boolExcRoutineSysSeq;

	@Column(name="DL_ACTOR_SYS_SEQ", nullable=false, precision=10)
	private long dlActorSysSeq;


	@Column(name="LMT_TYPE_SYS_SEQ", precision=10)
	private Long lmtTypeSysSeq;


	@ManyToOne
	@JoinColumn(name="WC_LC_RULE_SYS_SEQ")
	private WfLimitCheckRuleModel wfLcRule;

	@OneToOne
	@JoinColumn(name="DL_ACTOR_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable=false, updatable=false)
	private SysDealActorModel dealActor;

	
	public WfLimitCheckRuleExceptionModel() {
	}

	public long getSysSeq() {
		return this.sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	
	
	public SysDealActorModel getDealActor() {
		return dealActor;
	}

	public void setDealActor(SysDealActorModel dealActor) {
		this.dealActor = dealActor;
	}

	public WfLimitCheckRuleModel getWfLcRule() {
		return this.wfLcRule;
	}

	public void setWfLcRule(WfLimitCheckRuleModel wfLcRule) {
		this.wfLcRule = wfLcRule;
	}

	public Long getBoolExcRoutineSysSeq() {
		return boolExcRoutineSysSeq;
	}

	public void setBoolExcRoutineSysSeq(Long boolExcRoutineSysSeq) {
		this.boolExcRoutineSysSeq = boolExcRoutineSysSeq;
	}

	public long getDlActorSysSeq() {
		return dlActorSysSeq;
	}

	public void setDlActorSysSeq(long dlActorSysSeq) {
		this.dlActorSysSeq = dlActorSysSeq;
	}


	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}

	
}
