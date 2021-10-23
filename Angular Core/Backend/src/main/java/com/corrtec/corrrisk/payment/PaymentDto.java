package com.corrtec.corrrisk.payment;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@SuppressWarnings("serial")
public class PaymentDto  implements Serializable{
	
	
	private Long sysSeq;
	
	private String paymentRefNo;
	
	private Long trxSysSeq;
	
	private Long partBoughtSysSeq;
	
	private Long dealTypeSysSeq;
	
	private String dealTypeCode;
	
	private BigDecimal paymentAmt;
	
	private BigDecimal paymentAmtCV;
	
	private Long ccySysSeq;
	
	private BigDecimal ccyRate;
	
	private Date paymentDate;
	
	private Long maturitySysSeq;
	
	private BigDecimal dealBalanceAmt;
	
	private BigDecimal dealBalanceAmtCV;
	
	private Integer isEffectsModified;
	
	private long status;
	
	private String statusDescr;

	private int versionNo;
	


	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getPaymentRefNo() {
		return paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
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

	public Long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(Long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public String getDealTypeCode() {
		return dealTypeCode;
	}

	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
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

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public Long getMaturitySysSeq() {
		return maturitySysSeq;
	}

	public void setMaturitySysSeq(Long maturitySysSeq) {
		this.maturitySysSeq = maturitySysSeq;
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

	public Integer getIsEffectsModified() {
		return isEffectsModified;
	}

	public void setIsEffectsModified(Integer isEffectsModified) {
		this.isEffectsModified = isEffectsModified;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	
	public PaymentDto()
	{
		super();
	}

	public PaymentDto(String paymentRefNo, Long trxSysSeq, Long partBoughtSysSeq, Long dealTypeSysSeq,
			String dealTypeCode, BigDecimal paymentAmt, BigDecimal paymentAmtCV, Long ccySysSeq, BigDecimal ccyRate,
			Date paymentDate, Long maturitySysSeq, BigDecimal dealBalanceAmt, BigDecimal dealBalanceAmtCV,
			Integer isEffectsModified, long status, String statusDescr, int versionNo) {
		super();
//		this.sysSeq = sysSeq;
		this.paymentRefNo = paymentRefNo;
		this.trxSysSeq = trxSysSeq;
		this.partBoughtSysSeq = partBoughtSysSeq;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.dealTypeCode = dealTypeCode;
		this.paymentAmt = paymentAmt;
		this.paymentAmtCV = paymentAmtCV;
		this.ccySysSeq = ccySysSeq;
		this.ccyRate = ccyRate;
		this.paymentDate = paymentDate;
		this.maturitySysSeq = maturitySysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.isEffectsModified = isEffectsModified;
		this.status = status;
		this.statusDescr = statusDescr;
		this.versionNo = versionNo;
	}


	
	

}
