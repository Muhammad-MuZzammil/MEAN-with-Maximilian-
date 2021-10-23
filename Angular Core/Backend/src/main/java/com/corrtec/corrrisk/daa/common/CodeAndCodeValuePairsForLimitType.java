package com.corrtec.corrrisk.daa.common;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Syed Ghulam Dastagir
 */

public class CodeAndCodeValuePairsForLimitType extends ArrayList<CodeAndCodeValuePair> {

	private CodeAndCodeValuePair codeAndCodeValuePairWithoutTenor;
	private CodeAndCodeValuePair codeAndCodeValuePairWithTenor;

	public CodeAndCodeValuePair getCodeAndCodeValuePairWithoutTenor() {
		return codeAndCodeValuePairWithoutTenor;
	}

	public void setCodeAndCodeValuePairWithoutTenor(CodeAndCodeValuePair codeAndCodeValuePairWithoutTenor) {
		this.codeAndCodeValuePairWithoutTenor = codeAndCodeValuePairWithoutTenor;
	}

	public CodeAndCodeValuePair getCodeAndCodeValuePairWithTenor() {
		return codeAndCodeValuePairWithTenor;
	}

	public void setCodeAndCodeValuePairWithTenor(CodeAndCodeValuePair codeAndCodeValuePairWithTenor) {
		this.codeAndCodeValuePairWithTenor = codeAndCodeValuePairWithTenor;
	}

}

class CodeAndCodeValuePair {
	private String code;
	private String codeValue;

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

}
