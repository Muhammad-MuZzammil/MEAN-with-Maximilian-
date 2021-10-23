/**
 * 
 */
package com.corrtec.core.configuration.workflow;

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

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.common.metaobjects.systask.SysTaskModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;


/**
 * The persistent class for the WF_DEAL_ACTION database table.
 * 
 */

@Entity
@Table(schema = "crlmtmeta", name="WF_DEAL_ACTION")
public class wfDealActionModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="DL_ACTION_SYS_SEQ", unique=true, nullable=false, precision=10)
	private long sysSeq;

	@Column(name="DL_TYPE", nullable=false, precision=10)
	private long dlType;
	
	
	@Column(name="TSK_ID", nullable=true, precision=22)
	private Long taskId;

	@Column(name="FROM_STATUS", nullable=false, precision=10)
	private long fromStatus;

	@Column(name="IS_ACCOUNTING_ENABLED", nullable=false, precision=1)
	private int isAccountingEnabled;

	@Column(name="IS_LMT_BLOCK_ENABLED", nullable=false, precision=1)
	private int isLmtBlockEnabled;

	@Column(name="IS_LMT_CHECK_ENABLED", nullable=false, precision=1)
	private int isLmtCheckEnabled;

	@Column(name="IS_MSG_ENABLED", nullable=false, precision=1)
	private int isMsgEnabled;

	@Column(name="TO_STATUS", nullable=false, precision=10)
	private long toStatus;

	@ManyToOne(optional = true)
	@JoinColumn(name = "FROM_STATUS", referencedColumnName = "STS_SYS_SEQ", 
	insertable = false, updatable = false)
	private StatusModel fromStatusModel;

	@ManyToOne(optional=true)
	@JoinColumn(name = "TO_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel toStatusModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "DL_TYPE", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel dealTypeModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "TSK_ID", referencedColumnName="TSK_ID", insertable = false, updatable = false)
	private SysTaskModel taskModel;

	
//	//bi-directional many-to-one association to WfLmtCheckRule
//	@OneToMany(mappedBy="wfDealAction", fetch=FetchType.EAGER)
//	private List<WfLimitCheckRuleModel> wfLcRules;

	public wfDealActionModel() {
	}


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public long getDlType() {
		return dlType;
	}


	public void setDlType(long dlType) {
		this.dlType = dlType;
	}


	public Long getTaskId() {
		return taskId;
	}


	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}


	public long getFromStatus() {
		return fromStatus;
	}


	public void setFromStatus(long fromStatus) {
		this.fromStatus = fromStatus;
	}


	public int getIsAccountingEnabled() {
		return isAccountingEnabled;
	}


	public void setIsAccountingEnabled(int isAccountingEnabled) {
		this.isAccountingEnabled = isAccountingEnabled;
	}


	public int getIsLmtBlockEnabled() {
		return isLmtBlockEnabled;
	}


	public void setIsLmtBlockEnabled(int isLmtBlockEnabled) {
		this.isLmtBlockEnabled = isLmtBlockEnabled;
	}


	public int getIsLmtCheckEnabled() {
		return isLmtCheckEnabled;
	}


	public void setIsLmtCheckEnabled(int isLmtCheckEnabled) {
		this.isLmtCheckEnabled = isLmtCheckEnabled;
	}


	public int getIsMsgEnabled() {
		return isMsgEnabled;
	}


	public void setIsMsgEnabled(int isMsgEnabled) {
		this.isMsgEnabled = isMsgEnabled;
	}


	public long getToStatus() {
		return toStatus;
	}


	public void setToStatus(long toStatus) {
		this.toStatus = toStatus;
	}


	public StatusModel getFromStatusModel() {
		return fromStatusModel;
	}


	public void setFromStatusModel(StatusModel fromStatusModel) {
		this.fromStatusModel = fromStatusModel;
	}


	public StatusModel getToStatusModel() {
		return toStatusModel;
	}


	public void setToStatusModel(StatusModel toStatusModel) {
		this.toStatusModel = toStatusModel;
	}


	public SysDealtypeModel getDealTypeModel() {
		return dealTypeModel;
	}


	public void setDealTypeModel(SysDealtypeModel dealTypeModel) {
		this.dealTypeModel = dealTypeModel;
	}


	public SysTaskModel getTaskModel() {
		return taskModel;
	}


	public void setTaskModel(SysTaskModel taskModel) {
		this.taskModel = taskModel;
	}


		
}
