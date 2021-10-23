package com.corrtec.mis.operations.Transaction.TransactionOnePage;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.corrtec.core.setup.collateral.CollateralModel;
import com.corrtec.corrrisk.common.comment.CommentGridDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.DistributionGridDto;
import com.corrtec.corrrisk.transaction.TransCollateralDetailDto;
import com.fasterxml.jackson.annotation.JsonFormat;

@SuppressWarnings("serial")
public class TransactionOnePageDBClass implements Serializable {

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

	private String shipFinlDestCtryName;

	private String shipFromCtryName;

	private String shipToCtryName;

	private String shipViaCtryName;

	public String currentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;
	public String currentLeName;
	public String currentName;

	public List<DAALimitExposureDto> dtoDAAExposuresAll;
	
	public List<TransCollateralDetailDto> transCollateralList;
	
	public List<CommentGridDto> commentGridDto;
	
	public List<DistributionGridDto> distributionGridDto;

	public TransactionOnePageDBClass() {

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

	public Integer getIsRefrReq() {
		return isRefrReq;
	}

	public void setIsRefrReq(Integer isRefrReq) {
		this.isRefrReq = isRefrReq;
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

	public List<DAALimitExposureDto> getDtoDAAExposuresAll() {
		return dtoDAAExposuresAll;
	}

	public void setDtoDAAExposuresAll(List<DAALimitExposureDto> dtoDAAExposuresAll) {
		this.dtoDAAExposuresAll = dtoDAAExposuresAll;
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

	public String getRefrReq() {
		return refrReq;
	}

	public void setRefrReq(String refrReq) {
		this.refrReq = refrReq;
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

	public String getBidCredit() {
		return bidCredit;
	}

	public void setBidCredit(String bidCredit) {
		this.bidCredit = bidCredit;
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

	public List<TransCollateralDetailDto> getTransCollateralList() {
		return transCollateralList;
	}

	public void setTransCollateralList(List<TransCollateralDetailDto> transCollateralList) {
		this.transCollateralList = transCollateralList;
	}

	public String getSysCcyName() {
		return sysCcyName;
	}

	public void setSysCcyName(String sysCcy) {
		this.sysCcyName = sysCcy;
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

	public String getBookingBranchComments() {
		return bookingBranchComments;
	}

	public void setBookingBranchComments(String bookingBranchComments) {
		this.bookingBranchComments = bookingBranchComments;
	}

	public String getFirstApprComments() {
		return firstApprComments;
	}

	public void setFirstApprComments(String firstApprComments) {
		this.firstApprComments = firstApprComments;
	}

	public String getSecndApprComments() {
		return secndApprComments;
	}

	public void setSecndApprComments(String secndApprComments) {
		this.secndApprComments = secndApprComments;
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

}
