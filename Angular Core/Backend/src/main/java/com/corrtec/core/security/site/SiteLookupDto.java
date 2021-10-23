package com.corrtec.core.security.site;

public class SiteLookupDto {

	
	private long sysSeq;
	
	private String siteCode;
	
	private String siteName;
			
	private Long cpSysSeq;
	
	private String cpCode;
	
	private String cpName;

	private String cuCode;
	
	private String cuName;
	
	private Long policySysSeq;
	
	private Long ctrySysSeq;
	
	private String ctryCode;
	
	private String ctryName;
	
	private String address;

	private Long status;

	private String statusDescr;

	public SiteLookupDto()
	{
		
	}

	
	
	




	public SiteLookupDto(long sysSeq, String siteCode, String siteName, Long cpSysSeq, String cpCode, String cpName,
			String cuCode, String cuName, Long policySysSeq, Long ctrySysSeq, String ctryCode, String ctryName,
			String address, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.siteCode = siteCode;
		this.siteName = siteName;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.policySysSeq = policySysSeq;
		this.ctrySysSeq = ctrySysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.address = address;
		this.status = status;
		this.statusDescr = statusDescr;
	}








	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}








	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}








	public String getCpCode() {
		return cpCode;
	}








	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}








	public String getCpName() {
		return cpName;
	}








	public void setCpName(String cpName) {
		this.cpName = cpName;
	}








	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}








	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}








	public String getCtryCode() {
		return ctryCode;
	}








	public void setCtryCode(String ctryCode) {
		this.ctryCode = ctryCode;
	}








	public String getCtryName() {
		return ctryName;
	}








	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}








	public String getAddress() {
		return address;
	}








	public void setAddress(String address) {
		this.address = address;
	}








	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
}