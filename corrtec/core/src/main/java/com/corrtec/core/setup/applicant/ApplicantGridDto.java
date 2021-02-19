/**
 * 
 */
package com.corrtec.core.setup.applicant;

import java.io.Serializable;


/**
 * This is the Dto for the Grid screen of the business entity 'Applicant' 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Asad Sheikh
 * @see com.corrtec.core.setup.applicant.ApplicantModel
 */

@SuppressWarnings("serial")
public class ApplicantGridDto implements Serializable{

	private long sysSeq;

	private String appCode;

	private String appName;

	private String statusDescr;
	
	private String siteName;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	

	public String getSiteName() {
	    return siteName;
	}

	public void setSiteName(String siteName) {
	    this.siteName = siteName;
	}

	public String getAppCode() {
		return appCode;
	}

	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public ApplicantGridDto() {}

	public ApplicantGridDto(long sysSeq, String appCode, String appName, String statusDescr, String siteName) {
	    super();
	    this.sysSeq = sysSeq;
	    this.appCode = appCode;
	    this.appName = appName;
	    this.statusDescr = statusDescr;
	    this.siteName = siteName;
	}
	
	

	@Override
	public String toString() {
	    return "ApplicantGridDto [sysSeq=" + sysSeq + ", appCode=" + appCode + ", appName=" + appName
		    + ", statusDescr=" + statusDescr + ", siteName=" + siteName + "]";
	}
	
	

	
	
	
	
	
	
}
