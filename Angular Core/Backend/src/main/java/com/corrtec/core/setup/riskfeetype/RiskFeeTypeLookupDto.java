package com.corrtec.core.setup.riskfeetype;

public class RiskFeeTypeLookupDto {
	
	private long sysSeq;

	private String riskFeeTypeCode;

	private String riskFeeTypeName;

	private long status;

	private String statusDescr;
	
	private Integer isAllInTypeFee;

	public RiskFeeTypeLookupDto()
	{
		
	}
	
	public RiskFeeTypeLookupDto(long sysSeq, String riskFeeTypeCode, String riskFeeTypeName, long status,
			String statusDescr, Integer isAllInTypeFee) {
		super();
		this.sysSeq = sysSeq;
		this.riskFeeTypeCode = riskFeeTypeCode;
		this.riskFeeTypeName = riskFeeTypeName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.isAllInTypeFee = isAllInTypeFee;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getRiskFeeTypeCode() {
		return riskFeeTypeCode;
	}

	public void setRiskFeeTypeCode(String riskFeeTypeCode) {
		this.riskFeeTypeCode = riskFeeTypeCode;
	}

	public String getRiskFeeTypeName() {
		return riskFeeTypeName;
	}

	public void setRiskFeeTypeName(String riskFeeTypeName) {
		this.riskFeeTypeName = riskFeeTypeName;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public Integer getIsAllInTypeFee() {
		return isAllInTypeFee;
	}

	public void setIsAllInTypeFee(Integer isAllInTypeFee) {
		this.isAllInTypeFee = isAllInTypeFee;
	}

//	private Integer isInterestFee;

}