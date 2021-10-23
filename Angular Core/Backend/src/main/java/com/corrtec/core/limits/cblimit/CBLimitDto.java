package com.corrtec.core.limits.cblimit;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

/**
 * @author SGD
 *
 */

public class CBLimitDto {

	private Long sysSeq;
	
	@NotNull
	private Long cbSysSeq;
	
	private String cbCode;
	
	private String cbName;
	
	private String parentCBCode;
	
	private String parentCBName;

	private Long ctrySysSeq;
	
	private Long ccySysSeq;
	
	private BigDecimal ccyRate;
		
	private String ccyCode;
	
	private Long cuSysSeq;
	
	private String cuName;
	
	private Date expireOn;
	
	private Byte isAutoAppAllow;
	
	private Byte isAutpLiqd;
	
	private Byte isRestrict;
	
	private Byte isUnlmtd;
	
	private Long leSysSeq;
	
	private String leName;
	
	private String lmtComments; 

	private String lmtGenRestrc; 

	private String lmtStdRestrc; 
	
	private Date reviewOn;

	///
	private Byte limitNature;
	            
	private int committedLimitCcySysSeq;

	private BigDecimal committedLimitCcyRate;
	
	private String committedLimitCcyCode;

	private BigDecimal committedLimitAmt;

	private BigDecimal committedLimitAmtCV;
	
	private String committedLimitComments;
	
	private Byte limitMultiplier;
	
	///
	
	private int status;
	
	private String statusDescr;
	
	private int versionNo;


	public CBLimitDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}


	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}


	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getCbSysSeq() {
		return cbSysSeq;
	}


	public void setCbSysSeq(Long cbSysSeq) {
		this.cbSysSeq = cbSysSeq;
	}


	public String getCbCode() {
		return cbCode;
	}


	public void setCbCode(String cbCode) {
		this.cbCode = cbCode;
	}


	public String getCbName() {
		return cbName;
	}


	public void setCbName(String cbName) {
		this.cbName = cbName;
	}


	public String getParentCBCode() {
		return parentCBCode;
	}


	public void setParentCBCode(String parentCBCode) {
		this.parentCBCode = parentCBCode;
	}


	public String getParentCBName() {
		return parentCBName;
	}


	public void setParentCBName(String parentCBName) {
		this.parentCBName = parentCBName;
	}


	public Long getCcySysSeq() {
		return ccySysSeq;
	}


	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}


	public BigDecimal getCcyRate() {
		return ccyRate;
	}


	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}


	public String getCcyCode() {
		return ccyCode;
	}


	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}


	public Long getCuSysSeq() {
		return cuSysSeq;
	}


	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}


	public String getCuName() {
		return cuName;
	}


	public void setCuName(String cuName) {
		this.cuName = cuName;
	}


	public Date getExpireOn() {
		return expireOn;
	}


	public void setExpireOn(Date expireOn) {
		this.expireOn = expireOn;
	}


	public Byte getIsAutoAppAllow() {
		return isAutoAppAllow;
	}


	public void setIsAutoAppAllow(Byte isAutoAppAllow) {
		this.isAutoAppAllow = isAutoAppAllow;
	}


	public Byte getIsAutpLiqd() {
		return isAutpLiqd;
	}


	public void setIsAutpLiqd(Byte isAutpLiqd) {
		this.isAutpLiqd = isAutpLiqd;
	}


	public Byte getIsRestrict() {
		return isRestrict;
	}


	public void setIsRestrict(Byte isRestrict) {
		this.isRestrict = isRestrict;
	}


	public Byte getIsUnlmtd() {
		return isUnlmtd;
	}


	public void setIsUnlmtd(Byte isUnlmtd) {
		this.isUnlmtd = isUnlmtd;
	}


	public Long getLeSysSeq() {
		return leSysSeq;
	}


	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}


	public String getLeName() {
		return leName;
	}


	public void setLeName(String leName) {
		this.leName = leName;
	}


	public String getLmtComments() {
		return lmtComments;
	}


	public void setLmtComments(String lmtComments) {
		this.lmtComments = lmtComments;
	}


	public String getLmtGenRestrc() {
		return lmtGenRestrc;
	}


	public void setLmtGenRestrc(String lmtGenRestrc) {
		this.lmtGenRestrc = lmtGenRestrc;
	}


	public String getLmtStdRestrc() {
		return lmtStdRestrc;
	}


	public void setLmtStdRestrc(String lmtStdRestrc) {
		this.lmtStdRestrc = lmtStdRestrc;
	}


	public Date getReviewOn() {
		return reviewOn;
	}


	public void setReviewOn(Date reviewOn) {
		this.reviewOn = reviewOn;
	}


	public Byte getLimitNature() {
		return limitNature;
	}


	public void setLimitNature(Byte limitNature) {
		this.limitNature = limitNature;
	}


	public int getCommittedLimitCcySysSeq() {
		return committedLimitCcySysSeq;
	}


	public void setCommittedLimitCcySysSeq(int committedLimitCcySysSeq) {
		this.committedLimitCcySysSeq = committedLimitCcySysSeq;
	}


	public BigDecimal getCommittedLimitCcyRate() {
		return committedLimitCcyRate;
	}


	public void setCommittedLimitCcyRate(BigDecimal committedLimitCcyRate) {
		this.committedLimitCcyRate = committedLimitCcyRate;
	}


	public String getCommittedLimitCcyCode() {
		return committedLimitCcyCode;
	}


	public void setCommittedLimitCcyCode(String committedLimitCcyCode) {
		this.committedLimitCcyCode = committedLimitCcyCode;
	}


	public BigDecimal getCommittedLimitAmt() {
		return committedLimitAmt;
	}


	public void setCommittedLimitAmt(BigDecimal committedLimitAmt) {
		this.committedLimitAmt = committedLimitAmt;
	}


	public BigDecimal getCommittedLimitAmtCV() {
		return committedLimitAmtCV;
	}


	public void setCommittedLimitAmtCV(BigDecimal committedLimitAmtCV) {
		this.committedLimitAmtCV = committedLimitAmtCV;
	}


	public String getCommittedLimitComments() {
		return committedLimitComments;
	}


	public void setCommittedLimitComments(String committedLimitComments) {
		this.committedLimitComments = committedLimitComments;
	}


	public Byte getLimitMultiplier() {
		return limitMultiplier;
	}


	public void setLimitMultiplier(Byte limitMultiplier) {
		this.limitMultiplier = limitMultiplier;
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

}
