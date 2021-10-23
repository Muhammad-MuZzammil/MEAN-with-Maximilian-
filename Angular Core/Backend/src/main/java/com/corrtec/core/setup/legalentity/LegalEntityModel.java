package com.corrtec.core.setup.legalentity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.cu.CUModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Legal Entity'.
 * @author Shahid Ali
 *
 */
@Entity
@Table(name = "LE", schema = "crsetupadmin")
public class LegalEntityModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "LE_SYS_SEQ")
	private long sysSeq;

	@Pattern(regexp="^[A-Za-z]*$", message="{legalentity.leCode.pattern}")
	@Size(max=16, message="{legalentity.leCode.size}")
	@NotBlank(message="{legalentity.leCode.notBlank}")
	@Column(name = "LE_CODE", length = 16, unique=true)
	private String leCode;

	@Size(max=35, message="{legalentity.leName.size}")
	@NotBlank(message="{legalentity.leName.notBlank}")
	@Column(name = "LE_NAME", length = 35)
	private String leName;
	
	@NotNull(message="{legalentity.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
	@JsonIgnore
	@OneToMany(mappedBy="legalEntity", cascade=CascadeType.REMOVE)
	private List<CUModel> cu;

	
	public LegalEntityModel() {
	}

	public long getSysSeq() {
		return this.sysSeq;
	}

	public void setSysSeq(long SysSeq) {
		this.sysSeq = SysSeq;
	}

	public String getLeCode() {
		return this.leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return this.leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public int getStatus() {
		return this.status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return this.versionNo;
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
	
	public List<CUModel> getCu() {
		return cu;
	}

	public void setCu(List<CUModel> cu) {
		this.cu = cu;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((cu == null) ? 0 : cu.hashCode());
		result = prime * result + ((leCode == null) ? 0 : leCode.hashCode());
		result = prime * result + ((leName == null) ? 0 : leName.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + versionNo;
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
		LegalEntityModel other = (LegalEntityModel) obj;
		if (sysSeq != other.sysSeq)
			return false;
		if (cu == null) {
			if (other.cu != null)
				return false;
		} else if (!cu.equals(other.cu))
			return false;
		if (leCode == null) {
			if (other.leCode != null)
				return false;
		} else if (!leCode.equals(other.leCode))
			return false;
		if (leName == null) {
			if (other.leName != null)
				return false;
		} else if (!leName.equals(other.leName))
			return false;
		if (status != other.status)
			return false;
		if (statusModel == null) {
			if (other.statusModel != null)
				return false;
		} else if (!statusModel.equals(other.statusModel))
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}



}