package com.corrtec.core.setup.counterparty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.cityplace.CityPlaceModel;
import com.corrtec.core.setup.counterpartytier.CounterPartyTierModel;
import com.corrtec.core.setup.counterpartytype.CounterPartyTypeModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.customergroup.CustomerGroupModel;
import com.corrtec.core.setup.ucr.UCRModel;
//import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVModel;
//import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVModel;

/**
 * This is the POJO / model class for the business entity 'Counter Party'.
 * it stores data for all type of Counter Parties, FIs, Corporate, Insurance companies etc.
 * <br> It has foreign key relationships with 'Country', 'Counter Party Type', 'Customer Group', 
 * 'Counter Party Tier', and 'Risk Rating (UCR)' entities.
 * <br> There is also a self join (self relationship) within this entity based on the field 
 * 'PRNT_CB_SYS_SEQ (prntCbSysSeq).
 * 
 * @author natesh kumar 
 * @see com.corrtec.core.setup.cityplace.CityPlaceModel
 * @see com.corrtec.core.setup.counterpartytier.CounterPartyTierModel
 * @see com.corrtec.core.setup.counterpartytype.CounterPartyTypeModel
 * @see com.corrtec.core.setup.country.CountryModel
 * @see com.corrtec.core.setup.customergroup.CustomerGroupModel
 * @see com.corrtec.core.setup.ucr.UCRModel
 *
 */
