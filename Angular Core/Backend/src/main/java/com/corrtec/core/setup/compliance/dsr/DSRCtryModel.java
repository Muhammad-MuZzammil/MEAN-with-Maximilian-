package com.corrtec.core.setup.compliance.dsr;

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

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * This is the POJO / model class for the business entity 'Deal Shielding Restrictions - Country'
 * <br> (It is a child entity of 'Deal Sheilding Restriction' entity) and has a mandatory 
 * entity relationship with it.
 * @author M. Asad Ghouri
 * @see com.corrtec.core.setup.compliance.dsr.DSRModel
 */

@Entity
@Table(name="RSTRCTION_CTRY", schema="crsetupadmin", 
uniqueConstraints = {
		@UniqueConstraint
		(
			columnNames = { "RESTR_SYS_SEQ", "CTRY_SYS_SEQ"  },
			name = "RSTRCTION_CTRY_UN"
		),
})
public class DSRCtryModel extends BaseModel implements Serializable {
    
    // ------------------ constant property ------------------ //
	private static final long serialVersionUID = 1L;

	// ------------------ private property ------------------ //
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="RSTRCT_CTRY_SYS_SEQ")
	private long sysSeq;
	
	@Column(name="CTRY_SYS_SEQ")
	private long ctrySysSeq;
	
	@Column(name="RESTR_SYS_SEQ")
	private long restrSysSeq;

	//uni-directional many-to-one association to Ctry
	@ManyToOne(optional = true)
	@JoinColumn(name = "CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel ctry;

	
	//bi-directional many-to-one association to Rstrction
	@ManyToOne(optional = true)
	@JoinColumn(name = "RESTR_SYS_SEQ", referencedColumnName = "REST_SYSSEQ", insertable = false, updatable = false)
	private DSRModel dsrModel;
	
	
	// ------------------ constructor ------------------ //
	public DSRCtryModel() {
	}

	// ------------------ getters and setters ------------------ //
	public long getRstrctCtrySysSeq() {
		return this.sysSeq;
	}

	public void setRstrctCtrySysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public CountryModel getCtry() {
		return this.ctry;
	}

	public long getSysSeq() {
	    return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
	    this.sysSeq = sysSeq;
	}

	public long getCtrySysSeq() {
	    return ctrySysSeq;
	}

	public void setCtrySysSeq(long ctrySysSeq) {
	    this.ctrySysSeq = ctrySysSeq;
	}

	public long getRestrSysSeq() {
	    return restrSysSeq;
	}

	public void setRestrSysSeq(long restrSysSeq) {
	    this.restrSysSeq = restrSysSeq;
	}

	public DSRModel getDsrModel() {
	    return dsrModel;
	}

	public void setDsrModel(DSRModel dsrModel) {
	    this.dsrModel = dsrModel;
	}

	public void setCtry(CountryModel ctry) {
		this.ctry = ctry;
	}

	public DSRModel getRestriction() {
		return this.dsrModel;
	}

	public void setRestriction(DSRModel restriction) {
		this.dsrModel = restriction;
	}

	@Override
	public int hashCode() {
	    final int prime = 31;
	    int result = super.hashCode();
	    result = prime * result + ((ctry == null) ? 0 : ctry.hashCode());
	    result = prime * result + (int) (ctrySysSeq ^ (ctrySysSeq >>> 32));
	    result = prime * result + ((dsrModel == null) ? 0 : dsrModel.hashCode());
	    result = prime * result + (int) (restrSysSeq ^ (restrSysSeq >>> 32));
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
	    DSRCtryModel other = (DSRCtryModel) obj;
	    if (ctry == null) {
		if (other.ctry != null)
		    return false;
	    } else if (!ctry.equals(other.ctry))
		return false;
	    if (ctrySysSeq != other.ctrySysSeq)
		return false;
	    if (dsrModel == null) {
		if (other.dsrModel != null)
		    return false;
	    } else if (!dsrModel.equals(other.dsrModel))
		return false;
	    if (restrSysSeq != other.restrSysSeq)
		return false;
	    if (sysSeq != other.sysSeq)
		return false;
	    return true;
	}

	@Override
	public String toString() {
	    return "DSRCtryModel [sysSeq=" + sysSeq + ", ctrySysSeq=" + ctrySysSeq + ", restrSysSeq=" + restrSysSeq
		    + ", ctry=" + ctry + ", dsrModel=" + dsrModel + "]";
	}

}