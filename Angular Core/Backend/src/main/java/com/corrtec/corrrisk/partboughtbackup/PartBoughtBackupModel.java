package com.corrtec.corrrisk.partboughtbackup;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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


@Entity
@DynamicUpdate
@Table(schema = "corrriskadmin", name = "TRX_PB_BK")
public class PartBoughtBackupModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TRX_PB_AMD_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;
	
	@Column(name = "TRX_PB_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long pbSysSeq;

	@Column(name = "ADV_CB_SYS_SEQ", precision = 10)
	private Long advCbSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ADV_CB_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyModel advBank;

	@Column(name = "AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal amount;

	@Column(name = "AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal amountCv;

	@Column(name = "APP_VAL_DATE")
	private Date appValDate;

	@Column(name = "APPL_FREE_TXT_NAME", length = 70)
	private String applFreeTxtName;

	@Column(name = "APPL_SYS_SEQ", precision = 10)
	private Long applSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "APPL_SYS_SEQ", referencedColumnName = "APP_SYS_SEQ", insertable = false, updatable = false)
//	private ApplicantModel applicant;

	@Column(name = "AUTO_LQDT_DAYS", precision = 5)
	private Integer autoLqdtDays;

	@Column(name = "BAL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal balAmount;

	@Column(name = "BAL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal balAmountCv;

	@Column(name = "BENE_FREE_TXT_NAME", length = 70)
	private String beneFreeTxtName;

	@Column(name = "BENE_SYS_SEQ", precision = 10)
	private Long beneSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "BENE_SYS_SEQ", referencedColumnName = "BENE_SYS_SEQ", insertable = false, updatable = false)
//	private BeneficiaryModel beneficiary;

	@Column(name = "BID_TRX_SYS_SEQ", precision = 10)
	private Long bidTrxSysSeq;

	@Column(name = "BR_SYS_SEQ", nullable = false, precision = 10)
	private Long branchSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "BR_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
//	private SiteModel bookingBranch;

	@Column(name = "ENTERED_BY_SYS_SEQ", nullable = false, precision = 10)
	private Long enteredBySysSeq;
	
	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ENTERED_BY_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
//	private SiteModel enteredByBranch;
	
	@Column(name = "CCY_RATE", nullable = false, precision = 18, scale = 9)
	private BigDecimal ccyRate;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 19)
	private Long ccySysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
//	private CurrencyModel currency;

	@Column(name = "CONTR_REF_NO", unique = true, nullable = false, length = 25)
	private String contrRefNo;

	@Column(name = "CP_BRANCH_NAME", length = 35)
	private String cpBranchName;

	@Column(name = "CP_SYS_SEQ", nullable = false, precision = 10)
	private Long cpSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyModel counterParty;

	@Column(name = "CTTYPE_SYS_SEQ", precision = 19)
	private Long cttypeSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CTTYPE_SYS_SEQ", referencedColumnName = "CTTYPE_SYS_SEQ", insertable = false, updatable = false)
//	private ClientTypeModel counterPartyType;

	@Column(name = "CU_SYS_SEQ", nullable = false, precision = 19)
	private Long cuSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CU_SYS_SEQ", referencedColumnName = "CU_SYS_SEQ", insertable = false, updatable = false)
//	private CUModel controllingUnit;

	@Column(name = "CUST_SYS_SEQ", nullable = false, precision = 10)
	private Long custSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CUST_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyModel customer;

	@Column(name = "DCR_SYS_SEQ", nullable = false, precision = 10)
	private Long dcrSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "DCR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel dcr;

	@Column(name = "DEFF_PY_DAYS", precision = 10)
	private Long deffPyDays;

	@Column(name = "DOC_DAYS", precision = 10)
	private Long docDays;

	@Column(name = "EXP_DATE")
	private Date expDate;

	@Column(name = "EXT_MAT_DATE")
	private Date extMatDate;

	@Column(name = "EXT_TNR_DAYS", precision = 10)
	private Integer extTnrDays;

	@Column(name = "GDS_SYS_SEQ", nullable = false, precision = 19)
	private Long gdsSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "GDS_SYS_SEQ", referencedColumnName = "GDS_SYS_SEQ", insertable = false, updatable = false)
//	private GoodsModel goods;

	@Column(name = "ICR_SYS_SEQ", precision = 10)
	private Long icrSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ICR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel icr;

	@Column(name = "ICR2_SYS_SEQ", precision = 10)
	private Long icr2SysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ICR2_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel icr2;

	@Column(name = "INCDNT_DL_INDCTR", precision = 2)
	private Integer incdntDlIndctr;

	@Column(name = "IND_SYS_SEQ", precision = 19)
	private Long indSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "IND_SYS_SEQ", referencedColumnName = "IND_SYS_SEQ", insertable = false, updatable = false)
