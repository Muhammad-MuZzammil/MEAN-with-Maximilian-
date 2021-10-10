package com.corrtec.corrrisk.transbackup.daa.custbackup;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorExposureModel;

@Entity
@DynamicUpdate
@Table(name = "DL_APP_TRX_EXP_CB_BK", schema = "CORRRISKADMIN")
public class DAATransCustExposureBackupModel extends DAADealActorExposureModel {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "DL_APP_TRX_EXP_CB_SYS_SEQ")
	private long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "DL_APP_TRX_CB_SYS_SEQ")
	private long daaTrxCbSysSeq;

	@Column(name = "CB_LIMIT_DET_SYS_SEQ")
	private Long cbLimitDetailSysSeq;

	@Column(name = "GROSS_EXP", nullable = false, precision = 20, scale = 3)
	private BigDecimal grossExposureAmt;

	@Column(name = "GROSS_EXP_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal grossExposureAmtCV;

	@Column(name = "CUMU_EXP", nullable = false, precision = 20, scale = 3)
	private BigDecimal cummulativeExposureAmt;

	@Column(name = "CUMU_EXP_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cummulativeExposureAmtCV;

	@Column(name = "NET_EXP", nullable = false, precision = 20, scale = 3)
	private BigDecimal netExposureAmt;

	@Column(name = "NET_EXP_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal netExposureAmtCV;

	@Column(name = "UNAPP_DIST_EFFECT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal unapprovedDistEffectsAmtCV;

	@Column(name = "APP_DIST_EFFECT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal approvedDistEffectsAmtCV;

	@Column(name = "SMT_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal submittedAmtCV;

	@Column(name = "BLK_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal blockedAmtCV;

	@Column(name = "UTLZ_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal utilizedAmtCV;

	@Column(name = "MTGT_AMT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal mitigatedAmtCV;

	@Column(name = "LMT_TYPE_SYS_SEQ")
	private Long limitTypeSysSeq;

	@Column(name = "IS_GROSS")
	private Byte isGross;

	@Column(name = "UNAPP_DIST_EFFECT")
	private BigDecimal unAppDistEffectAmt;

	@Column(name = "APP_DIST_EFFECT")
	private BigDecimal appDistEffectAmt;

	@Column(name = "SMT_AMT")
	private BigDecimal submittedAmt;

	@Column(name = "BLK_AMT")
	private BigDecimal blockedAmt;

	@Column(name = "UTLZ_AMT")
	private BigDecimal utilizedAmt;

	@Column(name = "MTGT_AMT")
	private BigDecimal mitigationAmt;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CB_LIMIT_DET_SYS_SEQ", referencedColumnName = "CB_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
	private CBLimitDetailModel cbLimitDetailModel;

	public DAATransCustExposureBackupModel() {
		super();
	}

	public DAATransCustExposureBackupModel(long sysSeq, Long trxAmdSysSeq, Long cbLimitDetailSysSeq,
			BigDecimal grossExposureAmt, BigDecimal grossExposureAmtCV, BigDecimal cummulativeExposureAmt,
			BigDecimal cummulativeExposureAmtCV, BigDecimal netExposureAmt, BigDecimal netExposureAmtCV,
			BigDecimal unapprovedDistEffectsAmtCV, BigDecimal approvedDistEffectsAmtCV, BigDecimal submittedAmtCV,
			BigDecimal blockedAmtCV, BigDecimal utilizedAmtCV, BigDecimal mitigatedAmtCV, Long limitTypeSysSeq,
			Byte isGross, BigDecimal unAppDistEffectAmt, BigDecimal appDistEffectAmt, BigDecimal submittedAmt,
			BigDecimal blockedAmt, BigDecimal utilizedAmt, BigDecimal mitigationAmt,
			CBLimitDetailModel cbLimitDetailModel) {
		super();
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
		this.grossExposureAmt = grossExposureAmt;
		this.grossExposureAmtCV = grossExposureAmtCV;
		this.cummulativeExposureAmt = cummulativeExposureAmt;
		this.cummulativeExposureAmtCV = cummulativeExposureAmtCV;
		this.netExposureAmt = netExposureAmt;
		this.netExposureAmtCV = netExposureAmtCV;
		this.unapprovedDistEffectsAmtCV = unapprovedDistEffectsAmtCV;
		this.approvedDistEffectsAmtCV = approvedDistEffectsAmtCV;
		this.submittedAmtCV = submittedAmtCV;
		this.blockedAmtCV = blockedAmtCV;
		this.utilizedAmtCV = utilizedAmtCV;
		this.mitigatedAmtCV = mitigatedAmtCV;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.isGross = isGross;
		this.unAppDistEffectAmt = unAppDistEffectAmt;
		this.appDistEffectAmt = appDistEffectAmt;
		this.submittedAmt = submittedAmt;
		this.blockedAmt = blockedAmt;
		this.utilizedAmt = utilizedAmt;
		this.mitigationAmt = mitigationAmt;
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

	public BigDecimal getGrossExposureAmt() {
		return grossExposureAmt;
	}

	public void setGrossExposureAmt(BigDecimal grossExposureAmt) {
		this.grossExposureAmt = grossExposureAmt;
	}

	public BigDecimal getGrossExposureAmtCV() {
		return grossExposureAmtCV;
	}

	public void setGrossExposureAmtCV(BigDecimal grossExposureAmtCV) {
		this.grossExposureAmtCV = grossExposureAmtCV;
	}

	public BigDecimal getCummulativeExposureAmt() {
		return cummulativeExposureAmt;
	}

	public void setCummulativeExposureAmt(BigDecimal cummulativeExposureAmt) {
		this.cummulativeExposureAmt = cummulativeExposureAmt;
	}

	public BigDecimal getCummulativeExposureAmtCV() {
		return cummulativeExposureAmtCV;
	}

	public void setCummulativeExposureAmtCV(BigDecimal cummulativeExposureAmtCV) {
		this.cummulativeExposureAmtCV = cummulativeExposureAmtCV;
	}

	public BigDecimal getNetExposureAmt() {
		return netExposureAmt;
	}

	public void setNetExposureAmt(BigDecimal netExposureAmt) {
		this.netExposureAmt = netExposureAmt;
	}

	public BigDecimal getNetExposureAmtCV() {
		return netExposureAmtCV;
	}

	public void setNetExposureAmtCV(BigDecimal netExposureAmtCV) {
		this.netExposureAmtCV = netExposureAmtCV;
	}

	public BigDecimal getUnapprovedDistEffectsAmtCV() {
		return unapprovedDistEffectsAmtCV;
	}

	public void setUnapprovedDistEffectsAmtCV(BigDecimal unapprovedDistEffectsAmtCV) {
		this.unapprovedDistEffectsAmtCV = unapprovedDistEffectsAmtCV;
	}

	public BigDecimal getApprovedDistEffectsAmtCV() {
		return approvedDistEffectsAmtCV;
	}

	public void setApprovedDistEffectsAmtCV(BigDecimal approvedDistEffectsAmtCV) {
		this.approvedDistEffectsAmtCV = approvedDistEffectsAmtCV;
	}

	public BigDecimal getSubmittedAmtCV() {
		return submittedAmtCV;
	}

	public void setSubmittedAmtCV(BigDecimal submittedAmtCV) {
		this.submittedAmtCV = submittedAmtCV;
	}

	public BigDecimal getBlockedAmtCV() {
		return blockedAmtCV;
	}

	public void setBlockedAmtCV(BigDecimal blockedAmtCV) {
		this.blockedAmtCV = blockedAmtCV;
	}

	public BigDecimal getUtilizedAmtCV() {
		return utilizedAmtCV;
	}

	public void setUtilizedAmtCV(BigDecimal utilizedAmtCV) {
		this.utilizedAmtCV = utilizedAmtCV;
	}

	public BigDecimal getMitigatedAmtCV() {
		return mitigatedAmtCV;
	}

	public void setMitigatedAmtCV(BigDecimal mitigatedAmtCV) {
		this.mitigatedAmtCV = mitigatedAmtCV;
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

	public BigDecimal getUnAppDistEffectAmt() {
		return unAppDistEffectAmt;
	}

	public void setUnAppDistEffectAmt(BigDecimal unAppDistEffectAmt) {
		this.unAppDistEffectAmt = unAppDistEffectAmt;
	}

	public BigDecimal getAppDistEffectAmt() {
		return appDistEffectAmt;
	}

	public void setAppDistEffectAmt(BigDecimal appDistEffectAmt) {
		this.appDistEffectAmt = appDistEffectAmt;
	}

	public BigDecimal getSubmittedAmt() {
		return submittedAmt;
	}

	public void setSubmittedAmt(BigDecimal submittedAmt) {
		this.submittedAmt = submittedAmt;
	}

	public BigDecimal getBlockedAmt() {
		return blockedAmt;
	}

	public void setBlockedAmt(BigDecimal blockedAmt) {
		this.blockedAmt = blockedAmt;
	}

	public BigDecimal getUtilizedAmt() {
		return utilizedAmt;
	}

	public void setUtilizedAmt(BigDecimal utilizedAmt) {
		this.utilizedAmt = utilizedAmt;
	}

	public BigDecimal getMitigationAmt() {
		return mitigationAmt;
	}

	public void setMitigationAmt(BigDecimal mitigationAmt) {
		this.mitigationAmt = mitigationAmt;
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