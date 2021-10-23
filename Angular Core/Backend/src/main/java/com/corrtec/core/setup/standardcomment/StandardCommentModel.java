/**
 * 
 */
package com.corrtec.core.setup.standardcomment;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.site.SiteModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Standard Comments / Remarks'. 
 * <br> <b> These comments / remarks are standard phrases which are commonly used in the operations
 * (like Transactions, Amendments etc) </b>  
 * @author Zeeshan Ali 
*/
@Entity
@Table(name = "STD_COMMENT", schema = "crsetupadmin")
public class StandardCommentModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "COMT_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Column(name = "COMT_CODE", columnDefinition = "char(16)", unique=true)
	private String standardCommentCode;


	@Column(name = "COMT_HEADING", length = 35)
	private String standardCommentHeading;
	

	@Column(name = "COMT_DESCR", length = 1000)
	private String standardCommentDescription;
	
	@Column(name = "SITE_SYS_SEQ")
	private long siteSysSeq;

	@JsonIgnore
	public SiteModel getSite() {
		return site;
	}

	public void setSite(SiteModel site) {
		this.site = site;
	}

	@Column(name = "COMT_TYPE")
	private long standardCommentType;


	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	
	@ManyToOne(optional=true)
	@JoinColumn(name="SITE_SYS_SEQ", referencedColumnName="SITE_SYS_SEQ", insertable=false, updatable=false)
	@NotFound(action = NotFoundAction.IGNORE)
	private SiteModel site;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", 
	insertable = false, updatable = false)
	private StatusModel statusModel;

	public StandardCommentModel() {
	}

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

	public long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public long getStandardCommentType() {
		return standardCommentType;
	}

	public void setStandardCommentType(long standardCommentType) {
		this.standardCommentType = standardCommentType;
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
		return "StandardCommentModel [sysSeq=" + sysSeq + ", standardCommentCode=" + standardCommentCode
				+ ", standardCommentHeading=" + standardCommentHeading + ", standardCommentDescription="
				+ standardCommentDescription + ", siteSysSeq=" + siteSysSeq + ", standardCommentType="
				+ standardCommentType + ", status=" + status + ", versionNo=" + versionNo + ", site=" + site
				+ ", statusModel=" + statusModel + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((site == null) ? 0 : site.hashCode());
		result = prime * result + (int) (siteSysSeq ^ (siteSysSeq >>> 32));
		result = prime * result + ((standardCommentCode == null) ? 0 : standardCommentCode.hashCode());
		result = prime * result + ((standardCommentDescription == null) ? 0 : standardCommentDescription.hashCode());
		result = prime * result + ((standardCommentHeading == null) ? 0 : standardCommentHeading.hashCode());
		result = prime * result + (int) (standardCommentType ^ (standardCommentType >>> 32));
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
		StandardCommentModel other = (StandardCommentModel) obj;
		if (site == null) {
			if (other.site != null)
				return false;
		} else if (!site.equals(other.site))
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