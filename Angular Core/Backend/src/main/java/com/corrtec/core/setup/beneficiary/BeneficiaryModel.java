/**
 * 
 */
package com.corrtec.core.setup.beneficiary;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.persistence.Version;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.ucr.UCRModel;

/**
 * This is the POJO / model class for the business entity 'Beneficiary'.
 * It has a foreign key relationship with Country, Site, and UCR / Risk Rating entities.
 * @author Asad Sheikh 
 * @see com.corrtec.core.security.site.SiteModel
 * @see com.corrtec.core.setup.country.CountryModel
 * @see com.corrtec.core.setup.ucr.UCRModel
 */

@Entity
//@Table(name = "bene", schema = "crsetupadmin", uniqueConstraints={@UniqueConstrai4nt(columnNames={"BENE_CODE"})})
@Table(name = "bene", schema = "crsetupadmin")
public class BeneficiaryModel extends BaseModel implements Serializable {
	
    	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "BENE_SYS_SEQ")
	private Long sysSeq;

	@NotNull
	@Column(name = "BENE_CODE", unique=true)
//	@Column(name = "BENE_CODE")
	private String beneCode;

	@NotNull
	@Column(name = "BENE_NAME")
	private String beneName;

	@Column(name = "BENE_TYPE")
	private int beneType;
	
	@Column(name = "ADDR1")
	private String addr1;

	@Column(name = "ADDR2")
	private String addr2;

	@Column(name = "COMMENTS")
	private String comments;

	@Column(name = "STATUS")
	private int status;

	@Column(name = "CTRY_SYS_SEQ")
	private Long ctrySysSeq;
	
	@Column(name = "CP_SYS_SEQ")
	private Long cpSysSeq;
	
	@Column(name = "SITE_SYS_SEQ")
	private Long siteSysSeq;
	
	@Column(name = "UCR_SYS_SEQ")
	private Long ucrSysSeq;
	
	// @Column(name = "CU_SYS_SEQ")
	// private Long cuSysSeq;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "CP_SYS_SEQ", referencedColumnName = "CP_SYS_SEQ", insertable = false, updatable = false)
	private CityPlaceModel cpModel;
	
	// uni-directional many-to-one association to Ctry
	@ManyToOne(optional=true)
	@JoinColumn(name = "CTRY_SYS_SEQ",referencedColumnName="CTRY_SYS_SEQ",insertable = false, updatable = false)
	private CountryModel ctry;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "HO_CTRY_SYSSEQ",referencedColumnName="CTRY_SYS_SEQ",insertable = false, updatable = false)
	private CountryModel hoCtry;
	
	// uni-directional many-to-one association to Site
	@ManyToOne(optional=true)
	@JoinColumn(name = "SITE_SYS_SEQ",insertable = false, updatable = false)
	private SiteModel site;

	// uni-directional many-to-one association to Ucr
	@ManyToOne(optional=true)
	@JoinColumn(name = "UCR_SYS_SEQ", insertable = false, updatable = false)
	private UCRModel ucr;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", 
	insertable = false, updatable = false)
	private StatusModel statusModel;
	
