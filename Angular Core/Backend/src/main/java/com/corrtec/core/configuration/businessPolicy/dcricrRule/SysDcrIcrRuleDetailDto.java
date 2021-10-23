package com.corrtec.core.configuration.businessPolicy.dcricrRule;

public class SysDcrIcrRuleDetailDto {
	
	private long sysSeq;
	private long ruleType;
	private Long systemSysSeq;
	private String systemName;
	private long DCR;
	private long ICR;
	private long ICR2;
	private long CORPDCR;
	private long CORPICR;
	private long CORPICR2;
	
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
	public long getDCR() {
		return DCR;
	}
	public void setDCR(long dCR) {
		DCR = dCR;
	}
	public long getICR() {
		return ICR;
	}
	public void setICR(long iCR) {
		ICR = iCR;
	}
	public long getICR2() {
		return ICR2;
	}
	public void setICR2(long iCR2) {
		ICR2 = iCR2;
	}
	public long getCORPDCR() {
		return CORPDCR;
	}
	public void setCORPDCR(long cORPDCR) {
		CORPDCR = cORPDCR;
	}
	public long getCORPICR() {
		return CORPICR;
	}
	public void setCORPICR(long cORPICR) {
		CORPICR = cORPICR;
	}
	public long getCORPICR2() {
		return CORPICR2;
	}
	public void setCORPICR2(long cORPICR2) {
		CORPICR2 = cORPICR2;
	}

}
