package com.corrtec.core.security.site;

import com.corrtec.core.setup.country.CountryModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the Dto for the Grid Screen of the security entity 'Booking Branch / Site' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Natesh Kumar
 * @see com.corrtec.core.security.site.SiteModel
 */
public class SiteGridDto {

	private long sysSeq;

	private String siteCode;

	private String siteName;

	private String statusDescr;
	
	public SiteGridDto() {}

	public SiteGridDto(long sysSeq, String siteCode, String siteName, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.siteCode = siteCode;
		this.siteName = siteName;
		this.statusDescr = statusDescr;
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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((siteCode == null) ? 0 : siteCode.hashCode());
		result = prime * result + ((siteName == null) ? 0 : siteName.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SiteGridDto other = (SiteGridDto) obj;
		if (siteCode == null) {
			if (other.siteCode != null)
				return false;
		} else if (!siteCode.equals(other.siteCode))
			return false;
		if (siteName == null) {
			if (other.siteName != null)
				return false;
		} else if (!siteName.equals(other.siteName))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "SiteGridDto [sysSeq=" + sysSeq + ", siteCode=" + siteCode + ", siteName=" + siteName + ", statusDescr="
				+ statusDescr + "]";
	}




}