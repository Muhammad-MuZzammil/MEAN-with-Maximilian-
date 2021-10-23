package com.corrtec.core.setup.sector;

public class SectorLookupDto {

	private long sysSeq;

	private String sectorCode;

	private String sectorName;

	private int status;

	private String statusDescr;

	public SectorLookupDto() {
	}

	public SectorLookupDto(long sysSeq, String sectorCode, String sectorName, int status, String statusDescr) {
		this.sysSeq = sysSeq;
		this.sectorCode = sectorCode;
		this.sectorName = sectorName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

}
