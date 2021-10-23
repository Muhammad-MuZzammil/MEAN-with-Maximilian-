package com.corrtec.core.limits.ctrylimitsetup.ctrylimitshare;

import java.io.Serializable;
import java.math.BigDecimal;

@SuppressWarnings("serial")
public class CtryLimitShareDto implements Serializable {

	private Long sysSeq;

	private Byte isShare;

	private Long siteSysSeq;

	private String siteName;

	private Byte isLimitCap;

	private Long ctryLmtDetailSysSeq;

	private String ctryLimitDetailCodeValueDescr;

	private BigDecimal amount;

	private BigDecimal amountCV;

	private Byte reservationType;

	private Integer versionNo;

	private Integer status;

	private String statusDescr;

	public CtryLimitShareDto() {
		super();
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Byte getIsShare() {
		return isShare;
	}

	public void setIsShare(Byte isShare) {
		this.isShare = isShare;
	}

	public Long getSiteSysSeq() {
		return siteSysSeq;
	}

	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public Byte getIsLimitCap() {
		return isLimitCap;
	}

	public void setIsLimitCap(Byte isLimitCap) {
		this.isLimitCap = isLimitCap;
	}

	public Long getCtryLmtDetailSysSeq() {
		return ctryLmtDetailSysSeq;
	}

	public void setCtryLmtDetailSysSeq(Long ctryLmtDetailSysSeq) {
		this.ctryLmtDetailSysSeq = ctryLmtDetailSysSeq;
	}

	public String getCtryLimitDetailCodeValueDescr() {
		return ctryLimitDetailCodeValueDescr;
	}

	public void setCtryLimitDetailCodeValueDescr(String ctryLimitDetailCodeValueDescr) {
		this.ctryLimitDetailCodeValueDescr = ctryLimitDetailCodeValueDescr;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getAmountCV() {
		return amountCV;
	}

	public void setAmountCV(BigDecimal amountCV) {
		this.amountCV = amountCV;
	}

	public Byte getReservationType() {
		return reservationType;
	}

	public void setReservationType(Byte reservationType) {
		this.reservationType = reservationType;
	}

	public Integer getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(Integer versionNo) {
		this.versionNo = versionNo;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}


	
}
