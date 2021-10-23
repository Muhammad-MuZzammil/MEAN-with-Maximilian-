package com.corrtec.core.security.policyprivilege;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel;
import com.corrtec.core.common.metaobjects.systask.SysTaskModel;

import com.corrtec.core.security.policy.PolicyModel;


@Table(name = "POLPRV", schema = "crsetupadmin")
@Entity
public class PolicyPrivilegeModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "POL_PRV_SYS_SEQ")
	private Long sysSeq;
		 
	@Column(name = "POL_SYS_SEQ")
	private Long policySysSeq;
		

	@Column(name = "TBL_ID")
	private long tableId;
	
	@Column(name = "TSK_ID")
	private long taskId;
	
	@Column(name = "SYSTBLETSK_SYS_SEQ", nullable=true)
	private long sysTableTaskSysSeq;
	
	@OneToOne(optional = true)
	@JoinColumn(name = "SYSTBLETSK_SYS_SEQ", referencedColumnName = "SYSTBLETSK_SYS_SEQ", insertable = false, updatable = false)
	private SysTableTaskModel sysTableTaskModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "POL_SYS_SEQ", referencedColumnName="POL_SYS_SEQ", insertable = false, updatable = false)
	private PolicyModel policyModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "TBL_ID", referencedColumnName="TBL_ID", insertable = false, updatable = false)
	private SysTableModel tableModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "TSK_ID", referencedColumnName="TSK_ID", insertable = false, updatable = false)
	private SysTaskModel taskModel;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public long getTableId() {
		return tableId;
	}

	public void setTableId(long tableId) {
		this.tableId = tableId;
	}

	public long getTaskId() {
		return taskId;
	}

	public void setTaskId(long taskId) {
		this.taskId = taskId;
	}


	public PolicyModel getPolicyModel() {
		return policyModel;
	}

	public void setPolicyModel(PolicyModel policyModel) {
		this.policyModel = policyModel;
	}

	public SysTableModel getTableModel() {
		return tableModel;
	}

	public void setTableModel(SysTableModel tableModel) {
		this.tableModel = tableModel;
	}

	public SysTaskModel getTaskModel() {
		return taskModel;
	}

	public void setTaskModel(SysTaskModel taskModel) {
		this.taskModel = taskModel;
	}

	public long getSysTableTaskSysSeq() {
		return sysTableTaskSysSeq;
	}

	public void setSysTableTaskSysSeq(long sysTableTaskSysSeq) {
		this.sysTableTaskSysSeq = sysTableTaskSysSeq;
	}

	public SysTableTaskModel getSysTableTaskModel() {
		return sysTableTaskModel;
	}

	public void setSysTableTaskModel(SysTableTaskModel sysTableTaskModel) {
		this.sysTableTaskModel = sysTableTaskModel;
	}

	
	@Override
	public String toString() {
		return "PolicyPrivilegeModel [sysSeq=" + sysSeq + ", policySysSeq=" + policySysSeq + ", tableId=" + tableId
				+ ", taskId=" + taskId + ", sysTableTaskSysSeq=" + sysTableTaskSysSeq + ", sysTableTaskModel="
				+ sysTableTaskModel + ", policyModel=" + policyModel + ", tableModel=" + tableModel + ", taskModel="
				+ taskModel + "]";
	}




	
	

	
	
	
	
	
	
}
