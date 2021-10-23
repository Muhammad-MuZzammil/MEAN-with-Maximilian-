package com.corrtec.core.configuration.businessPolicy.limitCategory;

public class SysLimitCategoryDetailDto {

private long sysSeq;
	
	private String lmtCategoryCode;
	
	private String lmtCategoryName;
	
	private Long systemSysSeq;
	
	private String systemName;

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

	public String getSystemName() {
		return systemName;
	}

	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}
	

	
	
}
