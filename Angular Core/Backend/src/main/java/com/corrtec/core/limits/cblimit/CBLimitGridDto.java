/**
 * 
 */
package com.corrtec.core.limits.cblimit;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Transient;


/**
 * This is the Dto for the Grid screen of the business entity 'CB Limit' 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Syed Maqsood Hafeez
 * @see com.corrtec.core.limits.cblimit.cblimitModel
 */

@SuppressWarnings("serial")
public class CBLimitGridDto implements Serializable{
	
	private Long sysSeq;	
	private String cbCode;
	private String cbName;
	private BigDecimal cummAllocCV;
	private BigDecimal nonCummAllocCV;
	private BigDecimal tempAllocCV;
	
	
	private BigDecimal blkAmtCV ;
	private BigDecimal utlzAmtCV;
	private BigDecimal mtgAmtCv;
	private BigDecimal submitAmtCV;
	private Long status;
	private String statusDescr;
	private String codeValueDesc;
	
	private BigDecimal availableRes; //AvailableReservedAmt = IsNull(VLD.StoredAvailableReserveAmtCounterValue,0),
	private BigDecimal totalAlloc; //TotalAllocationCounterValue = IsNull(VLD.TempAllocationCounterValue,0) + CLD.CummAllocationCounterValue,
	private BigDecimal availableAmt; //( /*CLD.TotalAllocationCounterValue*/IsNull(VLD.TempAllocationCounterValue,0) + CLD.CummAllocationCounterValue,VLD.MitigatedAmtCountervalue,VLD.UtilizedAmtCountervalue,VLD.BlockedAmtCountervalue,VLD.StoredAvailableReserveAmtCounterValue,VLD.LoanAmtCountervalue, VLD.BorrowedAmtCounterValue, VLD.MDLExposureAmountCounterValue ), 

	private String cbCodeName;
	private Byte isUnlmtd;
	private Integer isDsplInGrid;
	
	private String leCode;
//	@Transient
//	private Integer groupStatus;
	
