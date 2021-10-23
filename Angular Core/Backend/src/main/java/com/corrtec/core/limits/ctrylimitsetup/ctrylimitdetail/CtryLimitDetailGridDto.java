package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Transient;

@SuppressWarnings("serial")
public class CtryLimitDetailGridDto implements Serializable{

	
	private long sysSeq;
	
	private Long masterLmtSysSeq;
	
	private String ctryCode;
	
	private String ctryName;
	
	private Long prntDETSysSeq;
	
	private Long lmtEntitySysSeq;
	
	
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
	
	private Long hierarchy;
	
	private BigDecimal SubmitAmtCV;
	
	private BigDecimal totalAlloc;
	
	private BigDecimal totalAllocCV;
	
	private BigDecimal tempAllocCV;
	
	private Integer isAutoCreated;
	
	private Integer isTemp;
	
	private String code;
	
	private String codeValue;
	
	private String codeValueDesc;
	
	private String codeValueSysSeq;
	
	private Integer lmtState;
	
	private Long isTwoHndrdPrcnt;
	
	private BigDecimal mdlAmtCV;
	
	private Long lmtKeyFrmTenor;
	
	private BigDecimal availableReserveAmtCV;
	
	private BigDecimal availableAmt;
	
	private BigDecimal availableAmtCV;
	
	//private String hierarchyList;
	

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

	public Integer getIsTemp() {
		return isTemp;
	}

	public void setIsTemp(Integer isTemp) {
		this.isTemp = isTemp;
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

	public Long getIsTwoHndrdPrcnt() {
		return isTwoHndrdPrcnt;
	}

	public void setIsTwoHndrdPrcnt(Long isTwoHndrdPrcnt) {
		this.isTwoHndrdPrcnt = isTwoHndrdPrcnt;
	}

	public BigDecimal getMdlAmtCV() {
		return mdlAmtCV;
	}

	public void setMdlAmtCV(BigDecimal mdlAmtCV) {
		this.mdlAmtCV = mdlAmtCV;
	}

	public Long getLmtKeyFrmTenor() {
		return lmtKeyFrmTenor;
	}

	public void setLmtKeyFrmTenor(Long lmtKeyFrmTenor) {
		this.lmtKeyFrmTenor = lmtKeyFrmTenor;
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

//	public String getHierarchyList() {
//		return hierarchyList;
//	}
//
//	public void setHierarchyList(String hierarchyList) {
//		this.hierarchyList = hierarchyList;
//	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
