
package com.corrtec.core.limits.cblimitreservation;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.fasterxml.jackson.annotation.JsonFormat;



@SuppressWarnings("serial")
public class CBLimitReservationDetailDto implements Serializable{


	private Long sysSeq;
	
	private Integer isShare;
	
	private Long lmtShareSysSeq;
	
	private Integer isForAllSite;
	
	private Long siteSysSeq;
	
	private Integer isLimitCap;
	
	private Long cbLmtDetailSysSeq;
	
	private BigDecimal resAmt;
	
	private BigDecimal resAmtCV;
	
	//@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date resExpireOn;
	
	private String shortPurpose;
	
	private String longPurpose;
	
	private Long restrictionSysSeq;
	
	private int status;
	
	private BigDecimal utlzAmtCV;
	
	private BigDecimal blkAmtCV;
	
	private BigDecimal mtgAmtCU;

	private int ReservationType;
	
	private String ManualRestr;
	
	private Long cbSysSeq;
	
	private String cbCode;
	
	private String cbName;
	
	private String cbLimitDetailCodeValue;
	
	private Date effectvDate;
	
	
	private String cbLimitDetailCodeValueDescr;
	
	private String cbLimitDetailCode;
	
	private BigDecimal availableAmt;
	private String statusDescr;

	private String applicableLmt;
	private String lmtName;
	private int versionNo;
	private BigDecimal cummAlloc;
	private BigDecimal cummAllocCV;

	
	
	public CBLimitReservationDetailDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CBLimitReservationDetailDto(Long sysSeq, Integer isShare, Long lmtShareSysSeq, Integer isForAllSite,
			Long siteSysSeq, Integer isLimitCap, Long cbLmtDetailSysSeq, BigDecimal resAmt, BigDecimal resAmtCV,
			Date resExpireOn, String shortPurpose, String longPurpose, Long restrictionSysSeq, int status,
			BigDecimal utlzAmtCV, BigDecimal blkAmtCV, BigDecimal mtgAmtCU, int reservationType, String manualRestr,
			Long cbSysSeq, String cbCode, String cbName, String cbLimitDetailCodeValue,
			String cbLimitDetailCodeValueDescr, String cbLimitDetailCode, String statusDescr, int versionNo, Date effectvDate, BigDecimal cummAlloc, BigDecimal cummAllocCV, String applicableLmt) {
		super();
		this.sysSeq = sysSeq;
		this.isShare = isShare;
		this.lmtShareSysSeq = lmtShareSysSeq;
		this.isForAllSite = isForAllSite;
		this.siteSysSeq = siteSysSeq;
		this.isLimitCap = isLimitCap;
		this.cbLmtDetailSysSeq = cbLmtDetailSysSeq;
		this.resAmt = resAmt;
		this.resAmtCV = resAmtCV;
		this.resExpireOn = resExpireOn;
		this.shortPurpose = shortPurpose;
		this.longPurpose = longPurpose;
		this.restrictionSysSeq = restrictionSysSeq;
		this.status = status;
		this.utlzAmtCV = utlzAmtCV;
		this.blkAmtCV = blkAmtCV;
		this.mtgAmtCU = mtgAmtCU;
		ReservationType = reservationType;
		ManualRestr = manualRestr;
		this.cbSysSeq = cbSysSeq;
		this.cbCode = cbCode;
		this.cbName = cbName;
		this.cbLimitDetailCodeValue = cbLimitDetailCodeValue;
		this.cbLimitDetailCodeValueDescr = cbLimitDetailCodeValueDescr;
		this.cbLimitDetailCode = cbLimitDetailCode;
		this.availableAmt = new BigDecimal(0.0);
		this.statusDescr = statusDescr;
		this.applicableLmt = applicableLmt;//(cbLimitDetailCodeValueDescr.indexOf(",")>=0) ? cbLimitDetailCodeValueDescr.substring(cbLimitDetailCodeValueDescr.lastIndexOf(",")+1) : cbLimitDetailCodeValueDescr;
		this.lmtName = (cbLimitDetailCodeValueDescr.indexOf(",")>=0) ? cbLimitDetailCodeValueDescr.substring(0, cbLimitDetailCodeValueDescr.indexOf(",")) : cbLimitDetailCodeValueDescr ;
		this.versionNo = versionNo;
		this.effectvDate= effectvDate;
		this.cummAlloc = cummAlloc;
		this.cummAllocCV = cummAllocCV;
	}

	public Long getCbSysSeq() {
		return cbSysSeq;
	}