	public CBLimitGridDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CBLimitGridDto(Long sysSeq, String cbCode, String cbName, BigDecimal cummAllocCV, BigDecimal nonCummAllocCV,
			BigDecimal tempAllocCV, BigDecimal blkAmtCV, BigDecimal utlzAmtCV, BigDecimal mtgAmtCv,
			BigDecimal submitAmtCV, Long status, String statusDescr, String codeValueDesc, BigDecimal availableRes,
			BigDecimal totalAlloc, BigDecimal availableAmt, String cbCodeName,
			Byte isUnlmtd, Integer isDsplInGrid,String leCode) {
		super();
		this.sysSeq = sysSeq;
		this.cbCode = cbCode;
		this.cbName = cbName;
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
		this.cbCodeName = cbCodeName;
		this.isUnlmtd = isUnlmtd;
		this.isDsplInGrid = isDsplInGrid;
		this.leCode= leCode;

	}
	public Long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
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
	public String getCbCodeName() {
		return cbCodeName;
	}
	public void setCbCodeName(String cbCodeName) {
		this.cbCodeName = cbCodeName;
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
	public String getLeCode() {
		return leCode;
	}
	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((availableAmt == null) ? 0 : availableAmt.hashCode());
		result = prime * result + ((availableRes == null) ? 0 : availableRes.hashCode());
		result = prime * result + ((blkAmtCV == null) ? 0 : blkAmtCV.hashCode());
		result = prime * result + ((cbCode == null) ? 0 : cbCode.hashCode());
		result = prime * result + ((cbCodeName == null) ? 0 : cbCodeName.hashCode());
		result = prime * result + ((cbName == null) ? 0 : cbName.hashCode());
		result = prime * result + ((codeValueDesc == null) ? 0 : codeValueDesc.hashCode());
		result = prime * result + ((cummAllocCV == null) ? 0 : cummAllocCV.hashCode());
		result = prime * result + ((isDsplInGrid == null) ? 0 : isDsplInGrid.hashCode());
		result = prime * result + ((isUnlmtd == null) ? 0 : isUnlmtd.hashCode());
		result = prime * result + ((leCode == null) ? 0 : leCode.hashCode());
		result = prime * result + ((mtgAmtCv == null) ? 0 : mtgAmtCv.hashCode());
		result = prime * result + ((nonCummAllocCV == null) ? 0 : nonCummAllocCV.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + ((submitAmtCV == null) ? 0 : submitAmtCV.hashCode());
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
		result = prime * result + ((tempAllocCV == null) ? 0 : tempAllocCV.hashCode());
		result = prime * result + ((totalAlloc == null) ? 0 : totalAlloc.hashCode());
		result = prime * result + ((utlzAmtCV == null) ? 0 : utlzAmtCV.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CBLimitGridDto other = (CBLimitGridDto) obj;
		if (availableAmt == null) {
			if (other.availableAmt != null)
				return false;
		} else if (!availableAmt.equals(other.availableAmt))
			return false;
		if (availableRes == null) {
			if (other.availableRes != null)
				return false;
		} else if (!availableRes.equals(other.availableRes))
			return false;
		if (blkAmtCV == null) {
			if (other.blkAmtCV != null)
				return false;
		} else if (!blkAmtCV.equals(other.blkAmtCV))
			return false;
		if (cbCode == null) {
			if (other.cbCode != null)
				return false;
		} else if (!cbCode.equals(other.cbCode))
			return false;
		if (cbCodeName == null) {
			if (other.cbCodeName != null)
				return false;
		} else if (!cbCodeName.equals(other.cbCodeName))
			return false;
		if (cbName == null) {
			if (other.cbName != null)
				return false;
		} else if (!cbName.equals(other.cbName))
			return false;
		if (codeValueDesc == null) {
			if (other.codeValueDesc != null)
				return false;
		} else if (!codeValueDesc.equals(other.codeValueDesc))
			return false;
		if (cummAllocCV == null) {
			if (other.cummAllocCV != null)
				return false;
		} else if (!cummAllocCV.equals(other.cummAllocCV))
			return false;
		if (isDsplInGrid == null) {
			if (other.isDsplInGrid != null)
				return false;
		} else if (!isDsplInGrid.equals(other.isDsplInGrid))
			return false;
		if (isUnlmtd == null) {
			if (other.isUnlmtd != null)
				return false;
		} else if (!isUnlmtd.equals(other.isUnlmtd))
			return false;
		if (leCode == null) {
			if (other.leCode != null)
				return false;
		} else if (!leCode.equals(other.leCode))
			return false;
		if (mtgAmtCv == null) {
			if (other.mtgAmtCv != null)
				return false;
		} else if (!mtgAmtCv.equals(other.mtgAmtCv))
			return false;
		if (nonCummAllocCV == null) {
			if (other.nonCummAllocCV != null)
				return false;
		} else if (!nonCummAllocCV.equals(other.nonCummAllocCV))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (submitAmtCV == null) {
			if (other.submitAmtCV != null)
				return false;
		} else if (!submitAmtCV.equals(other.submitAmtCV))
			return false;
		if (sysSeq == null) {
			if (other.sysSeq != null)
				return false;
		} else if (!sysSeq.equals(other.sysSeq))
			return false;
		if (tempAllocCV == null) {
			if (other.tempAllocCV != null)
				return false;
		} else if (!tempAllocCV.equals(other.tempAllocCV))
			return false;
		if (totalAlloc == null) {
			if (other.totalAlloc != null)
				return false;
		} else if (!totalAlloc.equals(other.totalAlloc))
			return false;
		if (utlzAmtCV == null) {
			if (other.utlzAmtCV != null)
				return false;
		} else if (!utlzAmtCV.equals(other.utlzAmtCV))
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "CBLimitGridDto [sysSeq=" + sysSeq + ", cbCode=" + cbCode + ", cbName=" + cbName + ", cummAllocCV="
				+ cummAllocCV + ", nonCummAllocCV=" + nonCummAllocCV + ", tempAllocCV=" + tempAllocCV + ", blkAmtCV="
				+ blkAmtCV + ", utlzAmtCV=" + utlzAmtCV + ", mtgAmtCv=" + mtgAmtCv + ", submitAmtCV=" + submitAmtCV
				+ ", status=" + status + ", statusDescr=" + statusDescr + ", codeValueDesc=" + codeValueDesc
				+ ", availableRes=" + availableRes + ", totalAlloc=" + totalAlloc + ", availableAmt=" + availableAmt
				+ ", cbCodeName=" + cbCodeName + ", isUnlmtd=" + isUnlmtd + ", isDsplInGrid=" + isDsplInGrid
				+ ", leCode=" + leCode + "]";
	}
	
		
		
}
