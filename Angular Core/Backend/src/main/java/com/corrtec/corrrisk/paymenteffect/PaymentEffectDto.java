package com.corrtec.corrrisk.paymenteffect;

import java.math.BigDecimal;

import javax.persistence.Column;

import org.springframework.beans.factory.annotation.Value;

public class PaymentEffectDto {

	private Long sysSeq;

	private Long paymentSysSeq;

	private Long trxSysSeq;

	private Long partBoughtSysSeq;

	private Long collSysSeq;

	private Long guarSysSeq;

	private Long distSysSeq;

	private Long dealSysSeq;

	private String dealContractRefNo;

	private Long dealTypeSysSeq;

	private BigDecimal beforePaymentExpAmt;

	private BigDecimal beforePaymentExpAmtCV;

	private BigDecimal reduceByAmt;

	private BigDecimal reduceByAmtCV;

	private BigDecimal afterPaymentExpAmt;

	private BigDecimal afterPaymentExpAmtCV;

	private Long parentDealSysSeq;

	private BigDecimal dealBalanceAmt;

	private BigDecimal dealBalanceAmtCV;

	private BigDecimal paymentAmt;

	private BigDecimal paymentAmtCV;

	private BigDecimal afterDealBalanceAmt;

	private BigDecimal afterDealBalanceAmtCV;
	
	private Long ccySysSeq;
	
	private BigDecimal ccyRate;
	
	private String ccyCode;

	
	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getPaymentSysSeq() {
		return paymentSysSeq;
	}

	public void setPaymentSysSeq(Long paymentSysSeq) {
		this.paymentSysSeq = paymentSysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public Long getPartBoughtSysSeq() {
		return partBoughtSysSeq;
	}

	public void setPartBoughtSysSeq(Long partBoughtSysSeq) {
		this.partBoughtSysSeq = partBoughtSysSeq;
	}

	public Long getCollSysSeq() {
		return collSysSeq;
	}

	public void setCollSysSeq(Long collSysSeq) {
		this.collSysSeq = collSysSeq;
	}

	public Long getGuarSysSeq() {
		return guarSysSeq;
	}

	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
	}

	public Long getDistSysSeq() {
		return distSysSeq;
	}

	public void setDistSysSeq(Long distSysSeq) {
		this.distSysSeq = distSysSeq;
	}

	public Long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public String getDealContractRefNo() {
		return dealContractRefNo;
	}

	public void setDealContractRefNo(String dealContractRefNo) {
		this.dealContractRefNo = dealContractRefNo;
	}

