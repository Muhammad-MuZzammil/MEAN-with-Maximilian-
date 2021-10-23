package com.corrtec.corrrisk.maturityschedule;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;

@SuppressWarnings("serial")
public class MaturityScheduleDto implements Serializable{

	private Long sysSeq;
	
	private String maturityRefNo;
	
	private Integer seqNo;
	
	private Long trxSysSeq;
	
	private Long partBoughtSysSeq;
	
	private Long dealTypeSysSeq;
	
	private Long maturityType;
	
	private String dealTypeCode;
	
	private Long ccySysSeq;
	
	private BigDecimal ccyRate;
	
	private BigDecimal riskAmt;
	
	private BigDecimal riskAmtCV;
	
	private Date maturityDate;
	
	private String comments;
	
	private Integer graceDays;
	
	private Long prodSysSeq;
	
	private Date valueDate;
	
	private Date expPaymentDate;
	
	private long status;
			
	private int versionNo;
	
	private String statusDescr;
	
	private String productCode;
	
	private String productName;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getMaturityRefNo() {
		return maturityRefNo;
	}

	public void setMaturityRefNo(String maturityRefNo) {
		this.maturityRefNo = maturityRefNo;
	}

	public Integer getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public Long getPartBoughtSysSeq() {
		return partBoughtSysSeq;
	}

	public void setPartBoughtSysSeq(Long partBoughtSysSeq) {
		this.partBoughtSysSeq = partBoughtSysSeq;
	}

	public Long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(Long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public Long getMaturityType() {
		return maturityType;
	}

	public void setMaturityType(Long maturityType) {
		this.maturityType = maturityType;
	}

	public String getDealTypeCode() {
		return dealTypeCode;
	}

	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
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

	public BigDecimal getRiskAmt() {
		return riskAmt;
	}

	public void setRiskAmt(BigDecimal riskAmt) {
		this.riskAmt = riskAmt;
	}

	public BigDecimal getRiskAmtCV() {
		return riskAmtCV;
	}

	public void setRiskAmtCV(BigDecimal riskAmtCV) {
		this.riskAmtCV = riskAmtCV;
	}

	public Date getMaturityDate() {
		return maturityDate;
	}

	public void setMaturityDate(Date maturityDate) {
		this.maturityDate = maturityDate;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Integer getGraceDays() {
		return graceDays;
	}

	public void setGraceDays(Integer graceDays) {
		this.graceDays = graceDays;
	}

	public Long getProdSysSeq() {
		return prodSysSeq;
	}

	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}

	public Date getValueDate() {
		return valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	public Date getExpPaymentDate() {
		return expPaymentDate;
	}

	public void setExpPaymentDate(Date expPaymentDate) {
		this.expPaymentDate = expPaymentDate;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	
	
}
