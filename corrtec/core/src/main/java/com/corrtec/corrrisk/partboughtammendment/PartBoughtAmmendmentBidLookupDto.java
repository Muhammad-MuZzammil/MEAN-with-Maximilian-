package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;

public class PartBoughtAmmendmentBidLookupDto {

	private long sysSeq;
	
	private BigDecimal bidDetchAmount;

	
	private BigDecimal bidDetchAmountCv;
	
	
	private BigDecimal bidInprocessAmount;
	
	
	private BigDecimal bidInprocessAmountCv;
	
	
	
	private BigDecimal purchaseAmount; 

	private BigDecimal purchaseAmountCv;

	private BigDecimal postedPaymentAmount;

	private BigDecimal postedPaymentAmountCv;
	
	private BigDecimal bidBalanceAmount;

	private BigDecimal bidBalanceAmountCv;
	
	private BigDecimal bidRiskReductionAmount;

	private BigDecimal bidRiskReductionAmountCv;


	public PartBoughtAmmendmentBidLookupDto(long sysSeq, BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv,
			BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv,BigDecimal purchaseAmount, BigDecimal purchaseAmountCv) {
		super();
		this.sysSeq = sysSeq;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		
		this.purchaseAmount = purchaseAmount;
		this.purchaseAmountCv = purchaseAmountCv;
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


	public BigDecimal getPurchaseAmount() {
		return purchaseAmount;
	}


	public void setPurchaseAmount(BigDecimal purchaseAmount) {
		this.purchaseAmount = purchaseAmount;
	}


	public BigDecimal getPurchaseAmountCv() {
		return purchaseAmountCv;
	}


	public void setPurchaseAmountCv(BigDecimal purchaseAmountCv) {
		this.purchaseAmountCv = purchaseAmountCv;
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