//	private IndustryModel industry;

	@Column(name = "IS_AUTO_LQDT", precision = 1)
	private Integer isAutoLqdt;

	@Column(name = "IS_FUNDED", precision = 1)
	private Integer isFunded;

	@Column(name = "IS_OPEN_END", precision = 1)
	private Integer isOpenEnd;

	@Column(name = "IS_RESRV_LMT", precision = 1)
	private Integer isResrvLmt;

	@Column(name = "LAST_SHIP_DATE")
	private Date lastShipDate;

	@Column(name = "LE_SYS_SEQ", nullable = false, precision = 19)
	private Long leSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "LE_SYS_SEQ", referencedColumnName = "LE_SYS_SEQ", insertable = false, updatable = false)
//	private LegalEntityModel legalEntity;

	@Column(name = "LGD_SYS_SEQ", nullable = false, precision = 19)
	private Long lgdSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "LGD_SYS_SEQ", referencedColumnName = "LGD_SYS_SEQ", insertable = false, updatable = false)
//	private LGDModel lgd;

	@Column(name = "MAT_DATE")
	private Date matDate;

	@Column(name = "MAX_TRX_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal maxTrxAmount;

	@Column(name = "MAX_TRX_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal maxTrxAmountCv;

	@Column(name = "NEGTV_TLRNCE", precision = 6, scale = 3)
	private BigDecimal negtvTlrnce;

	@Column(name = "ORIG_ST_DATE", nullable = false)
	private Date origStDate;

	@Column(name = "OTH_REF_NO", length = 20)
	private String othRefNo;

	@Column(name = "PCP_SYS_SEQ", precision = 10)
	private Long pcpSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "PCP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyModel parentCounterParty;

	@Column(name = "POSTV_TLRNCE", precision = 6, scale = 3)
	private BigDecimal postvTlrnce;

	@Column(name = "PREV_BAL_AMOUNT", precision = 20, scale = 3)
	private BigDecimal prevBalAmount;

	@Column(name = "PREV_BAL_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal prevBalAmountCv;

	@Column(name = "PROD_SYS_SEQ", nullable = false, precision = 10)
	private Long prodSysSeq;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "PROD_SYS_SEQ", referencedColumnName = "PRD_SYS_SEQ", insertable = false, updatable = false)
//	private ProductModel product;

	@Column(name = "REGN_SYS_SEQ", nullable = false, precision = 19)
	private Long regnSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "REGN_SYS_SEQ", referencedColumnName = "REGN_SYS_SEQ", insertable = false, updatable = false)
//	private RegionModel region;

	@Column(name = "RESRV_LMT_UPTO")
	private Date resrvLmtUpto;

	@Column(name = "SCTR_SYS_SEQ", precision = 19)
	private Long sctrSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SCTR_SYS_SEQ", referencedColumnName = "SCTR_SYS_SEQ", insertable = false, updatable = false)
//	private SectorModel sector;

	@Column(name = "SHIP_COMMENTS", length = 1000)
	private String shipComments;

	@Column(name = "SHIP_DATE")
	private Date shipDate;

	@Column(name = "SHIP_FINL_DEST_CTRY_SYS_SEQ", precision = 10)
	private Long shipFinlDestCtrySysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SHIP_FINL_DEST_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel shipmentFinalDest;

	@Column(name = "SHIP_FROM_CTRY_SYS_SEQ", precision = 10)
	private Long shipFromCtrySysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SHIP_FROM_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel shipmentFrom;

	@Column(name = "SHIP_TO_CTRY_SYS_SEQ", precision = 10)
	private Long shipToCtrySysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SHIP_TO_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel shipmentTo;

	@Column(name = "SHIP_VIA_CTRY_SYS_SEQ", precision = 10)
	private Long shipViaCtrySysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SHIP_VIA_CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
//	private CountryModel shipmentVia;

	@Column(name = "ST_DATE", nullable = false)
	private Date stDate;

	@Column(name = "TFS_REF_NO", unique = true, nullable = false, length = 25)
	private String tfsRefNo;

	@Column(name = "TRX_TYPE", nullable = false, length = 1)
	private String trxType;

	@Column(name = "VALUE_DATE")
	private Date valueDate;

	@Column(nullable = false, precision = 10)
	private int status;

//	@ManyToOne(optional = false)
//	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
//	private StatusModel statusModel;

	@Column(name = "BID_DETCH_AMOUNT", precision = 20, scale = 3)
	private BigDecimal bidDetchAmount;

	@Column(name = "BID_DETCH_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal bidDetchAmountCv;
	
	@Column(name = "BID_INPROCESS_AMOUNT", precision = 20, scale = 3)
	private BigDecimal bidInprocessAmount;
	
	@Column(name = "BID_INPROCESS_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal bidInprocessAmountCv;

	@Column(name = "CP_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long cpCbtierSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyTierModel counterPartyCBTier;

	@Column(name = "CP_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long cpCustGrpSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
//	private CustomerGroupModel counterPartyCustGroup;

	@Column(name = "CP_IS_LCL_RISK", nullable = false, precision = 1)
	private int cpIsLclRisk;

	@Column(name = "CUST_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long custCbtierSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CUST_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyTierModel customerCBTier;

	@Column(name = "CUST_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long custCustGrpSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "CUST_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
//	private CustomerGroupModel customerCustGroup;

	@Column(name = "CUST_IS_LCL_RISK", nullable = false, precision = 1)
	private Integer custIsLclRisk;

	@Column(name = "DCR_CBTIER_SYS_SEQ", nullable = false, precision = 19)
	private Long dcrCbtierSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "DCR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyTierModel dcrCBTier;

	@Column(name = "DCR_CUST_GRP_SYS_SEQ", nullable = false, precision = 19)
	private Long dcrCustGrpSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "DCR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
//	private CustomerGroupModel dcrCustGroup;

	@Column(name = "DCR_IS_LCL_RISK", nullable = false, precision = 1)
	private int dcrIsLclRisk;

	@Column(name = "FIRST_APPR_DATE")
	private Timestamp firstApprDate;

	@Column(name = "FIRST_APPR_USER_SYS_SEQ", precision = 19)
	private Long firstApprUserSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "FIRST_APPR_USER_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
//	private UserModel firstApprover;

	@Column(name = "ICR_CBTIER_SYS_SEQ", precision = 19)
	private Long icrCbtierSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ICR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyTierModel icrCBTier;

	@Column(name = "ICR_CUST_GRP_SYS_SEQ", precision = 19)
	private Long icrCustGrpSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ICR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
//	private CustomerGroupModel icrCustGroup;

	@Column(name = "ICR_IS_LCL_RISK", precision = 1)
	private Integer icrIsLclRisk;

	@Column(name = "ICR2_CBTIER_SYS_SEQ", precision = 19)
	private Long icr2CbtierSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ICR2_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyTierModel icr2CBTier;

	@Column(name = "ICR2_CUST_GRP_SYS_SEQ", precision = 19)
	private Long icr2CustGrpSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "ICR2_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
//	private CustomerGroupModel icr2CustGroup;

	@Column(name = "ICR2_IS_LCL_RISK", precision = 1)
	private Integer icr2IsLclRisk;

	@Column(name = "IS_APPR_STP", precision = 1)
	private Integer isApprStp;

	@Column(name = "IS_CNTR_GUAR_DEAL", precision = 1)
	private Integer isCntrGuarDeal;

	@Column(name = "IS_BID_DEAL", precision = 1)
	private Integer isBidDeal;

	@Column(name = "IS_DETACHED", precision = 1)
	private Integer isDetached;

	@Column(name = "IS_INTERFACE_DEAL", precision = 1)
	private Integer isInterfaceDeal;

	@Column(name = "IS_REFR_REQ", precision = 1)
	private Integer isRefrReq;

	@Column(name = "IS_RESERVE_REQ", precision = 1, scale = 0, nullable = false)
	private Integer isReservationReq;

	@Column(name = "MOVE_TO_HIST_DATE")
	private Timestamp moveToHistDate;

	@Column(name = "PCP_CBTIER_SYS_SEQ", precision = 19)
	private Long pcpCbtierSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "PCP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyTierModel parentCounterPartyCBTier;

	@Column(name = "PCP_CUST_GRP_SYS_SEQ", precision = 19)
	private Long pcpCustGrpSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "PCP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
//	private CustomerGroupModel parentCounterPartyCustGroup;

	@Column(name = "PCP_IS_LCL_RISK", precision = 1)
	private Integer pcpIsLclRisk;

	@Column(name = "SEC_STATUS", precision = 10)
	private Long secStatus;

	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SEC_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
//	private StatusModel secondaryStatusModel;

	@Column(name = "SECND_APPR_DATE")
	private Timestamp secndApprDate;

	@Column(name = "SECND_APPR_USER_SYS_SEQ", precision = 19)
	private Long secndApprUserSysSeq;

	//This should be a LAZY join to boost performance
//	@ManyToOne(optional = true, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SECND_APPR_USER_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
//	private UserModel secondApprover;

	@Column(name = "STP_RULE_SYS_SEQ", precision = 10)
	private Long stpRuleSysSeq;
	
	@Column(name = "SELLER_REF_NO", length = 25)
	private String sellerRefNo;
	
	@Column(name = "SELLER_CP_SYS_SEQ", precision = 10, nullable = false)
	private long sellerCpSysSeq;
	
	// This join must be eager in nature - Crucial data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "SELLER_CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
//	private CounterPartyModel sellerCounterParty;

	@Column(name = "SELLER_BRANCH_NAME", length = 35)
	private String sellerCpBranchName;
	
	@Column(name = "ORIG_PURCHS_DATE", nullable = false)
	private Date origPurchaseDate;
	
	@Column(name = "PURCHS_DATE", nullable = false)
	private Date purchaseDate;
	
	@Column(name = "PURCHS_MAT_DATE")
	private Date purchaseMatDate;
	
	@Column(name = "PURCHS_IS_OPEN_ENDED", nullable = false, precision = 1)
	private Integer purchaseIsOpenEnded;
	
	@Column(name = "PCNT_BOUGHT", precision = 20, scale = 10)
	private BigDecimal purchasePcntBought;
	
	@Column(name = "PURCHS_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal purchaseAmount;

	@Column(name = "PURCHS_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal purchaseAmountCv;
	
	@Version
	@Column(name = "VERSION_NO", nullable = false, precision = 10)
	private int versionNo;
	
	@Column(name = "TOLRNCEAMT", nullable = false, precision = 20, scale = 3)
	private BigDecimal tolAmount;
	@Column(name = "TOLRNCEAMTCV", nullable = false, precision = 20, scale = 3)
	private BigDecimal tolAmountCv;
	
	// Income Summary Fields start
	// Fee amount
	@Column(name = "FEE_AMT", nullable = false, precision = 28, scale = 5)
	private BigDecimal feeAmt;

	// Fee amount cv
	@Column(name = "FEE_AMT_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal feeAmtCntrval;

	// annualized fee bppa
	@Column(name = "ANULIZE_FEE_BPA", nullable = false, precision = 18, scale = 9)
	private BigDecimal anulizeFeeBpa;

	// annualized fee amount
	@Column(name = "ANULIZE_FEE", nullable = false, precision = 28, scale = 5)
	private BigDecimal anulizeFee;

	// annualized fee amount
	@Column(name = "ANULIZE_FEE_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal anulizeFeeCntrval;

	// gross total margin amount
	@Column(name = "TOTAL_GROS_MRGN", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalGrosMrgn;

	// gross total margin amount cv
	@Column(name = "TOTAL_GROS_MRGN_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalGrosMrgnCntrval;

	// net total margin amount
	@Column(name = "TOTAL_NET_MRGN", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalNetMrgn;

	// net total margin amount cv
	@Column(name = "TOTAL_NET_MRGN_CNTRVAL", nullable = false, precision = 28, scale = 5)
	private BigDecimal totalNetMrgnCntrval;
	// Income Summary Fields End
	
	@Column(name = "LSTACTNSTATUS",precision = 10)
	private Long lstActnStatus;
	
	@Column(name ="POSTED_PAYMENT_AMT")
	private BigDecimal postedPaymentAmt;

	@Column(name = "POSTED_PAYMENT_AMT_CV")
	private BigDecimal postedPaymentAmtCv;

	@Column(name ="APDISTEFCT")
	private BigDecimal appDistEffect;
	
	@Column(name = "APDISTEFCTCV")
	private BigDecimal appDistEffectCv;
}