package com.corrtec.corrrisk.partboughtammendment.daa.pf;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_PBA_PF", schema = "CORRRISKADMIN")
public class DAAPartBoughtAmendPfModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_PBA_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentSysSeq;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_AMD_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtAmmendmentModel partBoughtAmendModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@Column(name = "PF_SYS_SEQ")
	private long pfSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaPartBoughtAmendPfModel", cascade = CascadeType.ALL)
	private Set<DAAPartBoughtAmendPfDetailModel> daaPartBoughtAmendPfDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaPartBoughtAmendPfModel", cascade = CascadeType.ALL)
	private Set<DAAPartBoughtAmendPfExposureModel> daaPartBoughtAmendPfExposureModel = new HashSet<>();

	public DAAPartBoughtAmendPfModel() {
		super();
	}

	public long getParentSysSeq() {
		return parentSysSeq;
	}

	public void setParentSysSeq(long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
	}

	public void addPfDetailRow(DAAPartBoughtAmendPfDetailModel pfDetailRow) {
		this.daaPartBoughtAmendPfDetailModel.add(pfDetailRow);
		pfDetailRow.setDaaPartBoughtAmendPfModel(this);
	}

	public void addPfExposureRow(DAAPartBoughtAmendPfExposureModel pfExposureRow) {
		this.daaPartBoughtAmendPfExposureModel.add(pfExposureRow);
		pfExposureRow.setDaaPartBoughtAmendPfModel(this);
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public long getPfSysSeq() {
		return pfSysSeq;
	}

	public void setPfSysSeq(long pfSysSeq) {
		this.pfSysSeq = pfSysSeq;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

	public Set<DAAPartBoughtAmendPfDetailModel> getDaaPartBoughtAmendPfDetailModel() {
		return daaPartBoughtAmendPfDetailModel;
	}

	public void setDaaPartBoughtAmendPfDetailModel(Set<DAAPartBoughtAmendPfDetailModel> daaPartBoughtAmendPfDetailModel) {
		this.daaPartBoughtAmendPfDetailModel = daaPartBoughtAmendPfDetailModel;
	}

	public Set<DAAPartBoughtAmendPfExposureModel> getDaaPartBoughtAmendPfExposureModel() {
		return daaPartBoughtAmendPfExposureModel;
	}

	public void setDaaPartBoughtAmendPfExposureModel(Set<DAAPartBoughtAmendPfExposureModel> daaPartBoughtAmendPfExposureModel) {
		this.daaPartBoughtAmendPfExposureModel = daaPartBoughtAmendPfExposureModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
