
package com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.core.configuration.workflow.wfDealActionModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckroutine.WfLimitCheckRoutineModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckruleexception.WfLimitCheckRuleExceptionModel;


/**
 * The persistent class for the WF_LC_RULE database table.
 * 
 */

@Entity
@Table(schema = "crlmtmeta", name="WF_LC_RULE")
public class WfLimitCheckRuleModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="WC_LC_RULE_SYS_SEQ", unique=true, nullable=false, precision=10)
	private long sysSeq;

	@Column(name="IS_CHECK_INCR_EXP", precision=1)
	private Byte isCheckIncrExp;

	@Column(name="IS_REPORT", nullable=false, precision=1)
	private Byte isReport;

	@Column(name="LC_ROUTINE_SYS_SEQ", precision=1)
	private Integer lcRoutineSysSeq;

	
	//bi-directional many-to-one association to WfDealAction
	@ManyToOne
	@JoinColumn(name="DL_ACTION_SYS_SEQ", nullable=false)
	private wfDealActionModel wfDealAction;

	//bi-directional many-to-one association to WfLmtCheckRoutine
	@ManyToOne
	@JoinColumn(name="LC_ROUTINE_SYS_SEQ", nullable=false, insertable=false, updatable=false)
	private WfLimitCheckRoutineModel wfLmtCheckRoutine;

	//bi-directional many-to-one association to WfLmtCheckRuleException
	@OneToMany(mappedBy="wfLcRule", fetch=FetchType.EAGER)
	private List<WfLimitCheckRuleExceptionModel> wfLmtCheckRuleExceptions;

	public WfLimitCheckRuleModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public wfDealActionModel getWfDealAction() {
		return wfDealAction;
	}

	public void setWfDealAction(wfDealActionModel wfDealAction) {
		this.wfDealAction = wfDealAction;
	}

	public WfLimitCheckRoutineModel getWfLmtCheckRoutine() {
		return wfLmtCheckRoutine;
	}

	public void setWfLmtCheckRoutine(WfLimitCheckRoutineModel wfLmtCheckRoutine) {
		this.wfLmtCheckRoutine = wfLmtCheckRoutine;
	}

	public List<WfLimitCheckRuleExceptionModel> getWfLmtCheckRuleExceptions() {
		return wfLmtCheckRuleExceptions;
	}

	public void setWfLmtCheckRuleExceptions(List<WfLimitCheckRuleExceptionModel> wfLmtCheckRuleExceptions) {
		this.wfLmtCheckRuleExceptions = wfLmtCheckRuleExceptions;
	}

	public Byte getIsCheckIncrExp() {
		return isCheckIncrExp;
	}

	public void setIsCheckIncrExp(Byte isCheckIncrExp) {
		this.isCheckIncrExp = isCheckIncrExp;
	}


	public Byte getIsReport() {
		return isReport;
	}

	public void setIsReport(Byte isReport) {
		this.isReport = isReport;
	}


	public Integer getLcRoutineSysSeq() {
		return lcRoutineSysSeq;
	}

	public void setLcRoutineSysSeq(Integer lcRoutineSysSeq) {
		this.lcRoutineSysSeq = lcRoutineSysSeq;
	}
	
	
	
}
