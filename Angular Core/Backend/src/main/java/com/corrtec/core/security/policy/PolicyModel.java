package com.corrtec.core.security.policy;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for security related entity named 'Security Policy'. <br>
 * The Policy entity is merely a parent entity for holding Privileges to be used in PolicyPrivilege and Group Privilege entities. 
 * @author Taimoor Adil
 * @see com.corrtec.core.security.policyprivilege.PolicyPrivilegeModel
 * @see com.corrtec.core.security.groupprivilege.GroupPrivilegeModel 
 */
@Entity
@Table(name="POLICY", schema="crsetupadmin")
public class PolicyModel extends BaseModel implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="POL_SYS_SEQ")
	private Long sysSeq;

	@Column(name="POL_CODE", columnDefinition="char(16)")
	private String policyCode;
	
	@Column(name="POL_NAME", length = 35)
	private String policyName;
	
	@Column(name="IS_RFT_CHGS")
	private byte isReflectChanges;
	
	@NotNull
	@Column(name = "STATUS")
	private int status;
	
	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getPolicyCode() {
		return policyCode;
	}

	public void setPolicyCode(String policyCode) {
		this.policyCode = policyCode;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public byte getIsReflectChanges() {
		return isReflectChanges;
	}

	public void setIsReflectChanges(byte isReflectChanges) {
		this.isReflectChanges = isReflectChanges;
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
	
	
	

	

	

	
}
