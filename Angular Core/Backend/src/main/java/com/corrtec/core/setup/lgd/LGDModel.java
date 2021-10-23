/**
 * 
 */
package com.corrtec.core.setup.lgd;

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
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Loss Given Default (LGD)'.
 * @author Muhammad Arsalan
 *
 */

@Entity
@Table(name = "lgd", schema = "crsetupadmin")
public class LGDModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "LGD_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{lgd.lgdCode.pattern}")
	@Size( max=16, message="{lgd.lgdCode.size}")
	@NotBlank(message="{lgd.lgdCode.notBlank}")
	@Column(name = "LGD_CODE", columnDefinition = "char(6)", unique=true)
	private String lgdCode;


//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{lgd.lgdName.pattern}")
	@Size( max=35, message="{lgd.lgdName.size}")
	@NotBlank(message="{lgd.lgdName.notBlank}")
	@Column(name = "LGD_NAME", length = 35)
	private String lgdName;

	@NotNull(message="{lgd.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public LGDModel() {
	}

	public long getSysSeq() {
		return this.sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getLgdCode() {
		return this.lgdCode;
	}

	public void setLgdCode(String lgdCode) {
		this.lgdCode = lgdCode;
	}

	public String getLgdName() {
		return this.lgdName;
	}

	public void setLgdName(String lgdName) {
		this.lgdName = lgdName;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((lgdCode == null) ? 0 : lgdCode.hashCode());
		result = prime * result + ((lgdName == null) ? 0 : lgdName.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + versionNo;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		LGDModel other = (LGDModel) obj;
		if (lgdCode == null) {
			if (other.lgdCode != null)
				return false;
		} else if (!lgdCode.equals(other.lgdCode))
			return false;
		if (lgdName == null) {
			if (other.lgdName != null)
				return false;
		} else if (!lgdName.equals(other.lgdName))
			return false;
		if (status != other.status)
			return false;
		if (statusModel == null) {
			if (other.statusModel != null)
				return false;
		} else if (!statusModel.equals(other.statusModel))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "LGDModel [sysSeq=" + sysSeq + ", lgdCode=" + lgdCode + ", lgdName=" + lgdName + ", status=" + status
				+ ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}