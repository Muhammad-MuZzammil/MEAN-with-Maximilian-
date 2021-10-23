package com.corrtec.core.limits.cblimitshare;

import java.io.Serializable;
import java.math.BigDecimal;

@SuppressWarnings("serial")
public class CBLimitShareDto implements Serializable {

	private Long sysSeq;

	private Byte isShare;

	private Long siteSysSeq;

	private String siteName;

	private Byte isLimitCap;

	private Long cbLmtDetailSysSeq;

	private String cbLimitDetailCodeValueDescr;

	private BigDecimal amount;

	private BigDecimal amountCV;

	private Byte reservationType;

	private Integer versionNo;

	private Integer status;

	private String statusDescr;

	public CBLimitShareDto() {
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

	public Long getCbLmtDetailSysSeq() {
		return cbLmtDetailSysSeq;
	}

	public void setCbLmtDetailSysSeq(Long cbLmtDetailSysSeq) {
		this.cbLmtDetailSysSeq = cbLmtDetailSysSeq;
	}

	public String getCbLimitDetailCodeValueDescr() {
		return cbLimitDetailCodeValueDescr;
	}

	public void setCbLimitDetailCodeValueDescr(String cbLimitDetailCodeValueDescr) {
		this.cbLimitDetailCodeValueDescr = cbLimitDetailCodeValueDescr;
	}

	public Integer getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(Integer versionNo) {
		this.versionNo = versionNo;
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

	public Byte getReservationType() {
		return reservationType;
	}

	public void setReservationType(Byte reservationType) {
		this.reservationType = reservationType;
	}

}
