package com.corrtec.core.setup.country;

/**
 * This is the Dto for the Grid Screen of the business entity 'Country' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.setup.country.CountryModel
 */
public class CountryLookupDto {

	private long sysSeq;

	private String ctryCode;

	private String ctryName;

	private Long status;
	private String statusDescr;

	private String ctryRiskType;
	
	public CountryLookupDto() {

	}



	public CountryLookupDto(long sysSeq, String ctryCode, String ctryName, Long status, String statusDescr,
			String ctryRiskType) {
		super();
		this.sysSeq = sysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.ctryRiskType = ctryRiskType;
	}



	public String getCtryRiskType() {
		return ctryRiskType;
	}



	public void setCtryRiskType(String ctryRiskType) {
		this.ctryRiskType = ctryRiskType;
	}



	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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
