package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.setup.currency.CurrencyModel;

@Entity
@Table(name="CTRY_LIMIT_TYPE_INFO", schema = "crlmtadmin")
public class CtryLimitTypeInfoModel  extends BaseModel{
	
	@Id
	//@GeneratedValue (strategy = GenerationType.AUTO)
	@Column(name ="CTRY_LIMIT_TYPE_INFO_SYS_SEQ")
	private Long sysSeq;
	

	@Column(name ="CTRY_LIMIT_SYS_SEQ")
	private Long masterLmtSysSeq;
	
//	@ManyToOne(optional=true)
//	@JoinColumn(name="CB_LIMIT_UV_SYS_SEQ", referencedColumnName="CB_LIMIT_UV_SYS_SEQ", insertable=false, updatable=false)
//	private CBLimitModel cbLmtUVModel;
	
	
	
	@Column(name ="LMT_TYPE_SYS_SEQ")
	private Long lmtTypeSysSeq;
	
	
	
	@Column(name ="ACCOUNT_NO")
	private String accountNo;
	
	@Column(name ="SEC_LMT_TYPE_SYS_SEQ")
	private Long secLmtTypeSysSeq;
	
	@Column(name ="THRSHLD_PCNT")
	private Long thersholdPercnt;
	
	
	@Column(name ="CCY_SYS_SEQ")
	private Long ccySysSeq;
	
	@Column(name ="IS_LMT_SHARED")
	private Byte isLmtShared;
	
	
	@Column(name ="GFID")
	private String gfid;
	
	@Column(name="SHARE_LMT_OPTIONS ")
	private Byte shareLmtOptions;
	
	
	@Column(name = "LMT_KEY")
	private String lmtKey;


	@Column(name = "HIERARCHY")
	private Long hierarchy;	


	@Column(name = "CODE")
	private String code;
		
		
	@Column(name = "CODE_VALUE")
	private String codeValue;
		

	@Column(name = "CODE_VALUE_DESC")
	private String codeValueDesc;
	
	@Column(name = "CODE_VALUE_SYS_SEQ")
	private String codeValueSysSeq;
	
	
	@Column(name = "LMT_ENTY_SYS_SEQ")
	private Long lmtEntitySysSeq;
	
	@Column(name = "THRSHLD_TYP")
	private Integer thersholdType;
	
	@Column(name = "HIERARCHY_LIST")
	private String hierarchyList;
	

	@Column(name = "VERSION_NO")
	private int versionNo;
	
	@Column(name = "STATUS")
	private int status;
	
	@Column(name = "EXPIREON")
	private Date expireOn; 
	
	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", 
	insertable = false, updatable = false)
	private StatusModel statusModel;


	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="LMT_TYPE_SYS_SEQ", referencedColumnName="LMT_TYPE_SYS_SEQ", insertable=false, updatable=false)
	private SysLimittypeModel sysLimittypeModel;

	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="SEC_LMT_TYPE_SYS_SEQ", referencedColumnName="LMT_TYPE_SYS_SEQ", insertable=false, updatable=false)
	private SysLimittypeModel secLimittypeModel;
	
	@ManyToOne(optional=true, fetch = FetchType.LAZY)
	@JoinColumn(name="CCY_SYS_SEQ",referencedColumnName="CCY_SYS_SEQ",insertable=false,updatable=false)
	private CurrencyModel currencyModel;
	
	//@OneToMany(mappedBy = "ctryLimitTypeInfoModel", cascade = CascadeType.ALL)
	//private List<CtryLimitDetailModel> ctryLimitDetailModel;

	
	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	
	public Long getMasterLmtSysSeq() {
		return masterLmtSysSeq;
	}


	public void setMasterLmtSysSeq(Long masterLmtSysSeq) {
		this.masterLmtSysSeq = masterLmtSysSeq;
	}


