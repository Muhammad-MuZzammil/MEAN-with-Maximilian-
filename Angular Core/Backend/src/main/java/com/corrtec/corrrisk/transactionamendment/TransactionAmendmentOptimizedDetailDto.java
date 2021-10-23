package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Date;

public class TransactionAmendmentOptimizedDetailDto {

	private long sysSeq; // Amendment SysSeq

	private long parentTrxSysSeq; // Parent Transaction SysSeq

	private Integer amendmentMode;

	private BigDecimal amendmentModeAmount;

	private BigDecimal amendmentModeAmountCv;

	private Integer trxIntInfoSysSeq;

	private String contrRefNo;

	private String trxType;

	private Long bidTrxSysSeq;

	private Long cpSysSeq;

	private Long custSysSeq;

	private Long pcpSysSeq;

	private Long dcrSysSeq;

	private Long icrSysSeq;

	private Long icr2SysSeq;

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

	private Date stDate;

	private Date matDate;

	private Date extMatDate;

	private Date valueDate;

	private Integer extTnrDays;

	private BigDecimal maxTrxAmount;

	private BigDecimal maxTrxAmountCv;

	private BigDecimal negtvTlrnce;

	private BigDecimal postvTlrnce;

	private BigDecimal amount;

	private BigDecimal amountCv;

	private BigDecimal balAmount;

	private BigDecimal balAmountCv;

	private BigDecimal prevBalAmount;

	private BigDecimal prevBalAmountCv;

	private BigDecimal bidInprocessAmount;

	private BigDecimal bidInprocessAmountCv;

	private BigDecimal bidDetchAmount;

	private BigDecimal bidDetchAmountCv;

	private BigDecimal cumCollateralAmt;

	private BigDecimal cumCollateralAmtCv;

	private BigDecimal cumGuarantorAmt;

	private BigDecimal cumGuarantorAmtCv;

	private int status;

	private Long secStatus;

	private Long lstActnStatus;

	private int versionNo;

	public TransactionAmendmentOptimizedDetailDto(long sysSeq, long parentTrxSysSeq, Integer amendmentMode,
			BigDecimal amendmentModeAmount, BigDecimal amendmentModeAmountCv, Integer trxIntInfoSysSeq,
			String contrRefNo, String trxType, Long bidTrxSysSeq, Long cpSysSeq, Long custSysSeq, Long pcpSysSeq,
			Long dcrSysSeq, Long icrSysSeq, Long icr2SysSeq, Long prodSysSeq, Long cuSysSeq, Integer isBidDeal,
			Integer isDetached, Long ccySysSeq, BigDecimal ccyRate, Integer incdntDlIndctr, Integer isAutoLqdt,
			Integer autoLqdtDays, Integer isFunded, Integer isOpenEnd, Integer isResrvLmt, Integer isReservationReq,
			Long leSysSeq, Date origStDate, Date expDate, Date appValDate, Date stDate, Date matDate, Date extMatDate,
			Date valueDate, Integer extTnrDays, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv,
			BigDecimal negtvTlrnce, BigDecimal postvTlrnce, BigDecimal amount, BigDecimal amountCv,
			BigDecimal balAmount, BigDecimal balAmountCv, BigDecimal prevBalAmount, BigDecimal prevBalAmountCv,
			BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv, BigDecimal bidDetchAmount,
			BigDecimal bidDetchAmountCv, BigDecimal cumCollateralAmt, BigDecimal cumCollateralAmtCv,
			BigDecimal cumGuarantorAmt, BigDecimal cumGuarantorAmtCv, int status, Long secStatus, Long lstActnStatus,
			int versionNo) {
		super();
		this.sysSeq = sysSeq;
		this.parentTrxSysSeq = parentTrxSysSeq;
		this.amendmentMode = amendmentMode;
		this.amendmentModeAmount = amendmentModeAmount;
		this.amendmentModeAmountCv = amendmentModeAmountCv;
		this.trxIntInfoSysSeq = trxIntInfoSysSeq;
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
		this.stDate = stDate;
		this.matDate = matDate;
		this.extMatDate = extMatDate;
		this.valueDate = valueDate;
		this.extTnrDays = extTnrDays;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.negtvTlrnce = negtvTlrnce;
		this.postvTlrnce = postvTlrnce;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.prevBalAmount = prevBalAmount;
		this.prevBalAmountCv = prevBalAmountCv;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.cumCollateralAmt = cumCollateralAmt;
		this.cumCollateralAmtCv = cumCollateralAmtCv;
		this.cumGuarantorAmt = cumGuarantorAmt;
		this.cumGuarantorAmtCv = cumGuarantorAmtCv;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.versionNo = versionNo;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getParentTrxSysSeq() {
		return parentTrxSysSeq;
	}

	public void setParentTrxSysSeq(long parentTrxSysSeq) {
		this.parentTrxSysSeq = parentTrxSysSeq;
	}

	public Integer getAmendmentMode() {
		return amendmentMode;
	}

	public void setAmendmentMode(Integer amendmentMode) {
		this.amendmentMode = amendmentMode;
	}

	public BigDecimal getAmendmentModeAmount() {
		return amendmentModeAmount;
	}

	public void setAmendmentModeAmount(BigDecimal amendmentModeAmount) {
		this.amendmentModeAmount = amendmentModeAmount;
	}

	public BigDecimal getAmendmentModeAmountCv() {
		return amendmentModeAmountCv;
	}

	public void setAmendmentModeAmountCv(BigDecimal amendmentModeAmountCv) {
		this.amendmentModeAmountCv = amendmentModeAmountCv;
	}

	public Integer getTrxIntInfoSysSeq() {
		return trxIntInfoSysSeq;
	}

	public void setTrxIntInfoSysSeq(Integer trxIntInfoSysSeq) {
		this.trxIntInfoSysSeq = trxIntInfoSysSeq;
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

	public BigDecimal getCumCollateralAmt() {
		return cumCollateralAmt;
	}

	public void setCumCollateralAmt(BigDecimal cumCollateralAmt) {
		this.cumCollateralAmt = cumCollateralAmt;
	}

	public BigDecimal getCumCollateralAmtCv() {
		return cumCollateralAmtCv;
	}

	public void setCumCollateralAmtCv(BigDecimal cumCollateralAmtCv) {
		this.cumCollateralAmtCv = cumCollateralAmtCv;
	}

	public BigDecimal getCumGuarantorAmt() {
		return cumGuarantorAmt;
	}

	public void setCumGuarantorAmt(BigDecimal cumGuarantorAmt) {
		this.cumGuarantorAmt = cumGuarantorAmt;
	}

	public BigDecimal getCumGuarantorAmtCv() {
		return cumGuarantorAmtCv;
	}

	public void setCumGuarantorAmtCv(BigDecimal cumGuarantorAmtCv) {
		this.cumGuarantorAmtCv = cumGuarantorAmtCv;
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
}
