package com.corrtec.core.configuration.businessPolicy.limitHierarchy;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

public class SysLimitHierarchyDetailDto {

	
	private long sysSeq;
	
	private long lmtTypeSysSeq;
	
	
	private String lmtTypeCode;
	
	public String getLmtTypeCode() {
		return lmtTypeCode;
	}

	public void setLmtTypeCode(String lmtTypeCode) {
		this.lmtTypeCode = lmtTypeCode;
	}

	private String lmtTypeName;
		
	private long lmtEntitySysSeq;
	
	private String lmtEntityCode;
	
	private String lmtEntityName;
	
	private Long lmtHierarchySysSeq;
	
	
	
	
	private long lmtHrchyOrder;

	public long getLmtHrchyOrder() {
		return lmtHrchyOrder;
	}

	public void setLmtHrchyOrder(long lmtHrchyOrder) {
		this.lmtHrchyOrder = lmtHrchyOrder;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}

	public long getLmtEntitySysSeq() {
		return lmtEntitySysSeq;
	}

	public void setLmtEntitySysSeq(long lmtEntitySysSeq) {
		this.lmtEntitySysSeq = lmtEntitySysSeq;
	}

	public String getLmtEntityName() {
		return lmtEntityName;
	}

	public void setLmtEntityName(String lmtEntityName) {
		this.lmtEntityName = lmtEntityName;
	}

	public Long getLmtHierarchySysSeq() {
		return lmtHierarchySysSeq;
	}

	public void setLmtHierarchySysSeq(Long lmtHierarchySysSeq) {
		this.lmtHierarchySysSeq = lmtHierarchySysSeq;
	}

	public String getLmtTypeName() {
		return lmtTypeName;
	}

	public void setLmtTypeName(String lmtTypeName) {
		this.lmtTypeName = lmtTypeName;
	}

	
	
	public String getLmtEntityCode() {
		return lmtEntityCode;
	}

	public void setLmtEntityCode(String lmtEntityCode) {
		this.lmtEntityCode = lmtEntityCode;
	}
	
	
	
	
	
	
}
