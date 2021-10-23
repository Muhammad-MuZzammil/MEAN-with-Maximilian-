package com.corrtec.mis.operations.ParticipationBoughtAmendment.ParticipationBoughtAmendmentOnePage;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.corrtec.corrrisk.common.comment.CommentGridDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.DistributionGridDto;
import com.corrtec.corrrisk.transaction.TransCollateralDetailDto;

@SuppressWarnings("serial")
public class ParticipationBoughtAmendmentOnePageDBClass implements Serializable {

	public long sysSeq;

	public BigDecimal amount;

	public BigDecimal amountCv;

	public String applName;

	public BigDecimal balAmount;

	public BigDecimal balAmountCv;

	public String beneName;

	public String branchName;

	public String ccyName;

	public String sysCcyName;

	public String contrRefNo;

	public String custName;

	public String dcrName;

	public Long deffPyDays;

	public Long docDays;

	public Date expDate;

	public Date extMatDate;

	public String gdsName;

	public String icrName;

	public String icr2Name;

	public Date lastShipDate;

	public String lgdName;

	public Date matDate;

	public BigDecimal maxTrxAmount;

	public BigDecimal maxTrxAmountCv;

	public Date origStDate;

	public String othRefNo;

	public String prodName;

	public String shipComments;

	public Date shipDate;

	public Date stDate;

	public String tfsRefNo;

	public Date valueDate;

	public Integer isBidDeal;

	public String bidCredit;

	public Integer isRefrReq;

	public String refrReq;

	public BigDecimal tolAmount;

	public BigDecimal tolAmountCv;

	public BigDecimal feeAmt;

	public BigDecimal feeAmtCntrval;

	public BigDecimal anulizeFeeBpa;

	public BigDecimal anulizeFee;

	public BigDecimal anulizeFeeCntrval;

	public String cpName;

	public String cityName;

	public String statusDescr;

	public String cbIg;

	public String dcrIg;

	public String icrIg;

	public long dealTenor;

	public String bookingBranchComments;

	public Date firstApprDate;

	public String firstApprUsername;

	public String firstApprComments;

	public Date secndApprDate;

	public String secndApprUsername;

	public String secndApprComments;

	public long bidTrxSysSeq;

	public String bidTrxRefNo;

	public String shipFinlDestCtryName;

	public String shipFromCtryName;

	public String shipToCtryName;

	public String shipViaCtryName;

	public String sellerRefNo;

	public Date purchaseDate;
	
	public Date origPurchaseDate;

	public BigDecimal purchasePcntBought;

	public BigDecimal purchaseAmount;

	public BigDecimal purchaseAmountCv;
	
	public String currentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;
	public String currentLeName;
	public String currentName;

	public List<DAALimitExposureDto> dtoDAAExposuresAll;

	public List<TransCollateralDetailDto> transCollateralList;

	public List<CommentGridDto> commentGridDto;

	public List<DistributionGridDto> distributionGridDto;

	public ParticipationBoughtAmendmentOnePageDBClass() {

	}

