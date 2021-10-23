package com.corrtec.core.configuration.businessPolicy.limitCategory;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

public class SysLimitCategoryGridDto {
	
	
	
	private long sysSeq;
	
	private String lmtCategoryCode;
	
	private String lmtCategoryName;
	
	private Long systemSysSeq;
	

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getLmtCategoryCode() {
		return lmtCategoryCode;
	}

	public void setLmtCategoryCode(String lmtCategoryCode) {
		this.lmtCategoryCode = lmtCategoryCode;
	}

	public String getLmtCategoryName() {
		return lmtCategoryName;
	}

	public void setLmtCategoryName(String lmtCategoryName) {
		this.lmtCategoryName = lmtCategoryName;
	}

	public Long getSystemSysSeq() {
		return systemSysSeq;
	}

	public void setSystemSysSeq(Long systemSysSeq) {
		this.systemSysSeq = systemSysSeq;
	}

	
	

}
