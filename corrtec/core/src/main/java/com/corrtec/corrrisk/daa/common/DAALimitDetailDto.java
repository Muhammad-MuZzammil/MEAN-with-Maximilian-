package com.corrtec.corrrisk.daa.common;

/**
 * @author Syed Ghulam Dastagir
 */

public class DAALimitDetailDto {

	private long limitDetailSysSeq;
	private long parentLimitDetailSysSeq;
	private String code;
	private String codeValue;
	private String codeValueSysSeq;
	private String limitKey;

	public long getLimitDetailSysSeq() {
		return limitDetailSysSeq;
	}

	public void setLimitDetailSysSeq(long limitDetailSysSeq) {
		this.limitDetailSysSeq = limitDetailSysSeq;
	}


	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCodeValue() {
		return codeValue;
	}

	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}

	public String getLimitKey() {
		return limitKey;
	}

	public void setLimitKey(String limitKey) {
		this.limitKey = limitKey;
	}

	public long getParentLimitDetailSysSeq() {
		return parentLimitDetailSysSeq;
	}

	public void setParentLimitDetailSysSeq(long parentLimitDetailSysSeq) {
		this.parentLimitDetailSysSeq = parentLimitDetailSysSeq;
	}

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}

}