	public ParticipationBoughtAmendmentOnePageDBClass(long sysSeq, BigDecimal amount, BigDecimal amountCv,
			String applName, BigDecimal balAmount, BigDecimal balAmountCv, String beneName, String branchName,
			String ccyName, String sysCcyName, String contrRefNo, String custName, String dcrName, Long deffPyDays,
			Long docDays, Date expDate, Date extMatDate, String gdsName, String icrName, String icr2Name,
			Date lastShipDate, String lgdName, Date matDate, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv,
			Date origStDate, String othRefNo, String prodName, String shipComments, Date shipDate, Date stDate,
			String tfsRefNo, Date valueDate, Integer isBidDeal, String bidCredit, Integer isRefrReq, String refrReq,
			BigDecimal tolAmount, BigDecimal tolAmountCv, BigDecimal feeAmt, BigDecimal feeAmtCntrval,
			BigDecimal anulizeFeeBpa, BigDecimal anulizeFee, BigDecimal anulizeFeeCntrval, String cpName,
			String cityName, String statusDescr, String cbIg, String dcrIg, String icrIg, long dealTenor,
			String bookingBranchComments, Date firstApprDate, String firstApprUsername, String firstApprComments,
			Date secndApprDate, String secndApprUsername, String secndApprComments, long bidTrxSysSeq,
			String bidTrxRefNo, String shipFinlDestCtryName, String shipFromCtryName, String shipToCtryName,
			String shipViaCtryName, String sellerRefNo, Date purchaseDate, Date origPurchaseDate,
			BigDecimal purchasePcntBought, BigDecimal purchaseAmount, BigDecimal purchaseAmountCv,
			String currentUserName, long currentUserSysSeq, String currentSiteCode, String currentLeName,
			String currentName, List<DAALimitExposureDto> dtoDAAExposuresAll,
			List<TransCollateralDetailDto> transCollateralList, List<CommentGridDto> commentGridDto,
			List<DistributionGridDto> distributionGridDto) {
		super();
		this.sysSeq = sysSeq;
		this.amount = amount;
		this.amountCv = amountCv;
		this.applName = applName;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.beneName = beneName;
		this.branchName = branchName;
		this.ccyName = ccyName;
		this.sysCcyName = sysCcyName;
		this.contrRefNo = contrRefNo;
		this.custName = custName;
		this.dcrName = dcrName;
		this.deffPyDays = deffPyDays;
		this.docDays = docDays;
		this.expDate = expDate;
		this.extMatDate = extMatDate;
		this.gdsName = gdsName;
		this.icrName = icrName;
		this.icr2Name = icr2Name;
		this.lastShipDate = lastShipDate;
		this.lgdName = lgdName;
		this.matDate = matDate;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.origStDate = origStDate;
		this.othRefNo = othRefNo;
		this.prodName = prodName;
		this.shipComments = shipComments;
		this.shipDate = shipDate;
		this.stDate = stDate;
		this.tfsRefNo = tfsRefNo;
		this.valueDate = valueDate;
		this.isBidDeal = isBidDeal;
		this.bidCredit = bidCredit;
		this.isRefrReq = isRefrReq;
		this.refrReq = refrReq;
		this.tolAmount = tolAmount;
		this.tolAmountCv = tolAmountCv;
		this.feeAmt = feeAmt;
		this.feeAmtCntrval = feeAmtCntrval;
		this.anulizeFeeBpa = anulizeFeeBpa;
		this.anulizeFee = anulizeFee;
		this.anulizeFeeCntrval = anulizeFeeCntrval;
		this.cpName = cpName;
		this.cityName = cityName;
		this.statusDescr = statusDescr;
		this.cbIg = cbIg;
		this.dcrIg = dcrIg;
		this.icrIg = icrIg;
		this.dealTenor = dealTenor;
		this.bookingBranchComments = bookingBranchComments;
		this.firstApprDate = firstApprDate;
		this.firstApprUsername = firstApprUsername;
		this.firstApprComments = firstApprComments;
		this.secndApprDate = secndApprDate;
		this.secndApprUsername = secndApprUsername;
		this.secndApprComments = secndApprComments;
		this.bidTrxSysSeq = bidTrxSysSeq;
		this.bidTrxRefNo = bidTrxRefNo;
		this.shipFinlDestCtryName = shipFinlDestCtryName;
		this.shipFromCtryName = shipFromCtryName;
		this.shipToCtryName = shipToCtryName;
		this.shipViaCtryName = shipViaCtryName;
		this.sellerRefNo = sellerRefNo;
		this.purchaseDate = purchaseDate;
		this.origPurchaseDate = origPurchaseDate;
		this.purchasePcntBought = purchasePcntBought;
		this.purchaseAmount = purchaseAmount;
		this.purchaseAmountCv = purchaseAmountCv;
		this.currentUserName = currentUserName;
		this.currentUserSysSeq = currentUserSysSeq;
		this.currentSiteCode = currentSiteCode;
		this.currentLeName = currentLeName;
		this.currentName = currentName;
		this.dtoDAAExposuresAll = dtoDAAExposuresAll;
		this.transCollateralList = transCollateralList;
		this.commentGridDto = commentGridDto;
		this.distributionGridDto = distributionGridDto;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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

	public String getApplName() {
		return applName;
	}

	public void setApplName(String applName) {
		this.applName = applName;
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

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public String getSysCcyName() {
		return sysCcyName;
	}

	public void setSysCcyName(String sysCcyName) {
		this.sysCcyName = sysCcyName;
	}

	public String getContrRefNo() {
		return contrRefNo;
	}

	public void setContrRefNo(String contrRefNo) {
		this.contrRefNo = contrRefNo;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getDcrName() {
		return dcrName;
	}

	public void setDcrName(String dcrName) {
		this.dcrName = dcrName;
	}

	public Long getDeffPyDays() {
		return deffPyDays;
	}

	public void setDeffPyDays(Long deffPyDays) {
		this.deffPyDays = deffPyDays;
	}

	public Long getDocDays() {
		return docDays;
	}

	public void setDocDays(Long docDays) {
		this.docDays = docDays;
	}

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Date getExtMatDate() {
		return extMatDate;
	}

	public void setExtMatDate(Date extMatDate) {
		this.extMatDate = extMatDate;
	}

	public String getGdsName() {
		return gdsName;
	}

	public void setGdsName(String gdsName) {
		this.gdsName = gdsName;
	}

	public String getIcrName() {
		return icrName;
	}

	public void setIcrName(String icrName) {
		this.icrName = icrName;
	}

	public String getIcr2Name() {
		return icr2Name;
	}

	public void setIcr2Name(String icr2Name) {
		this.icr2Name = icr2Name;
	}

	public Date getLastShipDate() {
		return lastShipDate;
	}

	public void setLastShipDate(Date lastShipDate) {
		this.lastShipDate = lastShipDate;
	}

	public String getLgdName() {
		return lgdName;
	}

	public void setLgdName(String lgdName) {
		this.lgdName = lgdName;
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

	public Date getOrigStDate() {
		return origStDate;
	}

	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}

	public String getOthRefNo() {
		return othRefNo;
	}

	public void setOthRefNo(String othRefNo) {
		this.othRefNo = othRefNo;
	}

	public String getProdName() {
		return prodName;
	}

	public void setProdName(String prodName) {
		this.prodName = prodName;
	}

	public String getShipComments() {
		return shipComments;
	}

	public void setShipComments(String shipComments) {
		this.shipComments = shipComments;
	}

	public Date getShipDate() {
		return shipDate;
	}

	public void setShipDate(Date shipDate) {
		this.shipDate = shipDate;
	}

	public Date getStDate() {
		return stDate;
	}

	public void setStDate(Date stDate) {
		this.stDate = stDate;
	}

	public String getTfsRefNo() {
		return tfsRefNo;
	}

	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}

	public Date getValueDate() {
		return valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	public Integer getIsBidDeal() {
		return isBidDeal;
	}

	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}

	public String getBidCredit() {
		return bidCredit;
	}

	public void setBidCredit(String bidCredit) {
		this.bidCredit = bidCredit;
	}

	public Integer getIsRefrReq() {
		return isRefrReq;
	}

	public void setIsRefrReq(Integer isRefrReq) {
		this.isRefrReq = isRefrReq;
	}

	public String getRefrReq() {
		return refrReq;
	}

	public void setRefrReq(String refrReq) {
		this.refrReq = refrReq;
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

	public BigDecimal getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(BigDecimal feeAmt) {
		this.feeAmt = feeAmt;
	}

	public BigDecimal getFeeAmtCntrval() {
		return feeAmtCntrval;
	}

	public void setFeeAmtCntrval(BigDecimal feeAmtCntrval) {
		this.feeAmtCntrval = feeAmtCntrval;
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

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public String getCbIg() {
		return cbIg;
	}

	public void setCbIg(String cbIg) {
		this.cbIg = cbIg;
	}

	public String getDcrIg() {
		return dcrIg;
	}

	public void setDcrIg(String dcrIg) {
		this.dcrIg = dcrIg;
	}

	public String getIcrIg() {
		return icrIg;
	}

	public void setIcrIg(String icrIg) {
		this.icrIg = icrIg;
	}

	public long getDealTenor() {
		return dealTenor;
	}

	public void setDealTenor(long dealTenor) {
		this.dealTenor = dealTenor;
	}

	public String getBookingBranchComments() {
		return bookingBranchComments;
	}

	public void setBookingBranchComments(String bookingBranchComments) {
		this.bookingBranchComments = bookingBranchComments;
	}

	public Date getFirstApprDate() {
		return firstApprDate;
	}

	public void setFirstApprDate(Date firstApprDate) {
		this.firstApprDate = firstApprDate;
	}

	public String getFirstApprUsername() {
		return firstApprUsername;
	}

	public void setFirstApprUsername(String firstApprUsername) {
		this.firstApprUsername = firstApprUsername;
	}

	public String getFirstApprComments() {
		return firstApprComments;
	}

	public void setFirstApprComments(String firstApprComments) {
		this.firstApprComments = firstApprComments;
	}

	public Date getSecndApprDate() {
		return secndApprDate;
	}

	public void setSecndApprDate(Date secndApprDate) {
		this.secndApprDate = secndApprDate;
	}

	public String getSecndApprUsername() {
		return secndApprUsername;
	}

	public void setSecndApprUsername(String secndApprUsername) {
		this.secndApprUsername = secndApprUsername;
	}

	public String getSecndApprComments() {
		return secndApprComments;
	}

	public void setSecndApprComments(String secndApprComments) {
		this.secndApprComments = secndApprComments;
	}

	public long getBidTrxSysSeq() {
		return bidTrxSysSeq;
	}

	public void setBidTrxSysSeq(long bidTrxSysSeq) {
		this.bidTrxSysSeq = bidTrxSysSeq;
	}

	public String getBidTrxRefNo() {
		return bidTrxRefNo;
	}

	public void setBidTrxRefNo(String bidTrxRefNo) {
		this.bidTrxRefNo = bidTrxRefNo;
	}

	public String getShipFinlDestCtryName() {
		return shipFinlDestCtryName;
	}

	public void setShipFinlDestCtryName(String shipFinlDestCtryName) {
		this.shipFinlDestCtryName = shipFinlDestCtryName;
	}

	public String getShipFromCtryName() {
		return shipFromCtryName;
	}

	public void setShipFromCtryName(String shipFromCtryName) {
		this.shipFromCtryName = shipFromCtryName;
	}

	public String getShipToCtryName() {
		return shipToCtryName;
	}

	public void setShipToCtryName(String shipToCtryName) {
		this.shipToCtryName = shipToCtryName;
	}

	public String getShipViaCtryName() {
		return shipViaCtryName;
	}

	public void setShipViaCtryName(String shipViaCtryName) {
		this.shipViaCtryName = shipViaCtryName;
	}

	public String getSellerRefNo() {
		return sellerRefNo;
	}

	public void setSellerRefNo(String sellerRefNo) {
		this.sellerRefNo = sellerRefNo;
	}

	public Date getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public Date getOrigPurchaseDate() {
		return origPurchaseDate;
	}

	public void setOrigPurchaseDate(Date origPurchaseDate) {
		this.origPurchaseDate = origPurchaseDate;
	}

	public BigDecimal getPurchasePcntBought() {
		return purchasePcntBought;
	}

	public void setPurchasePcntBought(BigDecimal purchasePcntBought) {
		this.purchasePcntBought = purchasePcntBought;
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

	public String getCurrentUserName() {
		return currentUserName;
	}

	public void setCurrentUserName(String currentUserName) {
		this.currentUserName = currentUserName;
	}

	public long getCurrentUserSysSeq() {
		return currentUserSysSeq;
	}

	public void setCurrentUserSysSeq(long currentUserSysSeq) {
		this.currentUserSysSeq = currentUserSysSeq;
	}

	public String getCurrentSiteCode() {
		return currentSiteCode;
	}

	public void setCurrentSiteCode(String currentSiteCode) {
		this.currentSiteCode = currentSiteCode;
	}

	public String getCurrentLeName() {
		return currentLeName;
	}

	public void setCurrentLeName(String currentLeName) {
		this.currentLeName = currentLeName;
	}

	public String getCurrentName() {
		return currentName;
	}

	public void setCurrentName(String currentName) {
		this.currentName = currentName;
	}

	public List<DAALimitExposureDto> getDtoDAAExposuresAll() {
		return dtoDAAExposuresAll;
	}

	public void setDtoDAAExposuresAll(List<DAALimitExposureDto> dtoDAAExposuresAll) {
		this.dtoDAAExposuresAll = dtoDAAExposuresAll;
	}

	public List<TransCollateralDetailDto> getTransCollateralList() {
		return transCollateralList;
	}

	public void setTransCollateralList(List<TransCollateralDetailDto> transCollateralList) {
		this.transCollateralList = transCollateralList;
	}

	public List<CommentGridDto> getCommentGridDto() {
		return commentGridDto;
	}

	public void setCommentGridDto(List<CommentGridDto> commentGridDto) {
		this.commentGridDto = commentGridDto;
	}

	public List<DistributionGridDto> getDistributionGridDto() {
		return distributionGridDto;
	}

	public void setDistributionGridDto(List<DistributionGridDto> distributionGridDto) {
		this.distributionGridDto = distributionGridDto;
	}
}