package com.corrtec.core.security.site;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Version;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.policy.PolicyModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * This is the Dto for the Detail Screen of the security entity 'Booking Branch / Site' <br>
 * It contains data attributes which are required on the UI Detail screen.
 * 
 * @author Natesh Kumar
 * @see com.corrtec.core.security.site.SiteModel
 */
public class SiteDetailDto {
	
	private long sysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{site.siteCode.pattern}")
	@Size(max=16, message="{site.siteCode.size}")
	@NotBlank(message="{site.siteCode.notBlank}")
	private String siteCode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.siteName.pattern}")
	@Size( max=35, message="{site.siteName.size}")
	//@NotBlank(message="{site.siteName.notBlank}")
	private String siteName;

	private Long ctrySysSeq;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.ctryCode.pattern}")
//	@Size(max=2, message="{site.ctryCode.size}")
	@NotBlank(message="{site.ctryCode.notBlank}")
	private String ctryCode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.ctryName.pattern}")
//	@Size(max=50, message="{site.ctryName.size}")
	private String ctryName;
	
	private Long leSysSeq;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.leCode.pattern}")
//	@Size(, max=16, message="{site.leCode.size}")
	@NotBlank(message="{site.leCode.notBlank}")
	private String leCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.leName.pattern}")
//	@Size(max=35, message="{site.leName.size}")
	private String leName;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.cuCode.pattern}")
//	@Size(max=16, message="{site.cuCode.size}")
	private String cuCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.cuName.pattern}")
//	@Size(max=50, message="{site.cuName.size}")
	private String cuName;
	
	private Long cpSysSeq;
	
//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.cpCode.pattern}")
//	@Size( max=3, message="{site.cpCode.size}")
	private String cpCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.cpName.pattern}")
	private String cpName;
	
	private Long policySysSeq;

//	@Pattern(regexp="[A-Za-z0-9]", message="{site.policyName.pattern}")
///	@Size(, max=35, message="{site.policyName.size}")
	@NotBlank(message="{site.policyName.notBlank}")
	private String policyName;
	
	private Long siteType;
	
	private String statusDescr;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.address.pattern}")

	@Size( max=150, message="{site.address.size}")
//	@NotBlank(message="{site.address.notBlank}")
	private String address;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.postalCode.pattern}")
//	@Size(max=32, message="{site.postalCode.size}")
	private String postalCode;

	//@Pattern(regexp="^[\\+*\\s*(\\d{2})*\\s*\\-*\\s*\\d{3}\\s*\\-*\\s*\\d{7}]*$", message="{site.phone1.pattern}")
//	@Size(min=1, max=15, message="{site.phone1.size}")
//	@NotBlank(message="{site.phone1.notBlank}")
	private String phone1;

	//@Pattern(regexp="^[\\+*\\s*(\\d{2})*\\s*\\-*\\s*\\d{3}\\s*\\-*\\s*\\d{7}]*$", message="{site.phone2.pattern}")
////	@Size(min=1, max=15, message="{site.phone2.size}")
//	@NotBlank(message="{site.phone2.notBlank}")
	private String phone2;

//	@Pattern(regexp="^(\\+?\\d{1,}(\\s?|\\-?)\\d*(\\s?|\\-?)\\(?\\d{2,}\\)?(\\s?|\\-?)\\d{3,}\\s?\\d{3,})$", message="{site.fax.pattern}")
//	@Size(min=1, max=16, message="{site.fax.size}")
//	@NotBlank(message="{site.fax.notBlank}")
	private String fax;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.swiftCode.pattern}")
//	@Size(min=1, max=32, message="{site.swiftCode.size}")
//	@NotBlank(message="{site.swiftCode.notBlank}")
	private String swiftCode;
	
	private String chips;

	//@Pattern(regexp="^\\d{5,16}$", message="{site.telex.pattern}")
//	@Size(min=1, max=15, message="{site.telex.size}")
//	@NotBlank(message="{site.telex.notBlank}")
	private String telex;

	@Email(message="{site.email.email}")
//	@Size(min=1, max=50, message="{site.email.size}")
//	@NotBlank(message="{site.email.notBlank}")
	private String email;
	
	private Date bizDate;
		
	private Integer logo;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.cntc_prsn.pattern}")