//	@ManyToOne(optional=true)
//	@JoinColumn(name="CU_SYS_SEQ", referencedColumnName="CU_SYS_SEQ", insertable=false, updatable=false)
//	private CUModel cuModel;
	
	@Column(name = "EMAIL")
	private String email;

	@Column(name = "FAX")
	private String fax;

	@Column(name = "PHONE1")
	private String phone1;

	@Column(name = "PHONE2")
	private String phone2;

	@Column(name = "SWIFT_CODE")
	private String swiftCode;

	@Column(name = "TELEX")
	private String telex;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@Column(name = "ZIP_CODE")
	private String zipCode;
	
	// Newly added fields
	@Column(name = "INTRFAC_CODE")
	private String interfaceCode;
	
	@Column(name = "ADD3")
	private String addr3;
	
	@Column(name = "HO_CTRY_SYSSEQ")
	private Long hoCtrySysSeq;
	
	public BeneficiaryModel() {
	    
	}
	
	public BeneficiaryModel(Long sysSeq, @NotNull String beneCode, @NotNull String beneName, int beneType,
		String addr1, String addr2, String comments, int status, Long ctrySysSeq, Long cpSysSeq,
		Long siteSysSeq, Long ucrSysSeq, CityPlaceModel cpModel, CountryModel ctry, CountryModel hoCtry,
		SiteModel site, UCRModel ucr, StatusModel statusModel, CUModel cuModel, String email, String fax,
		String phone1, String phone2, String swiftCode, String telex, int versionNo, String zipCode,
		String interfaceCode, String addr3, Long hoCtrySysSeq) {
	    super();
	    this.sysSeq = sysSeq;
	    this.beneCode = beneCode;
	    this.beneName = beneName;
	    this.beneType = beneType;
	    this.addr1 = addr1;
	    this.addr2 = addr2;
	    this.comments = comments;
	    this.status = status;
	    this.ctrySysSeq = ctrySysSeq;
	    this.cpSysSeq = cpSysSeq;
	    this.siteSysSeq = siteSysSeq;
	    this.ucrSysSeq = ucrSysSeq;
	    this.cpModel = cpModel;
	    this.ctry = ctry;
	    this.hoCtry = hoCtry;
	    this.site = site;
	    this.ucr = ucr;
	    this.statusModel = statusModel;
//	    this.cuModel = cuModel;
	    this.email = email;
	    this.fax = fax;
	    this.phone1 = phone1;
	    this.phone2 = phone2;
	    this.swiftCode = swiftCode;
	    this.telex = telex;
	    this.versionNo = versionNo;
	    this.zipCode = zipCode;
	    this.interfaceCode = interfaceCode;
	    this.addr3 = addr3;
	    this.hoCtrySysSeq = hoCtrySysSeq;
	}
	
	public CountryModel getHoCtry() {
	    return hoCtry;
	}
	
	public void setHoCtry(CountryModel hoCtry) {
	    this.hoCtry = hoCtry;
	}

	public String getInterfaceCode() {
	    return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
	    this.interfaceCode = interfaceCode;
	}

	public String getAddr3() {
	    return addr3;
	}

	public void setAddr3(String addr3) {
	    this.addr3 = addr3;
	}

	public Long getHoCtrySysSeq() {
	    return hoCtrySysSeq;
	}

	public void setHoCtrySysSeq(Long hoCtrySysSeq) {
	    this.hoCtrySysSeq = hoCtrySysSeq;
	}

	public String getAddr1() {
		return this.addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getAddr2() {
		return this.addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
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

	public Long getSysSeq() {
		return this.sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public int getBeneType() {
		return beneType;
	}

	public void setBeneType(int beneType) {
		this.beneType = beneType;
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


	public static long getSerialversionuid() {
	    return serialVersionUID;
	}


	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Long getCtrySysSeq() {
		return this.ctrySysSeq;
	}

	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFax() {
		return this.fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getPhone1() {
		return this.phone1;
	}

	public void setPhone1(String phone1) {
		this.phone1 = phone1;
	}

	public String getPhone2() {
		return this.phone2;
	}

	public void setPhone2(String phone2) {
		this.phone2 = phone2;
	}

	public Long getSiteSysSeq() {
		return this.siteSysSeq;
	}

	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public int getStatus() {
		return this.status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getSwiftCode() {
		return this.swiftCode;
	}

	public void setSwiftCode(String swiftCode) {
		this.swiftCode = swiftCode;
	}

	public String getTelex() {
		return this.telex;
	}

	public void setTelex(String telex) {
		this.telex = telex;
	}

	public Long getUcrSysSeq() {
		return this.ucrSysSeq;
	}

	public void setUcrSysSeq(Long ucrSysSeq) {
		this.ucrSysSeq = ucrSysSeq;
	}

	public int getVersionNo() {
		return this.versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public String getZipCode() {
		return this.zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public CountryModel getCtry() {
		return ctry;
	}

	public void setCtry(CountryModel ctry) {
		this.ctry = ctry;
	}

	public SiteModel getSite() {
		return site;
	}

	public void setSite(SiteModel site) {
		this.site = site;
	}

	public UCRModel getUcr() {
		return ucr;
	}

	public void setUcr(UCRModel ucr) {
		this.ucr = ucr;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}
}