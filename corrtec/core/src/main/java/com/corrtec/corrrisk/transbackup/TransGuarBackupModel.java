package com.corrtec.corrrisk.transbackup;

import java.io.Serializable;
import java.math.BigDecimal;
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

import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.counterpartytier.CounterPartyTierModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.customergroup.CustomerGroupModel;

@Entity
@Table(name = "TRX_GUAR_BK", schema = "corrriskadmin")
public class TransGuarBackupModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Id
	@Column(name = "TRX_GUAR_SYS_SEQ", nullable = false, precision = 10)
	private Long trxGuarSysSeq;

	@Column(name = "CP_CBTIER_SYS_SEQ", nullable = false, precision = 10)
	private Long cpCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "CP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel counterPartyCBTier;

	@Column(name = "CP_CUST_GRP_SYS_SEQ", nullable = false, precision = 10)
	private Long cpCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "CP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel counterPartyCustGroup;

	@Column(name = "CP_IS_LCL_RISK", nullable = false, precision = 1)
	private Long cpIsLclRisk;

	@Column(name = "CUST_CBTIER_SYS_SEQ", nullable = false, precision = 10)
	private Long custCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "CUST_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel customerCBTier;

	@Column(name = "CUST_CUST_GRP_SYS_SEQ", nullable = false, precision = 10)
	private Long custCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "CUST_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel customerCustGroup;

	@Column(name = "CUST_IS_LCL_RISK", nullable = false, precision = 1)
	private Integer custIsLclRisk;

	@Column(name = "DCR_CBTIER_SYS_SEQ", nullable = false, precision = 10)
	private Long dcrCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "DCR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel dcrCBTier;

	@Column(name = "DCR_CUST_GRP_SYS_SEQ", nullable = false, precision = 10)
	private Long dcrCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "DCR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel dcrCustGroup;

	@Column(name = "DCR_IS_LCL_RISK", nullable = false, precision = 1)
	private Long dcrIsLclRisk;

	@Column(name = "EFF_GUAR_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal effGuarAmount;

	@Column(name = "EFF_GUAR_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal effGuarAmountCv;

	@Column(name = "GUAR_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal guarAmount;

	@Column(name = "GUAR_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal guarAmountCv;

	@Column(name = "GUAR_PAID_AMOUNT", precision = 20, scale = 3)
	private BigDecimal guarPaidAmount;

	@Column(name = "GUAR_PAID_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal guarPaidAmountCv;

	@Column(name = "GUAR_INFO", length = 100)
	private String guarInformation;

	@Column(name = "GUAR_CCY_RATE", nullable = false, precision = 18, scale = 9)
	private BigDecimal ccyRate;

	@Column(name = "GUAR_CCY_SYS_SEQ", nullable = false, precision = 10)
	private Long ccySysSeq;

//	@ManyToOne(optional = false, fetch = FetchType.EAGER ) //, cascade=CascadeType.ALL)
//	@JoinColumn(name = "GUAR_CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
//	private CurrencyModel guarCurrency;

	@Column(name = "GUAR_CP_BRANCH_NAME", length = 35)
	private String guarCpBranchName;

	@Column(name = "GUAR_CP_SYS_SEQ", nullable = false, precision = 10)
	private Long guarCpSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.EAGER) // )//,cascade = CascadeType.ALL)
	@JoinColumn(name = "GUAR_CP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel guarCounterParty;

	@Column(name = "GUAR_CUST_SYS_SEQ", nullable = false, precision = 10)
	private Long custSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.EAGER) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "GUAR_CUST_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel guarCustomer;

	@Column(name = "GUAR_DCR_SYS_SEQ", nullable = false, precision = 10)
	private Long dcrSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.EAGER) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "GUAR_DCR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel guarDcr;

	@Column(name = "GUAR_EXP_DATE")
	private Date guarExpDate;

	@Column(name = "GUAR_ICR_SYS_SEQ", nullable = true, precision = 10)
	private Long icrSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.DETACH)
	@JoinColumn(name = "GUAR_ICR_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel guarIcr;

	@Column(name = "GUAR_ICR2_SYS_SEQ", nullable = true, precision = 10)
	private Long icr2SysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "GUAR_ICR2_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel guarIcr2;

	@Column(name = "GUAR_PCNT", nullable = false, precision = 6, scale = 3)
	private BigDecimal guarPcnt;

	@Column(name = "GUAR_PCP_SYS_SEQ", precision = 10)
	private Long pcpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "GUAR_PCP_SYS_SEQ", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel guarParentCounterParty;

	@Column(name = "ICR_CBTIER_SYS_SEQ", precision = 10)
	private Long icrCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "ICR_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel icrCBTier;

	@Column(name = "ICR_CUST_GRP_SYS_SEQ", precision = 10)
	private Long icrCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "ICR_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel icrCustGroup;

	@Column(name = "ICR_IS_LCL_RISK", precision = 1)
	private Integer icrIsLclRisk;

	@Column(name = "ICR2_CBTIER_SYS_SEQ", precision = 10)
	private Long icr2CbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "ICR2_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel icr2CBTier;

	@Column(name = "ICR2_CUST_GRP_SYS_SEQ", precision = 10)
	private Long icr2CustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "ICR2_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel icr2CustGroup;

	@Column(name = "ICR2_IS_LCL_RISK", precision = 1)
	private Integer icr2IsLclRisk;

	@Column(name = "PCP_CBTIER_SYS_SEQ", precision = 10)
	private Long pcpCbtierSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // , cascade=CascadeType.ALL)
	@JoinColumn(name = "PCP_CBTIER_SYS_SEQ", referencedColumnName = "CBTIER_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyTierModel pcpCBTier;

	@Column(name = "PCP_CUST_GRP_SYS_SEQ", precision = 10)
	private Long pcpCustGrpSysSeq;

	// This join must be LAZY in nature - This is a non-crucial data element
	@ManyToOne(optional = true, fetch = FetchType.LAZY) // ,cascade = CascadeType.ALL)
	@JoinColumn(name = "PCP_CUST_GRP_SYS_SEQ", referencedColumnName = "CUSTGRP_SYS_SEQ", insertable = false, updatable = false)
	private CustomerGroupModel pcpCustGroup;

	@Column(name = "PCP_IS_LCL_RISK", precision = 1)
	private Integer pcpIsLclRisk;

	@Column(name = "PREV_EFF_GUAR_AMT", precision = 20, scale = 3)
	private BigDecimal prevEffGuarAmt;

	@Column(name = "PREV_EFF_GUAR_AMT_CV", precision = 20, scale = 3)
	private BigDecimal prevEffGuarAmtCv;

	@Column(name = "TRX_SYS_SEQ", nullable = false, precision = 10)
	private Long prntTransactionBackupSysSeq;

	// bi-directional many-to-one association to TransactionModel
	// This join must be LAZY in nature - This is a heavy data element
//	@ManyToOne(optional = false, fetch = FetchType.LAZY ) //, cascade=CascadeType.ALL)
//	@JoinColumn(name = "TRX_AMD_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ" , insertable = false, updatable = false)
//	private TransactionBackupModel prntTransactionBackup;
//		

	public TransGuarBackupModel() {
		effGuarAmount = BigDecimal.ZERO;
		effGuarAmountCv = BigDecimal.ZERO;
		guarAmount = BigDecimal.ZERO;
		guarAmountCv = BigDecimal.ZERO;

	}

	public TransGuarBackupModel(Long trxAmdSysSeq, Long trxGuarSysSeq, Long cpCbtierSysSeq,
			CounterPartyTierModel counterPartyCBTier, Long cpCustGrpSysSeq, CustomerGroupModel counterPartyCustGroup,
			Long cpIsLclRisk, Long custCbtierSysSeq, CounterPartyTierModel customerCBTier, Long custCustGrpSysSeq,
			CustomerGroupModel customerCustGroup, Integer custIsLclRisk, Long dcrCbtierSysSeq,
			CounterPartyTierModel dcrCBTier, Long dcrCustGrpSysSeq, CustomerGroupModel dcrCustGroup, Long dcrIsLclRisk,
			BigDecimal effGuarAmount, BigDecimal effGuarAmountCv, BigDecimal guarAmount, BigDecimal guarAmountCv,
			BigDecimal guarPaidAmount, BigDecimal guarPaidAmountCv, String guarInformation, BigDecimal ccyRate,
			Long ccySysSeq, String guarCpBranchName, Long guarCpSysSeq, CounterPartyModel guarCounterParty,
			Long custSysSeq, CounterPartyModel guarCustomer, Long dcrSysSeq, CountryModel guarDcr, Date guarExpDate,
			Long icrSysSeq, CountryModel guarIcr, Long icr2SysSeq, CountryModel guarIcr2, BigDecimal guarPcnt,
			Long pcpSysSeq, CounterPartyModel guarParentCounterParty, Long icrCbtierSysSeq,
			CounterPartyTierModel icrCBTier, Long icrCustGrpSysSeq, CustomerGroupModel icrCustGroup,
			Integer icrIsLclRisk, Long icr2CbtierSysSeq, CounterPartyTierModel icr2cbTier, Long icr2CustGrpSysSeq,
			CustomerGroupModel icr2CustGroup, Integer icr2IsLclRisk, Long pcpCbtierSysSeq,
			CounterPartyTierModel pcpCBTier, Long pcpCustGrpSysSeq, CustomerGroupModel pcpCustGroup,
			Integer pcpIsLclRisk, BigDecimal prevEffGuarAmt, BigDecimal prevEffGuarAmtCv, Long prntTransactionBackupSysSeq) {
		super();
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxGuarSysSeq = trxGuarSysSeq;
		this.cpCbtierSysSeq = cpCbtierSysSeq;
		this.counterPartyCBTier = counterPartyCBTier;
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
		this.counterPartyCustGroup = counterPartyCustGroup;
		this.cpIsLclRisk = cpIsLclRisk;
		this.custCbtierSysSeq = custCbtierSysSeq;
		this.customerCBTier = customerCBTier;
		this.custCustGrpSysSeq = custCustGrpSysSeq;
		this.customerCustGroup = customerCustGroup;
		this.custIsLclRisk = custIsLclRisk;
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
		this.dcrCBTier = dcrCBTier;
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
		this.dcrCustGroup = dcrCustGroup;
		this.dcrIsLclRisk = dcrIsLclRisk;
		this.effGuarAmount = effGuarAmount;
		this.effGuarAmountCv = effGuarAmountCv;
		this.guarAmount = guarAmount;
		this.guarAmountCv = guarAmountCv;
		this.guarPaidAmount = guarPaidAmount;
		this.guarPaidAmountCv = guarPaidAmountCv;
		this.guarInformation = guarInformation;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.guarCpBranchName = guarCpBranchName;
		this.guarCpSysSeq = guarCpSysSeq;
		this.guarCounterParty = guarCounterParty;
		this.custSysSeq = custSysSeq;
		this.guarCustomer = guarCustomer;
		this.dcrSysSeq = dcrSysSeq;
		this.guarDcr = guarDcr;
		this.guarExpDate = guarExpDate;
		this.icrSysSeq = icrSysSeq;
		this.guarIcr = guarIcr;
		this.icr2SysSeq = icr2SysSeq;
		this.guarIcr2 = guarIcr2;
		this.guarPcnt = guarPcnt;
		this.pcpSysSeq = pcpSysSeq;
		this.guarParentCounterParty = guarParentCounterParty;
		this.icrCbtierSysSeq = icrCbtierSysSeq;
		this.icrCBTier = icrCBTier;
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
		this.icrCustGroup = icrCustGroup;
		this.icrIsLclRisk = icrIsLclRisk;
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
		icr2CBTier = icr2cbTier;
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
		this.icr2CustGroup = icr2CustGroup;
		this.icr2IsLclRisk = icr2IsLclRisk;
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
		this.pcpCBTier = pcpCBTier;
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
		this.pcpCustGroup = pcpCustGroup;
		this.pcpIsLclRisk = pcpIsLclRisk;
		this.prevEffGuarAmt = prevEffGuarAmt;
		this.prevEffGuarAmtCv = prevEffGuarAmtCv;
		this.prntTransactionBackupSysSeq = prntTransactionBackupSysSeq;
	}

	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}

	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}

	public Long getTrxGuarSysSeq() {
		return trxGuarSysSeq;
	}

	public void setTrxGuarSysSeq(Long trxGuarSysSeq) {
		this.trxGuarSysSeq = trxGuarSysSeq;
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

	public Long getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(Long cpIsLclRisk) {
		this.cpIsLclRisk = cpIsLclRisk;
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

	public Integer getCustIsLclRisk() {
		return custIsLclRisk;
	}

	public void setCustIsLclRisk(Integer custIsLclRisk) {
		this.custIsLclRisk = custIsLclRisk;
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

	public Long getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(Long dcrIsLclRisk) {
		this.dcrIsLclRisk = dcrIsLclRisk;
	}

	public BigDecimal getEffGuarAmount() {
		return effGuarAmount;
	}

	public void setEffGuarAmount(BigDecimal effGuarAmount) {
		this.effGuarAmount = effGuarAmount;
	}

	public BigDecimal getEffGuarAmountCv() {
		return effGuarAmountCv;
	}

	public void setEffGuarAmountCv(BigDecimal effGuarAmountCv) {
		this.effGuarAmountCv = effGuarAmountCv;
	}

	public BigDecimal getGuarAmount() {
		return guarAmount;
	}

	public void setGuarAmount(BigDecimal guarAmount) {
		this.guarAmount = guarAmount;
	}

	public BigDecimal getGuarAmountCv() {
		return guarAmountCv;
	}

	public void setGuarAmountCv(BigDecimal guarAmountCv) {
		this.guarAmountCv = guarAmountCv;
	}

	public BigDecimal getGuarPaidAmount() {
		return guarPaidAmount;
	}

	public void setGuarPaidAmount(BigDecimal guarPaidAmount) {
		this.guarPaidAmount = guarPaidAmount;
	}

	public BigDecimal getGuarPaidAmountCv() {
		return guarPaidAmountCv;
	}

	public void setGuarPaidAmountCv(BigDecimal guarPaidAmountCv) {
		this.guarPaidAmountCv = guarPaidAmountCv;
	}

	public String getGuarInformation() {
		return guarInformation;
	}

	public void setGuarInformation(String guarInformation) {
		this.guarInformation = guarInformation;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public String getGuarCpBranchName() {
		return guarCpBranchName;
	}

	public void setGuarCpBranchName(String guarCpBranchName) {
		this.guarCpBranchName = guarCpBranchName;
	}

	public Long getGuarCpSysSeq() {
		return guarCpSysSeq;
	}

	public void setGuarCpSysSeq(Long guarCpSysSeq) {
		this.guarCpSysSeq = guarCpSysSeq;
	}

	public CounterPartyModel getGuarCounterParty() {
		return guarCounterParty;
	}

	public void setGuarCounterParty(CounterPartyModel guarCounterParty) {
		this.guarCounterParty = guarCounterParty;
	}

	public Long getCustSysSeq() {
		return custSysSeq;
	}

	public void setCustSysSeq(Long custSysSeq) {
		this.custSysSeq = custSysSeq;
	}

	public CounterPartyModel getGuarCustomer() {
		return guarCustomer;
	}

	public void setGuarCustomer(CounterPartyModel guarCustomer) {
		this.guarCustomer = guarCustomer;
	}

	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}

	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}

	public CountryModel getGuarDcr() {
		return guarDcr;
	}

	public void setGuarDcr(CountryModel guarDcr) {
		this.guarDcr = guarDcr;
	}

	public Date getGuarExpDate() {
		return guarExpDate;
	}

	public void setGuarExpDate(Date guarExpDate) {
		this.guarExpDate = guarExpDate;
	}

	public Long getIcrSysSeq() {
		return icrSysSeq;
	}

	public void setIcrSysSeq(Long icrSysSeq) {
		this.icrSysSeq = icrSysSeq;
	}

	public CountryModel getGuarIcr() {
		return guarIcr;
	}

	public void setGuarIcr(CountryModel guarIcr) {
		this.guarIcr = guarIcr;
	}

	public Long getIcr2SysSeq() {
		return icr2SysSeq;
	}

	public void setIcr2SysSeq(Long icr2SysSeq) {
		this.icr2SysSeq = icr2SysSeq;
	}

	public CountryModel getGuarIcr2() {
		return guarIcr2;
	}

	public void setGuarIcr2(CountryModel guarIcr2) {
		this.guarIcr2 = guarIcr2;
	}

	public BigDecimal getGuarPcnt() {
		return guarPcnt;
	}

	public void setGuarPcnt(BigDecimal guarPcnt) {
		this.guarPcnt = guarPcnt;
	}

	public Long getPcpSysSeq() {
		return pcpSysSeq;
	}

	public void setPcpSysSeq(Long pcpSysSeq) {
		this.pcpSysSeq = pcpSysSeq;
	}

	public CounterPartyModel getGuarParentCounterParty() {
		return guarParentCounterParty;
	}

	public void setGuarParentCounterParty(CounterPartyModel guarParentCounterParty) {
		this.guarParentCounterParty = guarParentCounterParty;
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

	public Integer getIcrIsLclRisk() {
		return icrIsLclRisk;
	}

	public void setIcrIsLclRisk(Integer icrIsLclRisk) {
		this.icrIsLclRisk = icrIsLclRisk;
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

	public Integer getIcr2IsLclRisk() {
		return icr2IsLclRisk;
	}

	public void setIcr2IsLclRisk(Integer icr2IsLclRisk) {
		this.icr2IsLclRisk = icr2IsLclRisk;
	}

	public Long getPcpCbtierSysSeq() {
		return pcpCbtierSysSeq;
	}

	public void setPcpCbtierSysSeq(Long pcpCbtierSysSeq) {
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
	}

	public CounterPartyTierModel getPcpCBTier() {
		return pcpCBTier;
	}

	public void setPcpCBTier(CounterPartyTierModel pcpCBTier) {
		this.pcpCBTier = pcpCBTier;
	}

	public Long getPcpCustGrpSysSeq() {
		return pcpCustGrpSysSeq;
	}

	public void setPcpCustGrpSysSeq(Long pcpCustGrpSysSeq) {
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
	}

	public CustomerGroupModel getPcpCustGroup() {
		return pcpCustGroup;
	}

	public void setPcpCustGroup(CustomerGroupModel pcpCustGroup) {
		this.pcpCustGroup = pcpCustGroup;
	}

	public Integer getPcpIsLclRisk() {
		return pcpIsLclRisk;
	}

	public void setPcpIsLclRisk(Integer pcpIsLclRisk) {
		this.pcpIsLclRisk = pcpIsLclRisk;
	}

	public BigDecimal getPrevEffGuarAmt() {
		return prevEffGuarAmt;
	}

	public void setPrevEffGuarAmt(BigDecimal prevEffGuarAmt) {
		this.prevEffGuarAmt = prevEffGuarAmt;
	}

	public BigDecimal getPrevEffGuarAmtCv() {
		return prevEffGuarAmtCv;
	}

	public void setPrevEffGuarAmtCv(BigDecimal prevEffGuarAmtCv) {
		this.prevEffGuarAmtCv = prevEffGuarAmtCv;
	}

	public Long getPrntTransactionBackupSysSeq() {
		return prntTransactionBackupSysSeq;
	}

	public void setPrntTransactionBackupSysSeq(Long prntTransactionBackupSysSeq) {
		this.prntTransactionBackupSysSeq = prntTransactionBackupSysSeq;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}