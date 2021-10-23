package com.corrtec.core.configuration.businessPolicy.dealtype;
/**
 * @author Natesh Kumar
 *
 */

public class SysDealtypeDetailDto {

	
	private long sysSeq;
	
	private String dealTypeCode;
	
	private String dealTypeName;
	
	private String systemName;
	
	private Long systemSysSeq;
	
	
	
	
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getDealTypeCode() {
		return dealTypeCode;
	}
	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
	}
	public String getDealTypeName() {
		return dealTypeName;
	}
	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}
	public String getSystemName() {
		return systemName;
	}
	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}
	public Long getSystemSysSeq() {
		return systemSysSeq;
	}
	public void setSystemSysSeq(Long systemSysSeq) {
		this.systemSysSeq = systemSysSeq;
	}
	
	
	
	

}
