package com.corrtec.corrrisk.common.pendingnotification;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;



public class PendingNotification {
	
	private Long paymenySysSeq;
	
	private Long cpSysSeq;
	private String cpCode;
	private String cpName;
	
	private Long branchSysSeq;
	private String branchCode; 
	private String branchName;
	
	private String contrRefNo;
	
	private BigDecimal paymentAmount;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date origStDate;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date paymentDate;
	
	private Long status;
	private String statusDescr;
	
	private Long ccySysSeq;
	private String ccyCode;

	private BigDecimal ccyRate;
	
	private Long daysOverDue;
	private Long parentDealSysSeq;
//	public PendingNotification(Long paymenySysSeq, Long cpSysSeq, String cpCode, String cpName, Long branchSysSeq,
//			String branchCode, String branchName, String contrRefNo, BigDecimal paymentAmount, Date origStDate,
//			Date paymentDate, Long status, String statusDescr) {
//		super();
//		this.paymenySysSeq = paymenySysSeq;
//		this.cpSysSeq = cpSysSeq;
//		this.cpCode = cpCode;
//		this.cpName = cpName;
//		this.branchSysSeq = branchSysSeq;
//		this.branchCode = branchCode;
//		this.branchName = branchName;
//		this.contrRefNo = contrRefNo;
//		this.paymentAmount = paymentAmount;
//		this.origStDate = origStDate;
//		this.paymentDate = paymentDate;
//		this.status = status;
//		this.statusDescr = statusDescr;
//	}
	
	public PendingNotification(Long paymenySysSeq, Long cpSysSeq, String cpCode, String cpName, Long branchSysSeq,
			String branchCode, String branchName, String contrRefNo, BigDecimal paymentAmount, Date origStDate,
			Date paymentDate, Long status, String statusDescr, Long ccySysSeq, String ccyCode, BigDecimal ccyRate,
			Long daysOverDue, Long parentDealSysSeq) {
		super();
		this.paymenySysSeq = paymenySysSeq;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.branchSysSeq = branchSysSeq;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.contrRefNo = contrRefNo;
		this.paymentAmount = paymentAmount;
		this.origStDate = origStDate;
		this.paymentDate = paymentDate;
		this.status = status;
		this.statusDescr = statusDescr;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.ccyRate = ccyRate;
		this.daysOverDue = daysOverDue;
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public PendingNotification(Long paymenySysSeq, Long cpSysSeq, String cpCode, String cpName, Long branchSysSeq,
		String branchCode, String branchName, String contrRefNo, BigDecimal paymentAmount, Date origStDate,
		Date paymentDate, Long status, String statusDescr, Long ccySysSeq, String ccyCode, BigDecimal ccyRate,Long parentDealSysSeq) {
	super();
	this.paymenySysSeq = paymenySysSeq;
	this.cpSysSeq = cpSysSeq;
	this.cpCode = cpCode;
	this.cpName = cpName;
	this.branchSysSeq = branchSysSeq;
	this.branchCode = branchCode;
	this.branchName = branchName;
	this.contrRefNo = contrRefNo;
	this.paymentAmount = paymentAmount;
	this.origStDate = origStDate;
	this.paymentDate = paymentDate;
	this.status = status;
	this.statusDescr = statusDescr;
	this.ccySysSeq = ccySysSeq;
	this.ccyCode = ccyCode;
	this.ccyRate = ccyRate;
	this.parentDealSysSeq = parentDealSysSeq;
}
	

	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public Long getDaysOverDue() {
		return daysOverDue;
	}

	public void setDaysOverDue(Long daysOverDue) {
		this.daysOverDue = daysOverDue;
	}

	public Long getPaymenySysSeq() {
		return paymenySysSeq;
	}
	
	public void setPaymenySysSeq(Long paymenySysSeq) {
		this.paymenySysSeq = paymenySysSeq;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public String getCpCode() {
		return cpCode;
	}

	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public Long getBranchSysSeq() {
		return branchSysSeq;
	}

	public void setBranchSysSeq(Long branchSysSeq) {
		this.branchSysSeq = branchSysSeq;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getContrRefNo() {
		return contrRefNo;
	}

	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}

	public BigDecimal getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(BigDecimal paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public Date getOrigStDate() {
		return origStDate;
	}

	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	} 
	
	
	
	
	
	
}
