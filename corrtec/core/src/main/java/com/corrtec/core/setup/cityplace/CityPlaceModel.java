/**
 * 
 */
package com.corrtec.core.setup.cityplace;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.Filters;
import org.hibernate.annotations.ParamDef;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.country.CountryModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'City / Place'
 * It has a mandatory foreign key relationship with 'Country' entity.
 * @author Syed Ghulam Dastagir.
 * @see  com.corrtec.core.setup.country.CountryModel
 *
 */



@Entity
@Table(name = "cityplace", schema = "crsetupadmin", 
uniqueConstraints = {
	@UniqueConstraint
			(
				columnNames = { "CP_CODE", "CTRY_SYS_SEQ"  },
				name = "CITYPLACE_UN"
			),
	})
//@FilterDef(name="CityPlaceFilter", parameters={
//		@ParamDef( name="cpCtrySysSeq", type="long" )
//})
//@Filters( {
//    @Filter(name="CityPlaceFilter", condition=":cpCtrySysSeq = ctrySysSeq"),
//} )
public class CityPlaceModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CP_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{cityplace.cpCode.pattern}")
	@Size(  max=16, message="{cityplace.cpCode.size}")
	@NotBlank(message="{cityplace.cpCode.notBlank}")
	@Column(name = "CP_CODE", columnDefinition = "char(16)")
	private String cpCode;

	//@Pattern(regexp="^[A-Za-z0-9]*$", message="{cityplace.cpName.pattern}")
	@Size(  max=35, message="{cityplace.cpName.size}")
	@NotBlank(message="{cityplace.cpName.notBlank}")
	@Column(name = "CP_NAME", length = 35)
	private String cpName;

	//@Pattern(regexp="^[[\\dA-Za-z_][A-Za-z\\d_]]*$", message="{cityplace.cpProvince.pattern}")
	@Size(  max=35, message="{cityplace.cpProvince.size}")
//	@NotBlank(message="{cityplace.cpProvince.notBlank}")
	@Column(name = "PROVNC", length = 35)
	private String province;

	@NotNull(message="{cityplace.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@Column(name = "CTRY_SYS_SEQ")
	private Long ctrySysSeq;

	@JsonIgnore
	@ManyToOne(optional = true)
	@JoinColumn(name = "CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel ctry;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public CityPlaceModel() {
	}

	public CityPlaceModel(long sysSeq, @NotNull String cpCode, String cpName, String province, @NotNull int status,
			@NotNull int versionNo, Long ctrySysSeq, CountryModel ctry) {
		super();
		this.sysSeq = sysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.province = province;
		this.status = status;
		this.versionNo = versionNo;
		this.ctrySysSeq = ctrySysSeq;
		this.ctry = ctry;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCpCode() {
		return cpCode;
	}

	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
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

	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public CountryModel getCtry() {
		return ctry;
	}

	public void setCtry(CountryModel ctry) {
		this.ctry = ctry;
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
		result = prime * result + ((cpCode == null) ? 0 : cpCode.hashCode());
		result = prime * result + ((cpName == null) ? 0 : cpName.hashCode());
		result = prime * result + ((ctry == null) ? 0 : ctry.hashCode());
		result = prime * result + ((ctrySysSeq == null) ? 0 : ctrySysSeq.hashCode());
		result = prime * result + ((province == null) ? 0 : province.hashCode());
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
		CityPlaceModel other = (CityPlaceModel) obj;
		if (cpCode == null) {
			if (other.cpCode != null)
				return false;
		} else if (!cpCode.equals(other.cpCode))
			return false;
		if (cpName == null) {
			if (other.cpName != null)
				return false;
		} else if (!cpName.equals(other.cpName))
			return false;
		if (ctry == null) {
			if (other.ctry != null)
				return false;
		} else if (!ctry.equals(other.ctry))
			return false;
		if (ctrySysSeq == null) {
			if (other.ctrySysSeq != null)
				return false;
		} else if (!ctrySysSeq.equals(other.ctrySysSeq))
			return false;
		if (province == null) {
			if (other.province != null)
				return false;
		} else if (!province.equals(other.province))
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
		return "CityPlaceModel [sysSeq=" + sysSeq + ", cpCode=" + cpCode + ", cpName=" + cpName + ", province="
				+ province + ", status=" + status + ", versionNo=" + versionNo + ", ctrySysSeq=" + ctrySysSeq
				+ ", ctry=" + ctry + ", statusModel=" + statusModel + "]";
	}

}