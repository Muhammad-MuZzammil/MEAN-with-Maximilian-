package com.corrtec.corrrisk.transactionamendment;

import java.io.Serializable;
import java.math.BigDecimal;

public class TransactionAmendmentCollateralDetailDto implements Serializable {

	private static final long serialVersionUID = 2882743434124974035L;
	private long trxAmdCollSysSeq;
	private long prntTransactionAmdSysSeq;
	
	private Integer amendmentMode;
	private BigDecimal amendmentModeAmount;
	private BigDecimal amendmentModeAmountCv;

	private BigDecimal ccyRate;

	private long ccySysSeq;
	private String ccyName;
	
	public String sysCcyName;

	private BigDecimal cltrlAmount;

	private BigDecimal cltrlAmountCv;

	private String cltrlInformation;

	private BigDecimal cltrlPaidAmount;
	private BigDecimal cltrlPaidAmountCv;

	private BigDecimal cltrlPcnt;

	private BigDecimal cltrlSysSeq;
	private String cltrlCode;
	private String cltrlName;

	private BigDecimal effCltrlAmount;

	private BigDecimal effCltrlAmountCv;

	private BigDecimal isEffective;

	private BigDecimal prevEffCltrlAmt;

	private BigDecimal prevEffCltrlAmtCv;

	public TransactionAmendmentCollateralDetailDto() {
	}
	
	

	public TransactionAmendmentCollateralDetailDto(long trxAmdCollSysSeq, long prntTransactionAmdSysSeq,
			Integer amendmentMode, BigDecimal amendmentModeAmount, BigDecimal amendmentModeAmountCv, BigDecimal ccyRate,
			long ccySysSeq, String ccyName, BigDecimal cltrlAmount, BigDecimal cltrlAmountCv,
			String cltrlInformation, BigDecimal cltrlPaidAmount, BigDecimal cltrlPaidAmountCv, BigDecimal cltrlPcnt,
			BigDecimal cltrlSysSeq, String cltrlCode, String cltrlName, BigDecimal effCltrlAmount,
			BigDecimal effCltrlAmountCv, BigDecimal isEffective, BigDecimal prevEffCltrlAmt,
			BigDecimal prevEffCltrlAmtCv) {
		super();
		this.trxAmdCollSysSeq = trxAmdCollSysSeq;
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
		this.amendmentMode = amendmentMode;
		this.amendmentModeAmount = amendmentModeAmount;
		this.amendmentModeAmountCv = amendmentModeAmountCv;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.ccyName = ccyName;
		this.cltrlAmount = cltrlAmount;
		this.cltrlAmountCv = cltrlAmountCv;
		this.cltrlInformation = cltrlInformation;
		this.cltrlPaidAmount = cltrlPaidAmount;
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
		this.cltrlPcnt = cltrlPcnt;
		this.cltrlSysSeq = cltrlSysSeq;
		this.cltrlCode = cltrlCode;
		this.cltrlName = cltrlName;
		this.effCltrlAmount = effCltrlAmount;
		this.effCltrlAmountCv = effCltrlAmountCv;
		this.isEffective = isEffective;
		this.prevEffCltrlAmt = prevEffCltrlAmt;
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
	}



	public TransactionAmendmentCollateralDetailDto(long trxAmdCollSysSeq, BigDecimal ccyRate, long ccySysSeq,
			String ccyName, BigDecimal cltrlAmount, BigDecimal cltrlAmountCv, BigDecimal cltrlPaidAmount,
			BigDecimal cltrlPcnt, BigDecimal cltrlSysSeq, String cltrlName, BigDecimal effCltrlAmount,
			BigDecimal effCltrlAmountCv, BigDecimal isEffective, BigDecimal prevEffCltrlAmt,
			BigDecimal prevEffCltrlAmtCv, long prntTransactionAmdSysSeq) {
		super();
		this.trxAmdCollSysSeq = trxAmdCollSysSeq;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.ccyName = ccyName;
		this.cltrlAmount = cltrlAmount;
		this.cltrlAmountCv = cltrlAmountCv;
		this.cltrlPaidAmount = cltrlPaidAmount;
		this.cltrlPcnt = cltrlPcnt;
		this.cltrlSysSeq = cltrlSysSeq;
		this.cltrlName = cltrlName;
		this.effCltrlAmount = effCltrlAmount;
		this.effCltrlAmountCv = effCltrlAmountCv;
		this.isEffective = isEffective;
		this.prevEffCltrlAmt = prevEffCltrlAmt;
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
	}
	