//	@Size(min=1, max=70, message="{site.cntc_prsn.size}")
	//@NotBlank(message="{site.cntc_prsn.notBlank}")
	private String cntc_prsn;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.gid.pattern}")
//	@Size(max=24, message="{site.gid.size}")
	private String gid;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.interfaceCode.pattern}")
	//@Size(min=1, max=32, message="{site.interfaceCode.size}")
	//@NotBlank(message="{site.interfaceCode.notBlank}")
	private String interfaceCode;

//	@Pattern(regexp="^\\d*$", message="{site.isGen.pattern}")	
	//@Range(min=0, max=1, message="{site.isGen.zeroOrOne}")
//	@NotNull(message="{site.isGen.notNull}")
	private Integer isGen;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{site.loginSiteId.pattern}")
	//@Size(min=1, max=50, message="{site.loginSiteId.size}")
	@NotBlank(message="{site.loginSiteId.notBlank}")
	private String loginSiteId;

	private Long transCnt;

	private Integer siteActAsN;

//	@Pattern(regexp="^\\d*$", message="{site.isUsageofLimit.pattern}")	
	//@Range(min=0, max=1, message="{site.isUsageofLimit.zeroOrOne}")
//	@NotNull(message="{site.isUsageofLimit.notNull}")	
	private Integer isUsageofLimit;

//	@Pattern(regexp="^\\d*$", message="{site.bnsSubsid.pattern}")	
	//@Range(min=0, max=1, message="{site.bnsSubsid.zeroOrOne}")
//	@NotNull(message="{site.bnsSubsid.notNull}")	
	private Integer bnsSubsid;

	//@NotNull(message="{site.status.notNull}")
	private Integer status;

	private Integer versionNo;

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

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public String getCuCode() {
		return cuCode;
	}

	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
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

	public Long getSiteType() {
		return siteType;
	}

	public void setSiteType(Long siteType) {
		this.siteType = siteType;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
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

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getSwiftCode() {
		return swiftCode;
	}

	public void setSwiftCode(String swiftCode) {
		this.swiftCode = swiftCode;
	}

	public String getChips() {
		return chips;
	}

	public void setChips(String chips) {
		this.chips = chips;
	}

	public String getTelex() {
		return telex;
	}

	public void setTelex(String telex) {
		this.telex = telex;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getBizDate() {
		return bizDate;
	}

	public void setBizDate(Date bizDate) {
		this.bizDate = bizDate;
	}

	public Integer getLogo() {
		return logo;
	}

	public void setLogo(Integer logo) {
		this.logo = logo;
	}

	public String getCntc_prsn() {
		return cntc_prsn;
	}

	public void setCntc_prsn(String cntc_prsn) {
		this.cntc_prsn = cntc_prsn;
	}

	public String getGid() {
		return gid;
	}

	public void setGid(String gid) {
		this.gid = gid;
	}

	public String getInterfaceCode() {
		return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
		this.interfaceCode = interfaceCode;
	}

	public Integer getIsGen() {
		return isGen;
	}

	public void setIsGen(Integer isGen) {
		this.isGen = isGen;
	}

	public String getLoginSiteId() {
		return loginSiteId;
	}

	public void setLoginSiteId(String loginSiteId) {
		this.loginSiteId = loginSiteId;
	}

	public Long getTransCnt() {
		return transCnt;
	}

	public void setTransCnt(Long transCnt) {
		this.transCnt = transCnt;
	}



	public Integer getSiteActAsN() {
		return siteActAsN;
	}

	public void setSiteActAsN(Integer siteActAsN) {
		this.siteActAsN = siteActAsN;
	}

	public Integer getIsUsageofLimit() {
		return isUsageofLimit;
	}

	public void setIsUsageofLimit(Integer isUsageofLimit) {
		this.isUsageofLimit = isUsageofLimit;
	}

	public Integer getBnsSubsid() {
		return bnsSubsid;
	}

	public void setBnsSubsid(Integer bnsSubsid) {
		this.bnsSubsid = bnsSubsid;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(Integer versionNo) {
		this.versionNo = versionNo;
	}
	
	
	
}
