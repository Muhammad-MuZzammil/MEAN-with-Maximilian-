package com.corrtec.corrrisk.partbought.daa.pf;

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

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_PB_PF", schema = "CORRRISKADMIN")
public class DAAPartBoughtPfModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_PB_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;

	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@Column(name = "PF_SYS_SEQ")
	private long pfSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaPartBoughtPfModel", cascade = CascadeType.ALL)
	private Set<DAAPartBoughtPfDetailModel> daaPartBoughtPfDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaPartBoughtPfModel", cascade = CascadeType.ALL)
	private Set<DAAPartBoughtPfExposureModel> daaPartBoughtPfExposureModel = new HashSet<>();

	public DAAPartBoughtPfModel() {
		super();
	}

	public void addPfDetailRow(DAAPartBoughtPfDetailModel pfDetailRow) {
		this.daaPartBoughtPfDetailModel.add(pfDetailRow);
		pfDetailRow.setDaaPartBoughtPfModel(this);
	}

	public void addPfExposureRow(DAAPartBoughtPfExposureModel pfExposureRow) {
		this.daaPartBoughtPfExposureModel.add(pfExposureRow);
		pfExposureRow.setDaaPartBoughtPfModel(this);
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

	public Set<DAAPartBoughtPfDetailModel> getDaaPartBoughtPfDetailModel() {
		return daaPartBoughtPfDetailModel;
	}

	public void setDaaPartBoughtPfDetailModel(Set<DAAPartBoughtPfDetailModel> daaPartBoughtPfDetailModel) {
		//this.daaPartBoughtPfDetailModel = daaPartBoughtPfDetailModel;
		this.daaPartBoughtPfDetailModel.addAll(daaPartBoughtPfDetailModel);
		daaPartBoughtPfDetailModel.forEach(t->{
			t.setDaaPartBoughtPfModel(this);
		});

	}

	public Set<DAAPartBoughtPfExposureModel> getDaaPartBoughtPfExposureModel() {
		return daaPartBoughtPfExposureModel;
	}

	public void setDaaPartBoughtPfExposureModel(Set<DAAPartBoughtPfExposureModel> daaPartBoughtPfExposureModel) {
		//this.daaPartBoughtPfExposureModel = daaPartBoughtPfExposureModel;
		
		this.daaPartBoughtPfExposureModel.addAll(daaPartBoughtPfExposureModel);
		daaPartBoughtPfExposureModel.forEach(t->{
			t.setDaaPartBoughtPfModel(this);
		});

	}
	
	

	
	
	
	

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
