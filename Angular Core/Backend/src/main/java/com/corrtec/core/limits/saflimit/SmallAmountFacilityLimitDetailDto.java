package com.corrtec.core.limits.saflimit;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

public class SmallAmountFacilityLimitDetailDto {

	private Long sysSeq;

	private Long leSysSeq;

	private String leCode;

	private String leName;

	private Long ccySysSeq;

	private String ccyCode;

	private BigDecimal ccyRate;

	private BigDecimal allocAmount;

	private BigDecimal allocAmountCv;

	private BigDecimal utlzAmount;

	private BigDecimal utlzAmountCv;

	private BigDecimal mtgdAmount;

	private BigDecimal mtgdAmountCv;

	private BigDecimal netMtgdAmount;

	private BigDecimal netMtgdAmountCv;

	private BigDecimal blkdAmount;

	private BigDecimal blkdAmountCv;

	private BigDecimal sbmtAmount;

	private BigDecimal sbmtAmountCv;

	private BigDecimal maxDlAmount;

	private BigDecimal maxDlAmountCv;

	private BigDecimal perCbCapAmount;

	private BigDecimal perCbCapAmountCv;

	private String statusDescr;
	
	private int status;

	private int versionNo;

	public SmallAmountFacilityLimitDetailDto() {

	}

	public SmallAmountFacilityLimitDetailDto(Long sysSeq, Long leSysSeq, String leCode, String leName, Long ccySysSeq,
			String ccyCode, BigDecimal ccyRate, BigDecimal allocAmount, BigDecimal allocAmountCv, BigDecimal utlzAmount,
			BigDecimal utlzAmountCv, BigDecimal mtgdAmount, BigDecimal mtgdAmountCv, BigDecimal netMtgdAmount,
			BigDecimal netMtgdAmountCv, BigDecimal blkdAmount, BigDecimal blkdAmountCv, BigDecimal sbmtAmount,
			BigDecimal sbmtAmountCv, BigDecimal maxDlAmount, BigDecimal maxDlAmountCv, BigDecimal perCbCapAmount,
			BigDecimal perCbCapAmountCv, String statusDescr, int status, int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.ccyRate = ccyRate;
		this.allocAmount = allocAmount;
		this.allocAmountCv = allocAmountCv;
		this.utlzAmount = utlzAmount;
		this.utlzAmountCv = utlzAmountCv;
		this.mtgdAmount = mtgdAmount;
		this.mtgdAmountCv = mtgdAmountCv;
		this.netMtgdAmount = netMtgdAmount;
		this.netMtgdAmountCv = netMtgdAmountCv;
		this.blkdAmount = blkdAmount;
		this.blkdAmountCv = blkdAmountCv;
		this.sbmtAmount = sbmtAmount;
		this.sbmtAmountCv = sbmtAmountCv;
		this.maxDlAmount = maxDlAmount;
		this.maxDlAmountCv = maxDlAmountCv;
		this.perCbCapAmount = perCbCapAmount;
		this.perCbCapAmountCv = perCbCapAmountCv;
		this.statusDescr = statusDescr;
		this.status = status;
		this.versionNo = versionNo;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public BigDecimal getAllocAmount() {
		return allocAmount;
	}

	public void setAllocAmount(BigDecimal allocAmount) {
		this.allocAmount = allocAmount;
	}

	public BigDecimal getAllocAmountCv() {
		return allocAmountCv;
	}

	public void setAllocAmountCv(BigDecimal allocAmountCv) {
		this.allocAmountCv = allocAmountCv;
	}

	public BigDecimal getUtlzAmount() {
		return utlzAmount;
	}

	public void setUtlzAmount(BigDecimal utlzAmount) {
		this.utlzAmount = utlzAmount;
	}

	public BigDecimal getUtlzAmountCv() {
		return utlzAmountCv;
	}

	public void setUtlzAmountCv(BigDecimal utlzAmountCv) {
		this.utlzAmountCv = utlzAmountCv;
	}

	public BigDecimal getMtgdAmount() {
		return mtgdAmount;
	}

	public void setMtgdAmount(BigDecimal mtgdAmount) {
		this.mtgdAmount = mtgdAmount;
	}

	public BigDecimal getMtgdAmountCv() {
		return mtgdAmountCv;
	}

	public void setMtgdAmountCv(BigDecimal mtgdAmountCv) {
		this.mtgdAmountCv = mtgdAmountCv;
	}

	public BigDecimal getNetMtgdAmount() {
		return netMtgdAmount;
	}

	public void setNetMtgdAmount(BigDecimal netMtgdAmount) {
		this.netMtgdAmount = netMtgdAmount;
	}

	public BigDecimal getNetMtgdAmountCv() {
		return netMtgdAmountCv;
	}

	public void setNetMtgdAmountCv(BigDecimal netMtgdAmountCv) {
		this.netMtgdAmountCv = netMtgdAmountCv;
	}

	public BigDecimal getBlkdAmount() {
		return blkdAmount;
	}

	public void setBlkdAmount(BigDecimal blkdAmount) {
		this.blkdAmount = blkdAmount;
	}

	public BigDecimal getBlkdAmountCv() {
		return blkdAmountCv;
	}

	public void setBlkdAmountCv(BigDecimal blkdAmountCv) {
		this.blkdAmountCv = blkdAmountCv;
	}

	public BigDecimal getSbmtAmount() {
		return sbmtAmount;
	}

	public void setSbmtAmount(BigDecimal sbmtAmount) {
		this.sbmtAmount = sbmtAmount;
	}

	public BigDecimal getSbmtAmountCv() {
		return sbmtAmountCv;
	}

	public void setSbmtAmountCv(BigDecimal sbmtAmountCv) {
		this.sbmtAmountCv = sbmtAmountCv;
	}

	public BigDecimal getMaxDlAmount() {
		return maxDlAmount;
	}

	public void setMaxDlAmount(BigDecimal maxDlAmount) {
		this.maxDlAmount = maxDlAmount;
	}

	public BigDecimal getMaxDlAmountCv() {
		return maxDlAmountCv;
	}

	public void setMaxDlAmountCv(BigDecimal maxDlAmountCv) {
		this.maxDlAmountCv = maxDlAmountCv;
	}

	public BigDecimal getPerCbCapAmount() {
		return perCbCapAmount;
	}

	public void setPerCbCapAmount(BigDecimal perCbCapAmount) {
		this.perCbCapAmount = perCbCapAmount;
	}

	public BigDecimal getPerCbCapAmountCv() {
		return perCbCapAmountCv;
	}

	public void setPerCbCapAmountCv(BigDecimal perCbCapAmountCv) {
		this.perCbCapAmountCv = perCbCapAmountCv;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	
}