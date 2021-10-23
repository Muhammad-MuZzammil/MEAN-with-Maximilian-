package com.corrtec.corrrisk.transbackup;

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
@Table(name = "TRX_CLTRL_BK", schema = "corrriskadmin")
public class TransCollateralBackupModel implements Serializable {

	private static final long serialVersionUID = 1L;

	
	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;
	
	@Id
	@Column(name = "TRX_COLL_SYS_SEQ", nullable = false, precision = 10)
	private Long trxCollSysSeq;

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

	// TODO: Change the name to prntTransactionBackupSysSeq
	private Long prntTransactionBackupSysSeq;

	// bi-directional many-to-one association to TransactionModel
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_AMD_SYS_SEQ", referencedColumnName = "TRX_AMD_SYS_SEQ", nullable = false, insertable = false, updatable = false)
	private TransactionBackupModel prntTransactionBackupModel;

	public TransCollateralBackupModel() {
	}

	public TransCollateralBackupModel( Long trxAmdSysSeq, Long trxCollSysSeq, BigDecimal ccyRate,
			Long ccySysSeq, CurrencyModel cltrlCurrency, BigDecimal cltrlAmount, BigDecimal cltrlAmountCv,
			String cltrlInformation, BigDecimal cltrlPaidAmount, BigDecimal cltrlPaidAmountCv, BigDecimal cltrlPcnt,
			BigDecimal cltrlSysSeq, CollateralModel collateral, BigDecimal effCltrlAmount, BigDecimal effCltrlAmountCv,
			int isEffective, BigDecimal prevEffCltrlAmt, BigDecimal prevEffCltrlAmtCv, Long prntTransactionBackupSysSeq,
			TransactionBackupModel prntTransactionBackupModel) {
		super();
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxCollSysSeq = trxCollSysSeq;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.cltrlCurrency = cltrlCurrency;
		this.cltrlAmount = cltrlAmount;
		this.cltrlAmountCv = cltrlAmountCv;
		this.cltrlInformation = cltrlInformation;
		this.cltrlPaidAmount = cltrlPaidAmount;
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
		this.cltrlPcnt = cltrlPcnt;
		this.cltrlSysSeq = cltrlSysSeq;
		this.collateral = collateral;
		this.effCltrlAmount = effCltrlAmount;
		this.effCltrlAmountCv = effCltrlAmountCv;
		this.isEffective = isEffective;
		this.prevEffCltrlAmt = prevEffCltrlAmt;
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
		this.prntTransactionBackupSysSeq = prntTransactionBackupSysSeq;
		this.prntTransactionBackupModel = prntTransactionBackupModel;
	}

	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}

	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}

	public Long getTrxCollSysSeq() {
		return trxCollSysSeq;
	}

	public void setTrxCollSysSeq(Long trxCollSysSeq) {
		this.trxCollSysSeq = trxCollSysSeq;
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

	public CurrencyModel getCltrlCurrency() {
		return cltrlCurrency;
	}

	public void setCltrlCurrency(CurrencyModel cltrlCurrency) {
		this.cltrlCurrency = cltrlCurrency;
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

	public String getCltrlInformation() {
		return cltrlInformation;
	}

	public void setCltrlInformation(String cltrlInformation) {
		this.cltrlInformation = cltrlInformation;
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

	public BigDecimal getCltrlPcnt() {
		return cltrlPcnt;
	}

	public void setCltrlPcnt(BigDecimal cltrlPcnt) {
		this.cltrlPcnt = cltrlPcnt;
	}

	public BigDecimal getCltrlSysSeq() {
		return cltrlSysSeq;
	}

	public void setCltrlSysSeq(BigDecimal cltrlSysSeq) {
		this.cltrlSysSeq = cltrlSysSeq;
	}

	public CollateralModel getCollateral() {
		return collateral;
	}

	public void setCollateral(CollateralModel collateral) {
		this.collateral = collateral;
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

	public int getIsEffective() {
		return isEffective;
	}

	public void setIsEffective(int isEffective) {
		this.isEffective = isEffective;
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

	public Long getPrntTransactionBackupSysSeq() {
		return prntTransactionBackupSysSeq;
	}

	public void setPrntTransactionBackupSysSeq(Long prntTransactionBackupSysSeq) {
		this.prntTransactionBackupSysSeq = prntTransactionBackupSysSeq;
	}

	public TransactionBackupModel getPrntTransactionBackupModel() {
		return prntTransactionBackupModel;
	}

	public void setPrntTransactionBackupModel(TransactionBackupModel prntTransactionBackupModel) {
		this.prntTransactionBackupModel = prntTransactionBackupModel;
	}

	public static Long getSerialversionuid() {
		return serialVersionUID;
	}
}