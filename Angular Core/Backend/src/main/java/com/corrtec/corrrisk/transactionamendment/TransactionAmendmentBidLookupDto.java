package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;

public class TransactionAmendmentBidLookupDto {

	private long sysSeq;

	private BigDecimal bidDetchAmount;

	private BigDecimal bidDetchAmountCv;

	private BigDecimal bidInprocessAmount;

	private BigDecimal bidInprocessAmountCv;

	private BigDecimal maxTrxAmount;

	private BigDecimal maxTrxAmountCv;

	private BigDecimal postedPaymentAmount;

	private BigDecimal postedPaymentAmountCv;

	private BigDecimal bidBalanceAmount;

	private BigDecimal bidBalanceAmountCv;

	private BigDecimal bidRiskReductionAmount;

	private BigDecimal bidRiskReductionAmountCv;

	public TransactionAmendmentBidLookupDto(long sysSeq, BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv,
			BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv, BigDecimal maxTrxAmount,
			BigDecimal maxTrxAmountCv, BigDecimal postedPaymentAmount, BigDecimal postedPaymentAmountCv,
			BigDecimal bidBalanceAmount, BigDecimal bidBalanceAmountCv, BigDecimal bidRiskReductionAmount,
			BigDecimal bidRiskReductionAmountCv) {
		super();
		this.sysSeq = sysSeq;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.postedPaymentAmount = postedPaymentAmount;
		this.postedPaymentAmountCv = postedPaymentAmountCv;
		this.bidBalanceAmount = bidBalanceAmount;
		this.bidBalanceAmountCv = bidBalanceAmountCv;
		this.bidRiskReductionAmount = bidRiskReductionAmount;
		this.bidRiskReductionAmountCv = bidRiskReductionAmountCv;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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

	public BigDecimal getBidBalanceAmount() {
		return bidBalanceAmount;
	}

	public void setBidBalanceAmount(BigDecimal bidBalanceAmount) {
		this.bidBalanceAmount = bidBalanceAmount;
	}

	public BigDecimal getBidBalanceAmountCv() {
		return bidBalanceAmountCv;
	}

	public void setBidBalanceAmountCv(BigDecimal bidBalanceAmountCv) {
		this.bidBalanceAmountCv = bidBalanceAmountCv;
	}

	public BigDecimal getBidRiskReductionAmount() {
		return bidRiskReductionAmount;
	}

	public void setBidRiskReductionAmount(BigDecimal bidRiskReductionAmount) {
		this.bidRiskReductionAmount = bidRiskReductionAmount;
	}

	public BigDecimal getBidRiskReductionAmountCv() {
		return bidRiskReductionAmountCv;
	}

	public void setBidRiskReductionAmountCv(BigDecimal bidRiskReductionAmountCv) {
		this.bidRiskReductionAmountCv = bidRiskReductionAmountCv;
	}
	
	

}
