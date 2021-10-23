package com.corrtec.core.setup.counterparty;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.country.CountryCUGridDto;

/**
 * This is the Dto for the Detail screen of the business entity 'Counter Party' 
 * <br> It contains data attributes which are required on the UI detail screen.
 * @author Natesh Kumar
 * @see com.corrtec.core.setup.counterparty.CounterPartyModel
 */
public class CounterPartyDetailDto {

	private long sysSeq;

	//@Pattern(regexp="^[A-Za-z0-9]*$", message="{counterparty.interfacecode.pattern}")
	@Size(max=16, message="{counterparty.interfacecode.size}")
//	@NotBlank(message="{counterparty.interfacecode.notBlank}")
	private String interfacecode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.gid.pattern}")
	@Size(max=12, message="{counterparty.gid.size}")
//	@NotBlank(message="{counterparty.gid.notBlank}")
	private String gid;

	private Long ctrySysSeq;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.ctryCode.pattern}")
	//@Size( max=2, message="{counterparty.ctryCode.size}")
	@NotBlank(message="{counterparty.ctryCode.notBlank}")
	private String ctryCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.ctryRiskType.pattern}")
	private String ctryRiskType;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.ctryName.pattern}")
//	@Size( max=35, message="{counterparty.siteCode.size}")
	private String ctryName;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.cptypeName.pattern}")
	//@Size(max=60, message="{counterparty.cptypeName.size}")
	
	private String cptypeName;
	
	private String cbtierName;

	private String cbtierCode;
	
	private Long cpSysSeq;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.cpCode.pattern}")
	//@Size( max=3, message="{counterparty.cpCode.size}")
	//@NotBlank(message="{counterparty.cpCode.notBlank}")
	private String cpCode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.cpName.pattern}")
	private String cpName;
	
	private Long custgrpSysSeq;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.custgrpName.pattern}")
	@NotBlank(message="{counterparty.custgrpName.notBlank}")
	private String custgrpName;

	private String cbtype;
	
	private int cpActAs;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isGntr.pattern}")	
	//@Range(min=0, max=1, message="{riskfeetype.isGntr.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isGntr.notNull}")	
	private Byte isGntr;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isInsurer.pattern}")	
	//@Range(min=0, max=1, message="{riskfeetype.isInsurer.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isInsurer.notNull}")
	private Byte isInsurer;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isRbtPyable.pattern}")	
	//@Range(min=0, max=1, message="{riskfeetype.isRbtPyable.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isRbtPyable.notNull}")
	private Byte isRbtPyable;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isUndrWrter.pattern}")	
	//@Range(min=0, max=1, message="{riskfeetype.isUndrWrter.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isUndrWrter.notNull}")
	private Byte isUndrWrter;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isRefrReq.pattern}")	
	///@Range(min=0, max=1, message="{riskfeetype.isRefrReq.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isRefrReq.notNull}")
	private Byte isRefrReq;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.useCtryRm.pattern}")	
	///@Range(min=0, max=1, message="{riskfeetype.useCtryRm.zeroOrOne}")
//	@NotNull(message="{riskfeetype.useCtryRm.notNull}")
	private Byte useCtryRm;
	
	private Long cptSysSeq;

	private Long prntCbSysSeq;

//	@DecimalMax("100")
	//@Pattern(regexp="^\\d*\\.\\d{0,3}$", message="{counterparty.eqtyPrcnt.pattern}")
