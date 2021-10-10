package com.corrtec.corrrisk.transactionamendment;

import java.io.Serializable;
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

import com.corrtec.core.setup.collateral.CollateralModel;
import com.corrtec.core.setup.currency.CurrencyModel;

@Entity
@Table(name = "TRX_AMD_CLTRL", schema = "corrriskadmin")
public class TransactionAmendmentCollateralModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TRX_AMD_COLL_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long trxAmdCollSysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private long prntTransactionAmdSysSeq;

	// bi-directional many-to-one association to TransactionAmendmentModel
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_AMD_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", nullable = false, insertable = false, updatable = false)
	private TransactionAmendmentModel prntTransactionAmd;

	@Column(name = "CLTRL_SYS_SEQ", nullable = false, precision = 10)
	private BigDecimal cltrlSysSeq;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 10)
	private Long ccySysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel cltrlCurrency;

	@Column(name = "CCY_RATE", nullable = false, precision = 20, scale = 3)
	private BigDecimal ccyRate;

	@Column(name = "CLTRL_PCNT", precision = 6, scale = 3)
	private BigDecimal cltrlPcnt;

	@Column(name = "AMD_MODE", nullable = false, precision = 1, scale = 0)
	private Integer amendmentMode;

	@Column(name = "AMD_MODE_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal amendmentModeAmount;

	@Column(name = "AMD_MODE_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal amendmentModeAmountCv;

	@Column(name = "CLTRL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal cltrlAmount;

	@Column(name = "CLTRL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cltrlAmountCv;

	@Column(name = "IS_EFFECTIVE", nullable = false, precision = 1)
	private int isEffective;

	@Column(name = "EFF_CLTRL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal effCltrlAmount;

	@Column(name = "EFF_CLTRL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal effCltrlAmountCv;

	@Column(name = "CLTRL_PAID_AMOUNT", precision = 20, scale = 3)
	private BigDecimal cltrlPaidAmount;

	@Column(name = "CLTRL_PAID_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal cltrlPaidAmountCv;

	@Column(name = "PREV_EFF_CLTRL_AMT", precision = 20, scale = 3)
	private BigDecimal prevEffCltrlAmt;

	@Column(name = "PREV_EFF_CLTRL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal prevEffCltrlAmtCv;

	@Column(name = "CLTRL_INFO", nullable = true, length = 100)
	private String cltrlInformation;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CLTRL_SYS_SEQ", referencedColumnName = "CLTRL_SYS_SEQ", insertable = false, updatable = false)
	private CollateralModel collateral;

	public long getTrxAmdCollSysSeq() {
		return trxAmdCollSysSeq;
	}

	public void setTrxAmdCollSysSeq(long trxAmdCollSysSeq) {
		this.trxAmdCollSysSeq = trxAmdCollSysSeq;
	}

	public long getPrntTransactionAmdSysSeq() {
		return prntTransactionAmdSysSeq;
	}

	public void setPrntTransactionAmdSysSeq(long prntTransactionAmdSysSeq) {
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
	}

	public TransactionAmendmentModel getPrntTransactionAmd() {
		return prntTransactionAmd;
	}

	public void setPrntTransactionAmd(TransactionAmendmentModel prntTransactionAmd) {
		this.prntTransactionAmd = prntTransactionAmd;
	}

	public BigDecimal getCltrlSysSeq() {
		return cltrlSysSeq;
	}

	public void setCltrlSysSeq(BigDecimal cltrlSysSeq) {
		this.cltrlSysSeq = cltrlSysSeq;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public CurrencyModel getCltrlCurrency() {
		return cltrlCurrency;
	}

	public void setCltrlCurrency(CurrencyModel cltrlCurrency) {
		this.cltrlCurrency = cltrlCurrency;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public BigDecimal getCltrlPcnt() {
		return cltrlPcnt;
	}

	public void setCltrlPcnt(BigDecimal cltrlPcnt) {
		this.cltrlPcnt = cltrlPcnt;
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

	public BigDecimal getCltrlAmount() {
		return cltrlAmount;
	}

	public void setCltrlAmount(BigDecimal cltrlAmount) {
		this.cltrlAmount = cltrlAmount;
	}

	public BigDecimal getCltrlAmountCv() {
		return cltrlAmountCv;
	}

	public void setCltrlAmountCv(BigDecimal cltrlAmountCv) {
		this.cltrlAmountCv = cltrlAmountCv;
	}

	public int getIsEffective() {
		return isEffective;
	}

	public void setIsEffective(int isEffective) {
		this.isEffective = isEffective;
	}

	public BigDecimal getEffCltrlAmount() {
		return effCltrlAmount;
	}

	public void setEffCltrlAmount(BigDecimal effCltrlAmount) {
		this.effCltrlAmount = effCltrlAmount;
	}

	public BigDecimal getEffCltrlAmountCv() {
		return effCltrlAmountCv;
	}

	public void setEffCltrlAmountCv(BigDecimal effCltrlAmountCv) {
		this.effCltrlAmountCv = effCltrlAmountCv;
	}

	public BigDecimal getCltrlPaidAmount() {
		return cltrlPaidAmount;
	}

	public void setCltrlPaidAmount(BigDecimal cltrlPaidAmount) {
		this.cltrlPaidAmount = cltrlPaidAmount;
	}

	public BigDecimal getCltrlPaidAmountCv() {
		return cltrlPaidAmountCv;
	}

	public void setCltrlPaidAmountCv(BigDecimal cltrlPaidAmountCv) {
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
	}

	public BigDecimal getPrevEffCltrlAmt() {
		return prevEffCltrlAmt;
	}

	public void setPrevEffCltrlAmt(BigDecimal prevEffCltrlAmt) {
		this.prevEffCltrlAmt = prevEffCltrlAmt;
	}

	public BigDecimal getPrevEffCltrlAmtCv() {
		return prevEffCltrlAmtCv;
	}

	public void setPrevEffCltrlAmtCv(BigDecimal prevEffCltrlAmtCv) {
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
	}

	public String getCltrlInformation() {
		return cltrlInformation;
	}

	public void setCltrlInformation(String cltrlInformation) {
		this.cltrlInformation = cltrlInformation;
	}

	public CollateralModel getCollateral() {
		return collateral;
	}

	public void setCollateral(CollateralModel collateral) {
		this.collateral = collateral;
	}

}
