package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.io.Serializable;
import java.math.BigDecimal;

public class CtryLimitDetailLookupDto implements Serializable{

	
	private long sysSeq;
	
	private Long masterLmtSysSeq;
	
	
	private Long prntDETSysSeq;
	
	private Long lmtEntitySysSeq;
	
	
	private String lmtEntityCode;
	
	private String lmtEntityName;
	
	private String lmtKey;

	private String lmtName;
	
	private BigDecimal cummAlloc;
	
	private BigDecimal cummAllocCV;
	
	
	private BigDecimal nonCummAlloc;
	
	private BigDecimal nonCummAllocCV;
	
	private BigDecimal MtgAmtCv;
	
	private BigDecimal borrowAmtCV;
	
	private BigDecimal utlzAmtCV;
	
	private BigDecimal blkAmtCV;
	
	private Long hierarchy;
	
	private BigDecimal SubmitAmtCV;
	
	private BigDecimal totalAlloc;
	
	private BigDecimal totalAllocCV;
	
	private BigDecimal tempAllocCV;
	
	
	private String code;
	
	private String codeValue;
	
	private String codeValueDesc;
	
	private Integer lmtState;
	
	
	private BigDecimal availableReserveAmtCV;
	 
	private BigDecimal availableAmt;
	 
	
	private BigDecimal availableAmtCV;
	
	
	private String displayName;
	
	private String groupName;
	
	private Integer sortOrder;
	
	private Long cbLmtTypeInfoSysSeq;
	
	
	private Long ccySysSeq;
	
	
	private Integer sortOrderIndex;
	
	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	private String ccyCode;
	
	private String ccyName;
	
	private BigDecimal avgRate;
	
	
	

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getMasterLmtSysSeq() {
		return masterLmtSysSeq;
	}

	public void setMasterLmtSysSeq(Long masterLmtSysSeq) {
		this.masterLmtSysSeq = masterLmtSysSeq;
	}

	public Long getPrntDETSysSeq() {
		return prntDETSysSeq;
	}

	public void setPrntDETSysSeq(Long prntDETSysSeq) {
		this.prntDETSysSeq = prntDETSysSeq;
	}

	public Long getLmtEntitySysSeq() {
		return lmtEntitySysSeq;
	}

	public void setLmtEntitySysSeq(Long lmtEntitySysSeq) {
		this.lmtEntitySysSeq = lmtEntitySysSeq;
	}

	public String getLmtEntityCode() {
		return lmtEntityCode;
	}

	public void setLmtEntityCode(String lmtEntityCode) {
		this.lmtEntityCode = lmtEntityCode;
	}

	public String getLmtEntityName() {
		return lmtEntityName;
	}

	public void setLmtEntityName(String lmtEntityName) {
		this.lmtEntityName = lmtEntityName;
	}

	public String getLmtKey() {
		return lmtKey;
	}

	public void setLmtKey(String lmtKey) {
		this.lmtKey = lmtKey;
	}

	public String getLmtName() {
		return lmtName;
	}

	public void setLmtName(String lmtName) {
		this.lmtName = lmtName;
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

	public BigDecimal getNonCummAlloc() {
		return nonCummAlloc;
	}

	public void setNonCummAlloc(BigDecimal nonCummAlloc) {
		this.nonCummAlloc = nonCummAlloc;
	}

	public BigDecimal getNonCummAllocCV() {
		return nonCummAllocCV;
	}

	public void setNonCummAllocCV(BigDecimal nonCummAllocCV) {
		this.nonCummAllocCV = nonCummAllocCV;
	}

	public BigDecimal getMtgAmtCv() {
		return MtgAmtCv;
	}

	public void setMtgAmtCv(BigDecimal mtgAmtCv) {
		MtgAmtCv = mtgAmtCv;
	}

	public BigDecimal getBorrowAmtCV() {
		return borrowAmtCV;
	}

	public void setBorrowAmtCV(BigDecimal borrowAmtCV) {
		this.borrowAmtCV = borrowAmtCV;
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

	public Long getHierarchy() {
		return hierarchy;
	}

	public void setHierarchy(Long hierarchy) {
		this.hierarchy = hierarchy;
	}

	public BigDecimal getSubmitAmtCV() {
		return SubmitAmtCV;
	}

	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		SubmitAmtCV = submitAmtCV;
	}

	public BigDecimal getTotalAlloc() {
		return totalAlloc;
	}

	public void setTotalAlloc(BigDecimal totalAlloc) {
		this.totalAlloc = totalAlloc;
	}

	public BigDecimal getTotalAllocCV() {
		return totalAllocCV;
	}

	public void setTotalAllocCV(BigDecimal totalAllocCV) {
		this.totalAllocCV = totalAllocCV;
	}

	public BigDecimal getTempAllocCV() {
		return tempAllocCV;
	}

	public void setTempAllocCV(BigDecimal tempAllocCV) {
		this.tempAllocCV = tempAllocCV;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCodeValue() {
		return codeValue;
	}

	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}

	public String getCodeValueDesc() {
		return codeValueDesc;
	}

	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
	}

	public Integer getLmtState() {
		return lmtState;
	}

	public void setLmtState(Integer lmtState) {
		this.lmtState = lmtState;
	}

	public BigDecimal getAvailableReserveAmtCV() {
		return availableReserveAmtCV;
	}

	public void setAvailableReserveAmtCV(BigDecimal availableReserveAmtCV) {
		this.availableReserveAmtCV = availableReserveAmtCV;
	}

	public BigDecimal getAvailableAmt() {
		return availableAmt;
	}

	public void setAvailableAmt(BigDecimal availableAmt) {
		this.availableAmt = availableAmt;
	}

	public BigDecimal getAvailableAmtCV() {
		return availableAmtCV;
	}

	public void setAvailableAmtCV(BigDecimal availableAmtCV) {
		this.availableAmtCV = availableAmtCV;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public Integer getSortOrder() {
		return sortOrder;
	}

	public void setSortOrder(Integer sortOrder) {
		this.sortOrder = sortOrder;
	}

	public Long getCbLmtTypeInfoSysSeq() {
		return cbLmtTypeInfoSysSeq;
	}

	public void setCbLmtTypeInfoSysSeq(Long cbLmtTypeInfoSysSeq) {
		this.cbLmtTypeInfoSysSeq = cbLmtTypeInfoSysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public BigDecimal getAvgRate() {
		return avgRate;
	}

	public void setAvgRate(BigDecimal avgRate) {
		this.avgRate = avgRate;
	}

	public Integer getSortOrderIndex() {
		return sortOrderIndex;
	}

	public void setSortOrderIndex(Integer sortOrderIndex) {
		this.sortOrderIndex = sortOrderIndex;
	}
	
	
	
	
}
