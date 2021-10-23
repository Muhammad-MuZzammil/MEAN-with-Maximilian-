package com.corrtec.core.setup.cityplace;

/**
 * This is the Dto for the Lookup Screen of the business entity 'City Place' <br>
 * It contains data attributes which are required on the UI lookup screen.
 * 
 * @author Syed Maqsood Hafeez
 * @see com.corrtec.core.setup.cityplace.CityPlaceModel
 */
public class CityPlaceLookupDto {

	private long sysSeq;
	private String cpCode;
	private String cpName;
	private Long status;
	private String statusDescr;
	private String ctryCode;
	private String ctryName;
	private long ctrySysSeq ; 
	private String province;
	
	
	public CityPlaceLookupDto() {

	}


	public CityPlaceLookupDto(long sysSeq, String cpCode, String cpName, Long status, String statusDescr,
			String ctryCode, String ctryName, long ctrySysSeq, String province) {
		super();
		this.sysSeq = sysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.ctryCode = ctryCode;
		this.ctryName = ctryName;
		this.ctrySysSeq = ctrySysSeq;
		this.province = province;
	}
	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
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

	public long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	@Override
	public String toString() {
		return "CityPlaceLookupDto [sysSeq=" + sysSeq + ", cpCode=" + cpCode + ", cpName=" + cpName + ", status="
				+ status + ", statusDescr=" + statusDescr + ", ctryCode=" + ctryCode + ", ctryName=" + ctryName
				+ ", ctrySysSeq=" + ctrySysSeq + "]";
	}


	
}
