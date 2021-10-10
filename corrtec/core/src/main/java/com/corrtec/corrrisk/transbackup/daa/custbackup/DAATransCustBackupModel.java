package com.corrtec.corrrisk.transbackup.daa.custbackup;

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
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.daa.common.DAADealActorModel;
import com.corrtec.corrrisk.transbackup.TransactionBackupModel;

@Entity
@Table(name = "DL_APP_TRX_CB_BK", schema = "CORRRISKADMIN")
public class DAATransCustBackupModel extends DAADealActorModel {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "DL_APP_TRX_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "DL_SYS_SEQ")
	private long dealSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", insertable = false, updatable = false)
	private TransactionBackupModel transModel;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@Column(name = "GUAR_SYS_SEQ")
	private Long guarSysSeq;

	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel dealActorModel;

	@Column(name = "CB_SYS_SEQ")
	private long cbSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CB_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel cpModel;

	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

//	@OneToMany(mappedBy = "daaTransCustBackupModel", cascade = CascadeType.ALL)
//	private Set<DAATransCustDetailBackupModel> daaTransCustDetailBackupModel = new HashSet<>();
//
//	@OneToMany(mappedBy = "daaTransCustBackupModel", cascade = CascadeType.ALL)
//	private Set<DAATransCustDetailOptionalBackupModel> daaTransCustDetailOptionalBackupModel = new HashSet<>();
//
//	@OneToMany(mappedBy = "daaTransCustBackupModel", cascade = CascadeType.ALL)
//	private Set<DAATransCustExposureBackupModel> daaTransCustExposureBackupModel = new HashSet<>();

	public DAATransCustBackupModel()
	{
		super();
	}
	public DAATransCustBackupModel(long sysSeq, Long trxAmdSysSeq, long dealSysSeq,
			TransactionBackupModel transModel, long dealTypeSysSeq, Long guarSysSeq, long actorTypeSysSeq,
			SysActortypeModel dealActorModel, long cbSysSeq, CounterPartyModel cpModel, byte isBlockLimit,
			Set<DAATransCustDetailBackupModel> daaTransCustDetailBackupModel,
			Set<DAATransCustDetailOptionalBackupModel> daaTransCustDetailOptionalBackupModel,
			Set<DAATransCustExposureBackupModel> daaTransCustExposureBackupModel) {
		
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.dealSysSeq = dealSysSeq;
		this.transModel = transModel;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.guarSysSeq = guarSysSeq;
		this.actorTypeSysSeq = actorTypeSysSeq;
		this.dealActorModel = dealActorModel;
		this.cbSysSeq = cbSysSeq;
		this.cpModel = cpModel;
		this.isBlockLimit = isBlockLimit;
//		this.daaTransCustDetailBackupModel = daaTransCustDetailBackupModel;
//		this.daaTransCustDetailOptionalBackupModel = daaTransCustDetailOptionalBackupModel;
//		this.daaTransCustExposureBackupModel = daaTransCustExposureBackupModel;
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
	public TransactionBackupModel getTransModel() {
		return transModel;
	}
	public void setTransModel(TransactionBackupModel transModel) {
		this.transModel = transModel;
	}
	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}
	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}
	public Long getGuarSysSeq() {
		return guarSysSeq;
	}
	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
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
	public long getCbSysSeq() {
		return cbSysSeq;
	}
	public void setCbSysSeq(long cbSysSeq) {
		this.cbSysSeq = cbSysSeq;
	}
	public CounterPartyModel getCpModel() {
		return cpModel;
	}
	public void setCpModel(CounterPartyModel cpModel) {
		this.cpModel = cpModel;
	}
	public byte getIsBlockLimit() {
		return isBlockLimit;
	}
	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}
//	public Set<DAATransCustDetailBackupModel> getDaaTransCustDetailBackupModel() {
//		return daaTransCustDetailBackupModel;
//	}
//	public void setDaaTransCustDetailBackupModel(Set<DAATransCustDetailBackupModel> daaTransCustDetailBackupModel) {
//		this.daaTransCustDetailBackupModel = daaTransCustDetailBackupModel;
//	}
//	public Set<DAATransCustDetailOptionalBackupModel> getDaaTransCustDetailOptionalBackupModel() {
//		return daaTransCustDetailOptionalBackupModel;
//	}
//	public void setDaaTransCustDetailOptionalBackupModel(
//			Set<DAATransCustDetailOptionalBackupModel> daaTransCustDetailOptionalBackupModel) {
//		this.daaTransCustDetailOptionalBackupModel = daaTransCustDetailOptionalBackupModel;
//	}
//	public Set<DAATransCustExposureBackupModel> getDaaTransCustExposureBackupModel() {
//		return daaTransCustExposureBackupModel;
//	}
//	public void setDaaTransCustExposureBackupModel(Set<DAATransCustExposureBackupModel> daaTransCustExposureBackupModel) {
//		this.daaTransCustExposureBackupModel = daaTransCustExposureBackupModel;
//	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}