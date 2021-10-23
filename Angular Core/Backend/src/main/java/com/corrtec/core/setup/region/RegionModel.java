/**
 * 
 */
package com.corrtec.core.setup.region;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.country.CountryModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Region'.
 * <br> The entity 'Country' depends upon this entity and has a FK relationship to this entity.
 * @author Syed Ghulam Dastagir 
 * @see com.corrtec.core.setup.country.CountryModel
 */

@Entity
@Table(name = "REGN", schema = "crsetupadmin")
public class RegionModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "REGN_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{region.regionCode.pattern}")
	@Size(max=16, message="{region.regionCode.size}")
	@NotBlank(message="{region.regionCode.notBlank}")
	@Column(name = "REGN_CODE", columnDefinition = "char(16)", unique=true)
	private String regionCode;


	@Size(max=50, message="{region.regionName.size}")
	@NotBlank(message="{region.regionName.notBlank}")
	@Column(name = "REGN_NAME", length = 35)
	private String regionName;
	
	@NotNull(message="{region.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@JsonIgnore
	@OneToMany(mappedBy = "region", targetEntity = CountryModel.class)
	private List<CountryModel> countries;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public RegionModel() {
	}

	public RegionModel(long sysSeq, @NotNull String regionCode, String regionName, int status, int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.regionCode = regionCode;
		this.regionName = regionName;
		this.status = status;
		this.versionNo = versionNo;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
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
		result = prime * result + ((countries == null) ? 0 : countries.hashCode());
		result = prime * result + ((regionCode == null) ? 0 : regionCode.hashCode());
		result = prime * result + ((regionName == null) ? 0 : regionName.hashCode());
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
		RegionModel other = (RegionModel) obj;
		if (countries == null) {
			if (other.countries != null)
				return false;
		} else if (!countries.equals(other.countries))
			return false;
		if (regionCode == null) {
			if (other.regionCode != null)
				return false;
		} else if (!regionCode.equals(other.regionCode))
			return false;
		if (regionName == null) {
			if (other.regionName != null)
				return false;
		} else if (!regionName.equals(other.regionName))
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

	/*
	 * @Override public String toString() { return "RegionModel [sysSeq=" + sysSeq +
	 * ", regionCode=" + regionCode + ", regionName=" + regionName + ", status=" +
	 * status + ", versionNo=" + versionNo + ", countries=" + countries +
	 * ", statusModel=" + statusModel + "]"; }
	 */
}