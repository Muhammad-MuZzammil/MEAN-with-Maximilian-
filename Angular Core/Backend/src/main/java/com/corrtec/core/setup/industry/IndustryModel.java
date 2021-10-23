package com.corrtec.core.setup.industry;

import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Industry'.
 * @author Shahid Ali
 * 
 */

@Entity
@Table(name = "industry", schema = "crsetupadmin")
public class IndustryModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "IND_SYS_SEQ")
	private long SysSeq;

	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{industry.indCode.pattern}")
	@Size( max=16, message="{industry.indCode.size}")
	@NotBlank(message="{industry.indCode.notBlank}")
	@Column(name = "IND_CODE", unique = true) // unique constraint added
	private String indCode;

	
	@NotBlank(message="{industry.indName.notBlank}")
	@Column(name = "IND_NAME")
	private String indName;

	@NotNull(message="{industry.status.notNull}")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public IndustryModel() {
	}

	public long getSysSeq() {
		return SysSeq;
	}

	public void setSysSeq(long sysSeq) {
		SysSeq = sysSeq;
	}

	public String getIndCode() {
		return indCode;
	}

	public void setIndCode(String indCode) {
		this.indCode = indCode;
	}

	public String getIndName() {
		return indName;
	}

	public void setIndName(String indName) {
		this.indName = indName;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (SysSeq ^ (SysSeq >>> 32));
		result = prime * result + ((indCode == null) ? 0 : indCode.hashCode());
		result = prime * result + ((indName == null) ? 0 : indName.hashCode());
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
		IndustryModel other = (IndustryModel) obj;
		if (SysSeq != other.SysSeq)
			return false;
		if (indCode == null) {
			if (other.indCode != null)
				return false;
		} else if (!indCode.equals(other.indCode))
			return false;
		if (indName == null) {
			if (other.indName != null)
				return false;
		} else if (!indName.equals(other.indName))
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

	@Override
	public String toString() {
		return "IndustryModel [SysSeq=" + SysSeq + ", indCode=" + indCode + ", indName=" + indName + ", status="
				+ status + ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}