@Entity
@Table(name = "CB", schema = "crsetupadmin")
public class CounterPartyModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CB_SYS_SEQ")
	private long sysSeq;
	
	@Column(name = "INTERFACECODE", columnDefinition = "char(16)")
	private String interfacecode;

	@Column(name = "GID", columnDefinition = "char(12)")
	private String gid;

	@Column(name="CTRY_SYS_SEQ")
	private Long ctrySysSeq;
	
	//COUNTRY JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CTRY_SYS_SEQ", referencedColumnName="CTRY_SYS_SEQ", insertable=false, updatable=false)
	private CountryModel ctryModel;

	@Column(name="CP_SYS_SEQ")
	private Long cpSysSeq;
	
	//City place JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CP_SYS_SEQ", referencedColumnName="CP_SYS_SEQ", insertable=false, updatable=false)
	private CityPlaceModel cpModel;

	
	@Column(name="CUSTGRP_SYS_SEQ")
	private Long custgrpSysSeq;
	
	//Counter Party Type JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CPT_SYS_SEQ", referencedColumnName="CPTYPE_SYS_SEQ", insertable=false, updatable=false)
	private CounterPartyTypeModel cptModel;

	//Counter Party Type JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CBTIER_SYS_SEQ", referencedColumnName="CBTIER_SYS_SEQ", insertable=false, updatable=false)
	private CounterPartyTierModel cbtierModel;
	
	
	//Internal Limit UW
	//@OneToMany(mappedBy="cb", cascade=CascadeType.ALL)
	//@ManyToOne(optional=true)
	//@JoinColumn(name="CB_SYS_SEQ", referencedColumnName="UW_SYSSEQ", insertable=false, updatable=false)
	//private InternalLimitUVModel uwInternalLimitModel;	

	@Column(name="UCR_SYS_SEQ")
	private Long ucrSysSeq;
	//UCR JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="UCR_SYS_SEQ", referencedColumnName="UCR_SYS_SEQ", insertable=false, updatable=false)
	private UCRModel ucrModel;
	
	//Customer Group JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CUSTGRP_SYS_SEQ", referencedColumnName="CUSTGRP_SYS_SEQ", insertable=false, updatable=false)
	private CustomerGroupModel custgrpModel;


	@Column(name = "CBTYPE", columnDefinition = "char(3)")
	private String cbtype;
	
	@Column(name="CPT_SYS_SEQ")
	private Long cptSysSeq;

	// Asad - Use Self Join
	@ManyToOne(optional=true)
	@JoinColumn(name="PRNT_CB_SYS_SEQ",referencedColumnName="CB_SYS_SEQ", insertable=false, updatable=false)
	private CounterPartyModel ctrprtyModel;
	
	@Column(name="PRNT_CB_SYS_SEQ")
	private Long prntCbSysSeq;
	
	@Column(name="EQTY_PRCNT")
	private BigDecimal eqtyPrcnt;
	
	@Column(name="RSK_WTG_FTR")
	private Long rskWtgFtr;
	
	@Column(name = "UCRB_REW_DTE")
	private Date ucrbRewDte;
	
	@Column(name="IS_GNTR")
	private Byte isGntr;
	
	@Column(name="IS_INSURER")
	private Byte isInsurer;
	
	@Column(name="CU_SYS_SEQ")
	private Long cuSysSeq;
	
	//Controlling Unit JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CU_SYS_SEQ", referencedColumnName="CU_SYS_SEQ", insertable=false, updatable=false)
	private CUModel cuModel;
	
	@Column(name="IS_RBT_PYABLE")
	private Byte isRbtPyable;
	
	@Column(name="SOLCY_FACTR")
	private BigDecimal solcyFactr;
	
	@Column(name = "CCID_CODE", columnDefinition = "char(16)")
	private String ccidCode;
	
	@Column(name = "RIC_CODE", columnDefinition = "char(16)")
	private String ricCode;
	
	@Column(name = "ADD1", columnDefinition = "char(35)")
	private String add1;
	
	@Column(name = "ADD2", columnDefinition = "char(35)")
	private String add2;
	
	@Column(name = "ADD3", columnDefinition = "char(35)")
	private String add3;
	
	@Column(name = "ZPCODE", columnDefinition = "char(16)")
	private String zpcode;
	
	@Column(name = "CONTCT_PERSN")
	private Long contctPersn;
	
	//USER JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="CONTCT_PERSN", referencedColumnName="ID", insertable=false, updatable=false)
	private UserModel userModel;

	
	
	@Column(name = "PHN1", columnDefinition = "char(15)")
	private String phn1;
	

	@Column(name = "PHN2", columnDefinition = "char(15)")
	private String phn2;
	
	@Column(name="FAX", columnDefinition="char(16)",nullable=true)
	private String fax;
	
	@Column(name="SWIFT_CODE", columnDefinition="char(16)",nullable=true)
	private String swiftCode;
	
	
	@Column(name="TELEX", columnDefinition="char(16)",nullable=true)
	private String telex;
	
	@Column(name="EMAIL", columnDefinition="char(30)",nullable=true)
	private String email;
	
	@Column(name="MIN_FEE_BPA")
	private Long minFeeBpa;
	
	@Column(name="IS_UNDR_WRTER")
	private Byte isUndrWrter;
	
	@Column(name="WWID", columnDefinition="char(16)")
	private String wwid;

	@Column(name="GTPCODE", columnDefinition="char(16)")
	private String gtpcode;
	
	@Column(name="STATUS")
	private int status;
	
	//STS JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="STATUS", referencedColumnName="STS_SYS_SEQ", insertable=false, updatable=false)
	private StatusModel statusModel;

	
	@Version
	@Column(name="VERSION_NO")
	private int versionNo;
	
	@Column(name="IS_CUST_CLF_REQ")
	private Long isCustClfReq;
	
	@Column(name="IS_RISK_CB")
	private Long isRiskCb;
	
	@Column(name="IS_DIST_REQ")
	private Long isDistReq;
	
	@Column(name="AGRMT_CODE", columnDefinition="char(16)")
	private String agrmtCode;
	
	@Column(name="CBCODE", columnDefinition="char(16)", unique = true) // unique constraint added
	private String cbcode;
	
	@Column(name="CBNAME", columnDefinition="char(80)")
	private String cbname;
	
	@Column(name="IS_LMT_MUTLP")
	private Long isLmtMutlp;
	
	@Column(name="CBTIER_SYS_SEQ")
	private Long cbtierSysSeq;

	@Column(name="IS_REFR_REQ")
	private Byte isRefrReq;
	
	@Column(name="MIN_BPS")
	private BigDecimal minBps;
	
	@Column(name="MAX_BPS")
	private BigDecimal maxBps;
	
	@Column(name="CCY_SYS_SEQ")
	private Long ccySysSeq;
	
	@Column(name="MIN_AMT")
	private BigDecimal minAmt;
	
	@Column(name="MAX_AMT")
	private BigDecimal maxAmt;
	
	@Column(name="RELATINSHP_MGR")
	private Long relatinshpMgr;
	

	//USER JOIN
	@ManyToOne(optional=true )
	@JoinColumn(name="RELATINSHP_MGR", referencedColumnName="ID", insertable=false, updatable=false)
	private UserModel userRelModel;
	
	@Column(name="USE_CTRY_RM")
	private Byte useCtryRm;
	
	@Column(name="OLD_CBTIER_SYS_SEQ")
	private Long oldcbtierSysSeq;
	
	@Column(name="IS_CBTIER_REVL_REQ")
	private Long iscbtierRevlReq;
	
	@Column(name="OLD_CUSTGRP_SYS_SEQ", columnDefinition="char(16)")
	private String oldCustgrpSysSeq;
	
	@Column(name="IS_CUSTGRP_REVL_REQ")
	private Long isCustgrpRevlReq;
	
	
	@Column(name="AGR_LMT_SYSSEQ")
	private Long agrmtSysSeq;
	
	
		
	@ManyToOne(optional = true )
	@JoinColumn(name="AGR_LMT_SYSSEQ", referencedColumnName="AGR_LMT_SYSSEQ", insertable=false, updatable=false)
	private AgreementLimitUVModel agrmtModel;
	
	





	public long getSysSeq() {
		return sysSeq;
	}



	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}



	public String getInterfacecode() {
		return interfacecode;
	}



	public void setInterfacecode(String interfacecode) {
		this.interfacecode = interfacecode;
	}



	public String getGid() {
		return gid;
	}



	public void setGid(String gid) {
		this.gid = gid;
	}



	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}



	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}



	public CountryModel getCtryModel() {
		return ctryModel;
	}



	public void setCtryModel(CountryModel ctryModel) {
		this.ctryModel = ctryModel;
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



	public Long getCustgrpSysSeq() {
		return custgrpSysSeq;
	}



	public void setCustgrpSysSeq(Long custgrpSysSeq) {
		this.custgrpSysSeq = custgrpSysSeq;
	}



	public CounterPartyTypeModel getCptModel() {
		return cptModel;
	}



	public void setCptModel(CounterPartyTypeModel cptModel) {
		this.cptModel = cptModel;
	}



	public CounterPartyTierModel getCbtierModel() {
		return cbtierModel;
	}



	public void setCbtierModel(CounterPartyTierModel cbtierModel) {
		this.cbtierModel = cbtierModel;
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



	public CustomerGroupModel getCustgrpModel() {
		return custgrpModel;
	}



	public void setCustgrpModel(CustomerGroupModel custgrpModel) {
		this.custgrpModel = custgrpModel;
	}



	public String getCbtype() {
		return cbtype;
	}



	public void setCbtype(String cbtype) {
		this.cbtype = cbtype;
	}



	public Long getCptSysSeq() {
		return cptSysSeq;
	}



	public void setCptSysSeq(Long cptSysSeq) {
		this.cptSysSeq = cptSysSeq;
	}



	public CounterPartyModel getCtrprtyModel() {
		return ctrprtyModel;
	}



	public void setCtrprtyModel(CounterPartyModel ctrprtyModel) {
		this.ctrprtyModel = ctrprtyModel;
	}



	public Long getPrntCbSysSeq() {
		return prntCbSysSeq;
	}



	public void setPrntCbSysSeq(Long prntCbSysSeq) {
		this.prntCbSysSeq = prntCbSysSeq;
	}



	public BigDecimal getEqtyPrcnt() {
		return eqtyPrcnt;
	}



	public void setEqtyPrcnt(BigDecimal eqtyPrcnt) {
		this.eqtyPrcnt = eqtyPrcnt;
	}



	public Long getRskWtgFtr() {
		return rskWtgFtr;
	}



	public void setRskWtgFtr(Long rskWtgFtr) {
		this.rskWtgFtr = rskWtgFtr;
	}



	public Date getUcrbRewDte() {
		return ucrbRewDte;
	}



	public void setUcrbRewDte(Date ucrbRewDte) {
		this.ucrbRewDte = ucrbRewDte;
	}



	public Byte getIsGntr() {
		return isGntr;
	}



	public void setIsGntr(Byte isGntr) {
		this.isGntr = isGntr;
	}



	public Byte getIsInsurer() {
		return isInsurer;
	}



	public void setIsInsurer(Byte isInsurer) {
		this.isInsurer = isInsurer;
	}



	public Long getCuSysSeq() {
		return cuSysSeq;
	}



	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}



	public CUModel getCuModel() {
		return cuModel;
	}



	public void setCuModel(CUModel cuModel) {
		this.cuModel = cuModel;
	}



	public Byte getIsRbtPyable() {
		return isRbtPyable;
	}



	public void setIsRbtPyable(Byte isRbtPyable) {
		this.isRbtPyable = isRbtPyable;
	}



	public BigDecimal getSolcyFactr() {
		return solcyFactr;
	}



	public void setSolcyFactr(BigDecimal solcyFactr) {
		this.solcyFactr = solcyFactr;
	}



	public String getCcidCode() {
		return ccidCode;
	}



	public void setCcidCode(String ccidCode) {
		this.ccidCode = ccidCode;
	}



	public String getRicCode() {
		return ricCode;
	}



	public void setRicCode(String ricCode) {
		this.ricCode = ricCode;
	}



	public String getAdd1() {
		return add1;
	}



	public void setAdd1(String add1) {
		this.add1 = add1;
	}



	public String getAdd2() {
		return add2;
	}



	public void setAdd2(String add2) {
		this.add2 = add2;
	}



	public String getAdd3() {
		return add3;
	}



	public void setAdd3(String add3) {
		this.add3 = add3;
	}



	public String getZpcode() {
		return zpcode;
	}



	public void setZpcode(String zpcode) {
		this.zpcode = zpcode;
	}



	public Long getContctPersn() {
		return contctPersn;
	}



	public void setContctPersn(Long contctPersn) {
		this.contctPersn = contctPersn;
	}



	public UserModel getUserModel() {
		return userModel;
	}



	public void setUserModel(UserModel userModel) {
		this.userModel = userModel;
	}



	public String getPhn1() {
		return phn1;
	}



	public void setPhn1(String phn1) {
		this.phn1 = phn1;
	}



	public String getPhn2() {
		return phn2;
	}



	public void setPhn2(String phn2) {
		this.phn2 = phn2;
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



	public Long getMinFeeBpa() {
		return minFeeBpa;
	}



	public void setMinFeeBpa(Long minFeeBpa) {
		this.minFeeBpa = minFeeBpa;
	}



	public Byte getIsUndrWrter() {
		return isUndrWrter;
	}



	public void setIsUndrWrter(Byte isUndrWrter) {
		this.isUndrWrter = isUndrWrter;
	}



	public String getWwid() {
		return wwid;
	}



	public void setWwid(String wwid) {
		this.wwid = wwid;
	}



	public String getGtpcode() {
		return gtpcode;
	}



	public void setGtpcode(String gtpcode) {
		this.gtpcode = gtpcode;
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



	public int getVersionNo() {
		return versionNo;
	}



	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}



	public Long getIsCustClfReq() {
		return isCustClfReq;
	}



	public void setIsCustClfReq(Long isCustClfReq) {
		this.isCustClfReq = isCustClfReq;
	}



	public Long getIsRiskCb() {
		return isRiskCb;
	}



	public void setIsRiskCb(Long isRiskCb) {
		this.isRiskCb = isRiskCb;
	}



	public Long getIsDistReq() {
		return isDistReq;
	}



	public void setIsDistReq(Long isDistReq) {
		this.isDistReq = isDistReq;
	}



	public String getAgrmtCode() {
		return agrmtCode;
	}



	public void setAgrmtCode(String agrmtCode) {
		this.agrmtCode = agrmtCode;
	}



	public String getCbcode() {
		return cbcode;
	}



	public void setCbcode(String cbcode) {
		this.cbcode = cbcode;
	}



	public String getCbname() {
		return cbname;
	}



	public void setCbname(String cbname) {
		this.cbname = cbname;
	}



	public Long getIsLmtMutlp() {
		return isLmtMutlp;
	}



	public void setIsLmtMutlp(Long isLmtMutlp) {
		this.isLmtMutlp = isLmtMutlp;
	}



	public Long getCbtierSysSeq() {
		return cbtierSysSeq;
	}



	public void setCbtierSysSeq(Long cbtierSysSeq) {
		this.cbtierSysSeq = cbtierSysSeq;
	}



	public Byte getIsRefrReq() {
		return isRefrReq;
	}



	public void setIsRefrReq(Byte isRefrReq) {
		this.isRefrReq = isRefrReq;
	}



	public BigDecimal getMinBps() {
		return minBps;
	}



	public void setMinBps(BigDecimal minBps) {
		this.minBps = minBps;
	}



	public BigDecimal getMaxBps() {
		return maxBps;
	}



	public void setMaxBps(BigDecimal maxBps) {
		this.maxBps = maxBps;
	}



	public Long getCcySysSeq() {
		return ccySysSeq;
	}



	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}



	public BigDecimal getMinAmt() {
		return minAmt;
	}



	public void setMinAmt(BigDecimal minAmt) {
		this.minAmt = minAmt;
	}



	public BigDecimal getMaxAmt() {
		return maxAmt;
	}



	public void setMaxAmt(BigDecimal maxAmt) {
		this.maxAmt = maxAmt;
	}



	public Long getRelatinshpMgr() {
		return relatinshpMgr;
	}



	public void setRelatinshpMgr(Long relatinshpMgr) {
		this.relatinshpMgr = relatinshpMgr;
	}



	public UserModel getUserRelModel() {
		return userRelModel;
	}



	public void setUserRelModel(UserModel userRelModel) {
		this.userRelModel = userRelModel;
	}



	public Byte getUseCtryRm() {
		return useCtryRm;
	}



	public void setUseCtryRm(Byte useCtryRm) {
		this.useCtryRm = useCtryRm;
	}



	public Long getOldcbtierSysSeq() {
		return oldcbtierSysSeq;
	}



	public void setOldcbtierSysSeq(Long oldcbtierSysSeq) {
		this.oldcbtierSysSeq = oldcbtierSysSeq;
	}



	public Long getIscbtierRevlReq() {
		return iscbtierRevlReq;
	}



	public void setIscbtierRevlReq(Long iscbtierRevlReq) {
		this.iscbtierRevlReq = iscbtierRevlReq;
	}



	public String getOldCustgrpSysSeq() {
		return oldCustgrpSysSeq;
	}



	public void setOldCustgrpSysSeq(String oldCustgrpSysSeq) {
		this.oldCustgrpSysSeq = oldCustgrpSysSeq;
	}



	public Long getIsCustgrpRevlReq() {
		return isCustgrpRevlReq;
	}



	public void setIsCustgrpRevlReq(Long isCustgrpRevlReq) {
		this.isCustgrpRevlReq = isCustgrpRevlReq;
	}



	public AgreementLimitUVModel getAgrmtModel() {
		return agrmtModel;
	}



	public void setAgrmtModel(AgreementLimitUVModel agrmtModel) {
		this.agrmtModel = agrmtModel;
	}



	public Long getAgrmtSysSeq() {
		return agrmtSysSeq;
	}



	public void setAgrmtSysSeq(Long agrmtSysSeq) {
		this.agrmtSysSeq = agrmtSysSeq;
	}



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((add1 == null) ? 0 : add1.hashCode());
		result = prime * result + ((add2 == null) ? 0 : add2.hashCode());
		result = prime * result + ((add3 == null) ? 0 : add3.hashCode());
		result = prime * result + ((agrmtCode == null) ? 0 : agrmtCode.hashCode());
		result = prime * result + ((agrmtModel == null) ? 0 : agrmtModel.hashCode());
		result = prime * result + ((agrmtSysSeq == null) ? 0 : agrmtSysSeq.hashCode());
		result = prime * result + ((cbcode == null) ? 0 : cbcode.hashCode());
		result = prime * result + ((cbname == null) ? 0 : cbname.hashCode());
		result = prime * result + ((cbtierModel == null) ? 0 : cbtierModel.hashCode());
		result = prime * result + ((cbtierSysSeq == null) ? 0 : cbtierSysSeq.hashCode());
		result = prime * result + ((cbtype == null) ? 0 : cbtype.hashCode());
		result = prime * result + ((ccidCode == null) ? 0 : ccidCode.hashCode());
		result = prime * result + ((ccySysSeq == null) ? 0 : ccySysSeq.hashCode());
		result = prime * result + ((contctPersn == null) ? 0 : contctPersn.hashCode());
		result = prime * result + ((cpModel == null) ? 0 : cpModel.hashCode());
		result = prime * result + ((cpSysSeq == null) ? 0 : cpSysSeq.hashCode());
		result = prime * result + ((cptModel == null) ? 0 : cptModel.hashCode());
		result = prime * result + ((cptSysSeq == null) ? 0 : cptSysSeq.hashCode());
		result = prime * result + ((ctrprtyModel == null) ? 0 : ctrprtyModel.hashCode());
		result = prime * result + ((ctryModel == null) ? 0 : ctryModel.hashCode());
		result = prime * result + ((ctrySysSeq == null) ? 0 : ctrySysSeq.hashCode());
		result = prime * result + ((cuModel == null) ? 0 : cuModel.hashCode());
		result = prime * result + ((cuSysSeq == null) ? 0 : cuSysSeq.hashCode());
		result = prime * result + ((custgrpModel == null) ? 0 : custgrpModel.hashCode());
		result = prime * result + ((custgrpSysSeq == null) ? 0 : custgrpSysSeq.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((eqtyPrcnt == null) ? 0 : eqtyPrcnt.hashCode());
		result = prime * result + ((fax == null) ? 0 : fax.hashCode());
		result = prime * result + ((gid == null) ? 0 : gid.hashCode());
		result = prime * result + ((gtpcode == null) ? 0 : gtpcode.hashCode());
		result = prime * result + ((interfacecode == null) ? 0 : interfacecode.hashCode());
		result = prime * result + ((isCustClfReq == null) ? 0 : isCustClfReq.hashCode());
		result = prime * result + ((isCustgrpRevlReq == null) ? 0 : isCustgrpRevlReq.hashCode());
		result = prime * result + ((isDistReq == null) ? 0 : isDistReq.hashCode());
		result = prime * result + ((isGntr == null) ? 0 : isGntr.hashCode());
		result = prime * result + ((isInsurer == null) ? 0 : isInsurer.hashCode());
		result = prime * result + ((isLmtMutlp == null) ? 0 : isLmtMutlp.hashCode());
		result = prime * result + ((isRbtPyable == null) ? 0 : isRbtPyable.hashCode());
		result = prime * result + ((isRefrReq == null) ? 0 : isRefrReq.hashCode());
		result = prime * result + ((isRiskCb == null) ? 0 : isRiskCb.hashCode());
		result = prime * result + ((isUndrWrter == null) ? 0 : isUndrWrter.hashCode());
		result = prime * result + ((iscbtierRevlReq == null) ? 0 : iscbtierRevlReq.hashCode());
		result = prime * result + ((maxAmt == null) ? 0 : maxAmt.hashCode());
		result = prime * result + ((maxBps == null) ? 0 : maxBps.hashCode());
		result = prime * result + ((minAmt == null) ? 0 : minAmt.hashCode());
		result = prime * result + ((minBps == null) ? 0 : minBps.hashCode());
		result = prime * result + ((minFeeBpa == null) ? 0 : minFeeBpa.hashCode());
		result = prime * result + ((oldCustgrpSysSeq == null) ? 0 : oldCustgrpSysSeq.hashCode());
		result = prime * result + ((oldcbtierSysSeq == null) ? 0 : oldcbtierSysSeq.hashCode());
		result = prime * result + ((phn1 == null) ? 0 : phn1.hashCode());
		result = prime * result + ((phn2 == null) ? 0 : phn2.hashCode());
		result = prime * result + ((prntCbSysSeq == null) ? 0 : prntCbSysSeq.hashCode());
		result = prime * result + ((relatinshpMgr == null) ? 0 : relatinshpMgr.hashCode());
		result = prime * result + ((ricCode == null) ? 0 : ricCode.hashCode());
		result = prime * result + ((rskWtgFtr == null) ? 0 : rskWtgFtr.hashCode());
		result = prime * result + ((solcyFactr == null) ? 0 : solcyFactr.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + ((swiftCode == null) ? 0 : swiftCode.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((telex == null) ? 0 : telex.hashCode());
		result = prime * result + ((ucrModel == null) ? 0 : ucrModel.hashCode());
		result = prime * result + ((ucrSysSeq == null) ? 0 : ucrSysSeq.hashCode());
		result = prime * result + ((ucrbRewDte == null) ? 0 : ucrbRewDte.hashCode());
		result = prime * result + ((useCtryRm == null) ? 0 : useCtryRm.hashCode());
		result = prime * result + ((userModel == null) ? 0 : userModel.hashCode());
		result = prime * result + ((userRelModel == null) ? 0 : userRelModel.hashCode());
		result = prime * result + versionNo;
		result = prime * result + ((wwid == null) ? 0 : wwid.hashCode());
		result = prime * result + ((zpcode == null) ? 0 : zpcode.hashCode());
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
		CounterPartyModel other = (CounterPartyModel) obj;
		if (add1 == null) {
			if (other.add1 != null)
				return false;
		} else if (!add1.equals(other.add1))
			return false;
		if (add2 == null) {
			if (other.add2 != null)
				return false;
		} else if (!add2.equals(other.add2))
			return false;
		if (add3 == null) {
			if (other.add3 != null)
				return false;
		} else if (!add3.equals(other.add3))
			return false;
		if (agrmtCode == null) {
			if (other.agrmtCode != null)
				return false;
		} else if (!agrmtCode.equals(other.agrmtCode))
			return false;
		if (agrmtModel == null) {
			if (other.agrmtModel != null)
				return false;
		} else if (!agrmtModel.equals(other.agrmtModel))
			return false;
		if (agrmtSysSeq == null) {
			if (other.agrmtSysSeq != null)
				return false;
		} else if (!agrmtSysSeq.equals(other.agrmtSysSeq))
			return false;
		if (cbcode == null) {
			if (other.cbcode != null)
				return false;
		} else if (!cbcode.equals(other.cbcode))
			return false;
		if (cbname == null) {
			if (other.cbname != null)
				return false;
		} else if (!cbname.equals(other.cbname))
			return false;
		if (cbtierModel == null) {
			if (other.cbtierModel != null)
				return false;
		} else if (!cbtierModel.equals(other.cbtierModel))
			return false;
		if (cbtierSysSeq == null) {
			if (other.cbtierSysSeq != null)
				return false;
		} else if (!cbtierSysSeq.equals(other.cbtierSysSeq))
			return false;
		if (cbtype == null) {
			if (other.cbtype != null)
				return false;
		} else if (!cbtype.equals(other.cbtype))
			return false;
		if (ccidCode == null) {
			if (other.ccidCode != null)
				return false;
		} else if (!ccidCode.equals(other.ccidCode))
			return false;
		if (ccySysSeq == null) {
			if (other.ccySysSeq != null)
				return false;
		} else if (!ccySysSeq.equals(other.ccySysSeq))
			return false;
		if (contctPersn == null) {
			if (other.contctPersn != null)
				return false;
		} else if (!contctPersn.equals(other.contctPersn))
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
		if (cptModel == null) {
			if (other.cptModel != null)
				return false;
		} else if (!cptModel.equals(other.cptModel))
			return false;
		if (cptSysSeq == null) {
			if (other.cptSysSeq != null)
				return false;
		} else if (!cptSysSeq.equals(other.cptSysSeq))
			return false;
		if (ctrprtyModel == null) {
			if (other.ctrprtyModel != null)
				return false;
		} else if (!ctrprtyModel.equals(other.ctrprtyModel))
			return false;
		if (ctryModel == null) {
			if (other.ctryModel != null)
				return false;
		} else if (!ctryModel.equals(other.ctryModel))
			return false;
		if (ctrySysSeq == null) {
			if (other.ctrySysSeq != null)
				return false;
		} else if (!ctrySysSeq.equals(other.ctrySysSeq))
			return false;
		if (cuModel == null) {
			if (other.cuModel != null)
				return false;
		} else if (!cuModel.equals(other.cuModel))
			return false;
		if (cuSysSeq == null) {
			if (other.cuSysSeq != null)
				return false;
		} else if (!cuSysSeq.equals(other.cuSysSeq))
			return false;
		if (custgrpModel == null) {
			if (other.custgrpModel != null)
				return false;
		} else if (!custgrpModel.equals(other.custgrpModel))
			return false;
		if (custgrpSysSeq == null) {
			if (other.custgrpSysSeq != null)
				return false;
		} else if (!custgrpSysSeq.equals(other.custgrpSysSeq))
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (eqtyPrcnt == null) {
			if (other.eqtyPrcnt != null)
				return false;
		} else if (!eqtyPrcnt.equals(other.eqtyPrcnt))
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
		if (gtpcode == null) {
			if (other.gtpcode != null)
				return false;
		} else if (!gtpcode.equals(other.gtpcode))
			return false;
		if (interfacecode == null) {
			if (other.interfacecode != null)
				return false;
		} else if (!interfacecode.equals(other.interfacecode))
			return false;
		if (isCustClfReq == null) {
			if (other.isCustClfReq != null)
				return false;
		} else if (!isCustClfReq.equals(other.isCustClfReq))
			return false;
		if (isCustgrpRevlReq == null) {
			if (other.isCustgrpRevlReq != null)
				return false;
		} else if (!isCustgrpRevlReq.equals(other.isCustgrpRevlReq))
			return false;
		if (isDistReq == null) {
			if (other.isDistReq != null)
				return false;
		} else if (!isDistReq.equals(other.isDistReq))
			return false;
		if (isGntr == null) {
			if (other.isGntr != null)
				return false;
		} else if (!isGntr.equals(other.isGntr))
			return false;
		if (isInsurer == null) {
			if (other.isInsurer != null)
				return false;
		} else if (!isInsurer.equals(other.isInsurer))
			return false;
		if (isLmtMutlp == null) {
			if (other.isLmtMutlp != null)
				return false;
		} else if (!isLmtMutlp.equals(other.isLmtMutlp))
			return false;
		if (isRbtPyable == null) {
			if (other.isRbtPyable != null)
				return false;
		} else if (!isRbtPyable.equals(other.isRbtPyable))
			return false;
		if (isRefrReq == null) {
			if (other.isRefrReq != null)
				return false;
		} else if (!isRefrReq.equals(other.isRefrReq))
			return false;
		if (isRiskCb == null) {
			if (other.isRiskCb != null)
				return false;
		} else if (!isRiskCb.equals(other.isRiskCb))
			return false;
		if (isUndrWrter == null) {
			if (other.isUndrWrter != null)
				return false;
		} else if (!isUndrWrter.equals(other.isUndrWrter))
			return false;
		if (iscbtierRevlReq == null) {
			if (other.iscbtierRevlReq != null)
				return false;
		} else if (!iscbtierRevlReq.equals(other.iscbtierRevlReq))
			return false;
		if (maxAmt == null) {
			if (other.maxAmt != null)
				return false;
		} else if (!maxAmt.equals(other.maxAmt))
			return false;
		if (maxBps == null) {
			if (other.maxBps != null)
				return false;
		} else if (!maxBps.equals(other.maxBps))
			return false;
		if (minAmt == null) {
			if (other.minAmt != null)
				return false;
		} else if (!minAmt.equals(other.minAmt))
			return false;
		if (minBps == null) {
			if (other.minBps != null)
				return false;
		} else if (!minBps.equals(other.minBps))
			return false;
		if (minFeeBpa == null) {
			if (other.minFeeBpa != null)
				return false;
		} else if (!minFeeBpa.equals(other.minFeeBpa))
			return false;
		if (oldCustgrpSysSeq == null) {
			if (other.oldCustgrpSysSeq != null)
				return false;
		} else if (!oldCustgrpSysSeq.equals(other.oldCustgrpSysSeq))
			return false;
		if (oldcbtierSysSeq == null) {
			if (other.oldcbtierSysSeq != null)
				return false;
		} else if (!oldcbtierSysSeq.equals(other.oldcbtierSysSeq))
			return false;
		if (phn1 == null) {
			if (other.phn1 != null)
				return false;
		} else if (!phn1.equals(other.phn1))
			return false;
		if (phn2 == null) {
			if (other.phn2 != null)
				return false;
		} else if (!phn2.equals(other.phn2))
			return false;
		if (prntCbSysSeq == null) {
			if (other.prntCbSysSeq != null)
				return false;
		} else if (!prntCbSysSeq.equals(other.prntCbSysSeq))
			return false;
		if (relatinshpMgr == null) {
			if (other.relatinshpMgr != null)
				return false;
		} else if (!relatinshpMgr.equals(other.relatinshpMgr))
			return false;
		if (ricCode == null) {
			if (other.ricCode != null)
				return false;
		} else if (!ricCode.equals(other.ricCode))
			return false;
		if (rskWtgFtr == null) {
			if (other.rskWtgFtr != null)
				return false;
		} else if (!rskWtgFtr.equals(other.rskWtgFtr))
			return false;
		if (solcyFactr == null) {
			if (other.solcyFactr != null)
				return false;
		} else if (!solcyFactr.equals(other.solcyFactr))
			return false;
		if (status != other.status)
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
		if (ucrModel == null) {
			if (other.ucrModel != null)
				return false;
		} else if (!ucrModel.equals(other.ucrModel))
			return false;
		if (ucrSysSeq == null) {
			if (other.ucrSysSeq != null)
				return false;
		} else if (!ucrSysSeq.equals(other.ucrSysSeq))
			return false;
		if (ucrbRewDte == null) {
			if (other.ucrbRewDte != null)
				return false;
		} else if (!ucrbRewDte.equals(other.ucrbRewDte))
			return false;
		if (useCtryRm == null) {
			if (other.useCtryRm != null)
				return false;
		} else if (!useCtryRm.equals(other.useCtryRm))
			return false;
		if (userModel == null) {
			if (other.userModel != null)
				return false;
		} else if (!userModel.equals(other.userModel))
			return false;
		if (userRelModel == null) {
			if (other.userRelModel != null)
				return false;
		} else if (!userRelModel.equals(other.userRelModel))
			return false;
		if (versionNo != other.versionNo)
			return false;
		if (wwid == null) {
			if (other.wwid != null)
				return false;
		} else if (!wwid.equals(other.wwid))
			return false;
		if (zpcode == null) {
			if (other.zpcode != null)
				return false;
		} else if (!zpcode.equals(other.zpcode))
			return false;
		return true;
	}



	@Override
	public String toString() {
		return "CounterPartyModel [sysSeq=" + sysSeq + ", interfacecode=" + interfacecode + ", gid=" + gid
				+ ", ctrySysSeq=" + ctrySysSeq + ", ctryModel=" + ctryModel + ", cpSysSeq=" + cpSysSeq + ", cpModel="
				+ cpModel + ", custgrpSysSeq=" + custgrpSysSeq + ", cptModel=" + cptModel + ", cbtierModel="
				+ cbtierModel + ", ucrSysSeq=" + ucrSysSeq + ", ucrModel=" + ucrModel + ", custgrpModel=" + custgrpModel
				+ ", cbtype=" + cbtype + ", cptSysSeq=" + cptSysSeq + ", ctrprtyModel=" + ctrprtyModel
				+ ", prntCbSysSeq=" + prntCbSysSeq + ", eqtyPrcnt=" + eqtyPrcnt + ", rskWtgFtr=" + rskWtgFtr
				+ ", ucrbRewDte=" + ucrbRewDte + ", isGntr=" + isGntr + ", isInsurer=" + isInsurer + ", cuSysSeq="
				+ cuSysSeq + ", cuModel=" + cuModel + ", isRbtPyable=" + isRbtPyable + ", solcyFactr=" + solcyFactr
				+ ", ccidCode=" + ccidCode + ", ricCode=" + ricCode + ", add1=" + add1 + ", add2=" + add2 + ", add3="
				+ add3 + ", zpcode=" + zpcode + ", contctPersn=" + contctPersn + ", userModel=" + userModel + ", phn1="
				+ phn1 + ", phn2=" + phn2 + ", fax=" + fax + ", swiftCode=" + swiftCode + ", telex=" + telex
				+ ", email=" + email + ", minFeeBpa=" + minFeeBpa + ", isUndrWrter=" + isUndrWrter + ", wwid=" + wwid
				+ ", gtpcode=" + gtpcode + ", status=" + status + ", statusModel=" + statusModel + ", versionNo="
				+ versionNo + ", isCustClfReq=" + isCustClfReq + ", isRiskCb=" + isRiskCb + ", isDistReq=" + isDistReq
				+ ", agrmtCode=" + agrmtCode + ", cbcode=" + cbcode + ", cbname=" + cbname + ", isLmtMutlp="
				+ isLmtMutlp + ", cbtierSysSeq=" + cbtierSysSeq + ", isRefrReq=" + isRefrReq + ", minBps=" + minBps
				+ ", maxBps=" + maxBps + ", ccySysSeq=" + ccySysSeq + ", minAmt=" + minAmt + ", maxAmt=" + maxAmt
				+ ", relatinshpMgr=" + relatinshpMgr + ", userRelModel=" + userRelModel + ", useCtryRm=" + useCtryRm
				+ ", oldcbtierSysSeq=" + oldcbtierSysSeq + ", iscbtierRevlReq=" + iscbtierRevlReq
				+ ", oldCustgrpSysSeq=" + oldCustgrpSysSeq + ", isCustgrpRevlReq=" + isCustgrpRevlReq + ", agrmtModel="
				+ agrmtModel + ", agrmtSysSeq=" + agrmtSysSeq + "]";
	}
	

	
	

}
