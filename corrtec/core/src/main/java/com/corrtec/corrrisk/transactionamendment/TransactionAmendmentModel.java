package com.corrtec.corrrisk.transactionamendment;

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

import org.hibernate.annotations.DynamicUpdate;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.beneficiary.BeneficiaryModel;
import com.corrtec.core.setup.clienttype.ClientTypeModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.counterpartytier.CounterPartyTierModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.customergroup.CustomerGroupModel;
import com.corrtec.core.setup.goods.GoodsModel;
import com.corrtec.core.setup.industry.IndustryModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.core.setup.region.RegionModel;
import com.corrtec.core.setup.sector.SectorModel;
import com.corrtec.corrrisk.transaction.TransCollateralModel;

@Entity
@DynamicUpdate
@Table(name = "TRX_AMD", schema = "corrriskadmin")
public class TransactionAmendmentModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TRX_AMD_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq; // Amendment sysSeq

	@Column(name = "TRX_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long parentTrxSysSeq; // Parent Transaction SysSeq

	@Column(name = "CONTR_REF_NO", unique = true, nullable = false, length = 20)
	private String contrRefNo; // contract ref no

	@Column(name = "TFS_REF_NO", unique = true, nullable = false, length = 20)
	private String tfsRefNo; // tfs ref no

	@Column(name = "OTH_REF_NO", length = 20)
	private String othRefNo; // other ref no

	@Column(name = "BR_SYS_SEQ", nullable = false, precision = 10)
	private Long branchSysSeq; // branch sys seq

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "BR_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel bookingBranch; // join for branch sys seq

	@Column(name = "CP_SYS_SEQ", nullable = false, precision = 10)
	private Long cpSysSeq; // counter party sys seq

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel counterParty;

	@Column(name = "CUST_SYS_SEQ", nullable = false, precision = 10)
	private Long custSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "CUST_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel customer;

	@Column(name = "PCP_SYS_SEQ", precision = 10)
	private Long pcpSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "PCP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel parentCounterParty;

	@Column(name = "DCR_SYS_SEQ", nullable = false, precision = 10)
	private Long dcrSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "DCR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel dcr;

	@Column(name = "ICR_SYS_SEQ", precision = 10)
	private Long icrSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "ICR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel icr;

	@Column(name = "ICR2_SYS_SEQ", precision = 10)
	private Long icr2SysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "ICR2_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel icr2;

	@Column(name = "CP_BRANCH_NAME", length = 35)
	private String cpBranchName;

	@Column(name = "PROD_SYS_SEQ", nullable = false, precision = 10)
	private Long prodSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "PROD_SYS_SEQ", referencedColumnName = "PRD_SYS_SEQ", insertable = false, updatable = false)
	private ProductModel product;

	@Column(name = "LGD_SYS_SEQ", nullable = false, precision = 19)
	private Long lgdSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "LGD_SYS_SEQ", referencedColumnName = "LGD_SYS_SEQ", insertable = false, updatable = false)
	private LGDModel lgd;

	@Column(name = "LE_SYS_SEQ", nullable = false, precision = 19)
	private Long leSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "LE_SYS_SEQ", referencedColumnName = "LE_SYS_SEQ", insertable = false, updatable = false)
	private LegalEntityModel legalEntity;

	@Column(name = "CU_SYS_SEQ", nullable = false, precision = 19)
	private Long cuSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "CU_SYS_SEQ", referencedColumnName = "CU_SYS_SEQ", insertable = false, updatable = false)
	private CUModel controllingUnit;

	@Column(name = "GDS_SYS_SEQ", nullable = false, precision = 19)
	private Long gdsSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "GDS_SYS_SEQ", referencedColumnName = "GDS_SYS_SEQ", insertable = false, updatable = false)
	private GoodsModel goods;

	@Column(name = "APPL_SYS_SEQ", precision = 10)
	private Long applSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "APPL_SYS_SEQ", referencedColumnName = "APP_SYS_SEQ", insertable = false, updatable = false)
	private ApplicantModel applicant;

	@Column(name = "APPL_FREE_TXT_NAME", length = 70)
	private String applFreeTxtName;

	@Column(name = "BENE_SYS_SEQ", precision = 10)
	private Long beneSysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "BENE_SYS_SEQ", referencedColumnName = "BENE_SYS_SEQ", insertable = false, updatable = false)
	private BeneficiaryModel beneficiary;

	@Column(name = "BENE_FREE_TXT_NAME", length = 70)
	private String beneFreeTxtName;

	@Column(name = "CTTYPE_SYS_SEQ", precision = 19)
	private Long cttypeSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CTTYPE_SYS_SEQ", referencedColumnName = "CTTYPE_SYS_SEQ", insertable = false, updatable = false)
	private ClientTypeModel counterPartyType;

	@Column(name = "ADV_CB_SYS_SEQ", precision = 10)
	private Long advCbSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ADV_CB_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel advBank;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 19)
	private Long ccySysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currency;

	@Column(name = "REGN_SYS_SEQ", nullable = false, precision = 19)
	private Long regnSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "REGN_SYS_SEQ", referencedColumnName = "REGN_SYS_SEQ", insertable = false, updatable = false)
	private RegionModel region;

	@Column(name = "SCTR_SYS_SEQ", precision = 19)
	private Long sctrSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SCTR_SYS_SEQ", referencedColumnName = "SCTR_SYS_SEQ", insertable = false, updatable = false)
	private SectorModel sector;

	@Column(name = "IND_SYS_SEQ", precision = 19)
	private Long indSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "IND_SYS_SEQ", referencedColumnName = "IND_SYS_SEQ", insertable = false, updatable = false)
	private IndustryModel industry;

	@Column(name = "SHIP_FROM_CTRY_SYS_SEQ", precision = 10)
	private Long shipFromCtrySysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SHIP_FROM_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel shipmentFrom;

	@Column(name = "SHIP_TO_CTRY_SYS_SEQ", precision = 10)
	private Long shipToCtrySysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SHIP_TO_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel shipmentTo;

	@Column(name = "SHIP_VIA_CTRY_SYS_SEQ", precision = 10)
	private Long shipViaCtrySysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SHIP_VIA_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel shipmentVia;

	@Column(name = "SHIP_FINL_DEST_CTRY_SYS_SEQ", precision = 10)
	private Long shipFinlDestCtrySysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "SHIP_FINL_DEST_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel shipmentFinalDest;

	@Column(name = "BID_TRX_SYS_SEQ", precision = 10)
	private Long bidTrxSysSeq;

	@Column(name = "ORIG_ST_DATE", nullable = false)
	private Date origStDate;

	@Column(name = "ST_DATE", nullable = false)
	private Date stDate;

	@Column(name = "EXP_DATE")
	private Date expDate;

	@Column(name = "MAT_DATE")
	private Date matDate;

	@Column(name = "DEFF_PY_DAYS", precision = 10)
	private Long deffPyDays;

	@Column(name = "IS_OPEN_END", precision = 1)
	private Integer isOpenEnd;

	@Column(name = "APP_VAL_DATE")
	private Date appValDate;

	@Column(name = "VALUE_DATE")
	private Date valueDate;

	@Column(name = "SHIP_DATE")
	private Date shipDate;

	@Column(name = "LAST_SHIP_DATE")
	private Date lastShipDate;

	@Column(name = "DOC_DAYS", precision = 10)
	private Long docDays;

	@Column(name = "EXT_TNR_DAYS", precision = 10)
	private Integer extTnrDays;

	@Column(name = "EXT_MAT_DATE")
	private Date extMatDate;

	@Column(name = "CCY_RATE", nullable = false, precision = 18, scale = 9)
	private BigDecimal ccyRate;

	@Column(name = "AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal amount;

	@Column(name = "AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal amountCv;

	@Column(name = "AMD_MODE", nullable = false, precision = 1, scale = 0)
	private Integer amendmentMode;

	@Column(name = "AMD_MODE_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal amendmentModeAmount;

	@Column(name = "AMD_MODE_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal amendmentModeAmountCv;

	@Column(name = "BAL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal balAmount;

	@Column(name = "BAL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal balAmountCv;

	@Column(name = "POSTV_TLRNCE", precision = 6, scale = 3)
	private BigDecimal postvTlrnce;

	@Column(name = "NEGTV_TLRNCE", precision = 6, scale = 3)
	private BigDecimal negtvTlrnce;

	@Column(name = "MAX_TRX_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal maxTrxAmount;

	@Column(name = "MAX_TRX_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal maxTrxAmountCv;

	@Column(name = "PREV_BAL_AMOUNT", precision = 20, scale = 3)
	private BigDecimal prevBalAmount;

	@Column(name = "PREV_BAL_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal prevBalAmountCv;

	@Column(name = "TRX_TYPE", nullable = false, length = 1)
	private String trxType;

	@Column(name = "IS_FUNDED", precision = 1)
	private Integer isFunded;

	@Column(name = "IS_AUTO_LQDT", precision = 1)
	private Integer isAutoLqdt;

	@Column(name = "AUTO_LQDT_DAYS", precision = 5)
	private Integer autoLqdtDays;

	@Column(name = "INCDNT_DL_INDCTR", precision = 2)
	private Integer incdntDlIndctr;

	@Column(name = "IS_RESRV_LMT", precision = 1)
	private Integer isResrvLmt;

	@Column(name = "RESRV_LMT_UPTO")
	private Date resrvLmtUpto;

	@Column(name = "SHIP_COMMENTS", length = 1000)
	private String shipComments;

	@Column(nullable = false, precision = 10)
	private int status;

	@ManyToOne(optional = false)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@Column(name = "TRX_INT_INFO_SYS_SEQ", nullable = false, precision = 10)
	private Integer trxIntInfoSysSeq;

	@Column(name = "CP_IS_LCL_RISK", nullable = false, precision = 1)
	private int cpIsLclRisk;

	@Column(name = "CUST_IS_LCL_RISK", nullable = false, precision = 1)
	private Integer custIsLclRisk;

	@Column(name = "PCP_IS_LCL_RISK", precision = 1)
	private Integer pcpIsLclRisk;

	@Column(name = "DCR_IS_LCL_RISK", nullable = false, precision = 1)
	private int dcrIsLclRisk;

	@Column(name = "ICR_IS_LCL_RISK", precision = 1)
	private Integer icrIsLclRisk;

	@Column(name = "ICR2_IS_LCL_RISK", precision = 1)
	private Integer icr2IsLclRisk;

	@Column(name = "CP_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long cpCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel counterPartyCustGroup;

	@Column(name = "CUST_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long custCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CUST_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel customerCustGroup;

	@Column(name = "PCP_CUST_GRP_SYS_SEQ", precision = 19)
	private Long pcpCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "PCP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel parentCounterPartyCustGroup;

	@Column(name = "DCR_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long dcrCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DCR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel dcrCustGroup;

	@Column(name = "ICR_CUST_GRP_SYS_SEQ", precision = 19)
	private Long icrCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel icrCustGroup;

	@Column(name = "ICR2_CUST_GRP_SYS_SEQ", precision = 19)
	private Long icr2CustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR2_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel icr2CustGroup;

	@Column(name = "CP_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long cpCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel counterPartyCBTier;

	@Column(name = "CUST_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long custCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CUST_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel customerCBTier;

	@Column(name = "PCP_CBTIER_SYS_SEQ", precision = 19)
	private Long pcpCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "PCP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel parentCounterPartyCBTier;

	@Column(name = "DCR_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long dcrCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DCR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel dcrCBTier;

	@Column(name = "ICR_CBTIER_SYS_SEQ", precision = 19)
	private Long icrCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel icrCBTier;

	@Column(name = "ICR2_CBTIER_SYS_SEQ", precision = 19)
	private Long icr2CbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "ICR2_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel icr2CBTier;

	@Column(name = "SEC_STATUS", precision = 10)
	private Long secStatus;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "SEC_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel secondaryStatusModel;

	@Column(name = "FIRST_APPR_USER_SYS_SEQ", precision = 19)
	private Long firstApprUserSysSeq;

	@Column(name = "FIRST_APPR_DATE")
	private Timestamp firstApprDate;

	@Column(name = "SECND_APPR_USER_SYS_SEQ", precision = 19)
	private Long secndApprUserSysSeq;

	@Column(name = "SECND_APPR_DATE")
	private Timestamp secndApprDate;

	@Column(name = "IS_APPR_STP", precision = 1)
	private Integer isApprStp;

	@Column(name = "STP_RULE_SYS_SEQ", precision = 10)
	private Long stpRuleSysSeq;

	@Column(name = "IS_REFR_REQ", precision = 1)
	private Integer isRefrReq;

	@Column(name = "IS_BID_DEAL", precision = 1)
	private Integer isBidDeal;

	@Column(name = "IS_DETACHED", precision = 1)
	private Integer isDetached;

	@Column(name = "BID_DETCH_AMOUNT", precision = 20, scale = 3)
	private BigDecimal bidDetchAmount;

	@Column(name = "BID_DETCH_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal bidDetchAmountCv;

	@Column(name = "IS_CNTR_GUAR_DEAL", precision = 1)
	private Integer isCntrGuarDeal;

	@Column(name = "MOVE_TO_HIST_DATE")
	private Timestamp moveToHistDate;

	@Column(name = "IS_INTERFACE_DEAL", precision = 1)
	private Integer isInterfaceDeal;

	@Column(name = "IS_RESERVE_REQ", precision = 1, scale = 0, nullable = false)
	private Integer isReservationReq;

	@Column(name = "ENTERED_BY_SYS_SEQ", nullable = false, precision = 10)
	private Long enteredBySysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "ENTERED_BY_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel enteredByBranch;

	@Version
	@Column(name = "VERSION_NO", nullable = false, precision = 10)
	private int versionNo;

	// Cummulative Values For Collateral & Guarantor
	@Column(name = "CUMGUARTRAMT", nullable = false, precision = 20, scale = 3)
	private BigDecimal cumGuarantorAmt;

	@Column(name = "CUMGUARTRAMTCV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cumGuarantorAmtCv;

	@Column(name = "CUMCOLLATRAMT", nullable = false, precision = 20, scale = 3)
	private BigDecimal cumCollateralAmt;

	@Column(name = "CUMCOLLATRAMTCV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cumCollateralAmtCv;

	@Column(name = "TOLRNCEAMT", nullable = false, precision = 20, scale = 3)
	private BigDecimal tolAmount;

	@Column(name = "TOLRNCEAMTCV", nullable = false, precision = 20, scale = 3)
	private BigDecimal tolAmountCv;

	// Income Summary Fields start
	// Fee amount
	@Column(name = "FEE_AMT", nullable = false, precision = 28, scale = 5)
	private BigDecimal feeAmt;

	@Column(name = "FEE_AMT_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal feeAmtCntrval;

	@Column(name = "ANULIZE_FEE_BPA", nullable = false, precision = 18, scale = 9)
	private BigDecimal anulizeFeeBpa;

	@Column(name = "ANULIZE_FEE", nullable = false, precision = 28, scale = 5)
	private BigDecimal anulizeFee;

	@Column(name = "ANULIZE_FEE_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal anulizeFeeCntrval;

	@Column(name = "TOTAL_GROS_MRGN", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalGrosMrgn;

	@Column(name = "TOTAL_GROS_MRGN_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalGrosMrgnCntrval;
	
	@Column(name = "TOTAL_NET_MRGN", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalNetMrgn;

	// net total margin amount cv
	@Column(name = "TOTAL_NET_MRGN_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalNetMrgnCntrval;

	@Column(name = "LSTACTNSTATUS", precision = 10)
	private Long lstActnStatus;

	@Column(name = "APDISTEFCT")
	private BigDecimal appDistEffect;

	@Column(name = "APDISTEFCTCV")
	private BigDecimal appDistEffectCv;

	@Column(name = "BID_INPROCESS_AMOUNT", precision = 20, scale = 3)
	private BigDecimal bidInprocessAmount;

	@Column(name = "BID_INPROCESS_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal bidInprocessAmountCv;

	@Column(name = "POSTED_PAYMENT_AMT")
	private BigDecimal postedPaymentAmt;

	@Column(name = "POSTED_PAYMENT_AMT_CV")
	private BigDecimal postedPaymentAmtCv;
	
	
	 @Column(name = "IS_MERGED")
	 private int isMerged;

	// bi-directional many-to-one association to TransCollateralModel
	// This fetch MUST BE a lazy fetch because Transaction is a huge object
	@OneToMany(mappedBy = "prntTransaction")
	private List<TransCollateralModel> transCollaterals;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getParentTrxSysSeq() {
		return parentTrxSysSeq;
	}

	public void setParentTrxSysSeq(long parentTrxSysSeq) {
		this.parentTrxSysSeq = parentTrxSysSeq;
	}

	public String getContrRefNo() {
		return contrRefNo;
	}

	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}

	public String getTfsRefNo() {
		return tfsRefNo;
	}

	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}

	public String getOthRefNo() {
		return othRefNo;
	}

	public void setOthRefNo(String othRefNo) {
		this.othRefNo = othRefNo;
	}

	public Long getBranchSysSeq() {
		return branchSysSeq;
	}

	public void setBranchSysSeq(Long branchSysSeq) {
		this.branchSysSeq = branchSysSeq;
	}

	public SiteModel getBookingBranch() {
		return bookingBranch;
	}

	public void setBookingBranch(SiteModel bookingBranch) {
		this.bookingBranch = bookingBranch;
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

	public Long getProdSysSeq() {
		return prodSysSeq;
	}

	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}

	public ProductModel getProduct() {
		return product;
	}

	public void setProduct(ProductModel product) {
		this.product = product;
	}

	public Long getLgdSysSeq() {
		return lgdSysSeq;
	}

	public void setLgdSysSeq(Long lgdSysSeq) {
		this.lgdSysSeq = lgdSysSeq;
	}

	public LGDModel getLgd() {
		return lgd;
	}

	public void setLgd(LGDModel lgd) {
		this.lgd = lgd;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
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

	public Long getGdsSysSeq() {
		return gdsSysSeq;
	}

	public void setGdsSysSeq(Long gdsSysSeq) {
		this.gdsSysSeq = gdsSysSeq;
	}

	public GoodsModel getGoods() {
		return goods;
	}

	public void setGoods(GoodsModel goods) {
		this.goods = goods;
	}

	public Long getApplSysSeq() {
		return applSysSeq;
	}

	public void setApplSysSeq(Long applSysSeq) {
		this.applSysSeq = applSysSeq;
	}

	public ApplicantModel getApplicant() {
		return applicant;
	}

	public void setApplicant(ApplicantModel applicant) {
		this.applicant = applicant;
	}

	public String getApplFreeTxtName() {
		return applFreeTxtName;
	}

	public void setApplFreeTxtName(String applFreeTxtName) {
		this.applFreeTxtName = applFreeTxtName;
	}

	public Long getBeneSysSeq() {
		return beneSysSeq;
	}

	public void setBeneSysSeq(Long beneSysSeq) {
		this.beneSysSeq = beneSysSeq;
	}

	public BeneficiaryModel getBeneficiary() {
		return beneficiary;
	}

	public void setBeneficiary(BeneficiaryModel beneficiary) {
		this.beneficiary = beneficiary;
	}

	public String getBeneFreeTxtName() {
		return beneFreeTxtName;
	}

	public void setBeneFreeTxtName(String beneFreeTxtName) {
		this.beneFreeTxtName = beneFreeTxtName;
	}

	public Long getCttypeSysSeq() {
		return cttypeSysSeq;
	}

	public void setCttypeSysSeq(Long cttypeSysSeq) {
		this.cttypeSysSeq = cttypeSysSeq;
	}

	public ClientTypeModel getCounterPartyType() {
		return counterPartyType;
	}

	public void setCounterPartyType(ClientTypeModel counterPartyType) {
		this.counterPartyType = counterPartyType;
	}

	public Long getAdvCbSysSeq() {
		return advCbSysSeq;
	}

	public void setAdvCbSysSeq(Long advCbSysSeq) {
		this.advCbSysSeq = advCbSysSeq;
	}

	public CounterPartyModel getAdvBank() {
		return advBank;
	}

	public void setAdvBank(CounterPartyModel advBank) {
		this.advBank = advBank;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public CurrencyModel getCurrency() {
		return currency;
	}

	public void setCurrency(CurrencyModel currency) {
		this.currency = currency;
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

	public Long getSctrSysSeq() {
		return sctrSysSeq;
	}

	public void setSctrSysSeq(Long sctrSysSeq) {
		this.sctrSysSeq = sctrSysSeq;
	}

	public SectorModel getSector() {
		return sector;
	}

	public void setSector(SectorModel sector) {
		this.sector = sector;
	}

	public Long getIndSysSeq() {
		return indSysSeq;
	}

	public void setIndSysSeq(Long indSysSeq) {
		this.indSysSeq = indSysSeq;
	}

	public IndustryModel getIndustry() {
		return industry;
	}

	public void setIndustry(IndustryModel industry) {
		this.industry = industry;
	}

	public Long getShipFromCtrySysSeq() {
		return shipFromCtrySysSeq;
	}

	public void setShipFromCtrySysSeq(Long shipFromCtrySysSeq) {
		this.shipFromCtrySysSeq = shipFromCtrySysSeq;
	}

	public CountryModel getShipmentFrom() {
		return shipmentFrom;
	}

	public void setShipmentFrom(CountryModel shipmentFrom) {
		this.shipmentFrom = shipmentFrom;
	}

	public Long getShipToCtrySysSeq() {
		return shipToCtrySysSeq;
	}

	public void setShipToCtrySysSeq(Long shipToCtrySysSeq) {
		this.shipToCtrySysSeq = shipToCtrySysSeq;
	}

	public CountryModel getShipmentTo() {
		return shipmentTo;
	}

	public void setShipmentTo(CountryModel shipmentTo) {
		this.shipmentTo = shipmentTo;
	}

	public Long getShipViaCtrySysSeq() {
		return shipViaCtrySysSeq;
	}

	public void setShipViaCtrySysSeq(Long shipViaCtrySysSeq) {
		this.shipViaCtrySysSeq = shipViaCtrySysSeq;
	}

	public CountryModel getShipmentVia() {
		return shipmentVia;
	}

	public void setShipmentVia(CountryModel shipmentVia) {
		this.shipmentVia = shipmentVia;
	}

	public Long getShipFinlDestCtrySysSeq() {
		return shipFinlDestCtrySysSeq;
	}

	public void setShipFinlDestCtrySysSeq(Long shipFinlDestCtrySysSeq) {
		this.shipFinlDestCtrySysSeq = shipFinlDestCtrySysSeq;
	}

	public CountryModel getShipmentFinalDest() {
		return shipmentFinalDest;
	}

	public void setShipmentFinalDest(CountryModel shipmentFinalDest) {
		this.shipmentFinalDest = shipmentFinalDest;
	}

	public Long getBidTrxSysSeq() {
		return bidTrxSysSeq;
	}

	public void setBidTrxSysSeq(Long bidTrxSysSeq) {
		this.bidTrxSysSeq = bidTrxSysSeq;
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

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Date getMatDate() {
		return matDate;
	}

	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}

	public Long getDeffPyDays() {
		return deffPyDays;
	}

	public void setDeffPyDays(Long deffPyDays) {
		this.deffPyDays = deffPyDays;
	}

	public Integer getIsOpenEnd() {
		return isOpenEnd;
	}

	public void setIsOpenEnd(Integer isOpenEnd) {
		this.isOpenEnd = isOpenEnd;
	}

	public Date getAppValDate() {
		return appValDate;
	}

	public void setAppValDate(Date appValDate) {
		this.appValDate = appValDate;
	}

	public Date getValueDate() {
		return valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	public Date getShipDate() {
		return shipDate;
	}

	public void setShipDate(Date shipDate) {
		this.shipDate = shipDate;
	}

	public Date getLastShipDate() {
		return lastShipDate;
	}

	public void setLastShipDate(Date lastShipDate) {
		this.lastShipDate = lastShipDate;
	}

	public Long getDocDays() {
		return docDays;
	}

	public void setDocDays(Long docDays) {
		this.docDays = docDays;
	}

	public Integer getExtTnrDays() {
		return extTnrDays;
	}

	public void setExtTnrDays(Integer extTnrDays) {
		this.extTnrDays = extTnrDays;
	}

	public Date getExtMatDate() {
		return extMatDate;
	}

	public void setExtMatDate(Date extMatDate) {
		this.extMatDate = extMatDate;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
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

	public Integer getAmendmentMode() {
		return amendmentMode;
	}

	public void setAmendmentMode(Integer amendmentMode) {
		this.amendmentMode = amendmentMode;
	}

	public BigDecimal getAmendmentModeAmount() {
		return amendmentModeAmount;
	}

	public void setAmendmentModeAmount(BigDecimal amendmentModeAmount) {
		this.amendmentModeAmount = amendmentModeAmount;
	}

	public BigDecimal getAmendmentModeAmountCv() {
		return amendmentModeAmountCv;
	}

	public void setAmendmentModeAmountCv(BigDecimal amendmentModeAmountCv) {
		this.amendmentModeAmountCv = amendmentModeAmountCv;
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

	public BigDecimal getPostvTlrnce() {
		return postvTlrnce;
	}

	public void setPostvTlrnce(BigDecimal postvTlrnce) {
		this.postvTlrnce = postvTlrnce;
	}

	public BigDecimal getNegtvTlrnce() {
		return negtvTlrnce;
	}

	public void setNegtvTlrnce(BigDecimal negtvTlrnce) {
		this.negtvTlrnce = negtvTlrnce;
	}

	public BigDecimal getMaxTrxAmount() {
		return maxTrxAmount;
	}

	public void setMaxTrxAmount(BigDecimal maxTrxAmount) {
		this.maxTrxAmount = maxTrxAmount;
	}

	public BigDecimal getMaxTrxAmountCv() {
		return maxTrxAmountCv;
	}

	public void setMaxTrxAmountCv(BigDecimal maxTrxAmountCv) {
		this.maxTrxAmountCv = maxTrxAmountCv;
	}

	public BigDecimal getPrevBalAmount() {
		return prevBalAmount;
	}

	public void setPrevBalAmount(BigDecimal prevBalAmount) {
		this.prevBalAmount = prevBalAmount;
	}

	public BigDecimal getPrevBalAmountCv() {
		return prevBalAmountCv;
	}

	public void setPrevBalAmountCv(BigDecimal prevBalAmountCv) {
		this.prevBalAmountCv = prevBalAmountCv;
	}

	public String getTrxType() {
		return trxType;
	}

	public void setTrxType(String trxType) {
		this.trxType = trxType;
	}

	public Integer getIsFunded() {
		return isFunded;
	}

	public void setIsFunded(Integer isFunded) {
		this.isFunded = isFunded;
	}

	public Integer getIsAutoLqdt() {
		return isAutoLqdt;
	}

	public void setIsAutoLqdt(Integer isAutoLqdt) {
		this.isAutoLqdt = isAutoLqdt;
	}

	public Integer getAutoLqdtDays() {
		return autoLqdtDays;
	}

	public void setAutoLqdtDays(Integer autoLqdtDays) {
		this.autoLqdtDays = autoLqdtDays;
	}

	public Integer getIncdntDlIndctr() {
		return incdntDlIndctr;
	}

	public void setIncdntDlIndctr(Integer incdntDlIndctr) {
		this.incdntDlIndctr = incdntDlIndctr;
	}

	public Integer getIsResrvLmt() {
		return isResrvLmt;
	}

	public void setIsResrvLmt(Integer isResrvLmt) {
		this.isResrvLmt = isResrvLmt;
	}

	public Date getResrvLmtUpto() {
		return resrvLmtUpto;
	}

	public void setResrvLmtUpto(Date resrvLmtUpto) {
		this.resrvLmtUpto = resrvLmtUpto;
	}

	public String getShipComments() {
		return shipComments;
	}

	public void setShipComments(String shipComments) {
		this.shipComments = shipComments;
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

	public Integer getTrxIntInfoSysSeq() {
		return trxIntInfoSysSeq;
	}

	public void setTrxIntInfoSysSeq(Integer trxIntInfoSysSeq) {
		this.trxIntInfoSysSeq = trxIntInfoSysSeq;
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

	public Integer getIsCntrGuarDeal() {
		return isCntrGuarDeal;
	}

	public void setIsCntrGuarDeal(Integer isCntrGuarDeal) {
		this.isCntrGuarDeal = isCntrGuarDeal;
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

	public Integer getIsReservationReq() {
		return isReservationReq;
	}

	public void setIsReservationReq(Integer isReservationReq) {
		this.isReservationReq = isReservationReq;
	}

	public Long getEnteredBySysSeq() {
		return enteredBySysSeq;
	}

	public void setEnteredBySysSeq(Long enteredBySysSeq) {
		this.enteredBySysSeq = enteredBySysSeq;
	}

	public SiteModel getEnteredByBranch() {
		return enteredByBranch;
	}

	public void setEnteredByBranch(SiteModel enteredByBranch) {
		this.enteredByBranch = enteredByBranch;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public BigDecimal getCumGuarantorAmt() {
		return cumGuarantorAmt;
	}

	public void setCumGuarantorAmt(BigDecimal cumGuarantorAmt) {
		this.cumGuarantorAmt = cumGuarantorAmt;
	}

	public BigDecimal getCumGuarantorAmtCv() {
		return cumGuarantorAmtCv;
	}

	public void setCumGuarantorAmtCv(BigDecimal cumGuarantorAmtCv) {
		this.cumGuarantorAmtCv = cumGuarantorAmtCv;
	}

	public BigDecimal getCumCollateralAmt() {
		return cumCollateralAmt;
	}

	public void setCumCollateralAmt(BigDecimal cumCollateralAmt) {
		this.cumCollateralAmt = cumCollateralAmt;
	}

	public BigDecimal getCumCollateralAmtCv() {
		return cumCollateralAmtCv;
	}

	public void setCumCollateralAmtCv(BigDecimal cumCollateralAmtCv) {
		this.cumCollateralAmtCv = cumCollateralAmtCv;
	}

	public BigDecimal getTolAmount() {
		return tolAmount;
	}

	public void setTolAmount(BigDecimal tolAmount) {
		this.tolAmount = tolAmount;
	}

	public BigDecimal getTolAmountCv() {
		return tolAmountCv;
	}

	public void setTolAmountCv(BigDecimal tolAmountCv) {
		this.tolAmountCv = tolAmountCv;
	}

	public BigDecimal getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(BigDecimal feeAmt) {
		this.feeAmt = feeAmt;
	}

	public BigDecimal getFeeAmtCntrval() {
		return feeAmtCntrval;
	}

	public void setFeeAmtCntrval(BigDecimal feeAmtCntrval) {
		this.feeAmtCntrval = feeAmtCntrval;
	}

	public BigDecimal getAnulizeFeeBpa() {
		return anulizeFeeBpa;
	}

	public void setAnulizeFeeBpa(BigDecimal anulizeFeeBpa) {
		this.anulizeFeeBpa = anulizeFeeBpa;
	}

	public BigDecimal getAnulizeFee() {
		return anulizeFee;
	}

	public void setAnulizeFee(BigDecimal anulizeFee) {
		this.anulizeFee = anulizeFee;
	}

	public BigDecimal getAnulizeFeeCntrval() {
		return anulizeFeeCntrval;
	}

	public void setAnulizeFeeCntrval(BigDecimal anulizeFeeCntrval) {
		this.anulizeFeeCntrval = anulizeFeeCntrval;
	}

	public BigDecimal getTotalGrosMrgn() {
		return totalGrosMrgn;
	}

	public void setTotalGrosMrgn(BigDecimal totalGrosMrgn) {
		this.totalGrosMrgn = totalGrosMrgn;
	}

	public BigDecimal getTotalGrosMrgnCntrval() {
		return totalGrosMrgnCntrval;
	}

	public void setTotalGrosMrgnCntrval(BigDecimal totalGrosMrgnCntrval) {
		this.totalGrosMrgnCntrval = totalGrosMrgnCntrval;
	}
	
	public BigDecimal getTotalNetMrgn() {
		return totalNetMrgn;
	}

	public void setTotalNetMrgn(BigDecimal totalNetMrgn) {
		this.totalNetMrgn = totalNetMrgn;
	}

	public BigDecimal getTotalNetMrgnCntrval() {
		return totalNetMrgnCntrval;
	}

	public void setTotalNetMrgnCntrval(BigDecimal totalNetMrgnCntrval) {
		this.totalNetMrgnCntrval = totalNetMrgnCntrval;
	}

	public Long getLstActnStatus() {
		return lstActnStatus;
	}

	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}

	public BigDecimal getAppDistEffect() {
		return appDistEffect;
	}

	public void setAppDistEffect(BigDecimal appDistEffect) {
		this.appDistEffect = appDistEffect;
	}

	public BigDecimal getAppDistEffectCv() {
		return appDistEffectCv;
	}

	public void setAppDistEffectCv(BigDecimal appDistEffectCv) {
		this.appDistEffectCv = appDistEffectCv;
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

	public BigDecimal getPostedPaymentAmt() {
		return postedPaymentAmt;
	}

	public void setPostedPaymentAmt(BigDecimal postedPaymentAmt) {
		this.postedPaymentAmt = postedPaymentAmt;
	}

	public BigDecimal getPostedPaymentAmtCv() {
		return postedPaymentAmtCv;
	}

	public void setPostedPaymentAmtCv(BigDecimal postedPaymentAmtCv) {
		this.postedPaymentAmtCv = postedPaymentAmtCv;
	}

	public int getIsMerged() {
		return isMerged;
	}

	public void setIsMerged(int isMerged) {
		this.isMerged = isMerged;
	}

	public List<TransCollateralModel> getTransCollaterals() {
		return transCollaterals;
	}

	public void setTransCollaterals(List<TransCollateralModel> transCollaterals) {
		this.transCollaterals = transCollaterals;
	}
	
	
}