	public TransactionAmendmentCollateralDetailDto(long trxAmdCollSysSeq, long prntTransactionAmdSysSeq,
			BigDecimal ccyRate,Long ccySysSeq, String ccyName, BigDecimal cltrlAmount, BigDecimal cltrlAmountCv,
			String cltrlInformation, BigDecimal cltrlPaidAmount, BigDecimal cltrlPaidAmountCv, BigDecimal cltrlPcnt,
			BigDecimal cltrlSysSeq, String cltrlCode, String cltrlName, BigDecimal effCltrlAmount,
			BigDecimal effCltrlAmountCv, BigDecimal isEffective, BigDecimal prevEffCltrlAmt,
			BigDecimal prevEffCltrlAmtCv) {
		super();
		this.trxAmdCollSysSeq = trxAmdCollSysSeq;
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.ccyName = ccyName;
		this.cltrlAmount = cltrlAmount;
		this.cltrlAmountCv = cltrlAmountCv;
		this.cltrlInformation = cltrlInformation;
		this.cltrlPaidAmount = cltrlPaidAmount;
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
		this.cltrlPcnt = cltrlPcnt;
		this.cltrlSysSeq = cltrlSysSeq;
		this.cltrlCode = cltrlCode;
		this.cltrlName = cltrlName;
		this.effCltrlAmount = effCltrlAmount;
		this.effCltrlAmountCv = effCltrlAmountCv;
		this.isEffective = isEffective;
		this.prevEffCltrlAmt = prevEffCltrlAmt;
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
	}

	

	public long getPrntTransactionAmdSysSeq() {
		return prntTransactionAmdSysSeq;
	}



	public void setPrntTransactionAmdSysSeq(long prntTransactionAmdSysSeq) {
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
	}



	public String getCltrlInformation() {
		return cltrlInformation;
	}

	public void setCltrlInformation(String cltrlInformation) {
		this.cltrlInformation = cltrlInformation;
	}

	public String getCltrlCode() {
		return cltrlCode;
	}

	public void setCltrlCode(String cltrlCode) {
		this.cltrlCode = cltrlCode;
	}

	

	public long getTrxAmdCollSysSeq() {
		return trxAmdCollSysSeq;
	}



	public void setTrxAmdCollSysSeq(long trxAmdCollSysSeq) {
		this.trxAmdCollSysSeq = trxAmdCollSysSeq;
	}



	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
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

	public BigDecimal getCltrlPaidAmount() {
		return cltrlPaidAmount;
	}

	public void setCltrlPaidAmount(BigDecimal cltrlPaidAmount) {
		this.cltrlPaidAmount = cltrlPaidAmount;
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

	public String getCltrlName() {
		return cltrlName;
	}

	public void setCltrlName(String cltrlName) {
		this.cltrlName = cltrlName;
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

	public BigDecimal getIsEffective() {
		return isEffective;
	}

	public void setIsEffective(BigDecimal isEffective) {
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

	public BigDecimal getCltrlPaidAmountCv() {
		return cltrlPaidAmountCv;
	}

	public void setCltrlPaidAmountCv(BigDecimal cltrlPaidAmountCv) {
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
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



	public String getSysCcyName() {
		return sysCcyName;
	}



	public void setSysCcyName(String sysCcyName) {
		this.sysCcyName = sysCcyName;
	}



	public TransactionAmendmentCollateralDetailDto(long prntTransactionAmdSysSeq, BigDecimal ccyRate, long ccySysSeq,
			BigDecimal cltrlAmount, BigDecimal cltrlAmountCv, String cltrlInformation, BigDecimal cltrlPaidAmount,
			BigDecimal cltrlPaidAmountCv, BigDecimal cltrlPcnt, BigDecimal cltrlSysSeq, BigDecimal effCltrlAmount,
			BigDecimal effCltrlAmountCv, Integer isEffective, BigDecimal prevEffCltrlAmt,
			BigDecimal prevEffCltrlAmtCv) {
		super();
		this.prntTransactionAmdSysSeq = prntTransactionAmdSysSeq;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.cltrlAmount = cltrlAmount;
		this.cltrlAmountCv = cltrlAmountCv;
		this.cltrlInformation = cltrlInformation;
		this.cltrlPaidAmount = cltrlPaidAmount;
		this.cltrlPaidAmountCv = cltrlPaidAmountCv;
		this.cltrlPcnt = cltrlPcnt;
		this.cltrlSysSeq = cltrlSysSeq;
		this.effCltrlAmount = effCltrlAmount;
		this.effCltrlAmountCv = effCltrlAmountCv;
		this.isEffective =  new BigDecimal(isEffective);
		this.prevEffCltrlAmt = prevEffCltrlAmt;
		this.prevEffCltrlAmtCv = prevEffCltrlAmtCv;
		
		this.amendmentMode = 1;
		this.amendmentModeAmount = BigDecimal.ZERO;
		this.amendmentModeAmountCv = BigDecimal.ZERO;
	}
	
	

}
