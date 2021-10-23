package com.corrtec.corrrisk.distamend;

import java.math.BigDecimal;

public class DistributionAmendPaymentDto {

	private BigDecimal postedPaymentAmount;

	private BigDecimal postedPaymentAmountCv;

	private Long inProcessPaymentCount;

	public DistributionAmendPaymentDto(BigDecimal postedPaymentAmount, BigDecimal postedPaymentAmountCv,
			Long inProcessPaymentCount) {
		this.postedPaymentAmount = postedPaymentAmount;
		this.postedPaymentAmountCv = postedPaymentAmountCv;
		this.inProcessPaymentCount = inProcessPaymentCount;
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

	public Long getInProcessPaymentCount() {
		return inProcessPaymentCount;
	}

	public void setInProcessPaymentCount(Long inProcessPaymentCount) {
		this.inProcessPaymentCount = inProcessPaymentCount;
	}

}
