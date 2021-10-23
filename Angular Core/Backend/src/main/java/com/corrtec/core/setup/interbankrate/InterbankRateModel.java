package com.corrtec.core.setup.interbankrate;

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
 * This is the POJO / model class for the business entity 'Interbank Rates'.
 * @author Muhammad Ali
 *
 */
@Entity
@Table(name = "interbankrate", schema = "crsetupadmin")
public class InterbankRateModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "INTRBNK_SYS_SEQ")
	private long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{interbankrate.ibrCode.pattern}")

	@Size( max=16, message="{interbankrate.ibrCode.size}")
	@NotBlank(message="{interbankrate.ibrCode.notBlank}")
	@Column(name = "INTRBNK_CODE", columnDefinition = "varchar2(16)", unique = true) // unique constraint added
	private String intrbnkCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{interbankrate.ibrName.pattern}")
	@Size( max=35, message="{interbankrate.ibrName.size}")
	@NotBlank(message="{interbankrate.ibrName.notBlank}")
	@Column(name = "INTRBNK_NAME", columnDefinition = "varchar2(35)")
	private String intrbnkName;

	@NotNull(message="{interbankrate.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getIntrbnkCode() {
		return intrbnkCode;
	}

	public void setIntrbnkCode(String intrbnkCode) {
		this.intrbnkCode = intrbnkCode;
	}

	public String getIntrbnkName() {
		return intrbnkName;
	}

	public void setIntrbnkName(String intrbnkName) {
		this.intrbnkName = intrbnkName;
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
		int result = super.hashCode();
		result = prime * result + ((intrbnkCode == null) ? 0 : intrbnkCode.hashCode());
		result = prime * result + ((intrbnkName == null) ? 0 : intrbnkName.hashCode());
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
		InterbankRateModel other = (InterbankRateModel) obj;
		if (intrbnkCode == null) {
			if (other.intrbnkCode != null)
				return false;
		} else if (!intrbnkCode.equals(other.intrbnkCode))
			return false;
		if (intrbnkName == null) {
			if (other.intrbnkName != null)
				return false;
		} else if (!intrbnkName.equals(other.intrbnkName))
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
		return "InterbankRateModel [sysSeq=" + sysSeq + ", intrbnkCode=" + intrbnkCode + ", intrbnkName=" + intrbnkName
				+ ", status=" + status + ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}
