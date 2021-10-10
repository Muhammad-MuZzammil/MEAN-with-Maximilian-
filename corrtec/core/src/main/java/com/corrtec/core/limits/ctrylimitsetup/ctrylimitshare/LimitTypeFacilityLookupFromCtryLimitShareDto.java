package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.math.BigDecimal;

public class LimitTypeFacilityLookupFromCtryLimitShareDto {

	private Long cbLimitDetailSysSeq;
	private String cbLimitDetailCodeValueDescr;
	private BigDecimal allocationAmt;
	private BigDecimal allocationAmtCV;
	private String ccyCode;
	private BigDecimal ccyRate;
	
	private Integer sortOrder;
	private String limitName;
	
	
	

	public LimitTypeFacilityLookupFromCtryLimitShareDto() {
		super();
		// TODO Auto-generated constructor stub
	}



	public LimitTypeFacilityLookupFromCtryLimitShareDto(Long cbLimitDetailSysSeq, String cbLimitDetailCodeValueDescr,
			BigDecimal allocationAmt, BigDecimal allocationAmtCV, String ccyCode, BigDecimal ccyRate,
			Integer sortOrder, String limitName) {
		super();
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
		this.allocationAmt = allocationAmt;
		this.allocationAmtCV = allocationAmtCV;
		this.ccyCode = ccyCode;
		this.ccyRate = ccyRate;
		this.sortOrder = sortOrder;
		
		int index = cbLimitDetailCodeValueDescr.lastIndexOf(',');
		if(index != -1) {
			this.cbLimitDetailCodeValueDescr = cbLimitDetailCodeValueDescr.substring(0, index).concat(",").concat(limitName);
		}
	}



	public Integer getSortOrder() {
		return sortOrder;
	}


	public void setSortOrder(Integer sortOrder) {
		this.sortOrder = sortOrder;
	}
	
	public Long getCbLimitDetailSysSeq() {
		return cbLimitDetailSysSeq;
	}

	public void setCbLimitDetailSysSeq(Long cbLimitDetailSysSeq) {
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
	}

	public String getCbLimitDetailCodeValueDescr() {
		return cbLimitDetailCodeValueDescr;
	}

	public void setCbLimitDetailCodeValueDescr(String cbLimitDetailCodeValueDescr) {
		this.cbLimitDetailCodeValueDescr = cbLimitDetailCodeValueDescr;
	}

	public BigDecimal getAllocationAmt() {
		return allocationAmt;
	}

	public void setAllocationAmt(BigDecimal allocationAmt) {
		this.allocationAmt = allocationAmt;
	}

	public BigDecimal getAllocationAmtCV() {
		return allocationAmtCV;
	}

	public void setAllocationAmtCV(BigDecimal allocationAmtCV) {
		this.allocationAmtCV = allocationAmtCV;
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
