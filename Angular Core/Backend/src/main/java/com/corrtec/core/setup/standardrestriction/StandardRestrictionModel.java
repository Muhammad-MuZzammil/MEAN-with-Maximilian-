/**
 * 
 */
package com.corrtec.core.setup.standardrestriction;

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
 * This is the POJO / model class for the business entity 'Standard Restrictions'. 
 * <br> <b> These restrictions are standard phrases which are commonly used in the Limits 
 * setup screens. </b>  
 * @author Zeeshan Ali 
 */
@Entity
@Table(name = "STD_RESTRICTION", schema = "crsetupadmin")
public class StandardRestrictionModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RESTR_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{standardrestriction.standardRestrictionCode.pattern}")
	@Size( max=16, message="{standardrestriction.standardRestrictionCode.size}")
	@NotBlank(message="{standardrestriction.standardRestrictionCode.notBlank}")
	@Column(name = "RESTR_CODE", columnDefinition = "char(16)", unique=true)
	private String standardRestrictionCode;


//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{standardrestriction.standardRestrictionName.pattern}")
	@Size( max=35, message="{standardrestriction.standardRestrictionName.size}")
	@NotBlank(message="{standardrestriction.standardRestrictionName.notBlank}")
	@Column(name = "RESTR_NAME", length = 35)
	private String standardRestrictionName;
	

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{standardrestriction.standardRestrictionHeading.pattern}")
//	@Size(min=0, max=35, message="{standardrestriction.standardRestrictionHeading.size}")
//	@NotBlank(message="{standardrestriction.standardRestrictionHeading.notBlank}")
	@Column(name = "RESTR_HEADING", length = 35)
	private String standardRestrictionHeading;

	@Size( max=1000, message="{standardrestriction.standardRestrictionDescription.size}")
	@Column(name = "RESTR_DESCR", length = 1000)
	private String standardRestrictionDescription;
	
	@NotNull
	@Column(name = "RESTR_TYPE")
	private long standardRestrictionType;

	public void setStandardRestrictionType(long standardRestrictionType) {
		this.standardRestrictionType = standardRestrictionType;
	}

	@NotNull(message="{standardrestriction.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public StandardRestrictionModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getStandardRestrictionCode() {
		return standardRestrictionCode;
	}

	public void setStandardRestrictionCode(String standardRestrictionCode) {
		this.standardRestrictionCode = standardRestrictionCode;
	}

	public String getStandardRestrictionName() {
		return standardRestrictionName;
	}

	public void setStandardRestrictionName(String standardRestrictionName) {
		this.standardRestrictionName = standardRestrictionName;
	}

	public String getStandardRestrictionHeading() {
		return standardRestrictionHeading;
	}

	public void setStandardRestrictionHeading(String standardRestrictionHeading) {
		this.standardRestrictionHeading = standardRestrictionHeading;
	}

	public String getStandardRestrictionDescription() {
		return standardRestrictionDescription;
	}

	public void setStandardRestrictionDescription(String standardRestrictionDescription) {
		this.standardRestrictionDescription = standardRestrictionDescription;
	}

	public long getStandardRestrictionType() {
		return standardRestrictionType;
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
		return "StandardRestrictionModel [sysSeq=" + sysSeq + ", standardRestrictionCode=" + standardRestrictionCode
				+ ", standardRestrictionName=" + standardRestrictionName + ", standardRestrictionHeading="
				+ standardRestrictionHeading + ", standardRestrictionDescription=" + standardRestrictionDescription
				+ ", standardRestrictionType=" + standardRestrictionType + ", status=" + status + ", versionNo="
				+ versionNo + ", statusModel=" + statusModel + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((standardRestrictionCode == null) ? 0 : standardRestrictionCode.hashCode());
		result = prime * result
				+ ((standardRestrictionDescription == null) ? 0 : standardRestrictionDescription.hashCode());
		result = prime * result + ((standardRestrictionHeading == null) ? 0 : standardRestrictionHeading.hashCode());
		result = prime * result + ((standardRestrictionName == null) ? 0 : standardRestrictionName.hashCode());
		result = prime * result + (int) (standardRestrictionType ^ (standardRestrictionType >>> 32));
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
		StandardRestrictionModel other = (StandardRestrictionModel) obj;
		if (standardRestrictionCode == null) {
			if (other.standardRestrictionCode != null)
				return false;
		} else if (!standardRestrictionCode.equals(other.standardRestrictionCode))
			return false;
		if (standardRestrictionDescription == null) {
			if (other.standardRestrictionDescription != null)
				return false;
		} else if (!standardRestrictionDescription.equals(other.standardRestrictionDescription))
			return false;
		if (standardRestrictionHeading == null) {
			if (other.standardRestrictionHeading != null)
				return false;
		} else if (!standardRestrictionHeading.equals(other.standardRestrictionHeading))
			return false;
		if (standardRestrictionName == null) {
			if (other.standardRestrictionName != null)
				return false;
		} else if (!standardRestrictionName.equals(other.standardRestrictionName))
			return false;
		if (standardRestrictionType != other.standardRestrictionType)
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