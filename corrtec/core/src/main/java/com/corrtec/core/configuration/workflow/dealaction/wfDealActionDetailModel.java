package com.corrtec.core.configuration.workflow.dealaction;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.configuration.workflow.wfDealActionModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;

@Entity
@Table(schema = "crlmtmeta", name="WF_DEAL_ACTION_DETAIL")
public class wfDealActionDetailModel implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="SYS_SEQ", unique=true, nullable=false, precision=10)
	private long sysSeq;
	
	@Column(name="DL_ACTION_SYS_SEQ", nullable=false, precision=10)
	private long dealActionSysSeq;
	
	@Column(name="DL_TYPE", nullable=false, precision=10)
	private long dlType;
	
	@Column(name="ACTION_PERF_ON_LMT", nullable=false, precision=10)
	private long actionPerfOnLmt;
	
	@Column(name="ACTION_CODE", nullable=false, precision=10)
	private long actionCode;
	
	
	@Column(name="ACTION_SEQUENCE", nullable=false, precision=10)
	private long actionSequence;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "DL_ACTION_SYS_SEQ",   referencedColumnName = "DL_ACTION_SYS_SEQ" , insertable = false, updatable = false)
	private wfDealActionModel wfdealactionmodel;
	
	public wfDealActionDetailModel() {
	}

	public wfDealActionDetailModel(long sysSeq, long dealActionSysSeq, long dlType, long actionPerfOnLmt,
			long actionCode,
			long actionSequence) {
		super();
		this.sysSeq = sysSeq;
		this.dealActionSysSeq = dealActionSysSeq;
		this.dlType = dlType;
		this.actionPerfOnLmt = actionPerfOnLmt;
		this.actionCode = actionCode;
		this.actionSequence = actionSequence;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDealActionSysSeq() {
		return dealActionSysSeq;
	}

	public void setDealActionSysSeq(long dealActionSysSeq) {
		this.dealActionSysSeq = dealActionSysSeq;
	}

	public long getDlType() {
		return dlType;
	}

	public void setDlType(long dlType) {
		this.dlType = dlType;
	}

	public long getActionPerfOnLmt() {
		return actionPerfOnLmt;
	}

	public void setActionPerfOnLmt(long actionPerfOnLmt) {
		this.actionPerfOnLmt = actionPerfOnLmt;
	}

	public long getActionCode() {
		return actionCode;
	}

	public void setActionCode(long actionCode) {
		this.actionCode = actionCode;
	}

	public long getActionSequence() {
		return actionSequence;
	}

	public void setActionSequence(long actionSequence) {
		this.actionSequence = actionSequence;
	}

	public wfDealActionModel getWfdealactionmodel() {
		return wfdealactionmodel;
	}

	public void setWfdealactionmodel(wfDealActionModel wfdealactionmodel) {
		this.wfdealactionmodel = wfdealactionmodel;
	}
	
	
}
