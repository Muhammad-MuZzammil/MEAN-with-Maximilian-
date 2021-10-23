package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.util.Date;

public class PartBoughtAmendmentDistributionDto {
	
	//Transaction Info
		private long sysSeq;
		private String contrRefNo;
		private String statusDescr;
		private Long cpSysSeq;
		private String cpName;
		private Long prodSysSeq;
		private String prodName;
		private String prodCategory;
		private Long gdsSysSeq;
		private String gdsName;
		private BigDecimal maxTrxAmount;
		private BigDecimal maxTrxAmountCv;

		//PB Info
		private String sellerRefNo;
		private String tfsRefNo;
		private Long sellerCpSysSeq;
		private String sellerCpCode;
		private String sellerCpName;
		private Date origPurchaseDate;
		private Date purchaseDate;
		private Date purchaseMatDate;

		private BigDecimal partBoughtamount;
		private BigDecimal partBoughtamountCv;
		private BigDecimal partBoughtbalAmount;
		private BigDecimal partBoughtbalAmountCv;

		private Long ccySysSeq;
		private String ccyCode;
		private BigDecimal ccyRate;
		private Long branchSysSeq;
		private Long siteSysSeq;
		
		private int status;
		
		private Long secStatus;
		
		private Integer incdntDlIndctr;
		
		private Integer isBidDeal;
		
		private String trxType;

		public PartBoughtAmendmentDistributionDto(long sysSeq, String contrRefNo, String statusDescr, Long cpSysSeq, String cpName,
				Long prodSysSeq, String prodName, String prodCategory, Long gdsSysSeq, String gdsName,
				BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv, String sellerRefNo, String tfsRefNo,
				Long sellerCpSysSeq, String sellerCpCode, String sellerCpName, Date origPurchaseDate, Date purchaseDate,
				Date purchaseMatDate, BigDecimal partBoughtamount, BigDecimal partBoughtamountCv,
				BigDecimal partBoughtbalAmount, BigDecimal partBoughtbalAmountCv, Long ccySysSeq, String ccyCode,
				BigDecimal ccyRate, Long branchSysSeq, Long siteSysSeq, int status,Integer incdntDlIndctr, Long secStatus,Integer isBidDeal, String trxType) {
			super();
			this.sysSeq = sysSeq;
			this.contrRefNo = contrRefNo;
			this.statusDescr = statusDescr;
			this.cpSysSeq = cpSysSeq;
			this.cpName = cpName;
			this.prodSysSeq = prodSysSeq;
			this.prodName = prodName;
			this.prodCategory = prodCategory;
			this.gdsSysSeq = gdsSysSeq;
			this.gdsName = gdsName;
			this.maxTrxAmount = maxTrxAmount;
			this.maxTrxAmountCv = maxTrxAmountCv;
			this.sellerRefNo = sellerRefNo;
			this.tfsRefNo = tfsRefNo;
			this.sellerCpSysSeq = sellerCpSysSeq;
			this.sellerCpCode = sellerCpCode;
			this.sellerCpName = sellerCpName;
			this.origPurchaseDate = origPurchaseDate;
			this.purchaseDate = purchaseDate;
			this.purchaseMatDate = purchaseMatDate;
			this.partBoughtamount = partBoughtamount;
			this.partBoughtamountCv = partBoughtamountCv;
			this.partBoughtbalAmount = partBoughtbalAmount;
			this.partBoughtbalAmountCv = partBoughtbalAmountCv;
			this.ccySysSeq = ccySysSeq;
			this.ccyCode = ccyCode;
			this.ccyRate = ccyRate;
			this.branchSysSeq = branchSysSeq;
			this.siteSysSeq = siteSysSeq;
			this.status= status;
			this.incdntDlIndctr = incdntDlIndctr;
			this.secStatus = secStatus;
			this.isBidDeal= isBidDeal;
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
		public String getProdCategory() {
			return prodCategory;
		}
		public void setProdCategory(String prodCategory) {
			this.prodCategory = prodCategory;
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
		public String getSellerRefNo() {
			return sellerRefNo;
		}
		public void setSellerRefNo(String sellerRefNo) {
			this.sellerRefNo = sellerRefNo;
		}
		public String getTfsRefNo() {
			return tfsRefNo;
		}
		public void setTfsRefNo(String tfsRefNo) {
			this.tfsRefNo = tfsRefNo;
		}
		public Long getSellerCpSysSeq() {
			return sellerCpSysSeq;
		}
		public void setSellerCpSysSeq(Long sellerCpSysSeq) {
			this.sellerCpSysSeq = sellerCpSysSeq;
		}
		public String getSellerCpCode() {
			return sellerCpCode;
		}
		public void setSellerCpCode(String sellerCpCode) {
			this.sellerCpCode = sellerCpCode;
		}
		public String getSellerCpName() {
			return sellerCpName;
		}
		public void setSellerCpName(String sellerCpName) {
			this.sellerCpName = sellerCpName;
		}
		public Date getOrigPurchaseDate() {
			return origPurchaseDate;
		}
		public void setOrigPurchaseDate(Date origPurchaseDate) {
			this.origPurchaseDate = origPurchaseDate;
		}
		public Date getPurchaseDate() {
			return purchaseDate;
		}
		public void setPurchaseDate(Date purchaseDate) {
			this.purchaseDate = purchaseDate;
		}
		public Date getPurchaseMatDate() {
			return purchaseMatDate;
		}
		public void setPurchaseMatDate(Date purchaseMatDate) {
			this.purchaseMatDate = purchaseMatDate;
		}
		public BigDecimal getPartBoughtamount() {
			return partBoughtamount;
		}
		public void setPartBoughtamount(BigDecimal partBoughtamount) {
			this.partBoughtamount = partBoughtamount;
		}
		public BigDecimal getPartBoughtamountCv() {
			return partBoughtamountCv;
		}
		public void setPartBoughtamountCv(BigDecimal partBoughtamountCv) {
			this.partBoughtamountCv = partBoughtamountCv;
		}
		public BigDecimal getPartBoughtbalAmount() {
			return partBoughtbalAmount;
		}
		public void setPartBoughtbalAmount(BigDecimal partBoughtbalAmount) {
			this.partBoughtbalAmount = partBoughtbalAmount;
		}
		public BigDecimal getPartBoughtbalAmountCv() {
			return partBoughtbalAmountCv;
		}
		public void setPartBoughtbalAmountCv(BigDecimal partBoughtbalAmountCv) {
			this.partBoughtbalAmountCv = partBoughtbalAmountCv;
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
		public Long getBranchSysSeq() {
			return branchSysSeq;
		}
		public void setBranchSysSeq(Long branchSysSeq) {
			this.branchSysSeq = branchSysSeq;
		}
		public Long getSiteSysSeq() {
			return siteSysSeq;
		}
		public void setSiteSysSeq(Long siteSysSeq) {
			this.siteSysSeq = siteSysSeq;
		}
		public int getStatus() {
			return status;
		}
		public void setStatus(int status) {
			this.status = status;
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
		public Integer getIsBidDeal() {
			return isBidDeal;
		}
		public void setIsBidDeal(Integer isBidDeal) {
			this.isBidDeal = isBidDeal;
		}
		public String getTrxType() {
			return trxType;
		}
		public void setTrxType(String trxType) {
			this.trxType = trxType;
		}
		
		

}
