package com.corrtec.core.setup.compliance.dsr;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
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
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Deal Shielding Restrictions'
 * It is a parent entity and has a mandatory entity relationship with 'DSR Country' entity.
 * @author M. Asad Ghouri
 * @see com.corrtec.core.setup.compliance.dsr.DSRCtryModel
 */

@Entity
@Table(name = "RSTRCTION", schema = "CRSETUPADMIN")
public class DSRModel extends BaseModel implements Serializable {

    // ------------------ Constant Property ------------------ //
    private static final long serialVersionUID = 1L;

    // ------------------ Private Properties ------------------ //
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "REST_SYSSEQ")
    @NotNull
    private long sysSeq;
    
    @NotNull
    @Column(name = "REST_CODE", unique = true)
    private String restCode;

    @Column(name = "REST_DESC")
    private String restDesc;

    @NotNull
    @Column(name = "STATUS")
    private int status;

    @Version
    @Column(name = "VERSION_NO")
    private int versionNo;

    @ManyToOne(optional = true)
    @JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
    private StatusModel statusModel;

    // bi-directional many-to-one association to DSRCtryModel
    @OneToMany(mappedBy = "dsrModel")
    private List<DSRCtryModel> restrictionCtry;

    // ------------------ Constructors ------------------ //

    // No Args Constructor
    public DSRModel() {

    }
    
    public DSRModel(@NotNull long sysSeq, @NotNull String restCode, String restDesc, @NotNull int status, int versionNo,
	    StatusModel statusModel, List<DSRCtryModel> restrictionCtry) {
	super();
	this.sysSeq = sysSeq;
	this.restCode = restCode;
	this.restDesc = restDesc;
	this.status = status;
	this.versionNo = versionNo;
	this.statusModel = statusModel;
	this.restrictionCtry = restrictionCtry;
    }
    
    // ------------------ Getters and setters ------------------ //
    public long getSysSeq() {
	return sysSeq;
    }

    public void setSysSeq(long sysSeq) {
	this.sysSeq = sysSeq;
    }

    public String getRestCode() {
	return restCode;
    }

    public void setRestCode(String restCode) {
	this.restCode = restCode;
    }

    public String getRestDesc() {
	return restDesc;
    }

    public void setRestDesc(String restDesc) {
	this.restDesc = restDesc;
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

    public List<DSRCtryModel> getRestrictionCtry() {
	return restrictionCtry;
    }

    public void setRestrictionCtry(List<DSRCtryModel> restrictionCtry) {
	this.restrictionCtry = restrictionCtry;
    }

    @Override
    public int hashCode() {
	final int prime = 31;
	int result = super.hashCode();
	result = prime * result + ((restCode == null) ? 0 : restCode.hashCode());
	result = prime * result + ((restDesc == null) ? 0 : restDesc.hashCode());
	result = prime * result + ((restrictionCtry == null) ? 0 : restrictionCtry.hashCode());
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
	DSRModel other = (DSRModel) obj;
	if (restCode == null) {
	    if (other.restCode != null)
		return false;
	} else if (!restCode.equals(other.restCode))
	    return false;
	if (restDesc == null) {
	    if (other.restDesc != null)
		return false;
	} else if (!restDesc.equals(other.restDesc))
	    return false;
	if (restrictionCtry == null) {
	    if (other.restrictionCtry != null)
		return false;
	} else if (!restrictionCtry.equals(other.restrictionCtry))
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
	return "DSRModel [sysSeq=" + sysSeq + ", restCode=" + restCode + ", restDesc=" + restDesc + ", status=" + status
		+ ", versionNo=" + versionNo + ", statusModel=" + statusModel + ", restrictionCtry=" + restrictionCtry
		+ "]";
    }
}
