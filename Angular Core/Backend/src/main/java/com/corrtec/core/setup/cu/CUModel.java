package com.corrtec.core.setup.cu;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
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
import com.corrtec.core.setup.country.CountryCUModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;
import com.fasterxml.jackson.annotation.JsonIgnore;


/**
 * This is the POJO / model class for the business entity 'Controlling Unit'.
 * It has a mandatory foreign key relationship with 'Legal Entity' entity. <br>
 * There is another child entity (of CUModel) which is joined with Country entity
 * through a many-to-many relationship (named {@link com.corrtec.core.setup.country.CountryCUModel CountryCUModel})
 * @author SGD
 * @see com.corrtec.core.setup.legalentity.LegalEntityModel
 *
 */

@Entity
@Table(name="cu", schema="crsetupadmin")
public class CUModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="CU_SYS_SEQ")
	private long sysSeq;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{cu.cuCode.pattern}")
//	@Size(min=1, max=16, message="{cu.cuCode.size}")
//	@NotBlank(message="{cu.cuCode.notBlank}")
	@Column(name="CU_CODE", columnDefinition="char(16)", unique = true) // unique constraint added
	private String cuCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{cu.cuName.pattern}")
//	@Size(min=1, max=35, message="{cu.cuName.size}")
//	@NotBlank(message="{cu.cuName.notBlank}")
	@Column(name="CU_NAME", columnDefinition="char(35)")
	private String cuName;

	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name="VERSION_NO")
	private int versionNo;

	@Column(name="LE_SYS_SEQ", nullable=false)
	private Long leSysSeq;

	@ManyToOne(optional=true)
	@JoinColumn(name="LE_SYS_SEQ", referencedColumnName="LE_SYS_SEQ", insertable=false, updatable=false)
	private LegalEntityModel legalEntity;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", 
	insertable = false, updatable = false)
	private StatusModel statusModel;
	
	@Override
	public String toString() {
		return "CUModel [sysSeq=" + sysSeq + ", cuCode=" + cuCode + ", cuName=" + cuName + ", status=" + status
				+ ", versionNo=" + versionNo + ", leSysSeq=" + leSysSeq + ", legalEntity=" + legalEntity
				+ ", statusModel=" + statusModel + ", ctrycus=" + ctrycus + "]";
	}





	public StatusModel getStatusModel() {
		return statusModel;
	}





	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}





	/*	//bi-directional many-to-many association to CountryModel
	//@JsonIgnore
	@ManyToMany(mappedBy="cus")
	private List<CountryModel> ctries;
*/
	//bi-directional many-to-one association to CountryCUModel
	@JsonIgnore
	@OneToMany(mappedBy="cu")
	//@OneToMany(mappedBy="cu")
	private List<CountryCUModel> ctrycus;

	public CUModel() {
	}

	



	public CUModel(long sysSeq,
			String cuCode,
			 String cuName,
			int status, int versionNo, Long leSysSeq,
			LegalEntityModel legalEntity, List<CountryCUModel> ctrycus) {
		super();
		this.sysSeq = sysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.status = status;
		this.versionNo = versionNo;
		this.leSysSeq = leSysSeq;
		this.legalEntity = legalEntity;
		this.ctrycus = ctrycus;
	}





	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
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

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public LegalEntityModel getLegalEntity() {
		return legalEntity;
	}

	public void setLegalEntity(LegalEntityModel legalEntity) {
		this.legalEntity = legalEntity;
	}

/*	public List<CountryModel> getCtries() {
		return ctries;
	}

	public void setCtries(List<CountryModel> ctries) {
		this.ctries = ctries;
	}
*/
	public List<CountryCUModel> getCtrycus() {
		return ctrycus;
	}

	public void setCtrycus(List<CountryCUModel> ctrycus) {
		this.ctrycus = ctrycus;
	}





	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((ctrycus == null) ? 0 : ctrycus.hashCode());
		result = prime * result + ((cuCode == null) ? 0 : cuCode.hashCode());
		result = prime * result + ((cuName == null) ? 0 : cuName.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + ((legalEntity == null) ? 0 : legalEntity.hashCode());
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
		CUModel other = (CUModel) obj;
		if (ctrycus == null) {
			if (other.ctrycus != null)
				return false;
		} else if (!ctrycus.equals(other.ctrycus))
			return false;
		if (cuCode == null) {
			if (other.cuCode != null)
				return false;
		} else if (!cuCode.equals(other.cuCode))
			return false;
		if (cuName == null) {
			if (other.cuName != null)
				return false;
		} else if (!cuName.equals(other.cuName))
			return false;
		if (leSysSeq == null) {
			if (other.leSysSeq != null)
				return false;
		} else if (!leSysSeq.equals(other.leSysSeq))
			return false;
		if (legalEntity == null) {
			if (other.legalEntity != null)
				return false;
		} else if (!legalEntity.equals(other.legalEntity))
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