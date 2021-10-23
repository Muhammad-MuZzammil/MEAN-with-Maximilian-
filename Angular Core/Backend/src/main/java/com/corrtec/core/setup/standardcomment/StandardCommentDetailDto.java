package com.corrtec.core.setup.standardcomment;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

@SuppressWarnings("serial")
public class StandardCommentDetailDto implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "COMT_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{standardcomment.standardCommentCode.pattern}")
	@Size( max=16, message="{standardcomment.standardCommentCode.size}")
	@NotBlank(message="{standardcomment.standardCommentCode.notBlank}")
	private String standardCommentCode;


//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{standardcomment.standardCommentHeading.pattern}")
	@Size( max=35, message="{standardcomment.standardCommentHeading.size}")
	@NotBlank(message="{standardcomment.standardCommentHeading.notBlank}")
	private String standardCommentHeading;
	

	@Size(max=1000, message="{standardcomment.standardCommentDescription.size}")
	private String standardCommentDescription;
	
	private long standardCommentType;

	private long siteSysSeq;
	
	private String siteCode;
	
	private String siteName;
	
	private int versionNo;
	
	private int status;

	@Size(max=1000, message="{standardcomment.statusDescr.size}")
	private String statusDescr;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getStandardCommentCode() {
		return standardCommentCode;
	}

	public void setStandardCommentCode(String standardCommentCode) {
		this.standardCommentCode = standardCommentCode;
	}

	public String getStandardCommentHeading() {
		return standardCommentHeading;
	}

	public void setStandardCommentHeading(String standardCommentHeading) {
		this.standardCommentHeading = standardCommentHeading;
	}

	public String getStandardCommentDescription() {
		return standardCommentDescription;
	}

	public void setStandardCommentDescription(String standardCommentDescription) {
		this.standardCommentDescription = standardCommentDescription;
	}

	public long getStandardCommentType() {
		return standardCommentType;
	}

	public void setStandardCommentType(long standardCommentType) {
		this.standardCommentType = standardCommentType;
	}

	public long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	@Override
	public String toString() {
		return "StandardCommentDetailDto [sysSeq=" + sysSeq + ", standardCommentCode=" + standardCommentCode
				+ ", standardCommentHeading=" + standardCommentHeading + ", standardCommentDescription="
				+ standardCommentDescription + ", standardCommentType=" + standardCommentType + ", siteSysSeq="
				+ siteSysSeq + ", siteCode=" + siteCode + ", siteName=" + siteName + ", versionNo=" + versionNo
				+ ", status=" + status + ", statusDescr=" + statusDescr + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((siteCode == null) ? 0 : siteCode.hashCode());
		result = prime * result + ((siteName == null) ? 0 : siteName.hashCode());
		result = prime * result + (int) (siteSysSeq ^ (siteSysSeq >>> 32));
		result = prime * result + ((standardCommentCode == null) ? 0 : standardCommentCode.hashCode());
		result = prime * result + ((standardCommentDescription == null) ? 0 : standardCommentDescription.hashCode());
		result = prime * result + ((standardCommentHeading == null) ? 0 : standardCommentHeading.hashCode());
		result = prime * result + (int) (standardCommentType ^ (standardCommentType >>> 32));
		result = prime * result + status;
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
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
		StandardCommentDetailDto other = (StandardCommentDetailDto) obj;
		if (siteCode == null) {
			if (other.siteCode != null)
				return false;
		} else if (!siteCode.equals(other.siteCode))
			return false;
		if (siteName == null) {
			if (other.siteName != null)
				return false;
		} else if (!siteName.equals(other.siteName))
			return false;
		if (siteSysSeq != other.siteSysSeq)
			return false;
		if (standardCommentCode == null) {
			if (other.standardCommentCode != null)
				return false;
		} else if (!standardCommentCode.equals(other.standardCommentCode))
			return false;
		if (standardCommentDescription == null) {
			if (other.standardCommentDescription != null)
				return false;
		} else if (!standardCommentDescription.equals(other.standardCommentDescription))
			return false;
		if (standardCommentHeading == null) {
			if (other.standardCommentHeading != null)
				return false;
		} else if (!standardCommentHeading.equals(other.standardCommentHeading))
			return false;
		if (standardCommentType != other.standardCommentType)
			return false;
		if (status != other.status)
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}
	
	
}
