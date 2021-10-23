package com.corrtec.core.setup.product;



public class ProductApplFeeDto {
	
	private long sysSeq;
	
	private long recSysSeq;
	
	private long riskFeeTypeSysSeq;
	
	private String riskFeeTypeCode;
	
	private String riskFeeTypeName;
	
	private Integer isMandatory;
	
	private Integer isInterestFee;

	
	
	
	
	public long getRecSysSeq() {
		return recSysSeq;
	}

	public void setRecSysSeq(long recSysSeq) {
		this.recSysSeq = recSysSeq;
	}

	public long getRiskFeeTypeSysSeq() {
		return riskFeeTypeSysSeq;
	}

	public void setRiskFeeTypeSysSeq(long riskFeeTypeSysSeq) {
		this.riskFeeTypeSysSeq = riskFeeTypeSysSeq;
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

	public Integer getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(Integer isMandatory) {
		this.isMandatory = isMandatory;
	}

	
	public Integer getIsInterestFee() {
		return isInterestFee;
	}

	public void setIsInterestFee(Integer isInterestFee) {
		this.isInterestFee = isInterestFee;
	}

	public ProductApplFeeDto() {
		super();
	}

	public ProductApplFeeDto(long sysSeq, long recSysSeq, long riskFeeTypeSysSeq, String riskFeeTypeCode,
			String riskFeeTypeName, Integer isMandatory, Integer isInterestFee) {
		super();
		this.sysSeq = sysSeq;
		this.recSysSeq = recSysSeq;
		this.riskFeeTypeSysSeq = riskFeeTypeSysSeq;
		this.riskFeeTypeCode = riskFeeTypeCode;
		this.riskFeeTypeName = riskFeeTypeName;
		this.isMandatory = isMandatory;
		this.isInterestFee = isInterestFee;
	}

	
	

	
	

}
