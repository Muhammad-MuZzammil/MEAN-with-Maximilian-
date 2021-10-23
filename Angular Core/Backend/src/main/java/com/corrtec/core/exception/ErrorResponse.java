package com.corrtec.core.exception;

public class ErrorResponse {
	
	private int reasonCode;
	private String errMessage;
	private boolean isOKforFE;
	
	public int getReasonCode() {
		return reasonCode;
	}
	public void setReasonCode(int reasonCode) {
		this.reasonCode = reasonCode;
	}
	public String getErrMessage() {
		return errMessage;
	}
	public void setErrMessage(String errMessage) {
		this.errMessage = errMessage;
	}
	public boolean isOKforFE() {
		return isOKforFE;
	}
	public void setOKforFE(boolean isOKforFE) {
		this.isOKforFE = isOKforFE;
	}
	
	
	

}
