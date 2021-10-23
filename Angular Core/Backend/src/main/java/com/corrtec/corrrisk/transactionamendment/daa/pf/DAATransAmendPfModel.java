package com.corrtec.corrrisk.transactionamendment.daa.pf;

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
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Entity
@Table(name = "DL_APP_TA_PF", schema = "CORRRISKADMIN")
public class DAATransAmendPfModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TA_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "PRNT_DL_SYS_SEQ")
	private long parentDealSysSeq;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRNT_DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", insertable = false, updatable = false)
	private TransactionAmendmentModel transAmendModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@Column(name = "PF_SYS_SEQ")
	private long pfSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	@OneToMany(mappedBy = "daaTransAmendPfModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendPfDetailModel> daaTransAmendPfDetailModel = new HashSet<>();

	@OneToMany(mappedBy = "daaTransAmendPfModel", cascade = CascadeType.ALL)
	private Set<DAATransAmendPfExposureModel> daaTransAmendPfExposureModel = new HashSet<>();

	public DAATransAmendPfModel() {
		super();
	}

	public void addPfDetailRow(DAATransAmendPfDetailModel pfDetailRow) {
		this.daaTransAmendPfDetailModel.add(pfDetailRow);
		pfDetailRow.setDaaTransAmendPfModel(this);
	}

	public void addPfExposureRow(DAATransAmendPfExposureModel pfExposureRow) {
		this.daaTransAmendPfExposureModel.add(pfExposureRow);
		pfExposureRow.setDaaTransPfModel(this);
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

	public long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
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

	public Set<DAATransAmendPfDetailModel> getDaaTransAmendPfDetailModel() {
		return daaTransAmendPfDetailModel;
	}

	public void setDaaTransAmendPfDetailModel(Set<DAATransAmendPfDetailModel> daaTransAmendPfDetailModel) {
		this.daaTransAmendPfDetailModel = daaTransAmendPfDetailModel;
	}

	public Set<DAATransAmendPfExposureModel> getDaaTransAmendPfExposureModel() {
		return daaTransAmendPfExposureModel;
	}

	public void setDaaTransPfExposureModel(Set<DAATransAmendPfExposureModel> daaTransAmendPfExposureModel) {
		this.daaTransAmendPfExposureModel = daaTransAmendPfExposureModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
