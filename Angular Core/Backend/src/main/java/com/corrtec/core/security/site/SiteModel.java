package com.corrtec.core.security.site;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;
import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.policy.PolicyModel;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;

/**
 * This is the POJO / model class for security related entity named 'Booking Branch / Site'.
 * This entity stores data for Individual as well as Counter Party based sites. <br>
 * It has mandatory foreign key relationships with Country and Security Policy entities. <br> 
 * It also has optional relationship with Counter Party entity (based on the type of siteType attribute) 
 *  
 * @author Natesh Kumar 
 * @see com.corrtec.core.security.policy.PolicyModel
 * @see com.corrtec.core.setup.country.CountryModel
 * @see com.corrtec.core.setup.counterparty.CounterPartyModel
 */
@Entity
@Table(name="SITE", schema="crsetupadmin")
public class SiteModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="SITE_SYS_SEQ")
	private long sysSeq;
	
	// added unique key constraint
	@Column(name="SITE_CODE", columnDefinition="char(16)", unique = true) // unique constraint added
	private String siteCode;

	@Column(name="SITE_NAME", columnDefinition="char(35)", nullable=true)
	private String siteName;

	//Policy JOIN
	@ManyToOne(optional = true, fetch=FetchType.LAZY)
	@JoinColumn(name = "POL_SYS_SEQ", referencedColumnName = "POL_SYS_SEQ", insertable = false, updatable = false)
	private PolicyModel policy;
	

	@Column(name="POL_SYS_SEQ",nullable=true)
	private Long policySysSeq;
	
	
	@Column(name="PRNT_SITE_SYSSEQ",nullable=true)
	private Long parentSysSeq;
	
	//SELF PARENT Entity JOIN
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="PRNT_SITE_SYSSEQ", referencedColumnName="PRNT_SITE_SYSSEQ", insertable=false, updatable=false)
	private SiteModel Site;
	
	@ManyToOne(optional=true)
	@JoinColumn(name="STATUS", referencedColumnName="STS_SYS_SEQ", insertable=false, updatable=false)
	private StatusModel statusModel;

	@Column(name="SITE_TYPE", length=2,nullable=true)
	private Long siteType;
	
	@Column(name="CTRY_SYS_SEQ")
	private Long ctrySysSeq;
		

	//COUNTRY JOIN
	//@JsonIgnore
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CTRY_SYS_SEQ", referencedColumnName="CTRY_SYS_SEQ", insertable=false, updatable=false)

	private CountryModel country;
		
	@Column(name="CP_SYS_SEQ",nullable=true)
	private Long cpSysSeq;
	
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="CP_SYS_SEQ", referencedColumnName="CP_SYS_SEQ", insertable=false, updatable=false)
	private CityPlaceModel cpModel;
	
	@Column(name="ADDRESS", columnDefinition="char(150)",nullable=true)
	private String address;
	
	@Column(name="POSTAL_CODE", columnDefinition="char(50)",nullable=true)
	private String postalCode;


	@Column(name="PHONE1", columnDefinition="char(50)",nullable=true)
	private String phone1;

	@Column(name="PHONE2", columnDefinition="char(50)",nullable=true)
	private String phone2;
	
	@Column(name="FAX", columnDefinition="char(50)",nullable=true)
	private String fax;
	
	@Column(name="SWIFT_CODE", columnDefinition="char(15)",nullable=true)
	private String swiftCode;
	
	@Column(name="CHIPS", columnDefinition="char(50)",nullable=true)
	private String chips;
	
	@Column(name="TELEX", columnDefinition="char(50)",nullable=true)
	private String telex;
	
	@Column(name="EMAIL", columnDefinition="char(50)",nullable=true)
	private String email;
	
	@Column(name="BIZ_DATE",nullable=true)
	private Date bizDate;
	
	@Column(name="RPTDIR", columnDefinition="char(1000)",nullable=true)
	private String rptdir;
	
	@Column(name="LOGO", length=1,nullable=true)
	private Integer logo;
	
	@Column(name="CNTC_PRSN", columnDefinition="char(35)",nullable=true)
	private String cntc_prsn;
	
	@Column(name="GID", columnDefinition="char(50)",nullable=true)
	private String gid;

	@Column(name="INTERFACE_CODE", columnDefinition="char(16)",nullable=true)
	private String interfaceCode;
	
	@Column(name="IS_GEN", length=1,nullable=true)
	private Integer isGen;
		
	@Column(name="LOGIN_SITE_ID", columnDefinition="char(16)",nullable=true)
	private String loginSiteId;

	@Column(name="TRANS_CNT",nullable=true)
	private Long transCnt;

	@Column(name="SITE_ACT_AS", columnDefinition="char(16)",nullable=true)
	private String siteActAs;
	
	@Column(name="LE_SYS_SEQ",nullable=true)
	private Long leSysSeq;
	
	//LE JOIN
	@ManyToOne(optional=true, fetch=FetchType.LAZY)
	@JoinColumn(name="LE_SYS_SEQ", referencedColumnName="LE_SYS_SEQ", insertable=false, updatable=false)
	private LegalEntityModel leModel;
		

	@Column(name="IS_USAGEOF_LIMIT", length=1,nullable=true)
	private Integer isUsageofLimit;
	
	@Column(name="BNS_SUBSID", length=1,nullable=true)
	private Integer bnsSubsid;
	
	@Column(name="OLD_CTRY_SYSSEQ",nullable=true)
	private Long  oldCtrySysseq;
	
	
	@Column(name="STATUS")
	private Integer status;

	@Version
	@Column(name="VERSION_NO")
	private Integer versionNo;

	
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
	public CountryModel getCountry() {
		return country;
	}

	public void setCountry(CountryModel country) {
		this.country = country;
	}
	public Long getPolicySysSeq() {
		return policySysSeq;
	}

	public void setPolicySysSeq(Long policySysSeq) {
		this.policySysSeq = policySysSeq;
	}

	public Long getParentSysSeq() {
		return parentSysSeq;
	}

	public PolicyModel getPolicy() {
		return policy;
	}

	public void setPolicy(PolicyModel policy) {
		this.policy = policy;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public CityPlaceModel getCpModel() {
		return cpModel;
	}

	public void setCpModel(CityPlaceModel cpModel) {
		this.cpModel = cpModel;
	}
	public SiteModel getSite() {
		return Site;
	}

	public void setSite(SiteModel site) {
		Site = site;
	}
	
	public void setParentSysSeq(Long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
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

	public String getRptdir() {
		return rptdir;
	}

	public void setRptdir(String rptdir) {
		this.rptdir = rptdir;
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

	public String getSiteActAs() {
		return siteActAs;
	}

	public void setSiteActAs(String siteActAs) {
		this.siteActAs = siteActAs;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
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

	public Long getOldCtrySysseq() {
		return oldCtrySysseq;
	}

	public void setOldCtrySysseq(Long oldCtrySysseq) {
		this.oldCtrySysseq = oldCtrySysseq;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	
	public LegalEntityModel getLeModel() {
		return leModel;
	}

	public void setLeModel(LegalEntityModel leModel) {
		this.leModel = leModel;
	}

	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}

	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((Site == null) ? 0 : Site.hashCode());
		result = prime * result + ((address == null) ? 0 : address.hashCode());
		result = prime * result + ((bizDate == null) ? 0 : bizDate.hashCode());
		result = prime * result + ((bnsSubsid == null) ? 0 : bnsSubsid.hashCode());
		result = prime * result + ((chips == null) ? 0 : chips.hashCode());
		result = prime * result + ((cntc_prsn == null) ? 0 : cntc_prsn.hashCode());
		result = prime * result + ((country == null) ? 0 : country.hashCode());
		result = prime * result + ((cpModel == null) ? 0 : cpModel.hashCode());
		result = prime * result + ((cpSysSeq == null) ? 0 : cpSysSeq.hashCode());
		result = prime * result + ((ctrySysSeq == null) ? 0 : ctrySysSeq.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((fax == null) ? 0 : fax.hashCode());
		result = prime * result + ((gid == null) ? 0 : gid.hashCode());
		result = prime * result + ((interfaceCode == null) ? 0 : interfaceCode.hashCode());
		result = prime * result + ((isGen == null) ? 0 : isGen.hashCode());
		result = prime * result + ((isUsageofLimit == null) ? 0 : isUsageofLimit.hashCode());
		result = prime * result + ((leModel == null) ? 0 : leModel.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + ((loginSiteId == null) ? 0 : loginSiteId.hashCode());
		result = prime * result + ((logo == null) ? 0 : logo.hashCode());
		result = prime * result + ((oldCtrySysseq == null) ? 0 : oldCtrySysseq.hashCode());
		result = prime * result + ((parentSysSeq == null) ? 0 : parentSysSeq.hashCode());
		result = prime * result + ((phone1 == null) ? 0 : phone1.hashCode());
		result = prime * result + ((phone2 == null) ? 0 : phone2.hashCode());
		result = prime * result + ((policy == null) ? 0 : policy.hashCode());
		result = prime * result + ((policySysSeq == null) ? 0 : policySysSeq.hashCode());
		result = prime * result + ((postalCode == null) ? 0 : postalCode.hashCode());
		result = prime * result + ((rptdir == null) ? 0 : rptdir.hashCode());
		result = prime * result + ((siteActAs == null) ? 0 : siteActAs.hashCode());
		result = prime * result + ((siteCode == null) ? 0 : siteCode.hashCode());
		result = prime * result + ((siteName == null) ? 0 : siteName.hashCode());
		result = prime * result + ((siteType == null) ? 0 : siteType.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + ((swiftCode == null) ? 0 : swiftCode.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((telex == null) ? 0 : telex.hashCode());
		result = prime * result + ((transCnt == null) ? 0 : transCnt.hashCode());
		result = prime * result + ((versionNo == null) ? 0 : versionNo.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		SiteModel other = (SiteModel) obj;
		if (Site == null) {
			if (other.Site != null)
				return false;
		} else if (!Site.equals(other.Site))
			return false;
		if (address == null) {
			if (other.address != null)
				return false;
		} else if (!address.equals(other.address))
			return false;
		if (bizDate == null) {
			if (other.bizDate != null)
				return false;
		} else if (!bizDate.equals(other.bizDate))
			return false;
		if (bnsSubsid == null) {
			if (other.bnsSubsid != null)
				return false;
		} else if (!bnsSubsid.equals(other.bnsSubsid))
			return false;
		if (chips == null) {
			if (other.chips != null)
				return false;
		} else if (!chips.equals(other.chips))
			return false;
		if (cntc_prsn == null) {
			if (other.cntc_prsn != null)
				return false;
		} else if (!cntc_prsn.equals(other.cntc_prsn))
			return false;
		if (country == null) {
			if (other.country != null)
				return false;
		} else if (!country.equals(other.country))
			return false;
		if (cpModel == null) {
			if (other.cpModel != null)
				return false;
		} else if (!cpModel.equals(other.cpModel))
			return false;
		if (cpSysSeq == null) {
			if (other.cpSysSeq != null)
				return false;
		} else if (!cpSysSeq.equals(other.cpSysSeq))
			return false;
		if (ctrySysSeq == null) {
			if (other.ctrySysSeq != null)
				return false;
		} else if (!ctrySysSeq.equals(other.ctrySysSeq))
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (fax == null) {
			if (other.fax != null)
				return false;
		} else if (!fax.equals(other.fax))
			return false;
		if (gid == null) {
			if (other.gid != null)
				return false;
		} else if (!gid.equals(other.gid))
			return false;
		if (interfaceCode == null) {
			if (other.interfaceCode != null)
				return false;
		} else if (!interfaceCode.equals(other.interfaceCode))
			return false;
		if (isGen == null) {
			if (other.isGen != null)
				return false;
		} else if (!isGen.equals(other.isGen))
			return false;
		if (isUsageofLimit == null) {
			if (other.isUsageofLimit != null)
				return false;
		} else if (!isUsageofLimit.equals(other.isUsageofLimit))
			return false;
		if (leModel == null) {
			if (other.leModel != null)
				return false;
		} else if (!leModel.equals(other.leModel))
			return false;
		if (leSysSeq == null) {
			if (other.leSysSeq != null)
				return false;
		} else if (!leSysSeq.equals(other.leSysSeq))
			return false;
		if (loginSiteId == null) {
			if (other.loginSiteId != null)
				return false;
		} else if (!loginSiteId.equals(other.loginSiteId))
			return false;
		if (logo == null) {
			if (other.logo != null)
				return false;
		} else if (!logo.equals(other.logo))
			return false;
		if (oldCtrySysseq == null) {
			if (other.oldCtrySysseq != null)
				return false;
		} else if (!oldCtrySysseq.equals(other.oldCtrySysseq))
			return false;
		if (parentSysSeq == null) {
			if (other.parentSysSeq != null)
				return false;
		} else if (!parentSysSeq.equals(other.parentSysSeq))
			return false;
		if (phone1 == null) {
			if (other.phone1 != null)
				return false;
		} else if (!phone1.equals(other.phone1))
			return false;
		if (phone2 == null) {
			if (other.phone2 != null)
				return false;
		} else if (!phone2.equals(other.phone2))
			return false;
		if (policy == null) {
			if (other.policy != null)
				return false;
		} else if (!policy.equals(other.policy))
			return false;
		if (policySysSeq == null) {
			if (other.policySysSeq != null)
				return false;
		} else if (!policySysSeq.equals(other.policySysSeq))
			return false;
		if (postalCode == null) {
			if (other.postalCode != null)
				return false;
		} else if (!postalCode.equals(other.postalCode))
			return false;
		if (rptdir == null) {
			if (other.rptdir != null)
				return false;
		} else if (!rptdir.equals(other.rptdir))
			return false;
		if (siteActAs == null) {
			if (other.siteActAs != null)
				return false;
		} else if (!siteActAs.equals(other.siteActAs))
			return false;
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
		if (siteType == null) {
			if (other.siteType != null)
				return false;
		} else if (!siteType.equals(other.siteType))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (statusModel == null) {
			if (other.statusModel != null)
				return false;
		} else if (!statusModel.equals(other.statusModel))
			return false;
		if (swiftCode == null) {
			if (other.swiftCode != null)
				return false;
		} else if (!swiftCode.equals(other.swiftCode))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (telex == null) {
			if (other.telex != null)
				return false;
		} else if (!telex.equals(other.telex))
			return false;
		if (transCnt == null) {
			if (other.transCnt != null)
				return false;
		} else if (!transCnt.equals(other.transCnt))
			return false;
		if (versionNo == null) {
			if (other.versionNo != null)
				return false;
		} else if (!versionNo.equals(other.versionNo))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "SiteModel [sysSeq=" + sysSeq + ", siteCode=" + siteCode + ", siteName=" + siteName + ", policy="
				+ policy + ", policySysSeq=" + policySysSeq + ", parentSysSeq=" + parentSysSeq + ", Site=" + Site
				+ ", statusModel=" + statusModel + ", siteType=" + siteType + ", ctrySysSeq=" + ctrySysSeq
				+ ", country=" + country + ", cpSysSeq=" + cpSysSeq + ", cpModel=" + cpModel + ", address=" + address
				+ ", postalCode=" + postalCode + ", phone1=" + phone1 + ", phone2=" + phone2 + ", fax=" + fax
				+ ", swiftCode=" + swiftCode + ", chips=" + chips + ", telex=" + telex + ", email=" + email
				+ ", bizDate=" + bizDate + ", rptdir=" + rptdir + ", logo=" + logo + ", cntc_prsn=" + cntc_prsn
				+ ", gid=" + gid + ", interfaceCode=" + interfaceCode + ", isGen=" + isGen + ", loginSiteId="
				+ loginSiteId + ", transCnt=" + transCnt + ", siteActAs=" + siteActAs + ", leSysSeq=" + leSysSeq
				+ ", leModel=" + leModel + ", isUsageofLimit=" + isUsageofLimit + ", bnsSubsid=" + bnsSubsid
				+ ", oldCtrySysseq=" + oldCtrySysseq + ", status=" + status + ", versionNo=" + versionNo + "]";
	}
	
	}