//	@PositiveOrZero(message = "{counterparty.eqtyPrcnt.positiveorzero}")
	private BigDecimal eqtyPrcnt;
	
	private Long rskWtgFtr;
	
	private Long ucrSysSeq;
	
	private String ucrDescr;
	
	private Date ucrbRewDte;
		
	private Long cuSysSeq;
	
	private String cuCode;
	
	private String cuName;
	
	//@DecimalMax("100")
	//@Pattern(regexp="^\\d*\\.\\d{0,3}$", message="{counterparty.solcyFactr.pattern}")
	//@PositiveOrZero(message = "{counterparty.solcyFactr.positiveorzero}")
	private BigDecimal solcyFactr;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.ccidCode.pattern}")
	//@Size( max=32, message="{counterparty.ccidCode.size}")
	//@NotBlank(message="{counterparty.ccidCode.notBlank}")
	private String ccidCode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.ricCode.pattern}")
	//@Size(max=0, message="{counterparty.ricCode.size}")
	private String ricCode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.add1.pattern}")
	@Size( max=35, message="{counterparty.add1.size}")
	//@NotBlank(message="{counterparty.add1.notBlank}")
	private String add1;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.add2.pattern}")
	@Size( max=35, message="{counterparty.add2.size}")
	//@NotBlank(message="{counterparty.add2.notBlank}")
	private String add2;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.add3.pattern}")
	@Size(max=35, message="{counterparty.add3.size}")
	//@NotBlank(message="{counterparty.add3.notBlank}")
	private String add3;

	//@Pattern(regexp="^\\d{5,16}$", message="{counterparty.zpcode.pattern}")
	//@Size( max=15, message="{counterparty.zpcode.size}")
	//@NotBlank(message="{counterparty.zpcode.notBlank}")
	private String zpcode;

	//@Pattern(regexp="^[A-za-z]*$", message="{counterparty.contctPersn.pattern}")
	//@Size( max=35, message="{counterparty.contctPersn.size}")
	//@NotBlank(message="{counterparty.contctPersn.notBlank}")
	private Long contctPersn;


	//@Pattern(regexp="^[\\+*\\s*(\\d{2})*\\s*\\-*\\s*\\d{3}\\s*\\-*\\s*\\d{7}]*$", message="{counterparty.phn1.pattern}")
	//@Size( max=15, message="{counterparty.phn1.size}")
	//@NotBlank(message="{counterparty.phn1.notBlank}")
	private String phn1;

	//@Pattern(regexp="^[\\+*\\s*(\\d{2})*\\s*\\-*\\s*\\d{3}\\s*\\-*\\s*\\d{7}]*$", message="{counterparty.phn1.pattern}")
	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.phn2.pattern}")
	//@Size( max=15, message="{counterparty.phn2.size}")
	//@NotBlank(message="{counterparty.phn2.notBlank}")
	private String phn2;

	//@Pattern(regexp="^(\\+?\\d{1,}(\\s?|\\-?)\\d*(\\s?|\\-?)\\(?\\d{2,}\\)?(\\s?|\\-?)\\d{3,}\\s?\\d{3,})$", message="{counterparty.fax.pattern}")
	//@Size( max=16, message="{counterparty.fax.size}")
	//@NotBlank(message="{counterparty.fax.notBlank}")
	private String fax;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.swiftCode.pattern}")
	//@Size( max=32, message="{counterparty.swiftCode.size}")
	//@NotBlank(message="{counterparty.swiftCode.notBlank}")
	private String swiftCode;

	//@Pattern(regexp="^\\d{5,16}$", message="{counterparty.telex.pattern}")
	//@Size( max=15, message="{counterparty.telex.size}")
	//@NotBlank(message="{counterparty.telex.notBlank}")
	private String telex;

	 @Email(message="{counterparty.email.email}")
	//@Size( max=50, message="{counterparty.email.size}")
	//@NotBlank(message="{counterparty.email.notBlank}")
	private String email;
	
	private Long minFeeBpa;

	//@Pattern(regexp="^\\d*$", message="{counterparty.wwid.pattern}")
	//@Size( max=15, message="{counterparty.wwid.size}")
	//@NotBlank(message="{counterparty.wwid.notBlank}")
	private String wwid;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.gtpcode.pattern}")
	//@Size( max=32, message="{counterparty.gtpcode.size}")
	//@NotBlank(message="{counterparty.gtpcode.notBlank}")
	private String gtpcode;

	//@NotNull(message="{counterparty.status.notNull}")
	private int status;
	
	private String statusDescr;
	
	private int versionNo;
	
	private Long isCustClfReq;
	
	private Long isRiskCb;
	
	private Long isDistReq;
	
	private String agrmtCode;
	
	private String  agrmtName;
	
	public Long getAgrmtSysSeq() {
		return agrmtSysSeq;
	}

	public void setAgrmtSysSeq(Long agrmtSysSeq) {
		this.agrmtSysSeq = agrmtSysSeq;
	}

	private Long agrmtSysSeq;

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{counterparty.siteCode.pattern}")
	@Size( max=16, message="{counterparty.siteCode.size}")
	@NotBlank(message="{counterparty.siteCode.notBlank}")
	private String cbcode;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	@Size( max=65, message="{counterparty.siteCode.size}")
	@NotBlank(message="{counterparty.siteCode.notBlank}")
	private String cbname;
	
	private Long isLmtMutlp;
	
	private Long cbtierSysSeq;

	private BigDecimal minBps;
	
	private BigDecimal maxBps;
	
	private Long ccySysSeq;
	
	private BigDecimal minAmt;
	
	private BigDecimal maxAmt;

	//@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	//@Size( max=65, message="{counterparty.siteCode.size}")
	//@NotBlank(message="{counterparty.siteCode.notBlank}")
	private Long relatinshpMgr;

	private Long oldcbtierSysSeq;
	
	private Long iscbtierRevlReq;
	
	private String oldCustgrpSysSeq;
	
	private Long isCustgrpRevlReq;

	private String subsdryOf;
	
	private String branchCode;
	
	private String branchName;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	private String prntCtryRskType;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	private String prntCtryCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	private String prntCtryName;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	private String prntCpCode;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{counterparty.siteCode.pattern}")
	private String prntCpName;
	
	private List<CountryCUGridDto> controllingUnitsList;
	
	
	private String relatinshpMgrName;
	
	
	private String cntctPersonName;
	
	
	
	public CounterPartyDetailDto() {
	}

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

	public List<CountryCUGridDto> getControllingUnitsList() {
		return controllingUnitsList;
	}


	public String getSubsdryOf() {
		return subsdryOf;
	}

	public String getRelatinshpMgrName() {
		return relatinshpMgrName;
	}

	public void setRelatinshpMgrName(String relatinshpMgrName) {
		this.relatinshpMgrName = relatinshpMgrName;
	}

	public String getCntctPersonName() {
		return cntctPersonName;
	}

	public void setCntctPersonName(String cntctPersonName) {
		this.cntctPersonName = cntctPersonName;
	}

	public void setSubsdryOf(String subsdryOf) {
		this.subsdryOf = subsdryOf;
	}

	public void setControllingUnitsList(List<CountryCUGridDto> controllingUnitsList) {
		this.controllingUnitsList = controllingUnitsList;
	}

	public String getGid() {
		return gid;
	}

	public void setGid(String gid) {
		this.gid = gid;
	}

	public String getCtryRiskType() {
		return ctryRiskType;
	}

	public String getCptypeName() {
		return cptypeName;
	}

	public void setCptypeName(String cptypeName) {
		this.cptypeName = cptypeName;
	}

	public String getCbtierName() {
		return cbtierName;
	}

	public void setCbtierName(String cbtierName) {
		this.cbtierName = cbtierName;
	}

	public String getCbtierCode() {
		return cbtierCode;
	}

	public void setCbtierCode(String cbtierCode) {
		this.cbtierCode = cbtierCode;
	}

	public void setCtryRiskType(String ctryRiskType) {
		this.ctryRiskType = ctryRiskType;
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

	public Long getCustgrpSysSeq() {
		return custgrpSysSeq;
	}

	public void setCustgrpSysSeq(Long custgrpSysSeq) {
		this.custgrpSysSeq = custgrpSysSeq;
	}

	public String getCustgrpName() {
		return custgrpName;
	}

	public void setCustgrpName(String custgrpName) {
		this.custgrpName = custgrpName;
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

	public Long getPrntCbSysSeq() {
		return prntCbSysSeq;
	}

	public void setPrntCbSysSeq(Long prntCbSysSeq) {
		this.prntCbSysSeq = prntCbSysSeq;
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

	public int getCpActAs() {
		return cpActAs;
	}

	public void setCpActAs(int cpActAs) {
		this.cpActAs = cpActAs;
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

	public Long getUcrSysSeq() {
		return ucrSysSeq;
	}

	public void setUcrSysSeq(Long ucrSysSeq) {
		this.ucrSysSeq = ucrSysSeq;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}


	public String getPrntCtryRskType() {
		return prntCtryRskType;
	}
	

	public void setPrntCtryRskType(String prntCtryRskType) {
		this.prntCtryRskType = prntCtryRskType;
	}

	public String getPrntCtryCode() {
		return prntCtryCode;
	}


	public void setPrntCtryCode(String prntCtryCode) {
		this.prntCtryCode = prntCtryCode;
	}

	public String getPrntCtryName() {
		return prntCtryName;
	}

	public void setPrntCtryName(String prntCtryName) {
		this.prntCtryName = prntCtryName;
	}

	public String getPrntCpCode() {
		return prntCpCode;
	}

	public void setPrntCpCode(String prntCpCode) {
		this.prntCpCode = prntCpCode;
	}

	public String getPrntCpName() {
		return prntCpName;
	}


	public void setPrntCpName(String prntCpName) {
		this.prntCpName = prntCpName;
	}


	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public BigDecimal getEqtyPrcnt() {
		return eqtyPrcnt;
	}

	public void setEqtyPrcnt(BigDecimal eqtyPrcnt) {
		this.eqtyPrcnt = eqtyPrcnt;
	}

	public BigDecimal getSolcyFactr() {
		return solcyFactr;
	}

	public void setSolcyFactr(BigDecimal solcyFactr) {
		this.solcyFactr = solcyFactr;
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

	public String getUcrDescr() {
		return ucrDescr;
	}

	public void setUcrDescr(String ucrDescr) {
		this.ucrDescr = ucrDescr;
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

	

	public String getStatusDescr() {
		return statusDescr;
	}


	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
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

	public Byte getIsRbtPyable() {
		return isRbtPyable;
	}

	public void setIsRbtPyable(Byte isRbtPyable) {
		this.isRbtPyable = isRbtPyable;
	}

	public Byte getIsUndrWrter() {
		return isUndrWrter;
	}

	public void setIsUndrWrter(Byte isUndrWrter) {
		this.isUndrWrter = isUndrWrter;
	}

	public Byte getIsRefrReq() {
		return isRefrReq;
	}

	public void setIsRefrReq(Byte isRefrReq) {
		this.isRefrReq = isRefrReq;
	}

	public Byte getUseCtryRm() {
		return useCtryRm;
	}

	public void setUseCtryRm(Byte useCtryRm) {
		this.useCtryRm = useCtryRm;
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

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}


	public Long getRelatinshpMgr() {
		return relatinshpMgr;
	}

	public void setRelatinshpMgr(Long relatinshpMgr) {
		this.relatinshpMgr = relatinshpMgr;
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

	public String getAgrmtName() {
		return agrmtName;
	}

	public void setAgrmtName(String agrmtName) {
		this.agrmtName = agrmtName;
	}
	
	
}
