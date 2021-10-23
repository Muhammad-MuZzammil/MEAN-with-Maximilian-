/**
 * 
 */

package com.corrtec.core.setup.beneficiary;

import java.io.Serializable;

/**
* This is the Dto for the Grid screen of the business entity 'Beneficiary' 
* <br> It contains data attributes which are required on the UI Grid screen.
* @author Asad Sheikh
* @see com.corrtec.core.setup.beneficiary.BeneficiaryModel
*/

@SuppressWarnings("serial")
public class BeneficiaryGridDto implements Serializable{

	private Long sysSeq;

	private String beneCode;

	private String beneName;

	private String statusDescr;
	
	private String siteName;
	
	private String ctryName;

	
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

	public String getCtryName() {
	    return ctryName;
	}

	public void setCtryName(String ctryName) {
	    this.ctryName = ctryName;
	}

	public String getBeneCode() {
		return beneCode;
	}

	public void setBeneCode(String beneCode) {
		this.beneCode = beneCode;
	}

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public BeneficiaryGridDto() {}

	public BeneficiaryGridDto(Long sysSeq, String beneCode, String beneName, String statusDescr, String siteName,
		String ctryName) {
	    super();
	    this.sysSeq = sysSeq;
	    this.beneCode = beneCode;
	    this.beneName = beneName;
	    this.statusDescr = statusDescr;
	    this.siteName = siteName;
	    this.ctryName = ctryName;
	}
	
	
	
}