//	public Long getCbTypeSysSeq() {
//		return lmtTypeSysSeq;
//	}
//
//
//	public void setCbTypeSysSeq(Long lmtTypeSysSeq) {
//		this.lmtTypeSysSeq = lmtTypeSysSeq;
//	}


	public String getAccountNo() {
		return accountNo;
	}


	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}


	public Long getSecLmtTypeSysSeq() {
		return secLmtTypeSysSeq;
	}


	public void setSecLmtTypeSysSeq(Long secLmtTypeSysSeq) {
		this.secLmtTypeSysSeq = secLmtTypeSysSeq;
	}


	public Long getThersholdPercnt() {
		return thersholdPercnt;
	}


	public void setThersholdPercnt(Long thersholdPercnt) {
		this.thersholdPercnt = thersholdPercnt;
	}


	public Long getCcySysSeq() {
		return ccySysSeq;
	}


	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}


	public Byte getIsLmtShared() {
		return isLmtShared;
	}


	public void setIsLmtShared(Byte isLmtShared) {
		this.isLmtShared = isLmtShared;
	}


	public String getGfid() {
		return gfid;
	}


	public void setGfid(String gfid) {
		this.gfid = gfid;
	}


	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}


	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}


	public SysLimittypeModel getSysLimittypeModel() {
		return sysLimittypeModel;
	}


	public void setSysLimittypeModel(SysLimittypeModel sysLimittypeModel) {
		this.sysLimittypeModel = sysLimittypeModel;
	}


	public SysLimittypeModel getSecLimittypeModel() {
		return secLimittypeModel;
	}


	public void setSecLimittypeModel(SysLimittypeModel secLimittypeModel) {
		this.secLimittypeModel = secLimittypeModel;
	}


	public CurrencyModel getCurrencyModel() {
		return currencyModel;
	}


	public void setCurrencyModel(CurrencyModel currencyModel) {
		this.currencyModel = currencyModel;
	}


	public Byte getShareLmtOptions() {
		return shareLmtOptions;
	}


	public void setShareLmtOptions(Byte shareLmtOptions) {
		this.shareLmtOptions = shareLmtOptions;
	}


	public String getLmtKey() {
		return lmtKey;
	}


	public void setLmtKey(String lmtKey) {
		this.lmtKey = lmtKey;
	}


	public Long getHierarchy() {
		return hierarchy;
	}


	public void setHierarchy(Long hierarchy) {
		this.hierarchy = hierarchy;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getCodeValue() {
		return codeValue;
	}


	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}


	public String getCodeValueDesc() {
		return codeValueDesc;
	}


	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
	}


	public String getCodeValueSysSeq() {
		return codeValueSysSeq;
	}


	public void setCodeValueSysSeq(String codeValueSysSeq) {
		this.codeValueSysSeq = codeValueSysSeq;
	}


	public Long getLmtEntitySysSeq() {
		return lmtEntitySysSeq;
	}


	public void setLmtEntitySysSeq(Long lmtEntitySysSeq) {
		this.lmtEntitySysSeq = lmtEntitySysSeq;
	}


	public Integer getThersholdType() {
		return thersholdType;
	}


	public void setThersholdType(Integer thersholdType) {
		this.thersholdType = thersholdType;
	}
	
	


//	public List<CtryLimitDetailModel> getCtryLimitDetailModel() {
//		return ctryLimitDetailModel;
//	}
//
//
//	public void setCtryLimitDetailModel(List<CtryLimitDetailModel> cbLimitDetailModel) {
//		this.ctryLimitDetailModel = cbLimitDetailModel;
//	}


	public String getHierarchyList() {
		return hierarchyList;
	}


	public void setHierarchyList(String hierarchyList) {
		this.hierarchyList = hierarchyList;
	}


	public int getVersionNo() {
		return versionNo;
	}


	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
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


	public Date getExpireOn() {
		return expireOn;
	}


	public void setExpireOn(Date expireOn) {
		this.expireOn = expireOn;
	}


	



}
