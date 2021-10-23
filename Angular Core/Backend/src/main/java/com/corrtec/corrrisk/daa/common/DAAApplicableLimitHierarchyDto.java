package com.corrtec.corrrisk.daa.common;

/**
 * @author Syed Ghulam Dastagir
 */

public class DAAApplicableLimitHierarchyDto {

	private long limitTypeSysSeq;
	private long enumLimitEntity;
	private long limitHierarchyOrder;
	private String code;
	private String codeValueSysSeq;

	public long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}

	public void setCodeValueSysSeq(String codeValue) {
		this.codeValueSysSeq = codeValue;
	}

	public long getEnumLimitEntity() {
		return enumLimitEntity;
	}

	public void setEnumLimitEntity(long enumLimitEntity) {
		this.enumLimitEntity = enumLimitEntity;
	}

	public long getLimitHierarchyOrder() {
		return limitHierarchyOrder;
	}

	public void setLimitHierarchyOrder(long limitHierarchyOrder) {
		this.limitHierarchyOrder = limitHierarchyOrder;
	}

}
