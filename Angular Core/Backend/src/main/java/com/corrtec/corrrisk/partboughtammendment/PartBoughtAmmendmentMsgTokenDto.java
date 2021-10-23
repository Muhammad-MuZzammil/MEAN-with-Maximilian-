package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.util.Date;

public class PartBoughtAmmendmentMsgTokenDto {
	private Long sysSeq;
	private String appName;// applicat Name
	private String beneName; // beneficiaryName
	private String siteCode; // bookingBranchName
	private BigDecimal ccyRate; // ccy
	private String ctCode; // client Type
	private String contrRefNo; // contrRefNo
	private String cbname; // cbname??
	private String ctryName; // dcr ??
	private String gdsCode; // goodsCode
	private BigDecimal totalGrosMrgn; // gross total marign amount
	private Date expDate; // LCExpiryDate
	private Date lastShipDate;// latestShipmentDate
	private Date matDate; // maturityDate
	private BigDecimal totalNetMrgn; // net total margin
	private BigDecimal purchaseAmount; // participation amount ??
	private BigDecimal balAmount; // participation balance Amount ??
	private String productName; // prodName
	private Date purchaseDate; // purchase Date
	private String sellerCbName; // sellerCounterParty.cbname
	private String sellerRefNo; // seller Ref No
	private String tfsRefNo; // TFS / LC Ref. No.
	private BigDecimal maxTrxAmount;
	private int status;
	private BigDecimal balAmountCv;
	private Date apprValDate;
	
	
	public PartBoughtAmmendmentMsgTokenDto(Long sysSeq, String appName, String beneName, String siteCode,
			BigDecimal ccyRate, String ctCode, String contrRefNo, String cbname, String ctryName, String gdsCode,
			BigDecimal totalGrosMrgn, Date expDate, Date lastShipDate, Date matDate, BigDecimal totalNetMrgn,
			BigDecimal purchaseAmount, BigDecimal balAmount, String productName, Date purchaseDate, String sellerCbName,
			String sellerRefNo, String tfsRefNo, BigDecimal maxTrxAmount, int status, BigDecimal balAmountCv,
			Date apprValDate) {
		super();
		this.sysSeq = sysSeq;
		this.appName = appName;
		this.beneName = beneName;
		this.siteCode = siteCode;
		this.ccyRate = ccyRate;
		this.ctCode = ctCode;
		this.contrRefNo = contrRefNo;
		this.cbname = cbname;
		this.ctryName = ctryName;
		this.gdsCode = gdsCode;
		this.totalGrosMrgn = totalGrosMrgn;
		this.expDate = expDate;
		this.lastShipDate = lastShipDate;
		this.matDate = matDate;
		this.totalNetMrgn = totalNetMrgn;
		this.purchaseAmount = purchaseAmount;
		this.balAmount = balAmount;
		this.productName = productName;
		this.purchaseDate = purchaseDate;
		this.sellerCbName = sellerCbName;
		this.sellerRefNo = sellerRefNo;
		this.tfsRefNo = tfsRefNo;
		this.maxTrxAmount = maxTrxAmount;
		this.status = status;
		this.balAmountCv = balAmountCv;
		this.apprValDate = apprValDate;
	}
	

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getAppName() {
		return appName == null ? "" : appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getBeneName() {
		return beneName == null ? "" : beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getSiteCode() {
		return siteCode == null ? "" : siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public BigDecimal getCcyRate() {
		return ccyRate == null ? BigDecimal.ZERO : ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public String getCtCode() {
		return ctCode == null ? "" : ctCode;
	}

	public void setCtCode(String ctCode) {
		this.ctCode = ctCode;
	}

	public String getContrRefNo() {
		return contrRefNo == null ? "" : contrRefNo;
	}

	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}

	public String getCbname() {
		return cbname == null ? "" : cbname;
	}

	public void setCbname(String cbname) {
		this.cbname = cbname;
	}

	public String getCtryName() {
		return ctryName == null ? "" : ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}

	public String getGdsCode() {
		return gdsCode == null ? "" : gdsCode;
	}

	public void setGdsCode(String gdsCode) {
		this.gdsCode = gdsCode;
	}

	public BigDecimal getTotalGrosMrgn() {
		return totalGrosMrgn == null ? BigDecimal.ZERO : totalGrosMrgn;
	}

	public void setTotalGrosMrgn(BigDecimal totalGrosMrgn) {
		this.totalGrosMrgn = totalGrosMrgn;
	}

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Date getLastShipDate() {
		return lastShipDate;
	}

	public void setLastShipDate(Date lastShipDate) {
		this.lastShipDate = lastShipDate;
	}

	public Date getMatDate() {
		return matDate;
	}

	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}

	public BigDecimal getTotalNetMrgn() {
		return totalNetMrgn == null ? BigDecimal.ZERO : totalNetMrgn;
	}

	public void setTotalNetMrgn(BigDecimal totalNetMrgn) {
		this.totalNetMrgn = totalNetMrgn;
	}

	public BigDecimal getPurchaseAmount() {
		return purchaseAmount == null ? BigDecimal.ZERO : purchaseAmount;
	}

	public void setPurchaseAmount(BigDecimal purchaseAmount) {
		this.purchaseAmount = purchaseAmount;
	}

	public BigDecimal getBalAmount() {
		return balAmount == null ? BigDecimal.ZERO : balAmount;
	}

	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}

	public String getProductName() {
		return productName == null ? "" : productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Date getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public String getSellerCbName() {
		return sellerCbName == null ? "" : sellerCbName;
	}

	public void setSellerCbName(String sellerCbName) {
		this.sellerCbName = sellerCbName;
	}

	public String getSellerRefNo() {
		return sellerRefNo == null ? "" : sellerRefNo;
	}

	public void setSellerRefNo(String sellerRefNo) {
		this.sellerRefNo = sellerRefNo;
	}

	public String getTfsRefNo() {
		return tfsRefNo == null ? "" : tfsRefNo;
	}

	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}

	public BigDecimal getMaxTrxAmount() {
		return maxTrxAmount == null ? BigDecimal.ZERO : maxTrxAmount;
	}

	public void setMaxTrxAmount(BigDecimal maxTrxAmount) {
		this.maxTrxAmount = maxTrxAmount;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public BigDecimal getBalAmountCv() {
		return balAmountCv == null ? BigDecimal.ZERO : balAmountCv;
	}

	public void setBalAmountCv(BigDecimal balAmountCv) {
		this.balAmountCv = balAmountCv;
	}

	public Date getApprValDate() {
		return apprValDate;
	}
	public void setApprValDate(Date apprValDate) {
		this.apprValDate = apprValDate;
	}
	
	
	

}
