package com.corrtec.corrrisk.partboughtbackup.daa.custbackup;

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

import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.corrrisk.daa.common.DAADealActorExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustModel;


@Entity
@Table(name = "DL_APP_TRX_PB_EXP_CB_BK", schema = "CORRRISKADMIN")
public class DAATransPartBoughtCustExposureBackupModel extends DAADealActorExposureModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_APP_TRX_PB_EXP_CB_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "DL_APP_TRX_PB_CB_SYS_SEQ")
	private long daaTrxPbCbSysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ")
	private long trxPbAmdSysSeq;

	@Column(name = "CB_LIMIT_DET_SYS_SEQ")
	private long cbLimitDetailSysSeq;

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

//	@ManyToOne(optional = false)
//	@JoinColumn(name = "CB_LIMIT_DET_SYS_SEQ", referencedColumnName = "CB_LIMIT_DET_SYS_SEQ", insertable = false, updatable = false)
//	private CBLimitDetailModel cbLimitDetailModel;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "DL_APP_TRX_PB_CB_SYS_SEQ", nullable = false, insertable = true, updatable = false)
//	private DAATransPartBoughtCustModel daaTransPartBoughtCustModel;
}