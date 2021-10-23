/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Transacion Collateral's Dto, which is to be used in both Grid and Detail
 * modes of display on the UI.
 * 
 * @author Asad Sheikh
 * @see TransCollateralModel
 */
@SuppressWarnings("serial")
public class TransCollateralDetailDto implements Serializable {

	private long trxCollSysSeq;
	private long prntTransactionSysSeq;
	

	private BigDecimal ccyRate;

	private BigDecimal ccySysSeq; 
	
	public String ccyName;
	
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

	public TransCollateralDetailDto() {}
	
	/**
	 * @param trxCollSysSeq
	 * @param ccyRate
	 * @param ccySysSeq
	 * @param ccyName
	 * @param cltrlAmount
	 * @param cltrlAmountCv
	 * @param cltrlPaidAmount
	 * @param cltrlPcnt
	 * @param cltrlSysSeq
	 * @param cltrlName
	 * @param effCltrlAmount
	 * @param effCltrlAmountCv
	 * @param isEffective
	 * @param prevEffCltrlAmt
	 * @param prevEffCltrlAmtCv
	 */
	public TransCollateralDetailDto(long trxCollSysSeq, BigDecimal ccyRate, BigDecimal ccySysSeq, String ccyName,
			BigDecimal cltrlAmount, BigDecimal cltrlAmountCv, BigDecimal cltrlPaidAmount, BigDecimal cltrlPcnt,
			BigDecimal cltrlSysSeq, String cltrlName, BigDecimal effCltrlAmount, BigDecimal effCltrlAmountCv,
			BigDecimal isEffective, BigDecimal prevEffCltrlAmt, BigDecimal prevEffCltrlAmtCv, long prntTransactionSysSeq) {
		super();
		this.trxCollSysSeq = trxCollSysSeq;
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
		this.prntTransactionSysSeq = prntTransactionSysSeq;
	}
	
	public TransCollateralDetailDto(long trxCollSysSeq, long prntTransactionSysSeq, BigDecimal ccyRate,
			BigDecimal ccySysSeq, String ccyName, BigDecimal cltrlAmount, BigDecimal cltrlAmountCv,
			String cltrlInformation, BigDecimal cltrlPaidAmount, BigDecimal cltrlPaidAmountCv, BigDecimal cltrlPcnt,
			BigDecimal cltrlSysSeq, String cltrlCode, String cltrlName, BigDecimal effCltrlAmount,
			BigDecimal effCltrlAmountCv, BigDecimal isEffective, BigDecimal prevEffCltrlAmt,
			BigDecimal prevEffCltrlAmtCv) {
		super();
		this.trxCollSysSeq = trxCollSysSeq;
		this.prntTransactionSysSeq = prntTransactionSysSeq;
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

	public long getPrntTransactionSysSeq() {
		return prntTransactionSysSeq;
	}

	public void setPrntTransactionSysSeq(long prntTransactionSysSeq) {
		this.prntTransactionSysSeq = prntTransactionSysSeq;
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

	public long getTrxCollSysSeq() {
		return trxCollSysSeq;
	}

	public void setTrxCollSysSeq(long trxCollSysSeq) {
		this.trxCollSysSeq = trxCollSysSeq;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public BigDecimal getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(BigDecimal ccySysSeq) {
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

	public String getSysCcyName() {
		return sysCcyName;
	}

	public void setSysCcyName(String sysCcyName) {
		this.sysCcyName = sysCcyName;
	}
	
	

}
