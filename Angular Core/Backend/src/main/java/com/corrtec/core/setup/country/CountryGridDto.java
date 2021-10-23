package com.corrtec.core.setup.country;

/**
 * This is the Dto for the Grid Screen of the business entity 'Country' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Syed Ghulam Dastagir
 * @see com.corrtec.core.setup.country.CountryModel
 */
public class CountryGridDto {

	private long sysSeq;

	private String ctryCode;

	private String ctryName;

	private String statusDescr;

	public CountryGridDto() {

	}

	public CountryGridDto(long ctrySysSeq, String ctryCode, String ctryName, String statusDescr) {
		super();
		this.sysSeq = ctrySysSeq;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long ctrySysSeq) {
		this.sysSeq = ctrySysSeq;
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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

}
