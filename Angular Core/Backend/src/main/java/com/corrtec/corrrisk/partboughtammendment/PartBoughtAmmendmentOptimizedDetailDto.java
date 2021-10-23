package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.hibernate.validator.constraints.Range;

public class PartBoughtAmmendmentOptimizedDetailDto {
	
	
	private Long sysSeq; //1
	private Long parentPbSysSeq;
	private String contrRefNo; //2
	private String trxType; //3
	private Long bidTrxSysSeq; //4
	private Long cpSysSeq; //5
	private Long custSysSeq; //6
	private Long pcpSysSeq; //7
	private Long dcrSysSeq; //8
	private Long icrSysSeq; //9
	private Long icr2SysSeq; //10
	private Long prodSysSeq;
	private Long cuSysSeq;
	private Integer isBidDeal;
	private Integer isDetached;
	private Long ccySysSeq;
	private BigDecimal ccyRate;
	private Integer incdntDlIndctr;
	private Integer isAutoLqdt;
	private Integer autoLqdtDays;
	private Integer isFunded;
	private Integer isOpenEnd;
	private Integer isResrvLmt;
	private Integer isReservationReq;
	private Long leSysSeq;
	private Date origStDate;
	private Date expDate;
	private Date appValDate;
	private Date extMatDate;
	private Date valueDate;
	private Integer extTnrDays;
	private Date origPurchaseDate;
	private Date purchaseDate;
	private Date purchaseMatDate;
	private Date stDate;
	private Date matDate;
	private BigDecimal maxTrxAmount;
	private BigDecimal maxTrxAmountCv;
	private BigDecimal negtvTlrnce;
	private BigDecimal postvTlrnce;
	private BigDecimal amount;
	private BigDecimal amountCv;
	private BigDecimal balAmount;
	private BigDecimal balAmountCv;
	private BigDecimal purchasePcntBought;
	private BigDecimal tolAmount;
	private BigDecimal tolAmountCv;
	private BigDecimal purchaseAmount;
	private BigDecimal purchaseAmountCv;
	private BigDecimal prevBalAmount;
	private BigDecimal prevBalAmountCv;
	private BigDecimal bidInprocessAmount;
	private BigDecimal bidInprocessAmountCv;
	private BigDecimal bidDetchAmount;
	private BigDecimal bidDetchAmountCv;
	private int status;
	private Long secStatus;
	private Long lstActnStatus;
	private int versionNo;
	public Long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public Long getParentPbSysSeq() {
		return parentPbSysSeq;
	}
	public void setParentPbSysSeq(Long parentPbSysSeq) {
		this.parentPbSysSeq = parentPbSysSeq;
	}
	public String getContrRefNo() {
		return contrRefNo;
	}
	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}
	public String getTrxType() {
		return trxType;
	}
	public void setTrxType(String trxType) {
		this.trxType = trxType;
	}
	public Long getBidTrxSysSeq() {
		return bidTrxSysSeq;
	}
	public void setBidTrxSysSeq(Long bidTrxSysSeq) {
		this.bidTrxSysSeq = bidTrxSysSeq;
	}
	public Long getCpSysSeq() {
		return cpSysSeq;
	}
	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}
	public Long getCustSysSeq() {
		return custSysSeq;
	}
	public void setCustSysSeq(Long custSysSeq) {
		this.custSysSeq = custSysSeq;
	}
	public Long getPcpSysSeq() {
		return pcpSysSeq;
	}
	public void setPcpSysSeq(Long pcpSysSeq) {
		this.pcpSysSeq = pcpSysSeq;
	}
	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}
	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}
	public Long getIcrSysSeq() {
		return icrSysSeq;
	}
	public void setIcrSysSeq(Long icrSysSeq) {
		this.icrSysSeq = icrSysSeq;
	}
	public Long getIcr2SysSeq() {
		return icr2SysSeq;
	}
	public void setIcr2SysSeq(Long icr2SysSeq) {
		this.icr2SysSeq = icr2SysSeq;
	}
	public Long getProdSysSeq() {
		return prodSysSeq;
	}
	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}
	public Long getCuSysSeq() {
		return cuSysSeq;
	}
	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}
	public Integer getIsBidDeal() {
		return isBidDeal;
	}
	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}
	public Integer getIsDetached() {
		return isDetached;
	}
	public void setIsDetached(Integer isDetached) {
		this.isDetached = isDetached;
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
	public Integer getIncdntDlIndctr() {
		return incdntDlIndctr;
	}
	public void setIncdntDlIndctr(Integer incdntDlIndctr) {
		this.incdntDlIndctr = incdntDlIndctr;
	}
	public Integer getIsAutoLqdt() {
		return isAutoLqdt;
	}
	public void setIsAutoLqdt(Integer isAutoLqdt) {
		this.isAutoLqdt = isAutoLqdt;
	}
	public Integer getAutoLqdtDays() {
		return autoLqdtDays;
	}
	public void setAutoLqdtDays(Integer autoLqdtDays) {
		this.autoLqdtDays = autoLqdtDays;
	}
	public Integer getIsFunded() {
		return isFunded;
	}
	public void setIsFunded(Integer isFunded) {
		this.isFunded = isFunded;
	}
	public Integer getIsOpenEnd() {
		return isOpenEnd;
	}
	public void setIsOpenEnd(Integer isOpenEnd) {
		this.isOpenEnd = isOpenEnd;
	}
	public Integer getIsResrvLmt() {
		if(isResrvLmt == null) return 0;
		return isResrvLmt;
	}
	public void setIsResrvLmt(Integer isResrvLmt) {
		this.isResrvLmt = isResrvLmt;
	}
	public Integer getIsReservationReq() {
		return isReservationReq;
	}
	public void setIsReservationReq(Integer isReservationReq) {
		this.isReservationReq = isReservationReq;
	}
	public Long getLeSysSeq() {
		return leSysSeq;
	}
	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}
	public Date getOrigStDate() {
		return origStDate;
	}
	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}
	public Date getExpDate() {
		return expDate;
	}
	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}
	public Date getAppValDate() {
		return appValDate;
	}
	public void setAppValDate(Date appValDate) {
		this.appValDate = appValDate;
	}
	public Date getExtMatDate() {
		return extMatDate;
	}
	public void setExtMatDate(Date extMatDate) {
		this.extMatDate = extMatDate;
	}
	public Date getValueDate() {
		return valueDate;
	}
	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}
	public Integer getExtTnrDays() {
		return extTnrDays;
	}
	public void setExtTnrDays(Integer extTnrDays) {
		this.extTnrDays = extTnrDays;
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
	public BigDecimal getNegtvTlrnce() {
		return negtvTlrnce;
	}
	public void setNegtvTlrnce(BigDecimal negtvTlrnce) {
		this.negtvTlrnce = negtvTlrnce;
	}
	public BigDecimal getPostvTlrnce() {
		return postvTlrnce;
	}
	public void setPostvTlrnce(BigDecimal postvTlrnce) {
		this.postvTlrnce = postvTlrnce;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getAmountCv() {
		return amountCv;
	}
	public void setAmountCv(BigDecimal amountCv) {
		this.amountCv = amountCv;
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
	public BigDecimal getPurchasePcntBought() {
		return purchasePcntBought;
	}
	public void setPurchasePcntBought(BigDecimal purchasePcntBought) {
		this.purchasePcntBought = purchasePcntBought;
	}
	public BigDecimal getTolAmount() {
		return tolAmount;
	}
	public void setTolAmount(BigDecimal tolAmount) {
		this.tolAmount = tolAmount;
	}
	public BigDecimal getTolAmountCv() {
		return tolAmountCv;
	}
	public void setTolAmountCv(BigDecimal tolAmountCv) {
		this.tolAmountCv = tolAmountCv;
	}
	public BigDecimal getPurchaseAmount() {
		return purchaseAmount;
	}
	public void setPurchaseAmount(BigDecimal purchaseAmount) {
		this.purchaseAmount = purchaseAmount;
	}
	public BigDecimal getPurchaseAmountCv() {
		return purchaseAmountCv;
	}
	public void setPurchaseAmountCv(BigDecimal purchaseAmountCv) {
		this.purchaseAmountCv = purchaseAmountCv;
	}
	public BigDecimal getPrevBalAmount() {
		return prevBalAmount;
	}
	public void setPrevBalAmount(BigDecimal prevBalAmount) {
		this.prevBalAmount = prevBalAmount;
	}
	public BigDecimal getPrevBalAmountCv() {
		return prevBalAmountCv;
	}
	public void setPrevBalAmountCv(BigDecimal prevBalAmountCv) {
		this.prevBalAmountCv = prevBalAmountCv;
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
	public BigDecimal getBidDetchAmount() {
		return bidDetchAmount;
	}
	public void setBidDetchAmount(BigDecimal bidDetchAmount) {
		this.bidDetchAmount = bidDetchAmount;
	}
	public BigDecimal getBidDetchAmountCv() {
		return bidDetchAmountCv;
	}
	public void setBidDetchAmountCv(BigDecimal bidDetchAmountCv) {
		this.bidDetchAmountCv = bidDetchAmountCv;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Long getSecStatus() {
		return secStatus;
	}
	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}
	public Long getLstActnStatus() {
		return lstActnStatus;
	}
	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	
	
	public PartBoughtAmmendmentOptimizedDetailDto() {
		
	}
	
	
	
	public PartBoughtAmmendmentOptimizedDetailDto(Long sysSeq,String contrRefNo, String trxType, Long bidTrxSysSeq, Long cpSysSeq, Long custSysSeq,
			Long pcpSysSeq, Long dcrSysSeq, Long icrSysSeq, Long icr2SysSeq, Long prodSysSeq, Long cuSysSeq,
			Integer isBidDeal, Integer isDetached, Long ccySysSeq, BigDecimal ccyRate, Integer incdntDlIndctr,
			Integer isAutoLqdt, Integer autoLqdtDays, Integer isFunded, Integer isOpenEnd, Integer isResrvLmt,
			Integer isReservationReq, Long leSysSeq, Date origStDate, Date expDate, Date appValDate, Date extMatDate,
			Date valueDate, Integer extTnrDays, Date origPurchaseDate, Date purchaseDate, Date purchaseMatDate,
			Date stDate, Date matDate, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv, BigDecimal negtvTlrnce,
			BigDecimal postvTlrnce, BigDecimal amount, BigDecimal amountCv, BigDecimal balAmount,
			BigDecimal balAmountCv, BigDecimal purchasePcntBought, BigDecimal tolAmount, BigDecimal tolAmountCv,
			BigDecimal purchaseAmount, BigDecimal purchaseAmountCv, BigDecimal prevBalAmount,
			BigDecimal prevBalAmountCv, BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv,
			BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv, int status, Long secStatus, Long lstActnStatus,
			int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.contrRefNo = contrRefNo;
		this.trxType = trxType;
		this.bidTrxSysSeq = bidTrxSysSeq;
		this.cpSysSeq = cpSysSeq;
		this.custSysSeq = custSysSeq;
		this.pcpSysSeq = pcpSysSeq;
		this.dcrSysSeq = dcrSysSeq;
		this.icrSysSeq = icrSysSeq;
		this.icr2SysSeq = icr2SysSeq;
		this.prodSysSeq = prodSysSeq;
		this.cuSysSeq = cuSysSeq;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.ccySysSeq = ccySysSeq;
		this.ccyRate = ccyRate;
		this.incdntDlIndctr = incdntDlIndctr;
		this.isAutoLqdt = isAutoLqdt;
		this.autoLqdtDays = autoLqdtDays;
		this.isFunded = isFunded;
		this.isOpenEnd = isOpenEnd;
		this.isResrvLmt = isResrvLmt;
		this.isReservationReq = isReservationReq;
		this.leSysSeq = leSysSeq;
		this.origStDate = origStDate;
		this.expDate = expDate;
		this.appValDate = appValDate;
		this.extMatDate = extMatDate;
		this.valueDate = valueDate;
		this.extTnrDays = extTnrDays;
		this.origPurchaseDate = origPurchaseDate;
		this.purchaseDate = purchaseDate;
		this.purchaseMatDate = purchaseMatDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.negtvTlrnce = negtvTlrnce;
		this.postvTlrnce = postvTlrnce;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.purchasePcntBought = purchasePcntBought;
		this.tolAmount = tolAmount;
		this.tolAmountCv = tolAmountCv;
		this.purchaseAmount = purchaseAmount;
		this.purchaseAmountCv = purchaseAmountCv;
		this.prevBalAmount = prevBalAmount;
		this.prevBalAmountCv = prevBalAmountCv;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.versionNo = versionNo;
		
	}
	public PartBoughtAmmendmentOptimizedDetailDto(Long sysSeq, Long parentPbSysSeq, String contrRefNo, String trxType,
			Long bidTrxSysSeq, Long cpSysSeq, Long custSysSeq, Long pcpSysSeq, Long dcrSysSeq, Long icrSysSeq,
			Long icr2SysSeq, Long prodSysSeq, Long cuSysSeq, Integer isBidDeal, Integer isDetached, Long ccySysSeq,
			BigDecimal ccyRate, Integer incdntDlIndctr, Integer isAutoLqdt, Integer autoLqdtDays, Integer isFunded,
			Integer isOpenEnd, Integer isResrvLmt, Integer isReservationReq, Long leSysSeq, Date origStDate,
			Date expDate, Date appValDate, Date extMatDate, Date valueDate, Integer extTnrDays, Date origPurchaseDate,
			Date purchaseDate, Date purchaseMatDate, Date stDate, Date matDate, BigDecimal maxTrxAmount,
			BigDecimal maxTrxAmountCv, BigDecimal negtvTlrnce, BigDecimal postvTlrnce, BigDecimal amount,
			BigDecimal amountCv, BigDecimal balAmount, BigDecimal balAmountCv, BigDecimal purchasePcntBought,
			BigDecimal tolAmount, BigDecimal tolAmountCv, BigDecimal purchaseAmount, BigDecimal purchaseAmountCv,
			BigDecimal prevBalAmount, BigDecimal prevBalAmountCv, BigDecimal bidInprocessAmount,
			BigDecimal bidInprocessAmountCv, BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv, int status,
			Long secStatus, Long lstActnStatus, int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.parentPbSysSeq = parentPbSysSeq;
		this.contrRefNo = contrRefNo;
		this.trxType = trxType;
		this.bidTrxSysSeq = bidTrxSysSeq;
		this.cpSysSeq = cpSysSeq;
		this.custSysSeq = custSysSeq;
		this.pcpSysSeq = pcpSysSeq;
		this.dcrSysSeq = dcrSysSeq;
		this.icrSysSeq = icrSysSeq;
		this.icr2SysSeq = icr2SysSeq;
		this.prodSysSeq = prodSysSeq;
		this.cuSysSeq = cuSysSeq;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.ccySysSeq = ccySysSeq;
		this.ccyRate = ccyRate;
		this.incdntDlIndctr = incdntDlIndctr;
		this.isAutoLqdt = isAutoLqdt;
		this.autoLqdtDays = autoLqdtDays;
		this.isFunded = isFunded;
		this.isOpenEnd = isOpenEnd;
		this.isResrvLmt = isResrvLmt;
		this.isReservationReq = isReservationReq;
		this.leSysSeq = leSysSeq;
		this.origStDate = origStDate;
		this.expDate = expDate;
		this.appValDate = appValDate;
		this.extMatDate = extMatDate;
		this.valueDate = valueDate;
		this.extTnrDays = extTnrDays;
		this.origPurchaseDate = origPurchaseDate;
		this.purchaseDate = purchaseDate;
		this.purchaseMatDate = purchaseMatDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.negtvTlrnce = negtvTlrnce;
		this.postvTlrnce = postvTlrnce;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.purchasePcntBought = purchasePcntBought;
		this.tolAmount = tolAmount;
		this.tolAmountCv = tolAmountCv;
		this.purchaseAmount = purchaseAmount;
		this.purchaseAmountCv = purchaseAmountCv;
		this.prevBalAmount = prevBalAmount;
		this.prevBalAmountCv = prevBalAmountCv;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.versionNo = versionNo;
	}
	
	
	//----------------------------
	
	
//	
//
//	private Long applSysSeq;
//
//
//	
//
//	private Long beneSysSeq;
//	private Long branchSysSeq;
//	private String contrRefNo;
//
//
//	private Long enteredBySysSeq;
//
//	
//	private Long cttypeSysSeq;
//	private Long gdsSysSeq;
//
//	private Long indSysSeq;
//	
//	private Date lastShipDate;
//
//
//	private Long lgdSysSeq;
//	
//	
//
//	
//
//	private String othRefNo;
//
//	
//
//
//
//
//	private Long regnSysSeq;
//
//	private Date resrvLmtUpto;
//
//	private Long sctrSysSeq;
//
//	private String tfsRefNo;
//
//	private Date valueDate;
//	private Long cpCbtierSysSeq;
//	private Long custCbtierSysSeq;
//	private Long dcrCbtierSysSeq;
//	private Long icrCbtierSysSeq;
//	private Long icr2CbtierSysSeq;
//	private Long pcpCbtierSysSeq;
//
//	private Long cpCustGrpSysSeq;
//	private String cpCustGrpName;
//
//	private int cpIsLclRisk;
//
//	private Long custCustGrpSysSeq;
//
//	private Integer custIsLclRisk;
//
//	private Long dcrCustGrpSysSeq;
//
//	private int dcrIsLclRisk;
//
//	private Timestamp firstApprDate;
//
//	private Long firstApprUserSysSeq;
//
//
//	private Long icrCustGrpSysSeq;
//
//	private Integer icrIsLclRisk;
//
//	private Long icr2CustGrpSysSeq;
//
//	private Integer icr2IsLclRisk;
//
//	private Integer isApprStp;
//
//	private Integer isCntrGuarDeal;
//
//
//	private Integer isInterfaceDeal;
//
//	private Integer isRefrReq;
//
//	private Timestamp moveToHistDate;
//
//	private Long pcpCustGrpSysSeq;
//
//	private Integer pcpIsLclRisk;
//
//
//	private Timestamp secndApprDate;
//
//	private Long secndApprUserSysSeq;
//
//	private Long stpRuleSysSeq;
//
//	private String sellerRefNo;
//	private Long sellerCpSysSeq;
//	private String sellerCtry;
//
//
//	private Integer purchaseIsOpenEnded;
//
//
//
//
//
//	//FIELDS FOR DEAL LOCK Mechanism
//	private int isLock;
//	
//	private Long lockBySysSeq;
	
	
	



}
