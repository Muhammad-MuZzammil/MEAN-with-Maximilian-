package com.corrtec.core.setup.clienttype;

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
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Client Type'
 * @author Taimoor Adil
 *
 */
@Entity
@Table(name = "cttype", schema = "crsetupadmin")
public class ClientTypeModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CTTYPE_SYS_SEQ")
	private long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{clienttype.ctCode.pattern}")
	@Size( max=16, message="{clienttype.ctCode.size}")
	@NotBlank(message="{clienttype.ctCode.notBlank}")
	@Column(name = "CTTYPE_CODE", columnDefinition = "varchar2(16)", unique=true)
	private String ctCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{clienttype.cltName.pattern}")
	@Size( max=50, message="{clienttype.ctName.size}")
	@NotBlank(message="{clienttype.ctName.notBlank}")
	@Column(name = "CTTYPE_NAME", columnDefinition = "varchar2(35)")
	private String ctName;

	@Column(name = "STATUS")
	private int status;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}
	
	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCtCode() {
		return ctCode;
	}

	public void setCtCode(String ctCode) {
		this.ctCode = ctCode;
	}

	public String getCtName() {
		return ctName;
	}

	public void setCtName(String ctName) {
		this.ctName = ctName;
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

	@Override
	public String toString() {
		return "ClientTypeModel [sysSeq=" + sysSeq + ", ctCode=" + ctCode + ", ctName=" + ctName + ", status=" + status
				+ ", statusModel=" + statusModel + ", versionNo=" + versionNo + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((ctCode == null) ? 0 : ctCode.hashCode());
		result = prime * result + ((ctName == null) ? 0 : ctName.hashCode());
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
		ClientTypeModel other = (ClientTypeModel) obj;
		if (ctCode == null) {
			if (other.ctCode != null)
				return false;
		} else if (!ctCode.equals(other.ctCode))
			return false;
		if (ctName == null) {
			if (other.ctName != null)
				return false;
		} else if (!ctName.equals(other.ctName))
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

}
