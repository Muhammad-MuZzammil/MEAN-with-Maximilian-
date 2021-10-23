package com.corrtec.core.setup.country;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.setup.cu.CUModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Country CU' (A child entity of 'Country' entity) 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.setup.country.CountryModel
 *
 */
@Entity
@Table(name="ctrycu", schema="crsetupadmin")
public class CountryCUModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="CTRYCU_SYS_SEQ")
	private long sysSeq;

	//bi-directional many-to-one association to CountryModel
	//@JsonIgnore
	@ManyToOne()
	@JoinColumn(name="CTRY_SYS_SEQ")
	private CountryModel ctry;

	//bi-directional many-to-one association to CUModel
	@ManyToOne()
	@JoinColumn(name="CU_SYS_SEQ")
	private CUModel cu;

	public CountryCUModel() {
	}

	public CountryCUModel(long sysSeq, CountryModel ctry, CUModel cu) {
		super();
		this.sysSeq = sysSeq;
		this.ctry = ctry;
		this.cu = cu;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public CountryModel getCtry() {
		return ctry;
	}

	public void setCtry(CountryModel ctry) {
		this.ctry = ctry;
	}

	public CUModel getCu() {
		return cu;
	}

	public void setCu(CUModel cu) {
		this.cu = cu;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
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
		CountryCUModel other = (CountryCUModel) obj;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

	/*
	 * @Override public String toString() { return "CountryCUModel [sysSeq=" +
	 * sysSeq + ", ctry=" + ctry + ", cu=" + cu + "]"; }
	 */
	
}
