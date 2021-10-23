package com.corrtec.core.setup.riskfeetype;

/**
 * This is the Dto for the Grid Screen of the business entity 'Risk Fee Type'. 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Afreen Ekram
 * @see com.corrtec.core.setup.riskfeetype.RiskFeeTypeModel
 */

public class RiskFeeTypeGridDto {

	private long sysSeq;

	private String riskFeeTypeCode;

	private String riskFeeTypeName;

	private String statusDescr;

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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public RiskFeeTypeGridDto() {

	}

	public RiskFeeTypeGridDto(long sysSeq, String riskFeeTypeCode, String riskFeeTypeName, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.riskFeeTypeCode = riskFeeTypeCode;
		this.riskFeeTypeName = riskFeeTypeName;
		this.statusDescr = statusDescr;

	}

}
