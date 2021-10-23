package com.corrtec.core.setup.region;

public class RegionLookupDto {

	private long sysSeq;

	private String regionCode;

	private String regionName;
	
	private Long status;
	
	private String statusDescr;
	
	public RegionLookupDto()
	{
		
	}
	public RegionLookupDto(long sysSeq, String regionCode, String regionName, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.regionCode = regionCode;
		this.regionName = regionName;
		this.status = status;
		this.statusDescr = statusDescr;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getRegionCode() {
		return regionCode;
	}
	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}
	public String getRegionName() {
		return regionName;
	}
	public void setRegionName(String regionName) {
		this.regionName = regionName;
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
