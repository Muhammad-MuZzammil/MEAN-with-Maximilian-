package com.corrtec.corrrisk.violations.common.dealviolation;

/**
 * The persistent class for the DL_VIOLATION database table.  
 * @author Syed Ghulam Dastagir
 * 
 **/

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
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

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.workflow.wfDealActionModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.violations.common.ctry.CtryLimitViolationModel;
import com.corrtec.corrrisk.violations.common.cust.CustLimitViolationModel;
import com.corrtec.corrrisk.violations.common.pf.PfLimitViolationModel;

@Entity
@Table(schema = "corrriskadmin", name = "dl_violation")
public class DealViolationModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_VIOLATION_SYS_SEQ")
	private long sysSeq;

	@Column(name = "ACTION_DATE", nullable = false)
	private Date actionDate;

	@Column(name = "APPR_COMMENTS", length = 255)
	private String apprComments;

	@Column(name = "DL_ACTION_SYS_SEQ", nullable = false, precision = 10)
	private long dealActionSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_ACTION_SYS_SEQ", referencedColumnName = "DL_ACTION_SYS_SEQ", insertable = false, updatable = false)
	private wfDealActionModel wfDealActions;

	@Column(name = "DL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal dealAmount;

	@Column(name = "DL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal dealAmountCv;

	@Column(name = "DL_BAL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal dealBalAmount;

	@Column(name = "DL_BAL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal dealBalAmountCv;

	@Column(name = "DL_CCY_SYS_SEQ", precision = 10)
	private Long dealCcySysSeq;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currency;

	@Column(name = "DL_CONTR_REF_NO", nullable = false, length = 35)
	private String dealContrRefNo;

	// @Temporal(TemporalType.DATE)
	@Column(name = "DL_MAT_DATE")
	private Date dealMatDate;

	// @Temporal(TemporalType.DATE)
	@Column(name = "DL_ST_DATE", nullable = false)
	private Date dealStartDate;

	@Column(name = "DL_STATUS", nullable = false, precision = 10)
	private long dealStatus;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@Column(name = "EXT_APPR_COMMENTS", length = 255)
	private String extApprComments;

	@Column(name = "IS_EXT_APPR", nullable = false, precision = 1)
	private Byte isExtAppr;

	@Column(name = "IS_OVERRIDE", nullable = false)
	private Byte isOverride;

	@Column(name = "IS_REPORT", nullable = false)
	private int isReport;

	@Column(name = "TRX_AMD_SYS_SEQ", precision = 10)
	private Long trxAmendSysSeq;

	@Column(name = "TRX_DIST_AMD_SYS_SEQ", precision = 10)
	private Long trxDistAmendSysSeq;

	@Column(name = "TRX_DIST_SYS_SEQ", precision = 10)
	private Long trxDistSysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ", precision = 10)
	private Long trxPbAmendSysSeq;

	@Column(name = "TRX_PB_SYS_SEQ", precision = 10)
	private Long trxPbSysSeq;

	@Column(name = "TRX_SYS_SEQ", precision = 10)
	private Long trxSysSeq;

	@Column(name = "USR_SYS_SEQ", nullable = false)
	private long userSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "USR_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel userModel;

//	@ManyToOne(optional = false, fetch = FetchType.LAZY)
//	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
//	private TransactionModel transactionModel;
	
	@OneToMany(mappedBy = "dealViolation", cascade = CascadeType.ALL)
	private Set<CustLimitViolationModel> dealViolationCustLimits = new HashSet<>();

	@OneToMany(mappedBy = "dealViolation", cascade = CascadeType.ALL)
	private Set<CtryLimitViolationModel> dealViolationCtryLimits = new HashSet<>();

	@OneToMany(mappedBy = "dealViolation", cascade = CascadeType.ALL)
	private Set<PfLimitViolationModel> dealViolationPfLimits = new HashSet<>();

	public DealViolationModel() {
	}

	public void addCustLimitViolationRow(CustLimitViolationModel violation) {
		this.dealViolationCustLimits.add(violation);
		violation.setDealViolation(this);
	}

	public void removeCustLimitViolationRow(CustLimitViolationModel violation) {
		this.dealViolationCustLimits.remove(violation);
		violation.setDealViolation(null);
	}

	public void addCtryLimitViolationRow(CtryLimitViolationModel violation) {
		this.dealViolationCtryLimits.add(violation);
		violation.setDealViolation(this);
	}

	public void removeCtryLimitViolationRow(CtryLimitViolationModel violation) {
		this.dealViolationCtryLimits.remove(violation);
		violation.setDealViolation(null);
	}

	public void addPfLimitViolationRow(PfLimitViolationModel violation) {
		this.dealViolationPfLimits.add(violation);
		violation.setDealViolation(this);
	}

	public void removePfLimitViolationRow(PfLimitViolationModel violation) {
		this.dealViolationPfLimits.remove(violation);
		violation.setDealViolation(null);
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Date getActionDate() {
		return actionDate;
	}

	public void setActionDate(Date actionDate) {
		this.actionDate = actionDate;
	}

	public String getApprComments() {
		return apprComments;
	}

	public void setApprComments(String apprComments) {
		this.apprComments = apprComments;
	}

	public long getDealActionSysSeq() {
		return dealActionSysSeq;
	}

	public void setDealActionSysSeq(long dealActionSysSeq) {
		this.dealActionSysSeq = dealActionSysSeq;
	}

	public BigDecimal getDealAmount() {
		return dealAmount;
	}

	public void setDealAmount(BigDecimal dealAmount) {
		this.dealAmount = dealAmount;
	}

	public BigDecimal getDealAmountCv() {
		return dealAmountCv;
	}

	public void setDealAmountCv(BigDecimal dealAmountCv) {
		this.dealAmountCv = dealAmountCv;
	}

	public BigDecimal getDealBalAmount() {
		return dealBalAmount;
	}

	public void setDealBalAmount(BigDecimal dealBalAmount) {
		this.dealBalAmount = dealBalAmount;
	}

	public BigDecimal getDealBalAmountCv() {
		return dealBalAmountCv;
	}

	public void setDealBalAmountCv(BigDecimal dealBalAmountCv) {
		this.dealBalAmountCv = dealBalAmountCv;
	}

	public Long getDealCcySysSeq() {
		return dealCcySysSeq;
	}

	public void setDealCcySysSeq(Long dealCcySysSeq) {
		this.dealCcySysSeq = dealCcySysSeq;
	}

	public String getDealContrRefNo() {
		return dealContrRefNo;
	}

	public void setDealContrRefNo(String dealContrRefNo) {
		this.dealContrRefNo = dealContrRefNo;
	}

	public Date getDealMatDate() {
		return dealMatDate;
	}

	public void setDealMatDate(Date dealMatDate) {
		this.dealMatDate = dealMatDate;
	}

	public Date getDealStartDate() {
		return dealStartDate;
	}

	public void setDealStartDate(Date dealStartDate) {
		this.dealStartDate = dealStartDate;
	}

	public long getDealStatus() {
		return dealStatus;
	}

	public void setDealStatus(long dealStatus) {
		this.dealStatus = dealStatus;
	}

	public String getExtApprComments() {
		return extApprComments;
	}

	public void setExtApprComments(String extApprComments) {
		this.extApprComments = extApprComments;
	}

	public Byte getIsExtAppr() {
		return isExtAppr;
	}

	public void setIsExtAppr(Byte isExtAppr) {
		this.isExtAppr = isExtAppr;
	}

	public Byte getIsOverride() {
		return isOverride;
	}

	public void setIsOverride(Byte isOverride) {
		this.isOverride = isOverride;
	}

	public int getIsReport() {
		return isReport;
	}

	public void setIsReport(int isReport) {
		this.isReport = isReport;
	}

	public long getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(long userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public Long getTrxAmendSysSeq() {
		return trxAmendSysSeq;
	}

	public void setTrxAmendSysSeq(Long trxAmendSysSeq) {
		this.trxAmendSysSeq = trxAmendSysSeq;
	}

	public Long getTrxDistAmendSysSeq() {
		return trxDistAmendSysSeq;
	}

	public void setTrxDistAmendSysSeq(Long trxDistAmendSysSeq) {
		this.trxDistAmendSysSeq = trxDistAmendSysSeq;
	}

	public Long getTrxDistSysSeq() {
		return trxDistSysSeq;
	}

	public void setTrxDistSysSeq(Long trxDistSysSeq) {
		this.trxDistSysSeq = trxDistSysSeq;
	}

	public Long getTrxPbAmendSysSeq() {
		return trxPbAmendSysSeq;
	}

	public void setTrxPbAmendSysSeq(Long trxPbAmendSysSeq) {
		this.trxPbAmendSysSeq = trxPbAmendSysSeq;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public wfDealActionModel getWfDealActions() {
		return wfDealActions;
	}

	public void setWfDealActions(wfDealActionModel wfDealActions) {
		this.wfDealActions = wfDealActions;
	}

	public CurrencyModel getCurrency() {
		return currency;
	}

	public void setCurrency(CurrencyModel currency) {
		this.currency = currency;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public UserModel getUserModel() {
		return userModel;
	}

	public void setUserModel(UserModel userModel) {
		this.userModel = userModel;
	}

	public Set<CustLimitViolationModel> getDealViolationCustLimits() {
		return dealViolationCustLimits;
	}

	public void setDealViolationCustLimits(Set<CustLimitViolationModel> dealViolationCustLimits) {
		this.dealViolationCustLimits = dealViolationCustLimits;
	}

	public Set<CtryLimitViolationModel> getDealViolationCtryLimits() {
		return dealViolationCtryLimits;
	}

	public void setDealViolationCtryLimits(Set<CtryLimitViolationModel> dealViolationCtryLimits) {
		this.dealViolationCtryLimits = dealViolationCtryLimits;
	}

	public Set<PfLimitViolationModel> getDealViolationPfLimits() {
		return dealViolationPfLimits;
	}

	public void setDealViolationPfLimits(Set<PfLimitViolationModel> dealViolationPfLimits) {
		this.dealViolationPfLimits = dealViolationPfLimits;
	}

//	public TransactionModel getTransactionModel() {
//		return transactionModel;
//	}
//
//	public void setTransactionModel(TransactionModel transactionModel) {
//		this.transactionModel = transactionModel;
//	}
	
	

}
