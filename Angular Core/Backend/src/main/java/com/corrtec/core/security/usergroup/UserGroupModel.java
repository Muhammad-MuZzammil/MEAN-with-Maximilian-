package com.corrtec.core.security.usergroup;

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
import javax.persistence.UniqueConstraint;
import javax.persistence.Version;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.groupprivilege.GroupPrivilegeModel;
import com.corrtec.core.security.policy.PolicyModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.security.user.UserGroupCascadeModel;

/**
 * This is the POJO / model class for security related entity named 'User Groups'
 * It has mandatory foreign key relationships with Booking Branch / Site and Policy (Security Policy) entities. <br> 
 * Furthermore, there are two other One-To-Many relationship with the Group User Cascade entity
 * & Group Privileges cascade entities.
 * 
 * @author Taimoor Adil 
 * @see com.corrtec.core.security.site.SiteModel
 * @see com.corrtec.core.security.policy.PolicyModel
 * @see com.corrtec.core.security.user.UserGroupCascadeModel
 * @see com.corrtec.core.security.groupprivilege.GroupPrivilegeModel
 */

// unique constraints added
@Entity
@Table(name = "GROUPS", schema = "crsetupadmin", uniqueConstraints = {
	@UniqueConstraint(
			columnNames = { "GRP_CODE", "SITE_SYS_SEQ"  },
			name = "UK_SITECODE_GROUPCODE_GROUPS"),
	})
public class UserGroupModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "GRP_SYS_SEQ")
	private long sysSeq;

	@NotNull
	@Column(name = "GRP_CODE", columnDefinition = "char(16)")
	private String groupCode;

	@NotNull
	@Column(name = "GRP_NAME", length = 35)
	private String groupName;

	@Column(name = "SITE_SYS_SEQ", nullable = true)
	private Long siteSysSeq;

	@Column(name = "POL_SYS_SEQ", nullable = true)
	private Long policySysSeq;

	@Column(name = "IS_REFLECT_CHG", nullable = true)
	private byte isReflectChanges;

	@Column(name = "IS_STM_GNT", nullable = true)
	private byte isStmGnt;

	@Column(name = "GRP_TYPE")
	private byte groupType;

	@ManyToOne(optional = true)
	@JoinColumn(name = "POL_SYS_SEQ", referencedColumnName = "POL_SYS_SEQ", insertable = false, updatable = false)
	private PolicyModel policyModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "SITE_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel siteModel;

	@NotNull
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@OneToMany(mappedBy = "userGroupModelPrnt")
	private List<UserGroupCascadeModel> userGroupCascadeModel;

	@OneToMany(mappedBy = "groupModel", fetch=FetchType.LAZY)
	private List<GroupPrivilegeModel> groupPrivileges;

	
	public UserGroupModel() {
	}

	public List<GroupPrivilegeModel> getGroupPrivileges() {
		return groupPrivileges;
	}
	
	public void setGroupPrivileges(List<GroupPrivilegeModel> groupPrivileges) {
		this.groupPrivileges = groupPrivileges;
	}
	
	
	public List<UserGroupCascadeModel> getUserGroupModel() {
		return userGroupCascadeModel;
	}

	public void setUserGroupModel(List<UserGroupCascadeModel> userGroupModel) {
		this.userGroupCascadeModel = userGroupModel;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public Long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public byte getIsReflectChanges() {
		return isReflectChanges;
	}

	public void setIsReflectChanges(byte isReflectChanges) {
		this.isReflectChanges = isReflectChanges;
	}

	public byte getIsStmGnt() {
		return isStmGnt;
	}

	public void setIsStmGnt(byte isStmGnt) {
		this.isStmGnt = isStmGnt;
	}

	public byte getGroupType() {
		return groupType;
	}

	public void setGroupType(byte groupType) {
		this.groupType = groupType;
	}

	public PolicyModel getPolicyModel() {
		return policyModel;
	}

	public void setPolicyModel(PolicyModel policyModel) {
		this.policyModel = policyModel;
	}

	public SiteModel getSiteModel() {
		return siteModel;
	}

	public void setSiteModel(SiteModel siteModel) {
		this.siteModel = siteModel;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "UserGroupModel [sysSeq=" + sysSeq + ", groupCode=" + groupCode + ", groupName=" + groupName
				+ ", siteSysSeq=" + siteSysSeq + ", policySysSeq=" + policySysSeq + ", isReflectChanges="
				+ isReflectChanges + ", isStmGnt=" + isStmGnt + ", groupType=" + groupType + ", policyModel="
				+ policyModel + ", siteModel=" + siteModel + ", status=" + status + ", versionNo=" + versionNo
				+ ", statusModel=" + statusModel + ", userGroupModel=" + userGroupCascadeModel + "]";
	}

}