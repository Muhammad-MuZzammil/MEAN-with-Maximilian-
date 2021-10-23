/**
 * 
 */

package com.corrtec.core.exception;

public class ApiSubError {
	private Object errorCode;

	public ApiSubError(Object errorCode) {
		this.errorCode = errorCode;
	}
	
	public ApiSubError() {}

	public Object getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(Object errorCode) {
		this.errorCode = errorCode;
	}

}
