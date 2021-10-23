package com.corrtec.core.security.groupprivilege;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
import com.corrtec.core.security.policyprivilege.PolicyPrivilegeModel;
import com.corrtec.core.security.usergroup.UserGroupModel;

@Table(name = "GRP_PRV", schema = "crsetupadmin")
@Entity
public class GroupPrivilegeModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "GRP_PRV_SYS_SEQ")
	private long sysSeq;

	@Column(name = "POL_SYS_SEQ")
	private long policySysSeq;

	@Column(name = "GRP_SYS_SEQ")
	private long groupSysSeq;

	@Column(name = "SYSTBLETSK_SYS_SEQ", nullable=true)
	private long sysTableTaskSysSeq;

	@Column(name = "TBL_ID")
	private long tableId;

	@Column(name = "TSK_ID")
	private long taskId;

	@OneToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SYSTBLETSK_SYS_SEQ", referencedColumnName = "SYSTBLETSK_SYS_SEQ", insertable = false, updatable = false)
	private SysTableTaskModel sysTableTaskModel;


	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "POL_SYS_SEQ", referencedColumnName = "POL_SYS_SEQ", insertable = false, updatable = false)
	private PolicyModel policyModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "GRP_SYS_SEQ", referencedColumnName = "GRP_SYS_SEQ", insertable = false, updatable = false)
	private UserGroupModel groupModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TBL_ID", referencedColumnName = "TBL_ID", insertable = false, updatable = false)
	private SysTableModel tableModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TSK_ID", referencedColumnName = "TSK_ID", insertable = false, updatable = false)
	private SysTaskModel taskModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(long policySysSeq) {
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

	public long getSysTableTaskSysSeq() {
		return sysTableTaskSysSeq;
	}

	public void setSysTableTaskSysSeq(long sysTableTaskSysSeq) {
		this.sysTableTaskSysSeq = sysTableTaskSysSeq;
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

	public long getGroupSysSeq() {
		return groupSysSeq;
	}

	public void setGroupSysSeq(long groupSysSeq) {
		this.groupSysSeq = groupSysSeq;
	}

	public UserGroupModel getGroupModel() {
		return groupModel;
	}

	public void setGroupModel(UserGroupModel groupModel) {
		this.groupModel = groupModel;
	}
	
	public SysTableTaskModel getSysTableTaskModel() {
		return sysTableTaskModel;
	}

	public void setSysTableTaskModel(SysTableTaskModel sysTableTaskModel) {
		this.sysTableTaskModel = sysTableTaskModel;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((groupModel == null) ? 0 : groupModel.hashCode());
		result = prime * result + (int) (groupSysSeq ^ (groupSysSeq >>> 32));
		result = prime * result + ((policyModel == null) ? 0 : policyModel.hashCode());
		result = prime * result + (int) (policySysSeq ^ (policySysSeq >>> 32));
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + (int) (sysTableTaskSysSeq ^ (sysTableTaskSysSeq >>> 32));
		result = prime * result + (int) (tableId ^ (tableId >>> 32));
		result = prime * result + ((tableModel == null) ? 0 : tableModel.hashCode());
		result = prime * result + (int) (taskId ^ (taskId >>> 32));
		result = prime * result + ((taskModel == null) ? 0 : taskModel.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GroupPrivilegeModel other = (GroupPrivilegeModel) obj;
		if (groupModel == null) {
			if (other.groupModel != null)
				return false;
		} else if (!groupModel.equals(other.groupModel))
			return false;
		if (groupSysSeq != other.groupSysSeq)
			return false;
		if (policyModel == null) {
			if (other.policyModel != null)
				return false;
		} else if (!policyModel.equals(other.policyModel))
			return false;
		if (policySysSeq != other.policySysSeq)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (sysTableTaskSysSeq != other.sysTableTaskSysSeq)
			return false;
		if (tableId != other.tableId)
			return false;
		if (tableModel == null) {
			if (other.tableModel != null)
				return false;
		} else if (!tableModel.equals(other.tableModel))
			return false;
		if (taskId != other.taskId)
			return false;
		if (taskModel == null) {
			if (other.taskModel != null)
				return false;
		} else if (!taskModel.equals(other.taskModel))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "GroupPrivilegeModel [sysSeq=" + sysSeq + ", policySysSeq=" + policySysSeq + ", groupSysSeq="
				+ groupSysSeq + ", sysTableTaskSysSeq=" + sysTableTaskSysSeq + ", tableId=" + tableId + ", taskId="
				+ taskId + ", policyModel=" + policyModel + ", groupModel=" + groupModel + ", tableModel=" + tableModel
				+ ", taskModel=" + taskModel + "]";
	}

}
