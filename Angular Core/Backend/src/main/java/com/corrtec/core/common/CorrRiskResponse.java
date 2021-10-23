package com.corrtec.core.common;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;

public class CorrRiskResponse extends HashMap<String, Object> {

	private Long sysSeq;
	private Object corrdata;
	private List<Object> corrdataList;
	private HttpStatus statusCode;
	private String msg;
	private boolean isErr;

	public CorrRiskResponse() {
	}

	public CorrRiskResponse(Long pSysSeq, HttpStatus pStatusCode) {

		sysSeq = pSysSeq;
		corrdata = null;
		statusCode = pStatusCode;
		msg = "";
		isErr = false;

		this.put("sysSeq", sysSeq);
		this.put("corrdata", corrdata);
		this.put("statusCode", statusCode);
		this.put("msg", msg);
		this.put("isErr", isErr);

	}

	public CorrRiskResponse(Object pData, HttpStatus pStatusCode) {

		corrdata = pData;
		statusCode = pStatusCode;
		msg = "";
		isErr = false;

		this.put("corrdata", corrdata);
		this.put("statusCode", statusCode);
		this.put("msg", msg);
		this.put("isErr", isErr);

	}

	// SHD to be removed
// public CorrRiskResponse(Object> pData, HttpStatus pStatusCode) {
//        
//    	//corrdataList = pData;
//    	statusCode = pStatusCode;
//    	msg = "";
//    	isErr = false;
//    	    	
//    	//java.util.HashMap.putAll("corrdataList",corrdataList);
//        this.put("statusCode",statusCode);
//        this.put("msg",msg);
//        this.put("isErr",isErr);
//    
//    }
//    

	public CorrRiskResponse(Object pData, HttpStatus pStatusCode, String pMsg) {

		corrdata = pData;
		statusCode = pStatusCode;
		msg = pMsg;
		isErr = false;

		this.put("data", corrdata);
		this.put("statusCode", statusCode);
		this.put("msg", msg);
		this.put("isErr", isErr);

	}

	public CorrRiskResponse(Object pData, HttpStatus pStatusCode, String pMsg, boolean pIsErr) {

		corrdata = pData;
		statusCode = pStatusCode;
		msg = pMsg;
		isErr = pIsErr;

		this.put("data", corrdata);
		this.put("statusCode", statusCode);
		this.put("msg", msg);
		this.put("isErr", isErr);

	}

	public CorrRiskResponse(Long pSysSeq, HttpStatus pStatusCode, String pMsg, boolean pIsErr) {

		sysSeq = pSysSeq;
		corrdata = null;
		statusCode = pStatusCode;
		msg = pMsg;
		isErr = pIsErr;

		this.put("sysSeq", sysSeq);
		this.put("corrdata", corrdata);
		this.put("statusCode", statusCode);
		this.put("msg", msg);
		this.put("isErr", isErr);

	}

	public Object getData() {
		return corrdata;
	}

	public List<Object> getDataList() {
		return corrdataList;
	}

	public HttpStatus getStatusCode() {
		return statusCode;
	}

	public String getMsg() {
		return msg;
	}

	public boolean isErr() {
		return isErr;
	}

}
