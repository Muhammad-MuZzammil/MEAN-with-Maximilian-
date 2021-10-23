package com.corrtec.core.setup.collateral;

import java.math.BigDecimal;

public class CollateralLookupDto {

	private long sysSeq;
	private String colCode;
	private String colName;
	private Long status;
	private String statusDescr;
	private int colReduceFromTransAmount;
	public CollateralLookupDto(long sysSeq, String colCode, String colName
			, Long status, String statusDescr,int colReduceFromTransAmount) {
		super();
		this.sysSeq = sysSeq;
		this.colCode = colCode;
		this.colName = colName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.colReduceFromTransAmount = colReduceFromTransAmount;
	}
	
	public int getColReduceFromTransAmount() {
		return colReduceFromTransAmount;
	}

	public void setColReduceFromTransAmount(int colReduceFromTransAmount) {
		this.colReduceFromTransAmount = colReduceFromTransAmount;
	}

	public CollateralLookupDto() {}
	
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
	

	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getColCode() {
		return colCode;
	}
	public void setColCode(String colCode) {
		this.colCode = colCode;
	}
	public String getColName() {
		return colName;
	}
	public void setColName(String colName) {
		this.colName = colName;
	}
}
