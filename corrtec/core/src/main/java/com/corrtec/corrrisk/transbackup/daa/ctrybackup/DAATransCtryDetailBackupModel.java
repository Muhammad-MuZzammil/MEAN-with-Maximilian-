package com.corrtec.corrrisk.transbackup.daa.ctrybackup;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;

@Entity
@Table(name = "DL_APP_TRX_DTL_CTRY_BK", schema = "CORRRISKADMIN")
public class DAATransCtryDetailBackupModel extends DAADealActorDetailModel {

	@Id
@Column(name = "DL_APP_TRX_DTL_CTRY_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;
	
	@Column(name = "DL_APP_TRX_CTRY_SYS_SEQ")
	private long daaTrxCtrySysSeq;

	@Column(name = "CTRY_LIMIT_DET_SYS_SEQ")
	private Long ctryLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long parentLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LMT_TYPE_SYS_SEQ", referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
	private SysLimittypeModel limitTypeModel;

	@Transient
	private Byte isGross;

	@Column(name = "NONEXISTING_OPTIONAL_LIMIT")
	private Byte isNonExistingOptionalLimit;

	@Column(name = "CODE")
	private String code;

	@Column(name = "CODE_VALUE_SYSSEQ")
	private String codeValueSysSeq;
	
	@Column(name = "RESRV_SYS_SEQ")
	private Long reservationSysSeq;


	@ManyToOne(optional = false)
	@JoinColumn(name = "CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private CtryLimitDetailModel ctryLimitDetailModel;

	public DAATransCtryDetailBackupModel()
	{
		
	}

	public DAATransCtryDetailBackupModel(long sysSeq, Long trxAmdSysSeq, Long ctryLimitDetailSysSeq,
			Long parentLimitDetailSysSeq, Long limitTypeSysSeq, SysLimittypeModel limitTypeModel, Byte isGross,
			Byte isNonExistingOptionalLimit, String code, String codeValueSysSeq, Long reservationSysSeq,
			CtryLimitDetailModel ctryLimitDetailModel) {
		super();
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
		this.parentLimitDetailSysSeq = parentLimitDetailSysSeq;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.limitTypeModel = limitTypeModel;
		this.isGross = isGross;
		this.isNonExistingOptionalLimit = isNonExistingOptionalLimit;
		this.code = code;
		this.codeValueSysSeq = codeValueSysSeq;
		this.reservationSysSeq = reservationSysSeq;
		this.ctryLimitDetailModel = ctryLimitDetailModel;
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

	public Long getCtryLimitDetailSysSeq() {
		return ctryLimitDetailSysSeq;
	}

	public void setCtryLimitDetailSysSeq(Long ctryLimitDetailSysSeq) {
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
	}

	public Long getParentLimitDetailSysSeq() {
		return parentLimitDetailSysSeq;
	}

	public void setParentLimitDetailSysSeq(Long parentLimitDetailSysSeq) {
		this.parentLimitDetailSysSeq = parentLimitDetailSysSeq;
	}

	public Long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
	}

	public SysLimittypeModel getLimitTypeModel() {
		return limitTypeModel;
	}

	public void setLimitTypeModel(SysLimittypeModel limitTypeModel) {
		this.limitTypeModel = limitTypeModel;
	}

	public Byte getIsGross() {
		return isGross;
	}

	public void setIsGross(Byte isGross) {
		this.isGross = isGross;
	}

	public Byte getIsNonExistingOptionalLimit() {
		return isNonExistingOptionalLimit;
	}

	public void setIsNonExistingOptionalLimit(Byte isNonExistingOptionalLimit) {
		this.isNonExistingOptionalLimit = isNonExistingOptionalLimit;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}

	public Long getReservationSysSeq() {
		return reservationSysSeq;
	}

	public void setReservationSysSeq(Long reservationSysSeq) {
		this.reservationSysSeq = reservationSysSeq;
	}

	public CtryLimitDetailModel getCtryLimitDetailModel() {
		return ctryLimitDetailModel;
	}

	public void setCtryLimitDetailModel(CtryLimitDetailModel ctryLimitDetailModel) {
		this.ctryLimitDetailModel = ctryLimitDetailModel;
	}

	
}