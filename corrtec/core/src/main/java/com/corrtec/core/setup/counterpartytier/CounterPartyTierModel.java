/**
 * 
 */
package com.corrtec.core.setup.counterpartytier;

import java.io.Serializable;
import java.math.BigDecimal;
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
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.region.RegionModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Counter Party Tier'
 * @author Natesh Kumar 
 *
 */

@Entity
@Table(name = "CBTIER", schema = "crsetupadmin")
public class CounterPartyTierModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CBTIER_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{counterpartytier.cptierCode.pattern}")
	@Size(max=16, message="{counterpartytier.cptierCode.size}")
	@NotBlank(message="{counterpartytier.cptierCode.notBlank}")	
	@Column(name = "CBTIER_CODE", columnDefinition = "char(35)", unique = true) // unique constraint added
	private String cptierCode;


	@Size(max=35, message="{counterpartytier.cptierName.size}")
	@NotBlank(message="{counterpartytier.cptierName.notBlank}")	
	@Column(name = "CBTIER_NAME", length = 60)
	private String cptierName;

//	@Column(name="CB_SYS_SEQ", nullable=true)
//	private Long cbSysSeq;

//	@ManyToOne(optional=true)
//	@JoinColumn(name="CB_SYS_SEQ", referencedColumnName="CB_SYS_SEQ", insertable=false, updatable=false)
//	private CounterPartyModel counterparty;
	
	@NotNull(message="{counterpartytier.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@JsonIgnore
	@OneToMany(mappedBy = "cbtierModel", targetEntity = CounterPartyModel.class)
	private List<CounterPartyModel> cbModel;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public CounterPartyTierModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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

	public String getCptierCode() {
		return cptierCode;
	}

	public void setCptierCode(String cptierCode) {
		this.cptierCode = cptierCode;
	}

	public String getCptierName() {
		return cptierName;
	}

	public void setCptierName(String cptierName) {
		this.cptierName = cptierName;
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
		result = prime * result + ((cptierCode == null) ? 0 : cptierCode.hashCode());
		result = prime * result + ((cptierName == null) ? 0 : cptierName.hashCode());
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
		CounterPartyTierModel other = (CounterPartyTierModel) obj;
		if (cptierCode == null) {
			if (other.cptierCode != null)
				return false;
		} else if (!cptierCode.equals(other.cptierCode))
			return false;
		if (cptierName == null) {
			if (other.cptierName != null)
				return false;
		} else if (!cptierName.equals(other.cptierName))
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