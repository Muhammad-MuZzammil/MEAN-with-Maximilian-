package com.corrtec.core.setup.country;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.ucr.UCRModel;

/**
 * This is the Dto for the Detail screen of the business entity 'Country' 
 * <br> It contains data attributes which are required on the UI detail screen.
 * @author Asad Sheikh
 * @see com.corrtec.core.setup.country.CountryModel
 */
public class CountryDetailDto {

	private long sysSeq;

//	@Pattern(regexp="^[A-Za-z]*$", message="{country.ctryCode.pattern}")
	@Size(min=2, max=2, message="{country.ctryCode.size}")
//	@NotBlank(message="{country.ctryCode.notBlank}")
	private String ctryCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{country.ctryName.pattern}")
//	@Size( max=35, message="{country.ctryName.size}")
//	@NotBlank(message="{country.ctryName.notBlank}")
	private String ctryName;

//	@Pattern(regexp="^\\d*$", message="{country.ctryIsRiskCountry.pattern}")
//	@Range( max=1, message="{country.ctryIsRiskCountry.zeroOrOne}")
//	@NotNull(message="{country.ctryIsRiskCountry.notNull}")
	private Byte isRiskCountry;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{country.ctryInterfaceCode.pattern}")
//	@Size( max=20, message="{country.ctryInterfaceCode.size}")
//	@NotBlank(message="{country.ctryInterfaceCode.notBlank}")
	private String interfaceCode;

	private String gMT;

	private Byte weekEnd1;
	
	private Byte weekEnd2;

//	@Pattern(regexp="^\\d*$", message="{country.ctrySrcScore.pattern}")
//	@Size(min=1, max=6, message="{country.ctrySrcScore.size}")
//	@NotBlank(message="{country.ctrySrcScore.notBlank}")
	private Integer srcScore;

//	@Pattern(regexp="^[\\\\dA-Za-z_][A-Za-z\\\\d_]*$", message="{country.ctryRank.pattern}")
//	@Size(min=1, max=4, message="{country.ctryRank.size}")
//	@NotBlank(message="{country.ctryRank.notBlank}")
	private String rank;

	private String statusDescr;
	
	@NotNull(message="{country.status.notNull}")
	private int status;
	
//	@Pattern(regexp="^\\d*$", message="{country.ctryDayLightSaving.pattern}")
//	@Range(min=0, max=1, message="{country.ctryDayLightSaving.zeroOrOne}")
//	@NotNull(message="{country.ctryDayLightSaving.notNull}")	
	private Byte dayLightSaving;
	
//	@Pattern(regexp="^\\d*$", message="{country.ctryIsReferrerRequired.pattern}")
//	@Range(min=0, max=1, message="{country.ctryIsReferrerRequired.zeroOrOne}")
//	@NotNull(message="{country.ctryIsReferrerRequired.notNull}")	
	private Byte isReferrerRequired;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{country.ctryUcr.pattern}")
//	@Size(min=1, max=16, message="{country.ctryUcr.size}")
//	@NotBlank(message="{country.ctryUcr.notBlank}")
	private String uCR;
	
	private Long ucrSysSeq;
	
	private String ucrDescr;
	
//	@NotBlank(message="{country.ctryUcrReviewDate.notBlank}")
	private Date uCRReviewDate;

//	@Pattern(regexp="^[A-Za-z]*$", message="{country.ctryRelationshipManager.pattern}")
//	@Size(min=1, max=35, message="{country.ctryRelationshipManager.size}")
//	@NotBlank(message="{country.ctryRelationshipManager.notBlank}")
	private Long relationManager;

//	@Pattern(regexp="^[A-Za-z]*$", message="{country.ctryAccountManager.pattern}")
//	@Size(min=1, max=35, message="{country.ctryAccountManager.size}")
//	@NotBlank(message="{country.ctryAccountManager.notBlank}")
	private Long accountManager;
	
	private String accountManagerName;
	
	private String relationManagerName; 
	
	private int versionNo;

	private List<CountryCUGridDto> controllingUnitsList;
	
	public CountryDetailDto() {
		
	}
	
	public Long getUcrSysSeq() {
	    return ucrSysSeq;
	}

	public void setUcrSysSeq(Long ucrSysSeq) {
	    this.ucrSysSeq = ucrSysSeq;
	}


	public String getUcrDescr() {
	    return ucrDescr;
	}

	public void setUcrDescr(String ucrDescr) {
	    this.ucrDescr = ucrDescr;
	}
	
	public String getAccountManagerName() {
	    return accountManagerName;
	}

	public void setAccountManagerName(String accountManagerName) {
	    this.accountManagerName = accountManagerName;
	}

	public String getRelationManagerName() {
	    return relationManagerName;
	}

	public void setRelationManagerName(String relationManagerName) {
	    this.relationManagerName = relationManagerName;
	}

	public int getVersionNo() {
		return versionNo;
	}


	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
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


	public Byte getIsRiskCountry() {
		return isRiskCountry;
	}


	public void setIsRiskCountry(Byte isRiskCountry) {
		this.isRiskCountry = isRiskCountry;
	}


	public String getInterfaceCode() {
		return interfaceCode;
	}


	public void setInterfaceCode(String interfaceCode) {
		this.interfaceCode = interfaceCode;
	}


	public String getgMT() {
		return gMT;
	}


	public void setgMT(String gMT) {
		this.gMT = gMT;
	}


	public Byte getWeekEnd1() {
		return weekEnd1;
	}


	public void setWeekEnd1(Byte weekEnd1) {
		this.weekEnd1 = weekEnd1;
	}


	public Byte getWeekEnd2() {
		return weekEnd2;
	}


	public void setWeekEnd2(Byte weekEnd2) {
		this.weekEnd2 = weekEnd2;
	}


	public Integer getSrcScore() {
		return srcScore;
	}


	public void setSrcScore(Integer srcScore) {
		this.srcScore = srcScore;
	}


	public String getRank() {
		return rank;
	}


	public void setRank(String rank) {
		this.rank = rank;
	}


	public String getStatusDescr() {
		return statusDescr;
	}


	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}


	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}


	public Byte getDayLightSaving() {
		return dayLightSaving;
	}


	public void setDayLightSaving(Byte dayLightSaving) {
		this.dayLightSaving = dayLightSaving;
	}


	public Byte getIsReferrerRequired() {
		return isReferrerRequired;
	}


	public void setIsReferrerRequired(Byte isReferrerRequired) {
		this.isReferrerRequired = isReferrerRequired;
	}


	public String getuCR() {
		return uCR;
	}


	public void setuCR(String uCR) {
		this.uCR = uCR;
	}


	public Date getuCRReviewDate() {
		return uCRReviewDate;
	}


	public void setuCRReviewDate(Date uCRReviewDate) {
		this.uCRReviewDate = uCRReviewDate;
	}
	
	public Long getRelationManager() {
	    return relationManager;
	}


	public void setRelationManager(Long relationManager) {
	    this.relationManager = relationManager;
	}


	public Long getAccountManager() {
	    return accountManager;
	}


	public void setAccountManager(Long accountManager) {
	    this.accountManager = accountManager;
	}


	public List<CountryCUGridDto> getControllingUnitsList() {
		return controllingUnitsList;
	}


	public void setControllingUnitsList(List<CountryCUGridDto> controllingUnitsList) {
		this.controllingUnitsList = controllingUnitsList;
	}

}
