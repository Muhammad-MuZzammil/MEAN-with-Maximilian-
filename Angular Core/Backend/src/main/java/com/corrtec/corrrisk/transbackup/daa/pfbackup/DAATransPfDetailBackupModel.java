package com.corrtec.corrrisk.transbackup.daa.pfbackup;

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

import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorDetailModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfModel;

@Entity
@Table(name = "DL_APP_TRX_DTL_PF_BK", schema = "CORRRISKADMIN")
public class DAATransPfDetailBackupModel extends DAADealActorDetailModel {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "DL_APP_TRX_DTL_PF_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "DL_APP_TRX_PF_SYS_SEQ")
	private long daaTrxPfSysSeq;

	@Column(name = "PF_LIMIT_DET_SYS_SEQ")
	private Long pfLimitDetailSysSeq;

	@Column(name = "PRNT_LIMIT_DET_SYS_SEQ")
	private Long prntPFLimitDetailSysSeq;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@Transient
	private Byte isGross;

	@Column(name = "NONEXISTING_OPTIONAL_LIMIT")
	private Byte isNonExistingOptionalLimit;

	@Column(name = "CODE")
	private String code;

	@Column(name = "CODE_VALUE_SYSSEQ")
	private String codeValueSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "PF_LIMIT_DET_SYS_SEQ", referencedColumnName = "PF_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private PortfolioLimitDetailModel pfLimitDetailModel;

	public DAATransPfDetailBackupModel() {
		super();
	}

	public DAATransPfDetailBackupModel(long sysSeq, Long trxAmdSysSeq, Long pfLimitDetailSysSeq,
			Long prntPFLimitDetailSysSeq, Long limitTypeSysSeq, Byte isGross, Byte isNonExistingOptionalLimit,
			String code, String codeValueSysSeq, PortfolioLimitDetailModel pfLimitDetailModel) {
		super();
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.pfLimitDetailSysSeq = pfLimitDetailSysSeq;
		this.prntPFLimitDetailSysSeq = prntPFLimitDetailSysSeq;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.isGross = isGross;
		this.isNonExistingOptionalLimit = isNonExistingOptionalLimit;
		this.code = code;
		this.codeValueSysSeq = codeValueSysSeq;
		this.pfLimitDetailModel = pfLimitDetailModel;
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

	public Long getPfLimitDetailSysSeq() {
		return pfLimitDetailSysSeq;
	}

	public void setPfLimitDetailSysSeq(Long pfLimitDetailSysSeq) {
		this.pfLimitDetailSysSeq = pfLimitDetailSysSeq;
	}

	public Long getPrntPFLimitDetailSysSeq() {
		return prntPFLimitDetailSysSeq;
	}

	public void setPrntPFLimitDetailSysSeq(Long prntPFLimitDetailSysSeq) {
		this.prntPFLimitDetailSysSeq = prntPFLimitDetailSysSeq;
	}

	public Long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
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

	public PortfolioLimitDetailModel getPfLimitDetailModel() {
		return pfLimitDetailModel;
	}

	public void setPfLimitDetailModel(PortfolioLimitDetailModel pfLimitDetailModel) {
		this.pfLimitDetailModel = pfLimitDetailModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}