package com.corrtec.corrrisk.transbackup.daa.custbackup;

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
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;

@Entity
@Table(name = "DL_APP_TRX_DTL_CB_BK", schema = "CORRRISKADMIN")
public class DAATransCustDetailBackupModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "DL_APP_TRX_DTL_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "DL_APP_TRX_CB_SYS_SEQ")
	private long daaTrxCbSysSeq;

	@Column(name = "CB_LIMIT_DET_SYS_SEQ")
	private Long cbLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long prntCBLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@Column(name = "NONEXISTING_OPTIONAL_LIMIT")
	private Byte isNonExistingOptionalLimit;

	@Column(name = "CODE")
	private String code;

	@Column(name = "CODE_VALUE_SYSSEQ")
	private String codeValueSysSeq;

	@Column(name = "RESRV_SYS_SEQ")
	private Long reservationSysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LMT_TYPE_SYS_SEQ", referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
	private SysLimittypeModel limitTypeModel;

//	@Transient
//	private Long limitTypeSysSeq;

	@Transient
	private Byte isGross;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CB_LIMIT_DET_SYS_SEQ", referencedColumnName = "CB_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private CBLimitDetailModel cbLimitDetailModel;

	public DAATransCustDetailBackupModel() {
		super();
	}

	public DAATransCustDetailBackupModel(long sysSeq, Long trxAmdSysSeq, Long cbLimitDetailSysSeq,
			Long prntCBLimitDetailSysSeq, Long limitTypeSysSeq, Byte isNonExistingOptionalLimit, String code,
			String codeValueSysSeq, Long reservationSysSeq, SysLimittypeModel limitTypeModel, Byte isGross,
			CBLimitDetailModel cbLimitDetailModel) {
		super();
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
		this.prntCBLimitDetailSysSeq = prntCBLimitDetailSysSeq;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.isNonExistingOptionalLimit = isNonExistingOptionalLimit;
		this.code = code;
		this.codeValueSysSeq = codeValueSysSeq;
		this.reservationSysSeq = reservationSysSeq;
		this.limitTypeModel = limitTypeModel;
		this.isGross = isGross;
		this.cbLimitDetailModel = cbLimitDetailModel;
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

	public Long getCbLimitDetailSysSeq() {
		return cbLimitDetailSysSeq;
	}

	public void setCbLimitDetailSysSeq(Long cbLimitDetailSysSeq) {
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
	}

	public Long getPrntCBLimitDetailSysSeq() {
		return prntCBLimitDetailSysSeq;
	}

	public void setPrntCBLimitDetailSysSeq(Long prntCBLimitDetailSysSeq) {
		this.prntCBLimitDetailSysSeq = prntCBLimitDetailSysSeq;
	}

	public Long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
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

	public CBLimitDetailModel getCbLimitDetailModel() {
		return cbLimitDetailModel;
	}

	public void setCbLimitDetailModel(CBLimitDetailModel cbLimitDetailModel) {
		this.cbLimitDetailModel = cbLimitDetailModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
}