package com.corrtec.core.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@SuppressWarnings("serial")
@ResponseStatus(value=HttpStatus.NOT_FOUND, reason="Object Not Found") //404
public class CorrCustomException extends RuntimeException {
	
	private String code;
	private Object[] args;
	private Throwable underlyingExceptionIfAny;
	private Object errorCode;
	
	public CorrCustomException(String code, Object[] args) {
	    super();
		this.code =code;
		this.args = args;
	}
	
	public CorrCustomException(String code, Object[] args, Object errorCode) {
	    super();
		this.code =code;
		this.args = args;
		this.setErrorCode(errorCode);
	}
	
	public CorrCustomException(String code, Object[] args, Throwable cause) {
	    
		super(cause);
		this.code =code;
		this.args = args;
		this.underlyingExceptionIfAny = cause;
	}
	
	public String getCode() {
		return code;
	}
	
	public void setCode(String code) {
		this.code = code;
	}
		
    
	public Object[] getArgs() {
		return args;
	}
	
	
	public void setArgs(Object[] args) {
		this.args = args;
	}

	public Throwable getUnderlyingExceptionIfAny() {
		return underlyingExceptionIfAny;
	}

	public void setUnderlyingExceptionIfAny(Throwable underlyingExceptionIfAny) {
		this.underlyingExceptionIfAny = underlyingExceptionIfAny;
	}

	public Object getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(Object errorCode) {
		this.errorCode = errorCode;
	}
	

}