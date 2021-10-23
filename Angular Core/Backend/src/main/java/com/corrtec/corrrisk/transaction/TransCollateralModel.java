/**
 * 
 */
package com.corrtec.corrrisk.transaction;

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

/**
 * The persistent class for the TRX_CLTRL database table.
 * It maps with the Transaction's Collateral with a LAZY join with the parent TransactionModel (TRX)
 * @author Asad Sheikh
 * @see TransactionModel
 */
@Entity
@Table(name = "TRX_CLTRL", schema = "corrriskadmin")
public class TransCollateralModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TRX_COLL_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long trxCollSysSeq;

	@Column(name = "CCY_RATE", nullable = false, precision = 20, scale = 3)
	private BigDecimal ccyRate;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 10)
	private Long ccySysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel cltrlCurrency;

	@Column(name = "CLTRL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal cltrlAmount;

	@Column(name = "CLTRL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal cltrlAmountCv;

	@Column(name = "CLTRL_INFO", nullable = true, length = 100)
	private String cltrlInformation;
	
	@Column(name = "CLTRL_PAID_AMOUNT", precision = 20, scale = 3)
	private BigDecimal cltrlPaidAmount;
	
	@Column(name = "CLTRL_PAID_AMOUNT_CV", precision = 20, scale = 3)
	private BigDecimal cltrlPaidAmountCv;
 
	@Column(name = "CLTRL_PCNT", precision = 6, scale = 3)
	private BigDecimal cltrlPcnt;

	@Column(name = "CLTRL_SYS_SEQ", nullable = false, precision = 10)
	private BigDecimal cltrlSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "CLTRL_SYS_SEQ", referencedColumnName = "CLTRL_SYS_SEQ", insertable = false, updatable = false)
	private CollateralModel collateral;

	@Column(name = "EFF_CLTRL_AMOUNT", nullable = false, precision = 20, scale = 3)
	private BigDecimal effCltrlAmount;

	@Column(name = "EFF_CLTRL_AMOUNT_CV", nullable = false, precision = 20, scale = 3)
	private BigDecimal effCltrlAmountCv;

	@Column(name = "IS_EFFECTIVE", nullable = false, precision = 1)
	private int isEffective;

	@Column(name = "PREV_EFF_CLTRL_AMT", precision = 20, scale = 3)
	private BigDecimal prevEffCltrlAmt;

	@Column(name = "PREV_EFF_CLTRL_AMT_CV", precision = 20, scale = 3)
	private BigDecimal prevEffCltrlAmtCv;

	@Column(name = "TRX_SYS_SEQ", nullable = false, precision = 10)

	//TODO: Change the name to prntTransactionSysSeq
	private long prntTransactionSysSeq;

	

	
	// bi-directional many-to-one association to TransactionModel
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ" , nullable = false, insertable=false, updatable=false)
	private TransactionModel prntTransaction;

	public TransCollateralModel() {
	}

	public long getTrxCollSysSeq() {
		return this.trxCollSysSeq;
	}

	public void setTrxCollSysSeq(long trxCollSysSeq) {
		this.trxCollSysSeq = trxCollSysSeq;
	}

	public BigDecimal getCcyRate() {
		return this.ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public Long getCcySysSeq() {
		return this.ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public BigDecimal getCltrlAmount() {
		return this.cltrlAmount;
	}

	public void setCltrlAmount(BigDecimal cltrlAmount) {
		this.cltrlAmount = cltrlAmount;
	}

	public BigDecimal getCltrlAmountCv() {
		return this.cltrlAmountCv;
	}

	public void setCltrlAmountCv(BigDecimal cltrlAmountCv) {
		this.cltrlAmountCv = cltrlAmountCv;
	}

	public BigDecimal getCltrlPaidAmount() {
		return this.cltrlPaidAmount;
	}

	public void setCltrlPaidAmount(BigDecimal cltrlPaidAmount) {
		this.cltrlPaidAmount = cltrlPaidAmount;
	}

	public BigDecimal getCltrlPcnt() {
		return this.cltrlPcnt;
	}

	public void setCltrlPcnt(BigDecimal cltrlPcnt) {
		this.cltrlPcnt = cltrlPcnt;
	}

	public Long getCltrlSysSeq() {
		return this.cltrlSysSeq.longValue();
	}

	public void setCltrlSysSeq(BigDecimal cltrlSysSeq) {
		this.cltrlSysSeq = cltrlSysSeq;
	}

	public BigDecimal getEffCltrlAmount() {
		return this.effCltrlAmount;
	}

	public void setEffCltrlAmount(BigDecimal effCltrlAmount) {
		this.effCltrlAmount = effCltrlAmount;
	}

	public BigDecimal getEffCltrlAmountCv() {
		return this.effCltrlAmountCv;
	}

	public void setEffCltrlAmountCv(BigDecimal effCltrlAmountCv) {
		this.effCltrlAmountCv = effCltrlAmountCv;
	}

	public int getIsEffective() {
		return this.isEffective;
	}

	public void setIsEffective(int isEffective) {
		this.isEffective = isEffective;
	}

	public BigDecimal getPrevEffCltrlAmt() {
		return this.prevEffCltrlAmt;
	}

	public void setPrevEffCltrlAmt(BigDecimal prevEffCltrlAmt) {
		this.prevEffCltrlAmt = prevEffCltrlAmt;
	}

	public BigDecimal getPrevEffCltrlAmtCv() {
		return this.prevEffCltrlAmtCv;
	}

	public void setPrevEffCltrlAmtCv(BigDecimal prevEffCltrlAmtCv) {
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
	}

	public CurrencyModel getCltrlCurrency() {
		return cltrlCurrency;
	}

	public void setCltrlCurrency(CurrencyModel cltrlCurrency) {
		this.cltrlCurrency = cltrlCurrency;
	}

	public CollateralModel getCollateral() {
		return collateral;
	}

	public void setCollateral(CollateralModel collateral) {
		this.collateral = collateral;
	}

	
	public long getPrntTransactionSysSeq() {
		return prntTransactionSysSeq;
	}

	public void setPrntTransactionSysSeq(long prntTransactionSysSeq) {
		this.prntTransactionSysSeq = prntTransactionSysSeq;
	}

	public TransactionModel getPrntTransaction() {
		return prntTransaction;
	}

	public void setPrntTransaction(TransactionModel prntTransaction) {
		this.prntTransaction = prntTransaction;
	}

	public String getCltrlInformation() {
		return cltrlInformation;
	}

	public void setCltrlInformation(String cltrlInformation) {
		this.cltrlInformation = cltrlInformation;
	}

	public BigDecimal getCltrlPaidAmountCv() {
		return cltrlPaidAmountCv;
	}

	public void setCltrlPaidAmountCv(BigDecimal cltrlPaidAmountCv) {
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
	}
	
	

}
