package com.corrtec.corrrisk.daa.common;

/**
 * @author Syed Ghulam Dastagir
 */


class TenorLimitInfo {
	String tenorLimitCode;
	String tenorLimitCodeValue;
	String parentOfTenorLimitCodeValue;

	public String getTenorLimitCode() {
		return tenorLimitCode;
	}

	public void setTenorLimitCode(String tenorLimitCode) {
		this.tenorLimitCode = tenorLimitCode;
	}

	public String getTenorLimitCodeValue() {
		return tenorLimitCodeValue;
	}

	public void setTenorLimitCodeValue(String tenorLimitCodeValue) {
		this.tenorLimitCodeValue = tenorLimitCodeValue;
	}

	public String getParentOfTenorLimitCodeValue() {
		return parentOfTenorLimitCodeValue;
	}

	public void setParentOfTenorLimitCodeValue(String parentOfTenorLimitCodeValue) {
		this.parentOfTenorLimitCodeValue = parentOfTenorLimitCodeValue;
	}

}
