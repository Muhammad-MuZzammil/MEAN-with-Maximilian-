/**
 * 
 */
package com.corrtec.core.setup.counterpartytype;

import java.io.Serializable;
import java.math.BigDecimal;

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
 * This is the POJO / model class for the business entity 'Counter Party Type'.
 * It has a relationship with 'Counter Party' entity, which is very important from 
 * business perspective.
 * @author Natesh Kumar 
 * @see com.corrtec.core.setup.counterparty.CounterPartyModel
 */
@Entity
@Table(name = "CPTYPE", schema = "crsetupadmin")
public class CounterPartyTypeModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CPTYPE_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{counterpartytype.cptypeCode.pattern}")
	@Size( max=16, message="{counterpartytype.cptypeCode.size}")
	@NotBlank(message="{counterpartytype.cptypeCode.notBlank}")	
	@Column(name = "CPTYPE_CODE", length = 16, unique=true)

	private String cptypeCode;


//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{counterpartytype.cptypeName.pattern}")
	@Size( max=35, message="{counterpartytype.cptypeName.size}")
	@NotBlank(message="{counterpartytype.cptypeName.notBlank}")	
	@Column(name = "CPTYPE_NAME", length = 35)
	private String cptypeName;

//	@NotNull(message="{counterpartytype.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public CounterPartyTypeModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCptypeCode() {
		return cptypeCode;
	}

	public void setCptypeCode(String cptypeCode) {
		this.cptypeCode = cptypeCode;
	}

	public String getCptypeName() {
		return cptypeName;
	}

	public void setCptypeName(String cptypeName) {
		this.cptypeName = cptypeName;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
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
		result = prime * result + ((cptypeCode == null) ? 0 : cptypeCode.hashCode());
		result = prime * result + ((cptypeName == null) ? 0 : cptypeName.hashCode());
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
		CounterPartyTypeModel other = (CounterPartyTypeModel) obj;
		if (cptypeCode == null) {
			if (other.cptypeCode != null)
				return false;
		} else if (!cptypeCode.equals(other.cptypeCode))
			return false;
		if (cptypeName == null) {
			if (other.cptypeName != null)
				return false;
		} else if (!cptypeName.equals(other.cptypeName))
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
		return "CounterPartyTypeModel [sysSeq=" + sysSeq + ", cptypeCode=" + cptypeCode + ", cptypeName=" + cptypeName
				+ ", status=" + status + ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}