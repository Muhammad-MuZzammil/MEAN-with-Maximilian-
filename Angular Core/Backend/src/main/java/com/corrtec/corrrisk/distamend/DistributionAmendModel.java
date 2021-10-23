/**
 * 
 */
package com.corrtec.corrrisk.distamend;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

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
import javax.persistence.Version;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.counterpartytier.CounterPartyTierModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.customergroup.CustomerGroupModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;
import com.corrtec.core.setup.region.RegionModel;
import com.corrtec.corrrisk.distamend.uw.prtcpnt.DistAmdUWPrtcpntModel;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

@Entity
@Table(name = "trx_dist_amd", schema = "corrriskadmin")
public class DistributionAmendModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TRX_DIST_AMD_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "TRX_DIST_SYS_SEQ", nullable = false, precision = 10)
	private long trxDistSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_DIST_SYS_SEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
	private DistributionModel distModel;

	@Column(name = "TRX_SYS_SEQ", nullable = true, precision = 10)
	private Long trxSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel trx;

	@Column(name = "TRX_PB_SYS_SEQ", nullable = true, precision = 10)
	private Long trxPbSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel trxPb;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = true, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ", nullable = true, precision = 10)
	private Long trxPbAmdSysSeq;

	@Column(name = "DIST_TYPE", nullable = false, precision = 2)
	private int distType;

	@Column(name = "IS_RESERVE_REQ", nullable = true, precision = 1)
	private Integer isReserveReq;

	@Column(name = "ENTERED_BY_SYS_SEQ", nullable = false)
	private long enteredBySysSeq;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "ENTERED_BY_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel enteredByBranch;

	@Column(name = "BR_SYS_SEQ", nullable = false)
	private long brSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "BR_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel bookingBranch;

	@Column(name = "DIST_AMD_REF_NO", unique = true, nullable = true, length = 20)
	private String distAmendRefNo;

	@Column(name = "CP_SYS_SEQ", nullable = true)
	private Long cpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel counterParty;

	@Column(name = "CUST_SYS_SEQ", nullable = true)
	private Long custSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CUST_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel customer;

	@Column(name = "PCP_SYS_SEQ", nullable = true)
	private Long pcpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "PCP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel parentCounterParty;

	@Column(name = "DCR_SYS_SEQ", nullable = true)
	private Long dcrSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DCR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel dcr;

	@Column(name = "ICR_SYS_SEQ", nullable = true)
	private Long icrSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel icr;

	@Column(name = "ICR2_SYS_SEQ", nullable = true)
	private Long icr2SysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR2_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel icr2;

	@Column(name = "CP_BRANCH_NAME", nullable = true, length = 35)
	private String cpBranchName;

	@Column(name = "LE_SYS_SEQ", nullable = false, precision = 19)
	private long leSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "LE_SYS_SEQ", referencedColumnName = "LE_SYS_SEQ", insertable = false, updatable = false)
	private LegalEntityModel legalEntity;

	@Column(name = "CU_SYS_SEQ", nullable = true, precision = 19)
	private Long cuSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CU_SYS_SEQ", referencedColumnName = "CU_SYS_SEQ", insertable = false, updatable = false)
	private CUModel controllingUnit;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 19)
	private long ccySysSeq;

	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currency;

	@Column(name = "CCY_RATE", nullable = false, precision = 18, scale = 9)
	private BigDecimal ccyRate;

	@Column(name = "REGN_SYS_SEQ", nullable = true, precision = 19)
	private Long regnSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "REGN_SYS_SEQ", referencedColumnName = "REGN_SYS_SEQ", insertable = false, updatable = false)
	private RegionModel region;

	@Column(name = "ORIG_ST_DATE", nullable = false)
	private Date origStDate;

	@Column(name = "ST_DATE", nullable = false)
	private Date stDate;

	@Column(name = "MAT_DATE", nullable = false)
	private Date matDate;

	@Column(name = "IS_CNTR_GUAR_DEAL", nullable = true, precision = 1)
	private Integer isCntrGuarDeal;

	@Column(name = "EXT_TNR_DAYS", nullable = true, precision = 10)
	private Integer extTnrDays;

	@Column(name = "EXT_MAT_DATE", nullable = true)
	private Date exMatDate;

	@Column(name = "AGRMT_SYS_SEQ", nullable = true, precision = 10)
	private Long agrmtSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "AGRMT_SYS_SEQ", referencedColumnName = "AGR_LMT_SYSSEQ", insertable = false, updatable = false)
	private AgreementLimitModel agrLmtModel;

	@Column(name = "FACLTY_SYS_SEQ", nullable = true, precision = 10)
	private Long facltySysSeq;

	@Column(name = "UW_SYS_SEQ", nullable = true, precision = 10)
	private Long uwSysSeq;

	@Column(name = "IS_SETTLE", nullable = true, precision = 1)
	private Integer isSettle;

	@Column(name = "SETTLE_DATE", nullable = true)
	private Date settleDate;

	@Column(name = "SETTLED_ON_DATE", nullable = true)
	private Date settledOnDate;

	@Column(name = "VALUE_DT", nullable = true)
	private Date valueDt;

	@Column(name = "VAL_OF_APP_DT", nullable = true)
	private Date valOfAppDt;

	@Column(name = "MAT_GRACE_DAYS", nullable = true, precision = 10)
	private BigDecimal matGraceDays;

	@Column(name = "TNR_DAYS", nullable = true, precision = 10)
	private BigDecimal tnrDays;

	@Column(name = "EXP_SETTLE_DATE", nullable = true)
	private Date expSettleDate;

	@Column(name = "DIST_PCNT", nullable = false, precision = 18, scale = 30)
	private BigDecimal distPcnt;

	@Column(name = "AMD_MODE", nullable = false, precision = 2)
	private int amdMode;

	@Column(name = "AMD_MODE_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal amdModeAmount;

	@Column(name = "AMD_MODE_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal amdModeAmountCv;

	@Column(name = "AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal amount;

	@Column(name = "AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal amountCv;

	@Column(name = "BAL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal balAmount;

	@Column(name = "BAL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal balAmountCv;

	@Column(name = "IS_FUNDED", nullable = false, precision = 1)
	private Integer isFunded;

	@Column(name = "COVER_TYPE", nullable = false, precision = 2)
	private int coverType;

	@Column(name = "IS_RESRV_LMT", nullable = true, precision = 1)
	private Integer isResrvLmt;

	@Column(name = "RESRV_LMT_UPTO", nullable = true)
	private Date resrvLmtUpTo;

	@Column(name = "COMMENTS", nullable = true, length = 1000)
	private String comments;

	@Column(name = "STATUS", nullable = false, precision = 10)
	private int status;

	@ManyToOne(optional = false)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@Column(name = "IS_MERGED", nullable = false, precision = 1)
	private Integer isMerged;

	@Column(name = "PRNT_DL_TYPE", length = 100, nullable = false)
	private String prntDlType;

	@Column(name = "PRNT_DL_ST_DATE", nullable = true)
	private Date prntDlStDate;

	@Column(name = "IS_SETTLE_WITH_PRNT", nullable = false, precision = 1)
	private Integer isSettleWithPrnt;

	@Column(name = "CP_IS_LCL_RISK", nullable = false, precision = 1)
	private int cpIsLclRisk;

	@Column(name = "CUST_IS_LCL_RISK", nullable = false, precision = 1)
	private Integer custIsLclRisk;

	@Column(name = "PCP_IS_LCL_RISK", nullable = true, precision = 1)
	private Integer pcpIsLclRisk;

	@Column(name = "DCR_IS_LCL_RISK", nullable = false, precision = 1)
	private int dcrIsLclRisk;

	@Column(name = "ICR_IS_LCL_RISK", nullable = true, precision = 1)
	private Integer icrIsLclRisk;

	@Column(name = "ICR2_IS_LCL_RISK", nullable = true, precision = 1)
	private Integer icr2IsLclRisk;

	@Column(name = "CP_CUST_GRP_SYS_SEQ", nullable = true, precision = 19)
	private Long cpCustGrpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel counterPartyCustGroup;

	@Column(name = "CUST_CUST_GRP_SYS_SEQ", nullable = true, precision = 19)
	private Long custCustGrpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CUST_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel customerCustGroup;

	@Column(name = "PCP_CUST_GRP_SYS_SEQ", nullable = true, precision = 19)
	private Long pcpCustGrpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "PCP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel parentCounterPartyCustGroup;

	@Column(name = "DCR_CUST_GRP_SYS_SEQ", nullable = true, precision = 19)
	private Long dcrCustGrpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DCR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel dcrCustGroup;

	@Column(name = "ICR_CUST_GRP_SYS_SEQ", nullable = true, precision = 19)
	private Long icrCustGrpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel icrCustGroup;

	@Column(name = "ICR2_CUST_GRP_SYS_SEQ", nullable = true, precision = 19)
	private Long icr2CustGrpSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR2_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel icr2CustGroup;

	@Column(name = "CP_CBTIER_SYS_SEQ", nullable = true, precision = 19)
	private Long cpCbtierSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel counterPartyCBTier;

	@Column(name = "CUST_CBTIER_SYS_SEQ", nullable = true, precision = 19)
	private Long custCbtierSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CUST_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel customerCBTier;

	@Column(name = "PCP_CBTIER_SYS_SEQ", nullable = true, precision = 19)
	private Long pcpCbtierSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "PCP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel parentCounterPartyCBTier;

	@Column(name = "DCR_CBTIER_SYS_SEQ", nullable = true, precision = 19)
	private Long dcrCbtierSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DCR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel dcrCBTier;

	@Column(name = "ICR_CBTIER_SYS_SEQ", nullable = true, precision = 19)
	private Long icrCbtierSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel icrCBTier;

	@Column(name = "ICR2_CBTIER_SYS_SEQ", nullable = true, precision = 19)
	private Long icr2CbtierSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR2_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel icr2CBTier;

	@Column(name = "SEC_STATUS", nullable = true, precision = 10)
	private Long secStatus;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SEC_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel secondaryStatusModel;

	@Column(name = "FIRST_APPR_USER_SYS_SEQ", nullable = true, precision = 19)
	private Long firstApprUserSysSeq;

//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "FIRST_APPR_USER_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
//	private UserModel firstApprover;

	@Column(name = "FIRST_APPR_DATE", nullable = true)
	private Timestamp firstApprDate;

	@Column(name = "SECND_APPR_USER_SYS_SEQ", nullable = true, precision = 19)
	private Long secndApprUserSysSeq;

//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SECND_APPR_USER_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
//	private UserModel secondApprover;

	@Column(name = "SECND_APPR_DATE", nullable = true)
	private Timestamp secndApprDate;

	@Column(name = "IS_APPR_STP", nullable = true, precision = 1)
	private Integer isApprStp;

	@Column(name = "STP_RULE_SYS_SEQ", nullable = true, precision = 10)
	private Long stpRuleSysSeq;

	@Column(name = "IS_REFR_REQ", nullable = true, precision = 1)
	private Integer isRefrReq;

	@Column(name = "IS_BID_DEAL", nullable = true, precision = 1)
	private Integer isBidDeal;

	@Column(name = "IS_DETACHED", nullable = true, precision = 1)
	private Integer isDetached;

	@Column(name = "BID_TRX_DIST_SYS_SEQ", nullable = true, precision = 10)
	private Long bidTrxDistSysSeq;

	@Column(name = "BID_DETCH_AMOUNT", nullable = true, precision = 20, scale = 3)
	private BigDecimal bidDetchAmount;

	@Column(name = "BID_DETCH_AMOUNT_CV", nullable = true, precision = 20, scale = 3)
	private BigDecimal bidDetchAmountCv;

	@Column(name = "BID_INPROCESS_AMOUNT", precision = 20, scale = 3)
	private BigDecimal bidInprocessAmount;

	@Column(name = "BID_INPROCESS_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal bidInprocessAmountCv;

	@Column(name = "MOVE_TO_HIST_DATE", nullable = true)
	private Timestamp moveToHistDate;

	@Column(name = "IS_INTERFACE_DEAL", nullable = true, precision = 1)
	private Integer isInterfaceDeal;

	@Version
	@Column(name = "VERSION_NO", nullable = false, precision = 10)
	private int versionNo;

	// Insurance premium amount
	@Column(name = "INS_PREM_AMT", nullable = true, precision = 28, scale = 5)
	private BigDecimal insPremAmt;

	// Insurance premium amount Counter Value
	@Column(name = "INS_PREM_AMT_CNTRVAL", nullable = true, precision = 28, scale = 5)
	private BigDecimal insPremAmtCntrval;

	// Annualize insurance premium bppa
	@Column(name = "ANULIZE_INS_PREM_BPPA", nullable = true, precision = 18, scale = 9)
	private BigDecimal anulizeInsPremBppa;

	// Insurance skim bppa
	@Column(name = "INS_SKIM_BPPA", nullable = true, precision = 18, scale = 9)
	private BigDecimal insSkimBppa;

	// Asset annualize fee bpppa
	@Column(name = "ASST_ANULIZE_FEE_BPPA", nullable = true, precision = 18, scale = 9)
	private BigDecimal asstAnulizeFeeBppa;

	// Insurance skim amount
	@Column(name = "INS_SKIM_AMT", nullable = true, precision = 28, scale = 5)
	private BigDecimal insSkimAmt;

	// Insurance skim amount counter value
	@Column(name = "INS_SKIM_AMT_CNTRVAL", nullable = true, precision = 28, scale = 5)
	private BigDecimal insSkimAmtCntrval;

	@Column(name = "POSTED_PAYMENT_AMT")
	private BigDecimal postedPaymentAmount;

	@Column(name = "POSTED_PAYMENT_AMT_CV")
	private BigDecimal postedPaymentAmountCv;

	@OneToMany(mappedBy = "distAmendModel")
	private List<DistAmdUWPrtcpntModel> uwPrtcpnt;

	// Just For Back-End -> Not to include in constructors and all
	@Column(name = "LSTACTNSTATUS", precision = 10)
	private Long lstActnStatus;

	public Long getLstActnStatus() {
		return lstActnStatus;
	}

	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}

	// -- ENDS HERE --

	// Empty Constructors
	public DistributionAmendModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getTrxDistSysSeq() {
		return trxDistSysSeq;
	}

	public void setTrxDistSysSeq(long trxDistSysSeq) {
		this.trxDistSysSeq = trxDistSysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public TransactionModel getTrx() {
		return trx;
	}

	public void setTrx(TransactionModel trx) {
		this.trx = trx;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public PartBoughtModel getTrxPb() {
		return trxPb;
	}

	public void setTrxPb(PartBoughtModel trxPb) {
		this.trxPb = trxPb;
	}

	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}

	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}

	public Long getTrxPbAmdSysSeq() {
		return trxPbAmdSysSeq;
	}

	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
	}

	public int getDistType() {
		return distType;
	}

	public void setDistType(int distType) {
		this.distType = distType;
	}

	public Integer getIsReserveReq() {
		return isReserveReq;
	}

	public void setIsReserveReq(Integer isReserveReq) {
		this.isReserveReq = isReserveReq;
	}

	public long getEnteredBySysSeq() {
		return enteredBySysSeq;
	}

	public void setEnteredBySysSeq(long enteredBySysSeq) {
		this.enteredBySysSeq = enteredBySysSeq;
	}

	public SiteModel getEnteredByBranch() {
		return enteredByBranch;
	}

	public void setEnteredByBranch(SiteModel enteredByBranch) {
		this.enteredByBranch = enteredByBranch;
	}

	public long getBrSysSeq() {
		return brSysSeq;
	}

	public void setBrSysSeq(long brSysSeq) {
		this.brSysSeq = brSysSeq;
	}

	public SiteModel getBookingBranch() {
		return bookingBranch;
	}

	public void setBookingBranch(SiteModel bookingBranch) {
		this.bookingBranch = bookingBranch;
	}

	public String getDistAmendRefNo() {
		return distAmendRefNo;
	}

	public void setDistAmendRefNo(String distAmendRefNo) {
		this.distAmendRefNo = distAmendRefNo;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public CounterPartyModel getCounterParty() {
		return counterParty;
	}

	public void setCounterParty(CounterPartyModel counterParty) {
		this.counterParty = counterParty;
	}

	public Long getCustSysSeq() {
		return custSysSeq;
	}

	public void setCustSysSeq(Long custSysSeq) {
		this.custSysSeq = custSysSeq;
	}

	public CounterPartyModel getCustomer() {
		return customer;
	}

	public void setCustomer(CounterPartyModel customer) {
		this.customer = customer;
	}

	public Long getPcpSysSeq() {
		return pcpSysSeq;
	}

	public void setPcpSysSeq(Long pcpSysSeq) {
		this.pcpSysSeq = pcpSysSeq;
	}

	public CounterPartyModel getParentCounterParty() {
		return parentCounterParty;
	}

	public void setParentCounterParty(CounterPartyModel parentCounterParty) {
		this.parentCounterParty = parentCounterParty;
	}

	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}

	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}

	public CountryModel getDcr() {
		return dcr;
	}

	public void setDcr(CountryModel dcr) {
		this.dcr = dcr;
	}

	public Long getIcrSysSeq() {
		return icrSysSeq;
	}

	public void setIcrSysSeq(Long icrSysSeq) {
		this.icrSysSeq = icrSysSeq;
	}

	public CountryModel getIcr() {
		return icr;
	}

	public void setIcr(CountryModel icr) {
		this.icr = icr;
	}

	public Long getIcr2SysSeq() {
		return icr2SysSeq;
	}

	public void setIcr2SysSeq(Long icr2SysSeq) {
		this.icr2SysSeq = icr2SysSeq;
	}

	public CountryModel getIcr2() {
		return icr2;
	}

	public void setIcr2(CountryModel icr2) {
		this.icr2 = icr2;
	}

	public String getCpBranchName() {
		return cpBranchName;
	}

	public void setCpBranchName(String cpBranchName) {
		this.cpBranchName = cpBranchName;
	}

	public long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public LegalEntityModel getLegalEntity() {
		return legalEntity;
	}

	public void setLegalEntity(LegalEntityModel legalEntity) {
		this.legalEntity = legalEntity;
	}

	public Long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public CUModel getControllingUnit() {
		return controllingUnit;
	}

	public void setControllingUnit(CUModel controllingUnit) {
		this.controllingUnit = controllingUnit;
	}

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public CurrencyModel getCurrency() {
		return currency;
	}

	public void setCurrency(CurrencyModel currency) {
		this.currency = currency;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public Long getRegnSysSeq() {
		return regnSysSeq;
	}

	public void setRegnSysSeq(Long regnSysSeq) {
		this.regnSysSeq = regnSysSeq;
	}

	public RegionModel getRegion() {
		return region;
	}

	public void setRegion(RegionModel region) {
		this.region = region;
	}

	public Date getOrigStDate() {
		return origStDate;
	}

	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}

	public Date getStDate() {
		return stDate;
	}

	public void setStDate(Date stDate) {
		this.stDate = stDate;
	}

	public Date getMatDate() {
		return matDate;
	}

	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}

	public Integer getIsCntrGuarDeal() {
		return isCntrGuarDeal;
	}

	public void setIsCntrGuarDeal(Integer isCntrGuarDeal) {
		this.isCntrGuarDeal = isCntrGuarDeal;
	}

	public Integer getExtTnrDays() {
		return extTnrDays;
	}

	public void setExtTnrDays(Integer extTnrDays) {
		this.extTnrDays = extTnrDays;
	}

	public Date getExMatDate() {
		return exMatDate;
	}

	public void setExMatDate(Date exMatDate) {
		this.exMatDate = exMatDate;
	}

	public Long getAgrmtSysSeq() {
		return agrmtSysSeq;
	}

	public void setAgrmtSysSeq(Long agrmtSysSeq) {
		this.agrmtSysSeq = agrmtSysSeq;
	}

	public AgreementLimitModel getAgrLmtModel() {
		return agrLmtModel;
	}

	public void setAgrLmtModel(AgreementLimitModel agrLmtModel) {
		this.agrLmtModel = agrLmtModel;
	}

	public Long getFacltySysSeq() {
		return facltySysSeq;
	}

	public void setFacltySysSeq(Long facltySysSeq) {
		this.facltySysSeq = facltySysSeq;
	}

	public Long getUwSysSeq() {
		return uwSysSeq;
	}

	public void setUwSysSeq(Long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	public Integer getIsSettle() {
		return isSettle;
	}

	public void setIsSettle(Integer isSettle) {
		this.isSettle = isSettle;
	}

	public Date getSettleDate() {
		return settleDate;
	}

	public void setSettleDate(Date settleDate) {
		this.settleDate = settleDate;
	}

	public Date getSettledOnDate() {
		return settledOnDate;
	}

	public void setSettledOnDate(Date settledOnDate) {
		this.settledOnDate = settledOnDate;
	}

	public Date getValueDt() {
		return valueDt;
	}

	public void setValueDt(Date valueDt) {
		this.valueDt = valueDt;
	}

	public Date getValOfAppDt() {
		return valOfAppDt;
	}

	public void setValOfAppDt(Date valOfAppDt) {
		this.valOfAppDt = valOfAppDt;
	}

	public BigDecimal getMatGraceDays() {
		return matGraceDays;
	}

	public void setMatGraceDays(BigDecimal matGraceDays) {
		this.matGraceDays = matGraceDays;
	}

	public BigDecimal getTnrDays() {
		return tnrDays;
	}

	public void setTnrDays(BigDecimal tnrDays) {
		this.tnrDays = tnrDays;
	}

	public Date getExpSettleDate() {
		return expSettleDate;
	}

	public void setExpSettleDate(Date expSettleDate) {
		this.expSettleDate = expSettleDate;
	}

	public BigDecimal getDistPcnt() {
		return distPcnt;
	}

	public void setDistPcnt(BigDecimal distPcnt) {
		this.distPcnt = distPcnt;
	}

	public int getAmdMode() {
		return amdMode;
	}

	public void setAmdMode(int amdMode) {
		this.amdMode = amdMode;
	}

	public BigDecimal getAmdModeAmount() {
		return amdModeAmount;
	}

	public void setAmdModeAmount(BigDecimal amdModeAmount) {
		this.amdModeAmount = amdModeAmount;
	}

	public BigDecimal getAmdModeAmountCv() {
		return amdModeAmountCv;
	}

	public void setAmdModeAmountCv(BigDecimal amdModeAmountCv) {
		this.amdModeAmountCv = amdModeAmountCv;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getAmountCv() {
		return amountCv;
	}

	public void setAmountCv(BigDecimal amountCv) {
		this.amountCv = amountCv;
	}

	public BigDecimal getBalAmount() {
		return balAmount;
	}

	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}

	public BigDecimal getBalAmountCv() {
		return balAmountCv;
	}

	public void setBalAmountCv(BigDecimal balAmountCv) {
		this.balAmountCv = balAmountCv;
	}

	public Integer getIsFunded() {
		return isFunded;
	}

	public void setIsFunded(Integer isFunded) {
		this.isFunded = isFunded;
	}

	public int getCoverType() {
		return coverType;
	}

	public void setCoverType(int coverType) {
		this.coverType = coverType;
	}

	public Integer getIsResrvLmt() {
		return isResrvLmt;
	}

	public void setIsResrvLmt(Integer isResrvLmt) {
		this.isResrvLmt = isResrvLmt;
	}

	public Date getResrvLmtUpTo() {
		return resrvLmtUpTo;
	}

	public void setResrvLmtUpTo(Date resrvLmtUpTo) {
		this.resrvLmtUpTo = resrvLmtUpTo;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public Integer getIsMerged() {
		return isMerged;
	}

	public void setIsMerged(Integer isMerged) {
		this.isMerged = isMerged;
	}

	public String getPrntDlType() {
		return prntDlType;
	}

	public void setPrntDlType(String prntDlType) {
		this.prntDlType = prntDlType;
	}

	public Date getPrntDlStDate() {
		return prntDlStDate;
	}

	public void setPrntDlStDate(Date prntDlStDate) {
		this.prntDlStDate = prntDlStDate;
	}

	public Integer getIsSettleWithPrnt() {
		return isSettleWithPrnt;
	}

	public void setIsSettleWithPrnt(Integer isSettleWithPrnt) {
		this.isSettleWithPrnt = isSettleWithPrnt;
	}

	public int getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(int cpIsLclRisk) {
		this.cpIsLclRisk = cpIsLclRisk;
	}

	public Integer getCustIsLclRisk() {
		return custIsLclRisk;
	}

	public void setCustIsLclRisk(Integer custIsLclRisk) {
		this.custIsLclRisk = custIsLclRisk;
	}

	public Integer getPcpIsLclRisk() {
		return pcpIsLclRisk;
	}

	public void setPcpIsLclRisk(Integer pcpIsLclRisk) {
		this.pcpIsLclRisk = pcpIsLclRisk;
	}

	public int getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(int dcrIsLclRisk) {
		this.dcrIsLclRisk = dcrIsLclRisk;
	}

	public Integer getIcrIsLclRisk() {
		return icrIsLclRisk;
	}

	public void setIcrIsLclRisk(Integer icrIsLclRisk) {
		this.icrIsLclRisk = icrIsLclRisk;
	}

	public Integer getIcr2IsLclRisk() {
		return icr2IsLclRisk;
	}

	public void setIcr2IsLclRisk(Integer icr2IsLclRisk) {
		this.icr2IsLclRisk = icr2IsLclRisk;
	}

	public Long getCpCustGrpSysSeq() {
		return cpCustGrpSysSeq;
	}

	public void setCpCustGrpSysSeq(Long cpCustGrpSysSeq) {
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
	}

	public CustomerGroupModel getCounterPartyCustGroup() {
		return counterPartyCustGroup;
	}

	public void setCounterPartyCustGroup(CustomerGroupModel counterPartyCustGroup) {
		this.counterPartyCustGroup = counterPartyCustGroup;
	}

	public Long getCustCustGrpSysSeq() {
		return custCustGrpSysSeq;
	}

	public void setCustCustGrpSysSeq(Long custCustGrpSysSeq) {
		this.custCustGrpSysSeq = custCustGrpSysSeq;
	}

	public CustomerGroupModel getCustomerCustGroup() {
		return customerCustGroup;
	}

	public void setCustomerCustGroup(CustomerGroupModel customerCustGroup) {
		this.customerCustGroup = customerCustGroup;
	}

	public Long getPcpCustGrpSysSeq() {
		return pcpCustGrpSysSeq;
	}

	public void setPcpCustGrpSysSeq(Long pcpCustGrpSysSeq) {
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
	}

	public CustomerGroupModel getParentCounterPartyCustGroup() {
		return parentCounterPartyCustGroup;
	}

	public void setParentCounterPartyCustGroup(CustomerGroupModel parentCounterPartyCustGroup) {
		this.parentCounterPartyCustGroup = parentCounterPartyCustGroup;
	}

	public Long getDcrCustGrpSysSeq() {
		return dcrCustGrpSysSeq;
	}

	public void setDcrCustGrpSysSeq(Long dcrCustGrpSysSeq) {
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
	}

	public CustomerGroupModel getDcrCustGroup() {
		return dcrCustGroup;
	}

	public void setDcrCustGroup(CustomerGroupModel dcrCustGroup) {
		this.dcrCustGroup = dcrCustGroup;
	}

	public Long getIcrCustGrpSysSeq() {
		return icrCustGrpSysSeq;
	}

	public void setIcrCustGrpSysSeq(Long icrCustGrpSysSeq) {
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
	}

	public CustomerGroupModel getIcrCustGroup() {
		return icrCustGroup;
	}

	public void setIcrCustGroup(CustomerGroupModel icrCustGroup) {
		this.icrCustGroup = icrCustGroup;
	}

	public Long getIcr2CustGrpSysSeq() {
		return icr2CustGrpSysSeq;
	}

	public void setIcr2CustGrpSysSeq(Long icr2CustGrpSysSeq) {
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
	}

	public CustomerGroupModel getIcr2CustGroup() {
		return icr2CustGroup;
	}

	public void setIcr2CustGroup(CustomerGroupModel icr2CustGroup) {
		this.icr2CustGroup = icr2CustGroup;
	}

	public Long getCpCbtierSysSeq() {
		return cpCbtierSysSeq;
	}

	public void setCpCbtierSysSeq(Long cpCbtierSysSeq) {
		this.cpCbtierSysSeq = cpCbtierSysSeq;
	}

	public CounterPartyTierModel getCounterPartyCBTier() {
		return counterPartyCBTier;
	}

	public void setCounterPartyCBTier(CounterPartyTierModel counterPartyCBTier) {
		this.counterPartyCBTier = counterPartyCBTier;
	}

	public Long getCustCbtierSysSeq() {
		return custCbtierSysSeq;
	}

	public void setCustCbtierSysSeq(Long custCbtierSysSeq) {
		this.custCbtierSysSeq = custCbtierSysSeq;
	}

	public CounterPartyTierModel getCustomerCBTier() {
		return customerCBTier;
	}

	public void setCustomerCBTier(CounterPartyTierModel customerCBTier) {
		this.customerCBTier = customerCBTier;
	}

	public Long getPcpCbtierSysSeq() {
		return pcpCbtierSysSeq;
	}

	public void setPcpCbtierSysSeq(Long pcpCbtierSysSeq) {
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
	}

	public CounterPartyTierModel getParentCounterPartyCBTier() {
		return parentCounterPartyCBTier;
	}

	public void setParentCounterPartyCBTier(CounterPartyTierModel parentCounterPartyCBTier) {
		this.parentCounterPartyCBTier = parentCounterPartyCBTier;
	}

	public Long getDcrCbtierSysSeq() {
		return dcrCbtierSysSeq;
	}

	public void setDcrCbtierSysSeq(Long dcrCbtierSysSeq) {
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
	}

	public CounterPartyTierModel getDcrCBTier() {
		return dcrCBTier;
	}

	public void setDcrCBTier(CounterPartyTierModel dcrCBTier) {
		this.dcrCBTier = dcrCBTier;
	}

	public Long getIcrCbtierSysSeq() {
		return icrCbtierSysSeq;
	}

	public void setIcrCbtierSysSeq(Long icrCbtierSysSeq) {
		this.icrCbtierSysSeq = icrCbtierSysSeq;
	}

	public CounterPartyTierModel getIcrCBTier() {
		return icrCBTier;
	}

	public void setIcrCBTier(CounterPartyTierModel icrCBTier) {
		this.icrCBTier = icrCBTier;
	}

	public Long getIcr2CbtierSysSeq() {
		return icr2CbtierSysSeq;
	}

	public void setIcr2CbtierSysSeq(Long icr2CbtierSysSeq) {
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
	}

	public CounterPartyTierModel getIcr2CBTier() {
		return icr2CBTier;
	}

	public void setIcr2CBTier(CounterPartyTierModel icr2cbTier) {
		icr2CBTier = icr2cbTier;
	}

	public Long getSecStatus() {
		return secStatus;
	}

	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}

	public StatusModel getSecondaryStatusModel() {
		return secondaryStatusModel;
	}

	public void setSecondaryStatusModel(StatusModel secondaryStatusModel) {
		this.secondaryStatusModel = secondaryStatusModel;
	}

	public Long getFirstApprUserSysSeq() {
		return firstApprUserSysSeq;
	}

	public void setFirstApprUserSysSeq(Long firstApprUserSysSeq) {
		this.firstApprUserSysSeq = firstApprUserSysSeq;
	}

	public Timestamp getFirstApprDate() {
		return firstApprDate;
	}

	public void setFirstApprDate(Timestamp firstApprDate) {
		this.firstApprDate = firstApprDate;
	}

	public Long getSecndApprUserSysSeq() {
		return secndApprUserSysSeq;
	}

	public void setSecndApprUserSysSeq(Long secndApprUserSysSeq) {
		this.secndApprUserSysSeq = secndApprUserSysSeq;
	}

	public Timestamp getSecndApprDate() {
		return secndApprDate;
	}

	public void setSecndApprDate(Timestamp secndApprDate) {
		this.secndApprDate = secndApprDate;
	}

	public Integer getIsApprStp() {
		return isApprStp;
	}

	public void setIsApprStp(Integer isApprStp) {
		this.isApprStp = isApprStp;
	}

	public Long getStpRuleSysSeq() {
		return stpRuleSysSeq;
	}

	public void setStpRuleSysSeq(Long stpRuleSysSeq) {
		this.stpRuleSysSeq = stpRuleSysSeq;
	}

	public Integer getIsRefrReq() {
		return isRefrReq;
	}

	public void setIsRefrReq(Integer isRefrReq) {
		this.isRefrReq = isRefrReq;
	}

	public Integer getIsBidDeal() {
		return isBidDeal;
	}

	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}

	public Integer getIsDetached() {
		return isDetached;
	}

	public void setIsDetached(Integer isDetached) {
		this.isDetached = isDetached;
	}

	public Long getBidTrxDistSysSeq() {
		return bidTrxDistSysSeq;
	}

	public void setBidTrxDistSysSeq(Long bidTrxDistSysSeq) {
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
	}

	public BigDecimal getBidDetchAmount() {
		return bidDetchAmount;
	}

	public void setBidDetchAmount(BigDecimal bidDetchAmount) {
		this.bidDetchAmount = bidDetchAmount;
	}

	public BigDecimal getBidDetchAmountCv() {
		return bidDetchAmountCv;
	}

	public void setBidDetchAmountCv(BigDecimal bidDetchAmountCv) {
		this.bidDetchAmountCv = bidDetchAmountCv;
	}

	public BigDecimal getBidInprocessAmount() {
		return bidInprocessAmount;
	}

	public void setBidInprocessAmount(BigDecimal bidInprocessAmount) {
		this.bidInprocessAmount = bidInprocessAmount;
	}

	public BigDecimal getBidInprocessAmountCv() {
		return bidInprocessAmountCv;
	}

	public void setBidInprocessAmountCv(BigDecimal bidInprocessAmountCv) {
		this.bidInprocessAmountCv = bidInprocessAmountCv;
	}

	public Timestamp getMoveToHistDate() {
		return moveToHistDate;
	}

	public void setMoveToHistDate(Timestamp moveToHistDate) {
		this.moveToHistDate = moveToHistDate;
	}

	public Integer getIsInterfaceDeal() {
		return isInterfaceDeal;
	}

	public void setIsInterfaceDeal(Integer isInterfaceDeal) {
		this.isInterfaceDeal = isInterfaceDeal;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public BigDecimal getInsPremAmt() {
		return insPremAmt;
	}

	public void setInsPremAmt(BigDecimal insPremAmt) {
		this.insPremAmt = insPremAmt;
	}

	public BigDecimal getInsPremAmtCntrval() {
		return insPremAmtCntrval;
	}

	public void setInsPremAmtCntrval(BigDecimal insPremAmtCntrval) {
		this.insPremAmtCntrval = insPremAmtCntrval;
	}

	public BigDecimal getAnulizeInsPremBppa() {
		return anulizeInsPremBppa;
	}

	public void setAnulizeInsPremBppa(BigDecimal anulizeInsPremBppa) {
		this.anulizeInsPremBppa = anulizeInsPremBppa;
	}

	public BigDecimal getInsSkimBppa() {
		return insSkimBppa;
	}

	public void setInsSkimBppa(BigDecimal insSkimBppa) {
		this.insSkimBppa = insSkimBppa;
	}

	public BigDecimal getAsstAnulizeFeeBppa() {
		return asstAnulizeFeeBppa;
	}

	public void setAsstAnulizeFeeBppa(BigDecimal asstAnulizeFeeBppa) {
		this.asstAnulizeFeeBppa = asstAnulizeFeeBppa;
	}

	public BigDecimal getInsSkimAmt() {
		return insSkimAmt;
	}

	public void setInsSkimAmt(BigDecimal insSkimAmt) {
		this.insSkimAmt = insSkimAmt;
	}

	public BigDecimal getInsSkimAmtCntrval() {
		return insSkimAmtCntrval;
	}

	public void setInsSkimAmtCntrval(BigDecimal insSkimAmtCntrval) {
		this.insSkimAmtCntrval = insSkimAmtCntrval;
	}

	public BigDecimal getPostedPaymentAmount() {
		return postedPaymentAmount;
	}

	public void setPostedPaymentAmount(BigDecimal postedPaymentAmount) {
		this.postedPaymentAmount = postedPaymentAmount;
	}

	public BigDecimal getPostedPaymentAmountCv() {
		return postedPaymentAmountCv;
	}

	public void setPostedPaymentAmountCv(BigDecimal postedPaymentAmountCv) {
		this.postedPaymentAmountCv = postedPaymentAmountCv;
	}

	public List<DistAmdUWPrtcpntModel> getUwPrtcpnt() {
		return uwPrtcpnt;
	}

	public void setUwPrtcpnt(List<DistAmdUWPrtcpntModel> uwPrtcpnt) {
		this.uwPrtcpnt = uwPrtcpnt;
	}

}
