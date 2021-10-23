package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Date;

public class TransactionAmendmentMsgTokenDto {

	private Long sysSeq;

	private String appName; // applicant

	private String beneName; // beneficiary

	private String siteCode; // bookingbranch

	private BigDecimal ccyRate; // ccy

	private String ctCode; // ctcode

	private String contrRefNo; // contrRefNo

	private String cbname; // cbname

	private String dcrName; // dcr

	private String gdsCode; // goodscode

	private BigDecimal totalGrosMrgn; // totalmargin

	private Date matDate;// maturityDate

	private BigDecimal totalNetMrgn; // net total margin

	private String productName; // prodName

	private Date expDate; // LCExpiryDate

	private Date lastShipDate; // latestShipmentDate

	private String shipmentFinalDestCtryName; // shipmentFinalDest.ctryname

	private String shipmentFromCtryName; // shipmentFrom.ctryname

	private String shipmentToCtryName; // shipmentTo

	private String shipmentViaCtryName; // shipmentVia

	private String tfsRefNo;// RefNo

	private BigDecimal maxTrxAmount; // MaxtransactionAmount

	private BigDecimal balAmount; // Transaction Balance Amount

	private int status;

	private BigDecimal balAmountCv;
	
	private Date ValApprDate;

	public TransactionAmendmentMsgTokenDto(Long sysSeq, String appName, String beneName, String siteCode,
			BigDecimal ccyRate, String ctCode, String contrRefNo, String cbname, String dcrName, String gdsCode,
			BigDecimal totalGrosMrgn, Date matDate, BigDecimal totalNetMrgn, String productName, Date expDate,
			Date lastShipDate, String shipmentFinalDestCtryName, String shipmentFromCtryName, String shipmentToCtryName,
			String shipmentViaCtryName, String tfsRefNo, BigDecimal maxTrxAmount, BigDecimal balAmount, int status,
			BigDecimal balAmountCv, Date valApprDate) {
		super();
		this.sysSeq = sysSeq;
		this.appName = appName;
		this.beneName = beneName;
		this.siteCode = siteCode;
		this.ccyRate = ccyRate;
		this.ctCode = ctCode;
		this.contrRefNo = contrRefNo;
		this.cbname = cbname;
		this.dcrName = dcrName;
		this.gdsCode = gdsCode;
		this.totalGrosMrgn = totalGrosMrgn;
		this.matDate = matDate;
		this.totalNetMrgn = totalNetMrgn;
		this.productName = productName;
		this.expDate = expDate;
		this.lastShipDate = lastShipDate;
		this.shipmentFinalDestCtryName = shipmentFinalDestCtryName;
		this.shipmentFromCtryName = shipmentFromCtryName;
		this.shipmentToCtryName = shipmentToCtryName;
		this.shipmentViaCtryName = shipmentViaCtryName;
		this.tfsRefNo = tfsRefNo;
		this.maxTrxAmount = maxTrxAmount;
		this.balAmount = balAmount;
		this.status = status;
		this.balAmountCv = balAmountCv;
		this.ValApprDate = valApprDate;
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

	public String getDcrName() {
		
		return dcrName == null ? "" : dcrName;
	}

	public void setDcrName(String dcrName) {
		this.dcrName = dcrName;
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

	public String getProductName() {
		return productName == null ? "" : productName;

	}

	public void setProductName(String productName) {
		this.productName = productName;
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

	public String getShipmentFinalDestCtryName() {
		return shipmentFinalDestCtryName == null ? "" : shipmentFinalDestCtryName;

	}

	public void setShipmentFinalDestCtryName(String shipmentFinalDestCtryName) {
		this.shipmentFinalDestCtryName = shipmentFinalDestCtryName;
	}

	public String getShipmentFromCtryName() {
		return shipmentFromCtryName == null ? "" : shipmentFromCtryName;
	}

	public void setShipmentFromCtryName(String shipmentFromCtryName) {
		this.shipmentFromCtryName = shipmentFromCtryName;
	}

	public String getShipmentToCtryName() {
		return shipmentToCtryName == null ? "" : shipmentToCtryName;
	}

	public void setShipmentToCtryName(String shipmentToCtryName) {
		this.shipmentToCtryName = shipmentToCtryName;
	}

	public String getShipmentViaCtryName() {
		return shipmentViaCtryName == null ? "" : shipmentViaCtryName;
	}

	public void setShipmentViaCtryName(String shipmentViaCtryName) {
		this.shipmentViaCtryName = shipmentViaCtryName;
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

	public BigDecimal getBalAmount() {
		return balAmount == null ? BigDecimal.ZERO : balAmount;

	}

	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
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

	public Date getValApprDate() {
		return ValApprDate;
	}

	public void setValApprDate(Date valApprDate) {
		this.ValApprDate = valApprDate;
	}

	
	
	

}
