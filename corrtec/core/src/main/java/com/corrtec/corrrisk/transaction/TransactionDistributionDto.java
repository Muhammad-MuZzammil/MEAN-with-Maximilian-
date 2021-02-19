package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;

public class TransactionDistributionDto {

	private long sysSeq;
	private String contrRefNo;
	private String tfsRefNo;
	private String statusDescr;
	private Long cpSysSeq;
	private String cpName;
	private Date stDate;

	
	private Date matDate;
	private Long prodSysSeq;
	private String prodName;
	private Long gdsSysSeq;
	private String gdsName;
	private BigDecimal balAmount;
	private BigDecimal balAmountCv;
	private Integer isFunded;
	private BigDecimal maxTrxAmount;
	private BigDecimal maxTrxAmountCv;
	private Date origStDate;
	private Date valueDate;	
	private String ccyCode;
	private BigDecimal ccyRate;
	private Long branchSysSeq;
	private Long ccySysSeq;
	private Long siteSysSeq;
	private String prodCategory;
	private int status;
	private Long secStatus;
	private BigDecimal anulizeFeeBpa;
	private BigDecimal anulizeFee;
	private BigDecimal anulizeFeeCntrval;
	
	//in Case of Deal isBid
	private Integer isBidDeal;
	private BigDecimal bidInprocessAmount;
	private BigDecimal bidInprocessAmountCv;
	private BigDecimal totallinkedAmount;
	private BigDecimal  totallinkedAmountCv;
	
	private Integer incdntDlIndctr;
	
	private String trxType;
	
