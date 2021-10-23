package com.corrtec.core.limits.ctrylimitsetup.ctrylimittypeinfo;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

public class CtryLimitTypeInfoDetailDto {
	
	
	private Long sysSeq;
	
	private Long ctryLmtSysSeq;
	
	private Integer ctryLmtVersionNo;
	
	private Long lmtTypeSysSeq;
	
	private String lmtTypeCode;
	
	private String lmtTypeName;
		
	private String accountNo;
	
	private Long secLmtTypeSysSeq;
	
	private String secLmtTypeCode;
	
	private String secLmtTypeName;

	private Long thersholdPercnt;
	
	private Long ccySysSeq;
	
	private String ccyCode;
	
	private String ccyName;
	
	private Byte isLmtShared;
	
	private String gfid;
	
	private Byte shareLmtOptions;
	
	private String lmtKey;
	
	private Long hierarchy;
	
	private String code;
	
	private String codeValue;
	
	private String codeValueDesc;
	
	private String codeValueSysSeq;
	
	private Long lmtEntitySysSeq;
	
	private Integer thersholdType;
	
	private String hierarchyList;
	
	private BigDecimal totalSharedAmt;
	
	private BigDecimal totalSharedAmtCV;

	private int versionNo;
	
	private int status;
	
	private String statusDescr;
	
	private Date expireOn; 
	
	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	

	public Long getCtryLmtSysSeq() {
		return ctryLmtSysSeq;
	}

	public void setCtryLmtSysSeq(Long cbLmtSysSeq) {
		this.ctryLmtSysSeq = cbLmtSysSeq;
	}

	
	
	public Integer getCtryLmtVersionNo() {
		return ctryLmtVersionNo;
	}

	public void setCtryLmtVersionNo(Integer cbLmtVersionNo) {
		this.ctryLmtVersionNo = cbLmtVersionNo;
	}

	public Long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(Long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}

	public String getLmtTypeCode() {
		return lmtTypeCode;
	}

	public void setLmtTypeCode(String lmtTypeCode) {
		this.lmtTypeCode = lmtTypeCode;
	}

	public String getLmtTypeName() {
		return lmtTypeName;
	}

	public void setLmtTypeName(String lmtTypeName) {
		this.lmtTypeName = lmtTypeName;
	}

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

	public String getSecLmtTypeCode() {
		return secLmtTypeCode;
	}

	public void setSecLmtTypeCode(String secLmtTypeCode) {
		this.secLmtTypeCode = secLmtTypeCode;
	}

	public String getSecLmtTypeName() {
		return secLmtTypeName;
	}

	public void setSecLmtTypeName(String secLmtTypeName) {
		this.secLmtTypeName = secLmtTypeName;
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

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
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

	public BigDecimal getTotalSharedAmt() {
		return totalSharedAmt;
	}

	public void setTotalSharedAmt(BigDecimal totalSharedAmt) {
		this.totalSharedAmt = totalSharedAmt;
	}
	
	

	public String getHierarchyList() {
		return hierarchyList;
	}

	public void setHierarchyList(String hierarchyList) {
		this.hierarchyList = hierarchyList;
	}

	public BigDecimal getTotalSharedAmtCV() {
		return totalSharedAmtCV;
	}

	public void setTotalSharedAmtCV(BigDecimal totalSharedAmtCV) {
		this.totalSharedAmtCV = totalSharedAmtCV;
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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public Date getExpireOn() {
		return expireOn;
	}

	public void setExpireOn(Date expireOn) {
		this.expireOn = expireOn;
	}
	
	

}