	public Long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(Long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public BigDecimal getBeforePaymentExpAmt() {
		return beforePaymentExpAmt;
	}

	public void setBeforePaymentExpAmt(BigDecimal beforePaymentExpAmt) {
		this.beforePaymentExpAmt = beforePaymentExpAmt;
	}

	public BigDecimal getBeforePaymentExpAmtCV() {
		return beforePaymentExpAmtCV;
	}

	public void setBeforePaymentExpAmtCV(BigDecimal beforePaymentExpAmtCV) {
		this.beforePaymentExpAmtCV = beforePaymentExpAmtCV;
	}

	public BigDecimal getReduceByAmt() {
		return reduceByAmt;
	}

	public void setReduceByAmt(BigDecimal reduceByAmt) {
		this.reduceByAmt = reduceByAmt;
	}

	public BigDecimal getReduceByAmtCV() {
		return reduceByAmtCV;
	}

	public void setReduceByAmtCV(BigDecimal reduceByAmtCV) {
		this.reduceByAmtCV = reduceByAmtCV;
	}

	public BigDecimal getAfterPaymentExpAmt() {
		return afterPaymentExpAmt;
	}

	public void setAfterPaymentExpAmt(BigDecimal afterPaymentExpAmt) {
		this.afterPaymentExpAmt = afterPaymentExpAmt;
	}

	public BigDecimal getAfterPaymentExpAmtCV() {
		return afterPaymentExpAmtCV;
	}

	public void setAfterPaymentExpAmtCV(BigDecimal afterPaymentExpAmtCV) {
		this.afterPaymentExpAmtCV = afterPaymentExpAmtCV;
	}

	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public BigDecimal getDealBalanceAmt() {
		return dealBalanceAmt;
	}

	public void setDealBalanceAmt(BigDecimal dealBalanceAmt) {
		this.dealBalanceAmt = dealBalanceAmt;
	}

	public BigDecimal getDealBalanceAmtCV() {
		return dealBalanceAmtCV;
	}

	public void setDealBalanceAmtCV(BigDecimal dealBalanceAmtCV) {
		this.dealBalanceAmtCV = dealBalanceAmtCV;
	}

	public BigDecimal getPaymentAmt() {
		return paymentAmt;
	}

	public void setPaymentAmt(BigDecimal paymentAmt) {
		this.paymentAmt = paymentAmt;
	}

	public BigDecimal getPaymentAmtCV() {
		return paymentAmtCV;
	}

	public void setPaymentAmtCV(BigDecimal paymentAmtCV) {
		this.paymentAmtCV = paymentAmtCV;
	}

	public BigDecimal getAfterDealBalanceAmt() {
		return afterDealBalanceAmt;
	}

	public void setAfterDealBalanceAmt(BigDecimal afterDealBalanceAmt) {
		this.afterDealBalanceAmt = afterDealBalanceAmt;
	}

	public BigDecimal getAfterDealBalanceAmtCV() {
		return afterDealBalanceAmtCV;
	}

	public void setAfterDealBalanceAmtCV(BigDecimal afterDealBalanceAmtCV) {
		this.afterDealBalanceAmtCV = afterDealBalanceAmtCV;
	}


	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public PaymentEffectDto(Long paymentSysSeq, Long trxSysSeq, Long partBoughtSysSeq, Long collSysSeq, Long guarSysSeq,
			Long distSysSeq, Long dealSysSeq, String dealContractRefNo, Long dealTypeSysSeq,
			double beforePaymentExpAmt, double beforePaymentExpAmtCV, double reduceByAmt, double reduceByAmtCV,
			double afterPaymentExpAmt, double afterPaymentExpAmtCV, Long parentDealSysSeq, BigDecimal dealBalanceAmt,
			BigDecimal dealBalanceAmtCV, BigDecimal paymentAmt, BigDecimal paymentAmtCV, BigDecimal afterDealBalanceAmt,
			BigDecimal afterDealBalanceAmtCV,Long ccySysSeq,String ccyCode ,BigDecimal ccyRate ) {
		super();
		this.paymentSysSeq = paymentSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.partBoughtSysSeq = partBoughtSysSeq;
		this.collSysSeq = collSysSeq;
		this.guarSysSeq = guarSysSeq;
		this.distSysSeq = distSysSeq;
		this.dealSysSeq = dealSysSeq;
		this.dealContractRefNo = dealContractRefNo;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.beforePaymentExpAmt = beforePaymentExpAmt  == 0 ? BigDecimal.ZERO :new  BigDecimal(beforePaymentExpAmt);
		this.beforePaymentExpAmtCV = beforePaymentExpAmtCV == 0 ? BigDecimal.ZERO :new BigDecimal(beforePaymentExpAmtCV);
		this.reduceByAmt = reduceByAmt == 0.0 ? BigDecimal.ZERO : new BigDecimal(reduceByAmt);
		this.reduceByAmtCV = reduceByAmtCV == 0.0 ? BigDecimal.ZERO : new BigDecimal(reduceByAmtCV);
		this.afterPaymentExpAmt = afterPaymentExpAmt == 0.0 ? BigDecimal.ZERO : new BigDecimal(afterPaymentExpAmt);
		this.afterPaymentExpAmtCV = afterPaymentExpAmtCV == 0.0 ? BigDecimal.ZERO : new BigDecimal(afterPaymentExpAmtCV);
		this.parentDealSysSeq = parentDealSysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.paymentAmt = paymentAmt;
		this.paymentAmtCV = paymentAmtCV;
		this.afterDealBalanceAmt = afterDealBalanceAmt;
		this.afterDealBalanceAmtCV = afterDealBalanceAmtCV;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode  = ccyCode;
		this.ccyRate = ccyRate;
		
	
	}
	
	
	public PaymentEffectDto(Long sysSeq,Long paymentSysSeq, Long trxSysSeq, Long partBoughtSysSeq, Long collSysSeq, Long guarSysSeq,
			Long distSysSeq, Long dealSysSeq, String dealContractRefNo, Long dealTypeSysSeq,
			BigDecimal beforePaymentExpAmt, BigDecimal beforePaymentExpAmtCV, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV,
			BigDecimal afterPaymentExpAmt, BigDecimal afterPaymentExpAmtCV, Long parentDealSysSeq, BigDecimal dealBalanceAmt,
			BigDecimal dealBalanceAmtCV, BigDecimal paymentAmt, BigDecimal paymentAmtCV, BigDecimal afterDealBalanceAmt,
			BigDecimal afterDealBalanceAmtCV,Long ccySysSeq,String ccyCode ,BigDecimal ccyRate ) {
		super();
		this.sysSeq = sysSeq;
		this.paymentSysSeq = paymentSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.partBoughtSysSeq = partBoughtSysSeq;
		this.collSysSeq = collSysSeq;
		this.guarSysSeq = guarSysSeq;
		this.distSysSeq = distSysSeq;
		this.dealSysSeq = dealSysSeq;
		this.dealContractRefNo = dealContractRefNo;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.beforePaymentExpAmt = beforePaymentExpAmt;
		this.beforePaymentExpAmtCV = beforePaymentExpAmtCV;
		this.reduceByAmt = reduceByAmt;
		this.reduceByAmtCV = reduceByAmtCV;
		this.afterPaymentExpAmt = afterPaymentExpAmt;
		this.afterPaymentExpAmtCV = afterPaymentExpAmtCV;
		this.parentDealSysSeq = parentDealSysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.paymentAmt = paymentAmt;
		this.paymentAmtCV = paymentAmtCV;
		this.afterDealBalanceAmt = afterDealBalanceAmt;
		this.afterDealBalanceAmtCV = afterDealBalanceAmtCV;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode  = ccyCode;
		this.ccyRate = ccyRate;
		
	
	}
	

	
	
	

	public PaymentEffectDto() {

	}

//	
//	public PaymentEffectDto()
//	{
//		this.paymentSysSeq = 2000L;
//	}
//	

}
