	/**
 * 
 */
package com.corrtec.core.setup.riskratingtier;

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
import com.corrtec.core.setup.relucr.RelUCRModel;
import com.corrtec.core.setup.ucr.UCRModel;

/**
 * This is the POJO / model class for the business entity 'Risk Rating Tier'. 
 * <br> It stores data for all type of Risk Rating Tier (Tier 1, Tier 2 etc).  
 * @author shahid Siddique
 */
@Entity
@Table(name = "RSKRTNGTER", schema = "CRSETUPADMIN")
public class RiskRatingTierModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RRT_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{riskratingtier.rrtCode.pattern}")
	@Size(max=16, message="{riskratingtier.rrtCode.size}")
	@NotBlank(message="{riskratingtier.rrtCode.notBlank}")
	@Column(name = "RRT_CODE", columnDefinition = "VARCHAR2(16)", unique=true)
	private String rrtCode;


//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{riskratingtier.rrtName.pattern}")
	@Size( max=35, message="{riskratingtier.rrtName.size}")
	@NotBlank(message="{riskratingtier.rrtName.notBlank}")
	@Column(name = "RRT_NAME", length = 35)
	private String rrtName;

	@NotNull(message="{riskratingtier.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
//	@Column(name="REC_SYSSEQ", nullable=false)
//	private Long recSeq;

//	@ManyToOne(optional=true)
//	@JoinColumn(name="REC_SYSSEQ", referencedColumnName="REC_SYSSEQ", insertable=false, updatable=false)
//	private RELUCRModel relucr;

	public RiskRatingTierModel() {
	}

	public long getSysSeq() {
		return this.sysSeq;
	}

//	public Long getUcrSysSeq() {
//		return recSeq;
//	}
//
//	public void setUcrSysSeq(Long ucrSysSeq) {
//		this.recSeq = ucrSysSeq;
//	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getRrtCode() {
		return rrtCode;
	}

	public void setRrtCode(String rrtCode) {
		this.rrtCode = rrtCode;
	}

	public String getRrtName() {
		return rrtName;
	}

	public void setRrtName(String rrtName) {
		this.rrtName = rrtName;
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
		result = prime * result + ((rrtCode == null) ? 0 : rrtCode.hashCode());
		result = prime * result + ((rrtName == null) ? 0 : rrtName.hashCode());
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
		RiskRatingTierModel other = (RiskRatingTierModel) obj;
		if (rrtCode == null) {
			if (other.rrtCode != null)
				return false;
		} else if (!rrtCode.equals(other.rrtCode))
			return false;
		if (rrtName == null) {
			if (other.rrtName != null)
				return false;
		} else if (!rrtName.equals(other.rrtName))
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
		return "RiskRatingTierModel [sysSeq=" + sysSeq + ", rrtCode=" + rrtCode + ", rrtName=" + rrtName + ", status="
				+ status + ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}