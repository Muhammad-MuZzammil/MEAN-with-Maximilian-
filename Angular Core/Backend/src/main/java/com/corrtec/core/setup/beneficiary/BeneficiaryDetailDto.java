/**
 * 
 */
package com.corrtec.core.setup.beneficiary;

import java.io.Serializable;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
* This is the Dto for the Detail screen of the business entity 'Beneficiary' 
* <br> It contains data attributes which are required on the UI Grid screen.
* @author Asad Sheikh
* @see com.corrtec.core.setup.beneficiary.BeneficiaryModel
*/

@SuppressWarnings("serial")
public class BeneficiaryDetailDto implements Serializable {

	private Long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{beneficiary.bnfCode.pattern}")
	@Size( max=16, message="{beneficiary.bnfCode.size}")
	@NotBlank(message="{beneficiary.bnfCode.notBlank}")
	private String beneCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{beneficiary.bnfName.pattern}")
	@Size( max=70, message="{beneficiary.bnfName.size}")
	@NotBlank(message="{beneficiary.bnfName.notBlank}")
	private String beneName;

	private int beneType;

	@Size(max=35, message="{beneficiary.bnfAddr1.size}")
	private String addr1;

	@Size(max=35, message="{beneficiary.bnfAddr2.size}")
	private String addr2;

	@Size(max=1000, message="{beneficiary.bnfComments.size}")
	private String comments;

	private int status;

	private String statusDescr;

	@Size(max=30, message="{beneficiary.bnfEmail.size}")
	private String email;

	@Size(max=16, message="{beneficiary.bnfFax.size}")
	private String fax;

	@Size(max=15, message="{beneficiary.bnfPhone1.size}")
	private String phone1;

	@Size(max=15, message="{beneficiary.bnfPhone2.size}")
	private String phone2;

	@Size(max=11, message="{beneficiary.bnfSwiftCode.size}")
	private String swiftCode;
	
	// newly added
	private String interfaceCode;
	
	// newly added
	private String addr3;
	
	// newly added
	private String hoCtryName;
	
	// newly added
	private Long hoCtrySysSeq;
	
	// newly added
	private Long cuSysSeq;
	
	// newly added
	private String cuCode;
	
	// newly added
	private String cuName;

	@Size(max=16, message="{beneficiary.bnfTelex.size}")
	private String telex;

	private int versionNo;

	@Size(max=16, message="{beneficiary.bnfZipCode.size}")
	private String zipCode;
	
	// Lookup showing fields
	private Long ctrySysSeq;
	private String ctryCode;
	private String ctryName;

	private Long siteSysSeq;	
	private String siteCode;
	private String siteName;

	private Long ucrSysSeq;
	private String ucrCode;
	private String ucrName;
	
	private Long cpSysSeq;
	private String cpCode;
	private String cpName;
	private String cpProvince;
	
	public BeneficiaryDetailDto() {
		
	}
	
	public String getInterfaceCode() {
	    return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
	    this.interfaceCode = interfaceCode;
	}
	
	public Long getCuSysSeq() {
	    return cuSysSeq;
	}

	public void setCuSysSeq(Long cuSysSeq) {
	    this.cuSysSeq = cuSysSeq;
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

	public String getAddr3() {
	    return addr3;
	}

	public void setAddr3(String addr3) {
	    this.addr3 = addr3;
	}
	
	public String getCpProvince() {
	    return cpProvince;
	}

	public void setCpProvince(String cpProvince) {
	    this.cpProvince = cpProvince;
	}

	public Long getHoCtrySysSeq() {
	    return hoCtrySysSeq;
	}

	public void setHoCtrySysSeq(Long hoCtrySysSeq) {
	    this.hoCtrySysSeq = hoCtrySysSeq;
	}

	public String getHoCtryName() {
	    return hoCtryName;
	}

	public void setHoCtryName(String hoCtryName) {
	    this.hoCtryName = hoCtryName;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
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

	public int getBeneType() {
		return beneType;
	}

	public void setBeneType(int beneType) {
		this.beneType = beneType;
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
