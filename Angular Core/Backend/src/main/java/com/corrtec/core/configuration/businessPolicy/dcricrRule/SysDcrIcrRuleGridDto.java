package com.corrtec.core.configuration.businessPolicy.dcricrRule;

public class SysDcrIcrRuleGridDto {
	
	private long sysSeq;
	
	private long ruleType;
	
	private Long systemSysSeq;

	private String systemName;
	
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public long getRuleType() {
		return ruleType;
	}
	public void setRuleType(long ruleType) {
		this.ruleType = ruleType;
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
