/**
 * 
 */
package com.corrtec.core.setup.applicant;

import java.io.Serializable;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * This is the Dto for the Detail screen of the business entity 'Applicant' 
 * <br> It contains data attributes which are required on the UI detail screen.
 * @author Asad Sheikh
 * @see com.corrtec.core.setup.applicant.ApplicantModel
 */

@SuppressWarnings("serial")
public class ApplicantDetailDto implements Serializable {

	private Long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{applicant.appCode.pattern}")
	@Size(max=16, message="{applicant.appCode.size}")
	@NotBlank(message="{applicant.appCode.notBlank}")
	private String appCode;

	
	@Size(max=70, message="{applicant.appName.size}")
	@NotBlank(message="{applicant.appName.notBlank}")
	private String appName;

	private int appType;

	@Size(max=35, message="{applicant.appAddr1.size}")
	private String addr1;

	@Size(max=35, message="{applicant.appAddr2.size}")
	private String addr2;
	
	private String addr3;
    
	private String cityCode;

	@Size(max=1000, message="{applicant.appComments.size}")
	private String comments;

	@NotNull(message="{applicant.status.notNull}")
	private int status;

	private String statusDescr;

	@Pattern(regexp="^(\\w+([\\.-]?\\w+)*@\\w+([\\.-]?\\w+)*(\\.\\w{2,3}))*$", message="{applicant.email.pattern}")
	private String email;
	
	 @Size(max=16, message="{applicant.appFax.size}")
	private String fax;

	//@Pattern(regexp="^\\+\\s*92\\s*\\-*\\s*3\\d{2}\\s*\\-*\\s*\\d{7}$", message="{applicant.appPhone1.pattern}")
	private String phone1;

	//@Pattern(regexp="^\\+\\s*92\\s*\\-*\\s*3\\d{2}\\s*\\-*\\s*\\d{7}$", message="{applicant.appPhone2.pattern}")
	private String phone2;
	
	@Size(max=11, message="{applicant.appSwiftCode.size}")
	private String swiftCode;
	
	@Size(max=16, message="{applicant.appTelex.size}")
	private String telex;

	private int versionNo;

	@Size(max=16, message="{applicant.appZipCode.size}")
	private String zipCode;
	
	private String interfaceCode;
	
	// Lookup showing fields
	private Long ctrySysSeq;
	private String ctryCode;
	private String ctryName;

	private Long siteSysSeq;
	private String siteCode;
	private String siteName;
	

	private String cuCode;
	private String cuName;
	
	private Long ucrSysSeq;
	private String ucrCode;
	private String ucrName;
	
	private Long cpSysSeq;
	private String cpCode;
	private String cpName;
	private String cpProvince;
	
	public ApplicantDetailDto() {}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	public String getInterfaceCode() {
	    return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
	    this.interfaceCode = interfaceCode;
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

	public String getCpProvince() {
	    return cpProvince;
	}

	public void setCpProvince(String cpProvince) {
	    this.cpProvince = cpProvince;
	}

	public String getAddr3() {
	    return addr3;
	}

	public void setAddr3(String addr3) {
	    this.addr3 = addr3;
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

	public int getAppType() {
		return appType;
	}

	public void setAppType(int appType) {
		this.appType = appType;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getCityCode() {
		return cityCode;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public Long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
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

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public Long getUcrSysSeq() {
		return ucrSysSeq;
	}

	public void setUcrSysSeq(Long ucrSysSeq) {
		this.ucrSysSeq = ucrSysSeq;
	}

	public String getUcrCode() {
		return ucrCode;
	}

	public void setUcrCode(String ucrCode) {
		this.ucrCode = ucrCode;
	}
    
	public String getUcrName() {
	    return ucrName;
	}

	public void setUcrName(String ucrName) {
	    this.ucrName = ucrName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getPhone1() {
		return phone1;
	}

	public void setPhone1(String phone1) {
		this.phone1 = phone1;
	}

	public String getPhone2() {
		return phone2;
	}

	public void setPhone2(String phone2) {
		this.phone2 = phone2;
	}

	public String getSwiftCode() {
		return swiftCode;
	}

	public void setSwiftCode(String swiftCode) {
		this.swiftCode = swiftCode;
	}

	public String getTelex() {
		return telex;
	}

	public void setTelex(String telex) {
		this.telex = telex;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	

}
