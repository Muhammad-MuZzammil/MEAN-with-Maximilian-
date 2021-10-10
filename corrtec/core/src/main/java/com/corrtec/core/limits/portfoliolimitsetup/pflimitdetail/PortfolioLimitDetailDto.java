package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;

public class PortfolioLimitDetailDto {
	
	private long sysSeq;
	
	private Long masterLmtSysSeq;
	
	private Integer masterLmtVersionNo;
	
	private String portfolioCode;
	
	private String portfolioName;
	
	private Long prntDETSysSeq;
	
	private Long lmtEntitySysSeq;
	
	private Long lmtTypeSysSeq;
	
	
	private String lmtEntityCode;
	
	private String lmtEntityName;
	
	private String lmtKey;

	private String lmtName;
	
	private BigDecimal cummAlloc;
	
	private BigDecimal cummAllocCV;
	
	private BigDecimal loanAmtCV;
	
	private BigDecimal nonCummAlloc;
	
	private BigDecimal nonCummAllocCV;
	
	private BigDecimal MtgAmtCv;
	
	private BigDecimal borrowAmtCV;
	
	private BigDecimal utlzAmtCV;
	
	private BigDecimal blkAmtCV;
	
	//private BigDecimal dtoUtlzAmtCV;
	
	//private BigDecimal dtoBlkAmtCV;
	
	private Long hierarchy;
	
	private BigDecimal SubmitAmtCV;
	
	private BigDecimal totalAlloc;
	
	private BigDecimal totalAllocCV;
	
	private BigDecimal tempAllocCV;
	
	private Integer isAutoCreated;
	
	private String code;
	
	private String codeValue;
	
	private String codeValueDesc;
	
	private String codeValueSysSeq;
	
	private Integer lmtState;
	
	private Integer isTenor;
	
	private Long tenorDigit;
	
	private Long tenorValue;
	
	private String tenorCalender;
	
	//@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy hh:mm:ss")
	private Date tenorDate;
	
	private BigDecimal availableAmt;
	 
	private BigDecimal availableAmtCV;
	
	private String displayName;
	
	private String groupName;
	
	private Integer sortOrder;
	
	private String hierarchyList;

	
	private Long unsoldAmtCv;
	
	
	
	public Long getUnsoldAmtCv() {
		return unsoldAmtCv;
	}

	public void setUnsoldAmtCv(Long unsoldAmtCv) {
		this.unsoldAmtCv = unsoldAmtCv;
	}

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

	public Integer getMasterLmtVersionNo() {
		return masterLmtVersionNo;
	}

	public void setMasterLmtVersionNo(Integer masterLmtVersionNo) {
		this.masterLmtVersionNo = masterLmtVersionNo;
	}

	public String getPortfolioCode() {
		return portfolioCode;
	}

	public void setPortfolioCode(String portfolioCode) {
		this.portfolioCode = portfolioCode;
	}

	public String getPortfolioName() {
		return portfolioName;
	}

	public void setPortfolioName(String portfolioName) {
		this.portfolioName = portfolioName;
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

	
	
	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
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

	public BigDecimal getLoanAmtCV() {
		return loanAmtCV;
	}

	public void setLoanAmtCV(BigDecimal loanAmtCV) {
		this.loanAmtCV = loanAmtCV;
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

	public Integer getIsAutoCreated() {
		return isAutoCreated;
	}

	public void setIsAutoCreated(Integer isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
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

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}

	public Integer getLmtState() {
		return lmtState;
	}

	public void setLmtState(Integer lmtState) {
		this.lmtState = lmtState;
	}

	public Integer getIsTenor() {
		return isTenor;
	}

	public void setIsTenor(Integer isTenor) {
		this.isTenor = isTenor;
	}

	public Long getTenorDigit() {
		return tenorDigit;
	}

	public void setTenorDigit(Long tenorDigit) {
		this.tenorDigit = tenorDigit;
	}

	public Long getTenorValue() {
		return tenorValue;
	}

	public void setTenorValue(Long tenorValue) {
		this.tenorValue = tenorValue;
	}

	public String getTenorCalender() {
		return tenorCalender;
	}

	public void setTenorCalender(String tenorCalender) {
		this.tenorCalender = tenorCalender;
	}

	public Date getTenorDate() {
		return tenorDate;
	}

	public void setTenorDate(Date tenorDate) {
		this.tenorDate = tenorDate;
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

	public String getHierarchyList() {
		return hierarchyList;
	}

	public void setHierarchyList(String hierarchyList) {
		this.hierarchyList = hierarchyList;
	}
	
	
	
	
}
