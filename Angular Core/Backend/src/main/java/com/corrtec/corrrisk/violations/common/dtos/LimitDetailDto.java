package com.corrtec.corrrisk.violations.common.dtos;

import java.math.BigDecimal;

import javax.persistence.Transient;

public class LimitDetailDto {

	private Long sysSeq;
	private Long masterLmtSysSeq;
	private Long prntDETSysSeq;
	private Long lmtEntitySysSeq;
	private String lmtKey;
	private String lmtName;
	private BigDecimal cummAlloc;
	private BigDecimal cummAllocCV;
	private BigDecimal loanAmtCV;
	private BigDecimal nonCummAlloc;
	private BigDecimal nonCummAllocCV;
	private BigDecimal mtgAmtCV;
	private BigDecimal borrowAmtCV;
	private BigDecimal utlzAmtCV;
	private BigDecimal blkAmtCV;
	private Long hierarchy;
	private BigDecimal submitAmtCV;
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
	private Long lmtTypeInfoSysSeq;
	private Long lmtTypeSysSeq;
	private BigDecimal thersholdPercnt;
	private Integer thersholdType;

	@Transient
	private BigDecimal availableAmt;

	@Transient
	private BigDecimal availableAmtCV;

	private LimitMasterDto limitMasterDto;

	public LimitDetailDto() {
		super();
	}

	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}

	public LimitMasterDto getLimitMasterDto() {
		return limitMasterDto;
	}

	public void setLimitMasterDto(LimitMasterDto limitMasterDto) {
		this.limitMasterDto = limitMasterDto;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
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

	public BigDecimal getMtgAmtCV() {
		return mtgAmtCV;
	}

	public void setMtgAmtCV(BigDecimal mtgAmtCV) {
		this.mtgAmtCV = mtgAmtCV;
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
		return submitAmtCV;
	}

	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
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

	public Long getLmtTypeInfoSysSeq() {
		return lmtTypeInfoSysSeq;
	}

	public void setLmtTypeInfoSysSeq(Long lmtTypeInfoSysSeq) {
		this.lmtTypeInfoSysSeq = lmtTypeInfoSysSeq;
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

	public BigDecimal getThersholdPercnt() {
		return thersholdPercnt;
	}

	public void setThersholdPercnt(BigDecimal thersholdPercnt) {
		this.thersholdPercnt = thersholdPercnt;
	}

	public Integer getThersholdType() {
		return thersholdType;
	}

	public void setThersholdType(Integer thersholdType) {
		this.thersholdType = thersholdType;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((availableAmt == null) ? 0 : availableAmt.hashCode());
		result = prime * result + ((availableAmtCV == null) ? 0 : availableAmtCV.hashCode());
		result = prime * result + ((availableReserveAmtCV == null) ? 0 : availableReserveAmtCV.hashCode());
		result = prime * result + ((blkAmtCV == null) ? 0 : blkAmtCV.hashCode());
		result = prime * result + ((borrowAmtCV == null) ? 0 : borrowAmtCV.hashCode());
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + ((codeValue == null) ? 0 : codeValue.hashCode());
		result = prime * result + ((codeValueDesc == null) ? 0 : codeValueDesc.hashCode());
		result = prime * result + ((codeValueSysSeq == null) ? 0 : codeValueSysSeq.hashCode());
		result = prime * result + ((cummAlloc == null) ? 0 : cummAlloc.hashCode());
		result = prime * result + ((cummAllocCV == null) ? 0 : cummAllocCV.hashCode());
		result = prime * result + ((hierarchy == null) ? 0 : hierarchy.hashCode());
		result = prime * result + ((isAutoCreated == null) ? 0 : isAutoCreated.hashCode());
		result = prime * result + ((isTemp == null) ? 0 : isTemp.hashCode());
		result = prime * result + ((isTwoHndrdPrcnt == null) ? 0 : isTwoHndrdPrcnt.hashCode());
		result = prime * result + ((limitMasterDto == null) ? 0 : limitMasterDto.hashCode());
		result = prime * result + ((lmtEntitySysSeq == null) ? 0 : lmtEntitySysSeq.hashCode());
		result = prime * result + ((lmtKey == null) ? 0 : lmtKey.hashCode());
		result = prime * result + ((lmtKeyFrmTenor == null) ? 0 : lmtKeyFrmTenor.hashCode());
		result = prime * result + ((lmtName == null) ? 0 : lmtName.hashCode());
		result = prime * result + ((lmtState == null) ? 0 : lmtState.hashCode());
		result = prime * result + ((lmtTypeInfoSysSeq == null) ? 0 : lmtTypeInfoSysSeq.hashCode());
		result = prime * result + ((lmtTypeSysSeq == null) ? 0 : lmtTypeSysSeq.hashCode());
		result = prime * result + ((loanAmtCV == null) ? 0 : loanAmtCV.hashCode());
		result = prime * result + ((masterLmtSysSeq == null) ? 0 : masterLmtSysSeq.hashCode());
		result = prime * result + ((mdlAmtCV == null) ? 0 : mdlAmtCV.hashCode());
		result = prime * result + ((mtgAmtCV == null) ? 0 : mtgAmtCV.hashCode());
		result = prime * result + ((nonCummAlloc == null) ? 0 : nonCummAlloc.hashCode());
		result = prime * result + ((nonCummAllocCV == null) ? 0 : nonCummAllocCV.hashCode());
		result = prime * result + ((prntDETSysSeq == null) ? 0 : prntDETSysSeq.hashCode());
		result = prime * result + ((submitAmtCV == null) ? 0 : submitAmtCV.hashCode());
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
		result = prime * result + ((tempAllocCV == null) ? 0 : tempAllocCV.hashCode());
		result = prime * result + ((thersholdPercnt == null) ? 0 : thersholdPercnt.hashCode());
		result = prime * result + ((thersholdType == null) ? 0 : thersholdType.hashCode());
		result = prime * result + ((totalAlloc == null) ? 0 : totalAlloc.hashCode());
		result = prime * result + ((totalAllocCV == null) ? 0 : totalAllocCV.hashCode());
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
		LimitDetailDto other = (LimitDetailDto) obj;
		if (availableAmt == null) {
			if (other.availableAmt != null)
				return false;
		} else if (!availableAmt.equals(other.availableAmt))
			return false;
		if (availableAmtCV == null) {
			if (other.availableAmtCV != null)
				return false;
		} else if (!availableAmtCV.equals(other.availableAmtCV))
			return false;
		if (availableReserveAmtCV == null) {
			if (other.availableReserveAmtCV != null)
				return false;
		} else if (!availableReserveAmtCV.equals(other.availableReserveAmtCV))
			return false;
		if (blkAmtCV == null) {
			if (other.blkAmtCV != null)
				return false;
		} else if (!blkAmtCV.equals(other.blkAmtCV))
			return false;
		if (borrowAmtCV == null) {
			if (other.borrowAmtCV != null)
				return false;
		} else if (!borrowAmtCV.equals(other.borrowAmtCV))
			return false;
		if (code == null) {
			if (other.code != null)
				return false;
		} else if (!code.equals(other.code))
			return false;
		if (codeValue == null) {
			if (other.codeValue != null)
				return false;
		} else if (!codeValue.equals(other.codeValue))
			return false;
		if (codeValueDesc == null) {
			if (other.codeValueDesc != null)
				return false;
		} else if (!codeValueDesc.equals(other.codeValueDesc))
			return false;
		if (codeValueSysSeq == null) {
			if (other.codeValueSysSeq != null)
				return false;
		} else if (!codeValueSysSeq.equals(other.codeValueSysSeq))
			return false;
		if (cummAlloc == null) {
			if (other.cummAlloc != null)
				return false;
		} else if (!cummAlloc.equals(other.cummAlloc))
			return false;
		if (cummAllocCV == null) {
			if (other.cummAllocCV != null)
				return false;
		} else if (!cummAllocCV.equals(other.cummAllocCV))
			return false;
		if (hierarchy == null) {
			if (other.hierarchy != null)
				return false;
		} else if (!hierarchy.equals(other.hierarchy))
			return false;
		if (isAutoCreated == null) {
			if (other.isAutoCreated != null)
				return false;
		} else if (!isAutoCreated.equals(other.isAutoCreated))
			return false;
		if (isTemp == null) {
			if (other.isTemp != null)
				return false;
		} else if (!isTemp.equals(other.isTemp))
			return false;
		if (isTwoHndrdPrcnt == null) {
			if (other.isTwoHndrdPrcnt != null)
				return false;
		} else if (!isTwoHndrdPrcnt.equals(other.isTwoHndrdPrcnt))
			return false;
		if (limitMasterDto == null) {
			if (other.limitMasterDto != null)
				return false;
		} else if (!limitMasterDto.equals(other.limitMasterDto))
			return false;
		if (lmtEntitySysSeq == null) {
			if (other.lmtEntitySysSeq != null)
				return false;
		} else if (!lmtEntitySysSeq.equals(other.lmtEntitySysSeq))
			return false;
		if (lmtKey == null) {
			if (other.lmtKey != null)
				return false;
		} else if (!lmtKey.equals(other.lmtKey))
			return false;
		if (lmtKeyFrmTenor == null) {
			if (other.lmtKeyFrmTenor != null)
				return false;
		} else if (!lmtKeyFrmTenor.equals(other.lmtKeyFrmTenor))
			return false;
		if (lmtName == null) {
			if (other.lmtName != null)
				return false;
		} else if (!lmtName.equals(other.lmtName))
			return false;
		if (lmtState == null) {
			if (other.lmtState != null)
				return false;
		} else if (!lmtState.equals(other.lmtState))
			return false;
		if (lmtTypeInfoSysSeq == null) {
			if (other.lmtTypeInfoSysSeq != null)
				return false;
		} else if (!lmtTypeInfoSysSeq.equals(other.lmtTypeInfoSysSeq))
			return false;
		if (lmtTypeSysSeq == null) {
			if (other.lmtTypeSysSeq != null)
				return false;
		} else if (!lmtTypeSysSeq.equals(other.lmtTypeSysSeq))
			return false;
		if (loanAmtCV == null) {
			if (other.loanAmtCV != null)
				return false;
		} else if (!loanAmtCV.equals(other.loanAmtCV))
			return false;
		if (masterLmtSysSeq == null) {
			if (other.masterLmtSysSeq != null)
				return false;
		} else if (!masterLmtSysSeq.equals(other.masterLmtSysSeq))
			return false;
		if (mdlAmtCV == null) {
			if (other.mdlAmtCV != null)
				return false;
		} else if (!mdlAmtCV.equals(other.mdlAmtCV))
			return false;
		if (mtgAmtCV == null) {
			if (other.mtgAmtCV != null)
				return false;
		} else if (!mtgAmtCV.equals(other.mtgAmtCV))
			return false;
		if (nonCummAlloc == null) {
			if (other.nonCummAlloc != null)
				return false;
		} else if (!nonCummAlloc.equals(other.nonCummAlloc))
			return false;
		if (nonCummAllocCV == null) {
			if (other.nonCummAllocCV != null)
				return false;
		} else if (!nonCummAllocCV.equals(other.nonCummAllocCV))
			return false;
		if (prntDETSysSeq == null) {
			if (other.prntDETSysSeq != null)
				return false;
		} else if (!prntDETSysSeq.equals(other.prntDETSysSeq))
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
		if (thersholdPercnt == null) {
			if (other.thersholdPercnt != null)
				return false;
		} else if (!thersholdPercnt.equals(other.thersholdPercnt))
			return false;
		if (thersholdType == null) {
			if (other.thersholdType != null)
				return false;
		} else if (!thersholdType.equals(other.thersholdType))
			return false;
		if (totalAlloc == null) {
			if (other.totalAlloc != null)
				return false;
		} else if (!totalAlloc.equals(other.totalAlloc))
			return false;
		if (totalAllocCV == null) {
			if (other.totalAllocCV != null)
				return false;
		} else if (!totalAllocCV.equals(other.totalAllocCV))
			return false;
		if (utlzAmtCV == null) {
			if (other.utlzAmtCV != null)
				return false;
		} else if (!utlzAmtCV.equals(other.utlzAmtCV))
			return false;
		return true;
	}

}