	public void setCbSysSeq(Long cbSysSeq) {
		this.cbSysSeq = cbSysSeq;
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

	public String getCbLimitDetailCodeValue() {
		return cbLimitDetailCodeValue;
	}

	public void setCbLimitDetailCodeValue(String cbLimitDetailCodeValue) {
		this.cbLimitDetailCodeValue = cbLimitDetailCodeValue;
	}

	public String getCbLimitDetailCodeValueDescr() {
		return cbLimitDetailCodeValueDescr;
	}

	public void setCbLimitDetailCodeValueDescr(String cbLimitDetailCodeValueDescr) {
		this.cbLimitDetailCodeValueDescr = cbLimitDetailCodeValueDescr;
	}

	public String getCbLimitDetailCode() {
		return cbLimitDetailCode;
	}

	public void setCbLimitDetailCode(String cbLimitDetailCode) {
		this.cbLimitDetailCode = cbLimitDetailCode;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Integer getIsShare() {
		return isShare;
	}

	public void setIsShare(Integer isShare) {
		this.isShare = isShare;
	}

	public Long getLmtShareSysSeq() {
		return lmtShareSysSeq;
	}

	public void setLmtShareSysSeq(Long lmtShareSysSeq) {
		this.lmtShareSysSeq = lmtShareSysSeq;
	}

	public Integer getIsForAllSite() {
		return isForAllSite;
	}

	public void setIsForAllSite(Integer isForAllSite) {
		this.isForAllSite = isForAllSite;
	}

	public Long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public Integer getIsLimitCap() {
		return isLimitCap;
	}

	public void setIsLimitCap(Integer isLimitCap) {
		this.isLimitCap = isLimitCap;
	}

	public Long getCbLmtDetailSysSeq() {
		return cbLmtDetailSysSeq;
	}

	public void setCbLmtDetailSysSeq(Long cbLmtDetailSysSeq) {
		this.cbLmtDetailSysSeq = cbLmtDetailSysSeq;
	}

	public BigDecimal getResAmt() {
		return resAmt;
	}

	public void setResAmt(BigDecimal resAmt) {
		this.resAmt = resAmt;
	}

	public BigDecimal getResAmtCV() {
		return resAmtCV;
	}

	public void setResAmtCV(BigDecimal resAmtCV) {
		this.resAmtCV = resAmtCV;
	}

	public Date getResExpireOn() {
		return resExpireOn;
	}

	public void setResExpireOn(Date resExpireOn) {
		this.resExpireOn = resExpireOn;
	}

	public String getShortPurpose() {
		return shortPurpose;
	}

	public void setShortPurpose(String shortPurpose) {
		this.shortPurpose = shortPurpose;
	}

	public String getLongPurpose() {
		return longPurpose;
	}

	public void setLongPurpose(String longPurpose) {
		this.longPurpose = longPurpose;
	}

	public Long getRestrictionSysSeq() {
		return restrictionSysSeq;
	}

	public void setRestrictionSysSeq(Long restrictionSysSeq) {
		this.restrictionSysSeq = restrictionSysSeq;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}

	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}

	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}

	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}

	public BigDecimal getMtgAmtCU() {
		return mtgAmtCU;
	}

	public void setMtgAmtCU(BigDecimal mtgAmtCU) {
		this.mtgAmtCU = mtgAmtCU;
	}

	public int getReservationType() {
		return ReservationType;
	}

	public void setReservationType(int reservationType) {
		ReservationType = reservationType;
	}

	public String getManualRestr() {
		return ManualRestr;
	}

	public void setManualRestr(String manualRestr) {
		ManualRestr = manualRestr;
	}


	public BigDecimal getAvailableAmt() {
		return availableAmt;
	}


	public void setAvailableAmt(BigDecimal availableAmt) {
		this.availableAmt = availableAmt;
	}


	public String getStatusDescr() {
		return statusDescr;
	}


	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}


	public String getApplicableLmt() {
		return applicableLmt;
	}


	public void setApplicableLmt(String applicableLmt) {
		this.applicableLmt = applicableLmt;
	}


	public String getLmtName() {
		return lmtName;
	}


	public void setLmtName(String lmtName) {
		this.lmtName = lmtName;
	}




	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}




	public Date getEffectvDate() {
		return effectvDate;
	}




	public void setEffectvDate(Date effectvDate) {
		this.effectvDate = effectvDate;
	}

	public BigDecimal getCummAlloc() {
		return cummAlloc;
	}

	public void setCummAlloc(BigDecimal cummAlloc) {
		this.cummAlloc = cummAlloc;
	}

	public BigDecimal getCummAllocCV() {
		return cummAllocCV;
	}

	public void setCummAllocCV(BigDecimal cummAllocCV) {
		this.cummAllocCV = cummAllocCV;
	}




	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
