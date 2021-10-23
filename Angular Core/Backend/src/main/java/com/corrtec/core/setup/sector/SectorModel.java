/**
 * 
 */
package com.corrtec.core.setup.sector;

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
 * This is the POJO / model class for the business entity 'Sector'. 
 * <br> It stores data for all type of Trading Sectors (Energy, Metals, Agriculture, General etc).  
 * @author Zeeshan Ali 
*/
@Entity
@Table(name = "SCTR", schema = "crsetupadmin")
public class SectorModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SCTR_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified
	@Pattern(regexp="^[A-Za-z0-9]*$", message="{sector.sectorCode.pattern}")
	@Size(max=16, message="{sector.sectorCode.size}")
	@NotBlank(message="{sector.sectorCode.notBlank}")
	@Column(name = "SCTR_CODE", columnDefinition = "VARCHAR2(16)", unique=true)
	private String sectorCode;

	@Size(max=35, message="{sector.sectorName.size}")
	@NotBlank(message="{sector.sectorName.notBlank}")
	@Column(name = "SCTR_NAME", length = 35)
	private String sectorName;

	@NotNull
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public SectorModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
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
		result = prime * result + ((sectorCode == null) ? 0 : sectorCode.hashCode());
		result = prime * result + ((sectorName == null) ? 0 : sectorName.hashCode());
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
		SectorModel other = (SectorModel) obj;
		if (sectorCode == null) {
			if (other.sectorCode != null)
				return false;
		} else if (!sectorCode.equals(other.sectorCode))
			return false;
		if (sectorName == null) {
			if (other.sectorName != null)
				return false;
		} else if (!sectorName.equals(other.sectorName))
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
		return "SectorModel [sysSeq=" + sysSeq + ", sectorCode=" + sectorCode + ", sectorName=" + sectorName
				+ ", status=" + status + ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}