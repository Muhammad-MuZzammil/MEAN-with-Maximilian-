/**
 * 
 */
package com.corrtec.core.configuration.workflow.excesscheck.limitcheckroutine;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;


/**
 * The persistent class for the WF_LC_ROUTINE database table.
 * 
 */

@Entity
@Table(schema = "crlmtmeta", name="WF_LC_ROUTINE")
public class WfLimitCheckRoutineModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="LC_ROUTINE_SYS_SEQ", unique=true, nullable=false, precision=10)
	private long sysSeq;

	@Column(name="LC_ROUTINE_CODE", nullable=false, length=35)
	private String lcRoutineCode;

	@Column(name="LC_ROUTINE_DESCR", nullable=false, length=100)
	private String lcRoutineDescr;

	// THIS COLUMN IS USED TO IDENTIFY THE ROUTINES THAT OWN THE IS_REPORT FLAG, 
	// ONLY THE IS_REPORT FLAGS FROM THESE ROWS WOULD BE USED TO STORE IN THE 
	// VIOLATION TABLES, OTHER ROUTINES IS_REPORT FLAG WOULD BE IGNORED
	@Column(name="LC_IS_OWNS_IS_REPORT", nullable=false, precision=1)
	private Byte isOwnsIsReportFlag;


	public WfLimitCheckRoutineModel() {
	}

	public long getSysSeq() {
		return this.sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getLcRoutineCode() {
		return this.lcRoutineCode;
	}

	public void setLcRoutineCode(String lcRoutineCode) {
		this.lcRoutineCode = lcRoutineCode;
	}

	public String getLcRoutineDescr() {
		return this.lcRoutineDescr;
	}

	public void setLcRoutineDescr(String lcRoutineDescr) {
		this.lcRoutineDescr = lcRoutineDescr;
	}

	public Byte getIsOwnsIsReportFlag() {
		return isOwnsIsReportFlag;
	}

	public void setIsOwnsIsReportFlag(Byte isOwnsIsReportFlag) {
		this.isOwnsIsReportFlag = isOwnsIsReportFlag;
	}
	

}
