package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;

public class TransactionLookupDto {

	private Long sysSeq;
	
	private String contrRefNo;

	private String tfsRefNo;
	
	private Long cpSysSeq;

	private String cbCode;
	
	private String cbName;
	
	private Long dcrSysSeq;
	
	private String dcrCode;
	
	private BigDecimal amount;

	private String statusDescr;

	private Integer isReservationReq;
	
	private Long leSysSeq;

	private String ccyCode;
	
	private int status;
	
	private Long secStatus;

	private Integer isBidDeal;
	
	private BigDecimal bidInprocessAmount;
	
	private int isAllowedAmendment;
	
	
	public TransactionLookupDto(Long sysSeq, String contrRefNo, String tfsRefNo, Long cpSysSeq, String cbCode,
			String cbName, Long dcrSysSeq, String dcrCode, BigDecimal amount, String statusDescr, Integer isReservationReq,
			Long leSysSeq, String ccyCode,int status, Integer isBidDeal,BigDecimal bidInprocessAmount, Long secStatus) {
		super();
		this.sysSeq = sysSeq;
		this.contrRefNo = contrRefNo;
		this.tfsRefNo = tfsRefNo;
		this.cpSysSeq = cpSysSeq;
		this.cbCode = cbCode;
		this.cbName = cbName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.amount = amount;
		this.statusDescr = statusDescr;
		this.isReservationReq = isReservationReq;
		this.leSysSeq = leSysSeq;
		this.ccyCode = ccyCode;
		this.status= status;
		this.isBidDeal = isBidDeal;
		this.bidInprocessAmount = bidInprocessAmount;
		this.secStatus = secStatus;
	}
	public Long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getContrRefNo() {
		return contrRefNo;
	}
	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}
	public String getTfsRefNo() {
		return tfsRefNo;
	}
	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}
	public Long getCpSysSeq() {
		return cpSysSeq;
	}
	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}
	public String getCbCode() {
		return cbCode;
	}
	public void setCbCode(String cbCode) {
		this.cbCode = cbCode;
	}
	public String getCbName() {
		return cbName;
	}
	public void setCbName(String cbName) {
		this.cbName = cbName;
	}
	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}
	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}
	public String getDcrCode() {
		return dcrCode;
	}
	public void setDcrCode(String dcrCode) {
		this.dcrCode = dcrCode;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public Integer getisReservationReq() {
		return isReservationReq;
	}
	public void setisReservationReq(Integer isReservationReq) {
		this.isReservationReq = isReservationReq;
	}
	public Long getLeSysSeq() {
		return leSysSeq;
	}
	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}
	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Integer getIsBidDeal() {
		return isBidDeal;
	}
	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}
	public BigDecimal getBidInprocessAmount() {
		return bidInprocessAmount;
	}
	public void setBidInprocessAmount(BigDecimal bidInprocessAmount) {
		this.bidInprocessAmount = bidInprocessAmount;
	}
	public Long getSecStatus() {
		return secStatus;
	}
	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}

	
	
	
}
