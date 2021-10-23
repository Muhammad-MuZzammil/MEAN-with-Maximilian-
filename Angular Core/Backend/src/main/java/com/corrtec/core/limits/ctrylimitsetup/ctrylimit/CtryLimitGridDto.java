/**
 * 
 */
package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * This is the Dto for the Grid screen of the business entity 'CB Limit' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Syed Maqsood Hafeez
 * @see com.corrtec.core.limits.cblimit.cblimitModel
 */

@SuppressWarnings("serial")
public class CtryLimitGridDto implements Serializable {

	private Long sysSeq;
	private String ctryCode;
	private String ctryName;
	private BigDecimal cummAllocCV;
	private BigDecimal nonCummAllocCV;
	private BigDecimal tempAllocCV;

	private BigDecimal blkAmtCV;
	private BigDecimal utlzAmtCV;
	private BigDecimal mtgAmtCv;
	private BigDecimal submitAmtCV;
	private Long status;
	private String statusDescr;
	private String codeValueDesc;

	private BigDecimal availableRes; // AvailableReservedAmt = IsNull(VLD.StoredAvailableReserveAmtCounterValue,0),
	private BigDecimal totalAlloc; // TotalAllocationCounterValue = IsNull(VLD.TempAllocationCounterValue,0) +
									// CLD.CummAllocationCounterValue,
	private BigDecimal availableAmt; // ( /*CLD.TotalAllocationCounterValue*/IsNull(VLD.TempAllocationCounterValue,0)
										// +
										// CLD.CummAllocationCounterValue,VLD.MitigatedAmtCountervalue,VLD.UtilizedAmtCountervalue,VLD.BlockedAmtCountervalue,VLD.StoredAvailableReserveAmtCounterValue,VLD.LoanAmtCountervalue,
										// VLD.BorrowedAmtCounterValue, VLD.MDLExposureAmountCounterValue ),

	private String ctryCodeName;
	private Byte isUnlmtd;
	private Integer isDsplInGrid;
//	@Transient
//	private Integer groupStatus;

	public CtryLimitGridDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CtryLimitGridDto(Long sysSeq, String ctryCode, String ctryName, BigDecimal cummAllocCV,
			BigDecimal nonCummAllocCV, BigDecimal tempAllocCV, BigDecimal blkAmtCV, BigDecimal utlzAmtCV,
			BigDecimal mtgAmtCv, BigDecimal submitAmtCV, Long status, String statusDescr, String codeValueDesc,
			BigDecimal availableRes, BigDecimal totalAlloc, BigDecimal availableAmt, String ctryCodeName,
			Byte isUnlmtd, Integer isDsplInGrid) {
		super();
		this.sysSeq = sysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.cummAllocCV = cummAllocCV;
		this.nonCummAllocCV = nonCummAllocCV;
		this.tempAllocCV = tempAllocCV;
		this.blkAmtCV = blkAmtCV;
		this.utlzAmtCV = utlzAmtCV;
		this.mtgAmtCv = mtgAmtCv;
		this.submitAmtCV = submitAmtCV;
		this.status = status;
		this.statusDescr = statusDescr;
		this.codeValueDesc = codeValueDesc;
		this.availableRes = availableRes;
		this.totalAlloc = totalAlloc;
		this.availableAmt = availableAmt;
		this.ctryCodeName = ctryCodeName;
		this.isUnlmtd = isUnlmtd;
		this.isDsplInGrid = isDsplInGrid;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCtryCode() {
		return ctryCode;
	}

	public void setCtryCode(String ctryCode) {
		this.ctryCode = ctryCode;
	}

	public String getCtryName() {
		return ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}

	public BigDecimal getCummAllocCV() {
		return cummAllocCV;
	}

	public void setCummAllocCV(BigDecimal cummAllocCV) {
		this.cummAllocCV = cummAllocCV;
	}

	public BigDecimal getNonCummAllocCV() {
		return nonCummAllocCV;
	}

	public void setNonCummAllocCV(BigDecimal nonCummAllocCV) {
		this.nonCummAllocCV = nonCummAllocCV;
	}

	public BigDecimal getTempAllocCV() {
		return tempAllocCV;
	}

	public void setTempAllocCV(BigDecimal tempAllocCV) {
		this.tempAllocCV = tempAllocCV;
	}

	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}

	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}

	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}

	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}

	public BigDecimal getMtgAmtCv() {
		return mtgAmtCv;
	}

	public void setMtgAmtCv(BigDecimal mtgAmtCv) {
		this.mtgAmtCv = mtgAmtCv;
	}

	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}

	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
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

	public String getCodeValueDesc() {
		return codeValueDesc;
	}

	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
	}

	public BigDecimal getAvailableRes() {
		return availableRes;
	}

	public void setAvailableRes(BigDecimal availableRes) {
		this.availableRes = availableRes;
	}

	public BigDecimal getTotalAlloc() {
		return totalAlloc;
	}

	public void setTotalAlloc(BigDecimal totalAlloc) {
		this.totalAlloc = totalAlloc;
	}

	public BigDecimal getAvailableAmt() {
		return availableAmt;
	}

	public void setAvailableAmt(BigDecimal availableAmt) {
		this.availableAmt = availableAmt;
	}

	public String getCtryCodeName() {
		return ctryCodeName;
	}

	public void setCtryCodeName(String ctryCodeName) {
		this.ctryCodeName = ctryCodeName;
	}

	public Byte getIsUnlmtd() {
		return isUnlmtd;
	}

	public void setIsUnlmtd(Byte isUnlmtd) {
		this.isUnlmtd = isUnlmtd;
	}

	public Integer getIsDsplInGrid() {
		return isDsplInGrid;
	}

	public void setIsDsplInGrid(Integer isDsplInGrid) {
		this.isDsplInGrid = isDsplInGrid;
	}

	
	
}
