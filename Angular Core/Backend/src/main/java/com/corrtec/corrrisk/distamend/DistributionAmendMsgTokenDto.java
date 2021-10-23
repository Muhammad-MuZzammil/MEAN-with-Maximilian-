package com.corrtec.corrrisk.distamend;

import java.math.BigDecimal;
import java.util.Date;

public class DistributionAmendMsgTokenDto {
	private Long sysSeq;
	private String siteCode; // booking brance name
	private BigDecimal ccyRate; // CCY
	private String ctryName; // DCR ??
	private String distAmendRefNo; // Distribution Amendment RefNo
	private BigDecimal balAmount; // Distribution Balance Amount
//	private BigDecimal grossTotalMarginAmount;// Gross total margin Amount
	private Date matDate; // Maturity Date
//	private BigDecimal netTotalMarginAmount;// Net total margin amount
	private BigDecimal trxBalAmount; // Transaction Balance Amount
	private int status;
	private BigDecimal balAmountCv;

	public DistributionAmendMsgTokenDto(Long sysSeq, String siteCode, BigDecimal ccyRate, String ctryName,
			String distAmendRefNo, BigDecimal balAmount, Date matDate, BigDecimal trxBalAmount, int status,
			BigDecimal balAmountCv) {
		super();
		this.sysSeq = sysSeq;
		this.siteCode = siteCode;
		this.ccyRate = ccyRate;
		this.ctryName = ctryName;
		this.distAmendRefNo = distAmendRefNo;
		this.balAmount = balAmount;
		this.matDate = matDate;
		this.trxBalAmount = trxBalAmount;
		this.status = status;
		this.balAmountCv = balAmountCv;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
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

	public String getCtryName() {
		return ctryName == null ? "" : ctryName;
	}

	public void setCtryName(String ctryName) {
		this.ctryName = ctryName;
	}

	public String getDistAmendRefNo() {
		return distAmendRefNo == null ? "" : distAmendRefNo;
	}

	public void setDistAmendRefNo(String distAmendRefNo) {
		this.distAmendRefNo = distAmendRefNo;
	}

	public BigDecimal getBalAmount() {
		return balAmount == null ? BigDecimal.ZERO : balAmount;
	}

	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}

	public Date getMatDate() {
		return matDate;
	}

	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}

	public BigDecimal getTrxBalAmount() {
		return trxBalAmount == null ? BigDecimal.ZERO : trxBalAmount;
	}

	public void setTrxBalAmount(BigDecimal trxBalAmount) {
		this.trxBalAmount = trxBalAmount;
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

}