	public TransactionDistributionDto(long sysSeq, String contrRefNo, String tfsRefNo, String statusDescr,
			Long cpSysSeq, String cpName, Date stDate, Date matDate, Long prodSysSeq, String prodName, Long gdsSysSeq,
			String gdsName, BigDecimal balAmount, BigDecimal balAmountCv, Integer isFunded, BigDecimal maxTrxAmount,
			BigDecimal maxTrxAmountCv, Date origStDate, Date valueDate, String ccyCode, BigDecimal ccyRate,
			Long branchSysSeq, Long ccySysSeq, Long siteSysSeq, int status,Integer isBidDeal,BigDecimal bidInprocessAmount,BigDecimal bidInprocessAmountCv,
			BigDecimal totallinkedAmount,BigDecimal  totallinkedAmountCv, BigDecimal anulizeFeeBpa, BigDecimal anulizeFee, BigDecimal anulizeFeeCntrval,Integer incdntDlIndctr, Long secStatus, String trxType) {
		super();
		this.sysSeq = sysSeq;
		this.contrRefNo = contrRefNo;
		this.tfsRefNo = tfsRefNo;
		this.statusDescr = statusDescr;
		this.cpSysSeq = cpSysSeq;
		this.cpName = cpName;
		this.stDate = stDate;
		this.matDate = matDate;
		this.prodSysSeq = prodSysSeq;
		this.prodName = prodName;
		this.gdsSysSeq = gdsSysSeq;
		this.gdsName = gdsName;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.isFunded = isFunded;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.origStDate = origStDate;
		this.valueDate = valueDate;
		this.ccyCode = ccyCode;
		this.ccyRate = ccyRate;
		this.branchSysSeq = branchSysSeq;
		this.ccySysSeq = ccySysSeq;
		this.siteSysSeq = siteSysSeq;
		this.status = status;
		this.isBidDeal= isBidDeal;
		this.bidInprocessAmount=bidInprocessAmount ;
		this.bidInprocessAmountCv=bidInprocessAmountCv;
		this.totallinkedAmount=totallinkedAmount;
		this.totallinkedAmountCv=totallinkedAmountCv;
		this.anulizeFeeBpa = anulizeFeeBpa;
		this.anulizeFee = anulizeFee;
		this.anulizeFeeCntrval = anulizeFeeCntrval;
		this.incdntDlIndctr = incdntDlIndctr;
		this.secStatus = secStatus;
		this.trxType = trxType;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getContrRefNo() {
		return contrRefNo;
	}
	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}
	public String getTfsRefNo() {
		return tfsRefNo;
	}
	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public Long getCpSysSeq() {
		return cpSysSeq;
	}
	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}
	public String getCpName() {
		return cpName;
	}
	public void setCpName(String cpName) {
		this.cpName = cpName;
	}
	
	public Date getStDate() {
		return stDate;
	}
	public void setStDate(Date stDate) {
		this.stDate = stDate;
	}
	public Date getMatDate() {
		return matDate;
	}
	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}
	public Long getProdSysSeq() {
		return prodSysSeq;
	}
	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public Long getGdsSysSeq() {
		return gdsSysSeq;
	}
	public void setGdsSysSeq(Long gdsSysSeq) {
		this.gdsSysSeq = gdsSysSeq;
	}
	public String getGdsName() {
		return gdsName;
	}
	public void setGdsName(String gdsName) {
		this.gdsName = gdsName;
	}
	public BigDecimal getBalAmount() {
		return balAmount;
	}
	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}
	public BigDecimal getBalAmountCv() {
		return balAmountCv;
	}
	public void setBalAmountCv(BigDecimal balAmountCv) {
		this.balAmountCv = balAmountCv;
	}
	public Integer getIsFunded() {
		return isFunded;
	}
	public void setIsFunded(Integer isFunded) {
		this.isFunded = isFunded;
	}
	public BigDecimal getMaxTrxAmount() {
		return maxTrxAmount;
	}
	public void setMaxTrxAmount(BigDecimal maxTrxAmount) {
		this.maxTrxAmount = maxTrxAmount;
	}
	public BigDecimal getMaxTrxAmountCv() {
		return maxTrxAmountCv;
	}
	public void setMaxTrxAmountCv(BigDecimal maxTrxAmountCv) {
		this.maxTrxAmountCv = maxTrxAmountCv;
	}
	public Date getOrigStDate() {
		return origStDate;
	}
	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}
	public Date getValueDate() {
		return valueDate;
	}
	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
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
	public Long getBranchSysSeq() {
		return branchSysSeq;
	}
	public void setBranchSysSeq(Long branchSysSeq) {
		this.branchSysSeq = branchSysSeq;
	}
	public Long getCcySysSeq() {
		return ccySysSeq;
	}
	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}
	public Long getSiteSysSeq() {
		return siteSysSeq;
	}
	public void setSiteSysSeq(Long siteSysSeq) {
		this.siteSysSeq = siteSysSeq;
	}
	public String getProdCategory() {
		return prodCategory;
	}
	public void setProdCategory(String prodCategory) {
		this.prodCategory = prodCategory;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Integer getIsBidDeal() {
		return isBidDeal;
	}
	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}
	public BigDecimal getBidInprocessAmount() {
		return bidInprocessAmount;
	}
	public void setBidInprocessAmount(BigDecimal bidInprocessAmount) {
		this.bidInprocessAmount = bidInprocessAmount;
	}
	public BigDecimal getBidInprocessAmountCv() {
		return bidInprocessAmountCv;
	}
	public void setBidInprocessAmountCv(BigDecimal bidInprocessAmountCv) {
		this.bidInprocessAmountCv = bidInprocessAmountCv;
	}
	public BigDecimal getTotallinkedAmount() {
		return totallinkedAmount;
	}
	public void setTotallinkedAmount(BigDecimal totallinkedAmount) {
		this.totallinkedAmount = totallinkedAmount;
	}
	public BigDecimal getTotallinkedAmountCv() {
		return totallinkedAmountCv;
	}
	public void setTotallinkedAmountCv(BigDecimal totallinkedAmountCv) {
		this.totallinkedAmountCv = totallinkedAmountCv;
	}
	public BigDecimal getAnulizeFeeBpa() {
		return anulizeFeeBpa;
	}
	public void setAnulizeFeeBpa(BigDecimal anulizeFeeBpa) {
		this.anulizeFeeBpa = anulizeFeeBpa;
	}
	public BigDecimal getAnulizeFee() {
		return anulizeFee;
	}
	public void setAnulizeFee(BigDecimal anulizeFee) {
		this.anulizeFee = anulizeFee;
	}
	public BigDecimal getAnulizeFeeCntrval() {
		return anulizeFeeCntrval;
	}
	public void setAnulizeFeeCntrval(BigDecimal anulizeFeeCntrval) {
		this.anulizeFeeCntrval = anulizeFeeCntrval;
	}
	public Integer getIncdntDlIndctr() {
		return incdntDlIndctr;
	}
	public void setIncdntDlIndctr(Integer incdntDlIndctr) {
		this.incdntDlIndctr = incdntDlIndctr;
	}
	public Long getSecStatus() {
		return secStatus;
	}
	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}
	public String getTrxType() {
		return trxType;
	}
	public void setTrxType(String trxType) {
		this.trxType = trxType;
	}

	
	
}
