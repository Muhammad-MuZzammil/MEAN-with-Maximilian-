package com.corrtec.corrrisk.violations.common.dtos;

public class RuleExceptionResultDto {

	private boolean isSkipLimitChecking;
	private boolean isOverrideFlags;
	private byte isReport;

	public RuleExceptionResultDto() {
		super();
	}

	public boolean getIsSkipLimitChecking() {
		return isSkipLimitChecking;
	}

	public void setIsSkipLimitChecking(boolean isSkipLimitChecking) {
		this.isSkipLimitChecking = isSkipLimitChecking;
	}

	public boolean getIsOverrideFlags() {
		return isOverrideFlags;
	}

	public void setIsOverrideFlags(boolean isOverrideFlags) {
		this.isOverrideFlags = isOverrideFlags;
	}

	public byte getIsReport() {
		return isReport;
	}

	public void setIsReport(byte isReport) {
		this.isReport = isReport;
	}

}
