package com.corrtec.corrrisk.transbackup.daa.ctrybackup;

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

import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryDetailOptionalModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transbackup.TransactionBackupModel;

@Entity
@Table(name = "DL_APP_TRX_CTRY_BK", schema = "CORRRISKADMIN")
public class DAATransCtryBackupModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "DL_APP_TRX_CTRY_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transModel;

	@Column(name = "CTRY_SYS_SEQ")
	private long ctrySysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel ctryModel;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel dealActorModel;

	@Column(name = "GUAR_SYS_SEQ")
	private Long guarSysSeq;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

//	@OneToMany(mappedBy = "daaTransCtryBackupModel", cascade = CascadeType.ALL)
//	private Set<DAATransCtryDetailBackupModel> daaTransCtryDetailBackupModel = new HashSet<>();
//
//	@OneToMany(mappedBy = "daaTransCtryBackupModel", cascade = CascadeType.ALL)
//	private Set<DAATransCtryDetailOptionalBackupModel> daaTransCtryDetailOptionalBackupModel = new HashSet<>();
//
//	@OneToMany(mappedBy = "daaTransCtryBackupModel", cascade = CascadeType.ALL)
//	private Set<DAATransCtryExposureBackupModel> daaTransCtryExposureBackupModel = new HashSet<>();

	@ManyToOne(optional = false)
	@JoinColumn(name = "DL_SYS_SEQ", nullable = false, insertable = false, updatable = false)
	private TransactionBackupModel transactionBackupModel;

	public DAATransCtryBackupModel() {
		super();
	}

	public DAATransCtryBackupModel(long sysSeq, Long trxAmdSysSeq, long dealSysSeq, long dealTypeSysSeq,
			TransactionModel transModel, long ctrySysSeq, CountryModel ctryModel, long actorTypeSysSeq,
			SysActortypeModel dealActorModel, Long guarSysSeq, byte isBlockLimit,
			Set<DAATransCtryDetailBackupModel> daaTransCtryDetailBackupModel,
			Set<DAATransCtryDetailOptionalBackupModel> daaTransCtryDetailOptionalBackupModel,
			Set<DAATransCtryExposureBackupModel> daaTransCtryExposureBackupModel,
			TransactionBackupModel transactionBackupModel) {
		super();
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.dealSysSeq = dealSysSeq;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.transModel = transModel;
		this.ctrySysSeq = ctrySysSeq;
		this.ctryModel = ctryModel;
		this.actorTypeSysSeq = actorTypeSysSeq;
		this.dealActorModel = dealActorModel;
		this.guarSysSeq = guarSysSeq;
		this.isBlockLimit = isBlockLimit;
//		this.daaTransCtryDetailBackupModel = daaTransCtryDetailBackupModel;
//		this.daaTransCtryDetailOptionalBackupModel = daaTransCtryDetailOptionalBackupModel;
//		this.daaTransCtryExposureBackupModel = daaTransCtryExposureBackupModel;
		this.transactionBackupModel = transactionBackupModel;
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

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public TransactionModel getTransModel() {
		return transModel;
	}

	public void setTransModel(TransactionModel transModel) {
		this.transModel = transModel;
	}

	public long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public CountryModel getCtryModel() {
		return ctryModel;
	}

	public void setCtryModel(CountryModel ctryModel) {
		this.ctryModel = ctryModel;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public SysActortypeModel getDealActorModel() {
		return dealActorModel;
	}

	public void setDealActorModel(SysActortypeModel dealActorModel) {
		this.dealActorModel = dealActorModel;
	}

	public Long getGuarSysSeq() {
		return guarSysSeq;
	}

	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

//	public Set<DAATransCtryDetailBackupModel> getDaaTransCtryDetailBackupModel() {
//		return daaTransCtryDetailBackupModel;
//	}
//
//	public void setDaaTransCtryDetailBackupModel(Set<DAATransCtryDetailBackupModel> daaTransCtryDetailBackupModel) {
//		this.daaTransCtryDetailBackupModel = daaTransCtryDetailBackupModel;
//	}
//
//	public Set<DAATransCtryDetailOptionalBackupModel> getDaaTransCtryDetailOptionalBackupModel() {
//		return daaTransCtryDetailOptionalBackupModel;
//	}
//
//	public void setDaaTransCtryDetailOptionalBackupModel(
//			Set<DAATransCtryDetailOptionalBackupModel> daaTransCtryDetailOptionalBackupModel) {
//		this.daaTransCtryDetailOptionalBackupModel = daaTransCtryDetailOptionalBackupModel;
//	}
//
//	public Set<DAATransCtryExposureBackupModel> getDaaTransCtryExposureBackupModel() {
//		return daaTransCtryExposureBackupModel;
//	}
//
//	public void setDaaTransCtryExposureBackupModel(Set<DAATransCtryExposureBackupModel> daaTransCtryExposureBackupModel) {
//		this.daaTransCtryExposureBackupModel = daaTransCtryExposureBackupModel;
//	}

	public TransactionBackupModel getTransactionBackupModel() {
		return transactionBackupModel;
	}

	public void setTransactionBackupModel(TransactionBackupModel transactionBackupModel) {
		this.transactionBackupModel = transactionBackupModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}