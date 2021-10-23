package com.corrtec.core.setup.country;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Version;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

import com.corrtec.core.security.user.UserModel;

import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;

import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.compliance.dsr.DSRCtryModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.region.RegionModel;
import com.corrtec.core.setup.ucr.UCRModel;
import com.fasterxml.jackson.annotation.JsonIgnore;



/**
 * This is the POJO / model class for the business entity 'Country'
 * It has mandatory foreign key relationships with 'Currency', 'Risk Rating (UCR)', 'Region', and 'Country CU' entities.
 * There is another optional relationship with 'City / Place' model.
 * 
 * @author Syed Ghulam Dastagir 
 * @see com.corrtec.core.setup.cityplace.CityPlaceModel
 * @see com.corrtec.core.setup.cu.CUModel
 * @see com.corrtec.core.setup.currency.CurrencyModel
 * @see com.corrtec.core.setup.region.RegionModel
 */
@Entity
@Table(name="Ctry", schema="crsetupadmin")
public class CountryModel extends BaseModel implements Serializable {
	private static final Long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="CTRY_SYS_SEQ")
	private Long sysSeq;

	@Column(name="CTRY_CODE", columnDefinition="VARCHAR2(16)", unique = true) // unique constraint added
	private String ctryCode;

	@Column(name="CTRY_NAME", length=35, nullable=true)
	private String ctryName;

	
	@Column(name="ISRISK", nullable=true)
	private Byte isRiskCountry;

	@Column(name="INTRFCE_CODE", length=20, nullable=true)
	private String interfaceCode;

	@Column(name="GMT", length=20, nullable=true)
	private String gMT;

	@Column(name="WKND1", nullable=true)
	private Byte weekEnd1;
	
	@Column(name="WKND2", nullable=true)
	private Byte weekEnd2;

	@Column(name="SRCS", nullable=true)
	private Integer srcScore;

	@Column(name="CTRY_RNK", length=4, nullable=true)
	private String rank;
	
	@Version
	@Column(name="VERSION_NO")
	private int versionNo;

	@Column(name="REGN_SYS_SEQ", nullable=true)
	private Long regionSysSeq;

	@ManyToOne(optional=true)
	@JoinColumn(name="REGN_SYS_SEQ", referencedColumnName="REGN_SYS_SEQ", insertable=false, updatable=false)
	private RegionModel region;

	@Column(name="STATUS", nullable=true)
	private int status;

	@ManyToOne(optional=true)
	@JoinColumn(name="STATUS", referencedColumnName="STS_SYS_SEQ", insertable=false, updatable=false)
	private StatusModel statusModel;


	//bi-directional many-to-one association to CountryCUModel
	@JsonIgnore
	@OneToMany(mappedBy="ctry", cascade=CascadeType.ALL)
	private List<CountryCUModel> ctrycus;
	
	@JsonIgnore
	@OneToMany(mappedBy="ctry", cascade=CascadeType.ALL)
	private List<DSRCtryModel> ctrydsr;


	@Column(name="CCY_SYS_SEQ", nullable=true)
	private Long ccySysSeq;

	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="CCY_SYS_SEQ", referencedColumnName="CCY_SYS_SEQ", insertable=false, updatable=false)
	private CurrencyModel currency;

	@OneToMany(mappedBy="ctry", cascade=CascadeType.REMOVE)
	private List<CityPlaceModel> cityplace;
	
	

	@JsonIgnore
	@OneToMany(mappedBy="countryModel", cascade=CascadeType.ALL)
	private List<CtryLimitUVModel> ctryLimitUVModels;


	
	@Column(name="REL_MGR", nullable=true)
	private Long relationManager;

	
	
	
	@Column(name="ACC_MGR", nullable=true)
	private Long accountManager;
	
	
	// below are the newly added fields
	@Column(name="DAY_LIGHT_SAVING", nullable=false)
	private Byte dayLightSaving;
	
	@Column(name="IS_REF_REQ", nullable=false)
	private Byte isReferrerRequired;
	
	@Column(name="UCR_REV_DATE", nullable=true)
	private Date uCRReviewDate;
	
	
	@Column(name="UCR_SYS_SEQ")
	private Long ucrSysSeq;
	
	@ManyToOne(optional=true)
	@JoinColumn(name="UCR_SYS_SEQ", referencedColumnName="UCR_SYS_SEQ", insertable=false, updatable=false)
	private UCRModel ucrModel;
	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@Fetch(value = FetchMode.SELECT)
	@JoinColumn(name="REL_MGR", referencedColumnName="ID", insertable=false, updatable=false)
	private UserModel userModelRelMgr;
	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@Fetch(value = FetchMode.SELECT)
	@JoinColumn(name="ACC_MGR", referencedColumnName="ID", insertable=false, updatable=false)
	private UserModel userModelAccMgr;

	
	

	public CountryModel() {}

	public List<DSRCtryModel> getCtrydsr() {
	    return ctrydsr;
	}

	public void setCtrydsr(List<DSRCtryModel> ctrydsr) {
	    this.ctrydsr = ctrydsr;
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

	public Date getuCRReviewDate() {
	    return uCRReviewDate;
	}

	public void setuCRReviewDate(Date uCRReviewDate) {
	    this.uCRReviewDate = uCRReviewDate;
	}

	public Long getUcrSysSeq() {
	    return ucrSysSeq;
	}

	public void setUcrSysSeq(Long ucrSysSeq) {
	    this.ucrSysSeq = ucrSysSeq;
	}

	public UCRModel getUcrModel() {
	    return ucrModel;
	}

	public void setUcrModel(UCRModel ucrModel) {
	    this.ucrModel = ucrModel;
	}

	public static Long getSerialversionuid() {
	    return serialVersionUID;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public UserModel getUserModelRelMgr() {
	    return userModelRelMgr;
	}

	public void setUserModelRelMgr(UserModel userModelRelMgr) {
	    this.userModelRelMgr = userModelRelMgr;
	}

	public UserModel getUserModelAccMgr() {
	    return userModelAccMgr;
	}

	public void setUserModelAccMgr(UserModel userModelAccMgr) {
	    this.userModelAccMgr = userModelAccMgr;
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


	public int getVersionNo() {
		return versionNo;
	}


	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}


	public Long getRegionSysSeq() {
		return regionSysSeq;
	}


	public void setRegionSysSeq(Long regionSysSeq) {
		this.regionSysSeq = regionSysSeq;
	}


	public RegionModel getRegion() {
		return region;
	}


	public void setRegion(RegionModel region) {
		this.region = region;
	}


	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}


	public StatusModel getStatusModel() {
		return statusModel;
	}


	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}


	public List<CountryCUModel> getCtrycus() {
		return ctrycus;
	}


	public void setCtrycus(List<CountryCUModel> ctrycus) {
		this.ctrycus = ctrycus;
	}


	public Long getCcySysSeq() {
		return ccySysSeq;
	}


	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}


	public CurrencyModel getCurrency() {
		return currency;
	}


	public void setCurrency(CurrencyModel currency) {
		this.currency = currency;
	}


	public List<CityPlaceModel> getCityplace() {
		return cityplace;
	}


	public void setCityplace(List<CityPlaceModel> cityplace) {
		this.cityplace = cityplace;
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

	/*
	 * @Override public String toString() { return "CountryModel [sysSeq=" + sysSeq
	 * + ", ctryCode=" + ctryCode + ", ctryName=" + ctryName + ", isRiskCountry=" +
	 * isRiskCountry + ", interfaceCode=" + interfaceCode + ", gMT=" + gMT +
	 * ", weekEnd1=" + weekEnd1 + ", weekEnd2=" + weekEnd2 + ", srcScore=" +
	 * srcScore + ", rank=" + rank + ", versionNo=" + versionNo + ", regionSysSeq="
	 * + regionSysSeq + ", region=" + region + ", status=" + status +
	 * ", statusModel=" + statusModel + ", ctrycus=" + ctrycus + ", ctrydsr=" +
	 * ctrydsr + ", ccySysSeq=" + ccySysSeq + ", currency=" + currency +
	 * ", cityplace=" + cityplace + ", relationManager=" + relationManager +
	 * ", accountManager=" + accountManager + ", dayLightSaving=" + dayLightSaving +
	 * ", isReferrerRequired=" + isReferrerRequired + ", uCRReviewDate=" +
	 * uCRReviewDate + ", ucrSysSeq=" + ucrSysSeq + ", ucrModel=" + ucrModel + "]";
	 * }
	 */

}