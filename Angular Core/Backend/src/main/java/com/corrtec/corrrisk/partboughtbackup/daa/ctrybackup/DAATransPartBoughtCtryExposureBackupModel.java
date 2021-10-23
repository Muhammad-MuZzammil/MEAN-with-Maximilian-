package com.corrtec.corrrisk.partboughtbackup.daa.ctrybackup;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
//import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryModel;


@Entity
@Table(name = "DL_APP_TRX_PB_EXP_CTRY_BK", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCtryExposureBackupModel extends DAADealActorExposureModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_EXP_CTRY_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "DL_APP_TRX_PB_CTRY_SYS_SEQ")
	private long daaTrxPbCtrySysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ")
	private long trxPbAmdSysSeq;

	@Column(name = "CTRY_LIMIT_DET_SYS_SEQ")
	private Long ctryLimitDetailSysSeq;

	@Column(name = "GROSS_EXP")
	private BigDecimal grossExpAmt;

	@Column(name = "GROSS_EXP_CV")
	private BigDecimal grossExpAmtCV;

	@Column(name = "CUMU_EXP")
	private BigDecimal cumulativeExpAmt;

	@Column(name = "CUMU_EXP_CV")
	private BigDecimal cumulativeExpAmtCV;

	@Column(name = "NET_EXP")
	private BigDecimal netExpAmt;

	@Column(name = "NET_EXP_CV")
	private BigDecimal netExpAmtCV;

	@Column(name = "UNAPP_DIST_EFFECT_CV")
	private BigDecimal unAppDistEffectAmtCV;

	@Column(name = "APP_DIST_EFFECT_CV")
	private BigDecimal appDistEffectAmtCV;

	@Column(name = "SMT_AMT_CV")
	private BigDecimal submittedAmtCv;

	@Column(name = "BLK_AMT_CV")
	private BigDecimal blockedAmtCv;

	@Column(name = "UTLZ_AMT_CV")
	private BigDecimal utilizedAmtCv;

	@Column(name = "MTGT_AMT_CV")
	private BigDecimal mitigationAmtCv;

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

//	@ManyToOne(optional = false)
//	@JoinColumn(name = "CTRY_LIMIT_DET_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
//	private CtryLimitDetailModel ctryLimitDetailModel;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "DL_APP_TRX_PB_CTRY_SYS_SEQ", nullable = false, insertable = true, updatable = false)
//	private DAATransPartBoughtCtryModel daaTransPartBoughtCtryModel;
}