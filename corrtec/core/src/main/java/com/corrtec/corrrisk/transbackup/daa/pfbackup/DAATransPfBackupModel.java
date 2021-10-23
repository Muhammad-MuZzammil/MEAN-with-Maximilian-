package com.corrtec.corrrisk.transbackup.daa.pfbackup;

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
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transbackup.TransactionBackupModel;

@Entity
@Table(name = "DL_APP_TRX_PF_BK", schema = "CORRRISKADMIN")
public class DAATransPfBackupModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "DL_APP_TRX_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionBackupModel transBackupModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@Column(name = "PF_SYS_SEQ")
	private long pfSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

//	@OneToMany(mappedBy = "daaTransPfModel", cascade = CascadeType.ALL)
//	private Set<DAATransPfDetailBackupModel> daaTransPfDetailBackupModel = new HashSet<>();
//
//	@OneToMany(mappedBy = "daaTransPfModel", cascade = CascadeType.ALL)
//	private Set<DAATransPfExposureBackupModel> daaTransPfExposureBackupModel = new HashSet<>();

	public DAATransPfBackupModel() {
		super();
	}

public DAATransPfBackupModel(long sysSeq, Long trxAmdSysSeq, long dealSysSeq, TransactionBackupModel transBackupModel,
		long dealTypeSysSeq, long actorTypeSysSeq, long pfSysSeq, byte isBlockLimit) {
	super();
	this.sysSeq = sysSeq;
	this.trxAmdSysSeq = trxAmdSysSeq;
	this.dealSysSeq = dealSysSeq;
	this.transBackupModel = transBackupModel;
	this.dealTypeSysSeq = dealTypeSysSeq;
	this.actorTypeSysSeq = actorTypeSysSeq;
	this.pfSysSeq = pfSysSeq;
	this.isBlockLimit = isBlockLimit;
}

public long getSysSeq() {
	return sysSeq;
}

public void setSysSeq(long sysSeq) {
	this.sysSeq = sysSeq;
}

public Long getTrxAmdSysSeq() {
	return trxAmdSysSeq;
}

public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
	this.trxAmdSysSeq = trxAmdSysSeq;
}

public long getDealSysSeq() {
	return dealSysSeq;
}

public void setDealSysSeq(long dealSysSeq) {
	this.dealSysSeq = dealSysSeq;
}

public TransactionBackupModel getTransBackupModel() {
	return transBackupModel;
}

public void setTransBackupModel(TransactionBackupModel transBackupModel) {
	this.transBackupModel = transBackupModel;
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

public static long getSerialversionuid() {
	return serialVersionUID;
}

	
}