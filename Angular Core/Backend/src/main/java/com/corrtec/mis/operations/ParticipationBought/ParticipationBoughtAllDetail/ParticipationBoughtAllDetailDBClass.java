package com.corrtec.mis.operations.ParticipationBought.ParticipationBoughtAllDetail;

import java.math.BigDecimal;
import java.util.Date;

public class ParticipationBoughtAllDetailDBClass {

	public String curentUserName;
	public long currentUserSysSeq;
	public String currentSiteCode;
	
	public long systemRefNoName;
	
	public String status;

	public String bidCredit; // This is for reservation required field.
	
	public String referredRequired;
	
	public String dealApprovedUnderUolStp; 				
	
	public String oneOffDeal; 				
	
	public long ammendmendsInProcess;
	
//	public long transactionHistory; 
	
	public long partBoughtHistory; 				// new
	
	public String controllingUnitName;
	
	public String bookingBranchName;
	
	public String contractRefNo;
	
	public String productCategory;
	
	public String sellerRefNo; 				// new
	
	public String tfsLcNo; 				// new
	
//	public String otherRefNo;
	
	public String counterpartyCode;
	
	public String counterpartyName;
	
	public String counterpartyBranchName; 		
	
	public String customerCode;
	
	public String customerName;
	
	public String customerRiskRatingIG;
	
	public String counterPartyType;
	
	public String parentOfficeCode; 			
	
	public String parentOfficeName; 				
	
	public String parentOfficeRiskRatingIG; 			
	
	public String parentOfficeCounterParty; 		
	
	public String incidentialDeal; 			
	
	public String dcrName;
	
	public String dcrRegion;
	
	public String dcrRiskRatingIG;
	
	public String icrName;
	
	public String icrRegion;
	
	public String icrRiskRatingIG;
	
	public String icr2Name;
	
	public String icr2Region;
	
	public String icr2RiskRatingIG;
	
	public String pbSellerName; 				// new
	
	public String productName;
	
//	public Date originalExposureDate;
	
//	public Date exposureDate;
	
	public Date originalPurchaseDate;   				// new
	
	public Date purchaseDate; 				// new
	
	public Date valueDate;
	
	public Date lcExpiryDate;
	
	public Date latestShipmentDate;
	
	public long tenorPeriod; 			
	
	public long documentationDays;
	
	public Date maturityDate;
	
	public long dealTenor;
	
	public Date finalPaymentDate; 		
	
	public long autoLiquidateAfter; 		
	
	public String openEndedTenor; 				
	
	public String maturityScheduleCreated; 		
	
	public String ccyCode;
	
//	public BigDecimal transcationAmount;
	
//	public String systemBaseCcy;
	
//	public BigDecimal trxamountCVinUsd;
//	
//	public BigDecimal toleranceAmountinTransCCY;
//	
//	public BigDecimal toleranceAmountCVinUSD;
//	
	public BigDecimal maxTrxAmountinTransCcy;
	
	public BigDecimal maxTrxAmountCVinUSD;
//	
//	public BigDecimal prvsTransBalAmountTransCCY;
//	
//	public BigDecimal prvsTransBalAmountCVUSD;
//	
//	public BigDecimal transBalanceAmountinTransCCY;
//	
//	public BigDecimal transBalanceAmountCVinUSD;
	
	public BigDecimal custGrossExpAmountTransCCY; 			
	
	public BigDecimal custGrossExpAmountCV; 			
	
	public BigDecimal custNetExpAmountTransCCY; 		
	
	public BigDecimal custNetExpAmountCV; 				
	
	public BigDecimal prntOfcGrossExpAmountTransCCY; 	
	
	public BigDecimal prntOfcGrossExpAmountCV; 			
	
	public BigDecimal prntOfcNetExpAmountTransCCY; 			
	
	public BigDecimal prntOfcNetExpAmountCV; 			
	
	public BigDecimal percentageBought; 				// new
	
	public BigDecimal participationAmount; 				// new
	
	public BigDecimal partAmountCVinSysBaseCCY; 				// new
	
	public BigDecimal prevPartBalAmountCVinDealCCY; 				// new
	

	public BigDecimal prevPartBalAmntCVSysBaseCCY; 				// new
	
	public BigDecimal partBalAmountCVinDealCCY; 				// new
	
	public BigDecimal partBalAmountCVinSysBaseCCY; 				// new
	

	
	public BigDecimal dcrGrossExpAmountTransCCY; 				
	
	public BigDecimal dcrGrossExpAmountCV; 				
	
	public BigDecimal dcrNetExpAmountTransCCY; 			
	
	public BigDecimal dcrNetExpAmountCV; 				
	
	public BigDecimal icrGrossExpAmountTransCCY; 				
	
	public BigDecimal icrGrossExpAmountCV; 				
	
	public BigDecimal icrNetExpAmountTransCCY; 				
	
	public BigDecimal icrNetExpAmountCV; 		
	
	public BigDecimal icr2GrossExpAmountTransCCY; 					// new			
	
	public BigDecimal icr2GrossExpAmountCV; 						// new		
	
	public BigDecimal icr2NetExpAmountTransCCY; 					// new			
	
	public BigDecimal icr2NetExpAmountCV; 				// new
	
	public BigDecimal feeAmountinUSD;
	
	public BigDecimal annualizedFeeBPPS;
	
	public BigDecimal annualizedFeeAmountinUSD;
	
	public BigDecimal grossTotalMarginAmountinUSD;
	
	public BigDecimal netTotalMarginAmountinUSD;
	
//	public String collateralName; 			
//	
//	public BigDecimal applCltrlAmountTrancCCY;
//	
//	public BigDecimal applCltrlAmountCVUSD;
//	
//	public BigDecimal effCltrlAmountTrancCCY;
//	
//	public BigDecimal effCltrlAmountCVUSD;
	
	public long distibutionsWithThisDeal;
	
	public long paymentsInProcess;
	
	public long approvedAndPostedPayments; 			
	
	public String goodsCommodityName;
	
	public String sectorDeskName;
	
	public String applicantName;
	
	public String beneficiaryName;
	
	public String beneficiaryHOCountry; 			
	
	public String clientType;
	
	public String industry;
	
	public String advisingBank;
	
	public String lgdCode;
	
	public String firstApproverUID;
	
	public Date firstApprovalDate;
	
	public String secondApproverUID;
	
	public Date secondApprovalDate;

	public Date validityOfApprovalDate;

	public String getCurentUserName() {
		return curentUserName;
	}

	public void setCurentUserName(String curentUserName) {
		this.curentUserName = curentUserName;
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

	public long getSystemRefNoName() {
		return systemRefNoName;
	}

	public void setSystemRefNoName(long systemRefNoName) {
		this.systemRefNoName = systemRefNoName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getBidCredit() {
		return bidCredit;
	}

	public void setBidCredit(String bidCredit) {
		this.bidCredit = bidCredit;
	}

	public String getReferredRequired() {
		return referredRequired;
	}

	public void setReferredRequired(String referredRequired) {
		this.referredRequired = referredRequired;
	}

	public String getDealApprovedUnderUolStp() {
		return dealApprovedUnderUolStp;
	}

	public void setDealApprovedUnderUolStp(String dealApprovedUnderUolStp) {
		this.dealApprovedUnderUolStp = dealApprovedUnderUolStp;
	}

	public String getOneOffDeal() {
		return oneOffDeal;
	}

	public void setOneOffDeal(String oneOffDeal) {
		this.oneOffDeal = oneOffDeal;
	}

	public long getAmmendmendsInProcess() {
		return ammendmendsInProcess;
	}

	public void setAmmendmendsInProcess(long ammendmendsInProcess) {
		this.ammendmendsInProcess = ammendmendsInProcess;
	}

	

	public long getPartBoughtHistory() {
		return partBoughtHistory;
	}

	public void setPartBoughtHistory(long partBoughtHistory) {
		this.partBoughtHistory = partBoughtHistory;
	}

	public String getControllingUnitName() {
		return controllingUnitName;
	}

	public void setControllingUnitName(String controllingUnitName) {
		this.controllingUnitName = controllingUnitName;
	}

	public String getBookingBranchName() {
		return bookingBranchName;
	}

	public void setBookingBranchName(String bookingBranchName) {
		this.bookingBranchName = bookingBranchName;
	}

	public String getContractRefNo() {
		return contractRefNo;
	}

	public void setContractRefNo(String contractRefNo) {
		this.contractRefNo = contractRefNo;
	}

	public String getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}

	public String getTfsLcNo() {
		return tfsLcNo;
	}

	public void setTfsLcNo(String tfsLcNo) {
		this.tfsLcNo = tfsLcNo;
	}

	public String getCounterpartyCode() {
		return counterpartyCode;
	}

	public void setCounterpartyCode(String counterpartyCode) {
		this.counterpartyCode = counterpartyCode;
	}

	public String getCounterpartyName() {
		return counterpartyName;
	}

	public void setCounterpartyName(String counterpartyName) {
		this.counterpartyName = counterpartyName;
	}

	public String getCounterpartyBranchName() {
		return counterpartyBranchName;
	}

	public void setCounterpartyBranchName(String counterpartyBranchName) {
		this.counterpartyBranchName = counterpartyBranchName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerRiskRatingIG() {
		return customerRiskRatingIG;
	}

	public void setCustomerRiskRatingIG(String customerRiskRatingIG) {
		this.customerRiskRatingIG = customerRiskRatingIG;
	}

	public String getCounterPartyType() {
		return counterPartyType;
	}

	public void setCounterPartyType(String counterPartyType) {
		this.counterPartyType = counterPartyType;
	}

	public String getParentOfficeCode() {
		return parentOfficeCode;
	}

	public void setParentOfficeCode(String parentOfficeCode) {
		this.parentOfficeCode = parentOfficeCode;
	}

	public String getParentOfficeName() {
		return parentOfficeName;
	}

	public void setParentOfficeName(String parentOfficeName) {
		this.parentOfficeName = parentOfficeName;
	}

	public String getParentOfficeRiskRatingIG() {
		return parentOfficeRiskRatingIG;
	}

	public void setParentOfficeRiskRatingIG(String parentOfficeRiskRatingIG) {
		this.parentOfficeRiskRatingIG = parentOfficeRiskRatingIG;
	}

	public String getParentOfficeCounterParty() {
		return parentOfficeCounterParty;
	}

	public void setParentOfficeCounterParty(String parentOfficeCounterParty) {
		this.parentOfficeCounterParty = parentOfficeCounterParty;
	}

	public String getIncidentialDeal() {
		return incidentialDeal;
	}

	public void setIncidentialDeal(String incidentialDeal) {
		this.incidentialDeal = incidentialDeal;
	}

	public String getDcrName() {
		return dcrName;
	}

	public void setDcrName(String dcrName) {
		this.dcrName = dcrName;
	}

	public String getDcrRegion() {
		return dcrRegion;
	}

	public void setDcrRegion(String dcrRegion) {
		this.dcrRegion = dcrRegion;
	}

	public String getDcrRiskRatingIG() {
		return dcrRiskRatingIG;
	}

	public void setDcrRiskRatingIG(String dcrRiskRatingIG) {
		this.dcrRiskRatingIG = dcrRiskRatingIG;
	}

	public String getIcrName() {
		return icrName;
	}

	public void setIcrName(String icrName) {
		this.icrName = icrName;
	}

	public String getIcrRegion() {
		return icrRegion;
	}

	public void setIcrRegion(String icrRegion) {
		this.icrRegion = icrRegion;
	}

	public String getIcrRiskRatingIG() {
		return icrRiskRatingIG;
	}

	public void setIcrRiskRatingIG(String icrRiskRatingIG) {
		this.icrRiskRatingIG = icrRiskRatingIG;
	}

	public String getIcr2Name() {
		return icr2Name;
	}

	public void setIcr2Name(String icr2Name) {
		this.icr2Name = icr2Name;
	}

	public String getIcr2Region() {
		return icr2Region;
	}

	public void setIcr2Region(String icr2Region) {
		this.icr2Region = icr2Region;
	}

	public String getIcr2RiskRatingIG() {
		return icr2RiskRatingIG;
	}

	public void setIcr2RiskRatingIG(String icr2RiskRatingIG) {
		this.icr2RiskRatingIG = icr2RiskRatingIG;
	}

	public String getPbSellerName() {
		return pbSellerName;
	}

	public void setPbSellerName(String pbSellerName) {
		this.pbSellerName = pbSellerName;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Date getOriginalPurchaseDate() {
		return originalPurchaseDate;
	}

	public void setOriginalPurchaseDate(Date originalPurchaseDate) {
		this.originalPurchaseDate = originalPurchaseDate;
	}

	

	public Date getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public Date getValueDate() {
		return valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	public Date getLcExpiryDate() {
		return lcExpiryDate;
	}

	public void setLcExpiryDate(Date lcExpiryDate) {
		this.lcExpiryDate = lcExpiryDate;
	}

	public Date getLatestShipmentDate() {
		return latestShipmentDate;
	}

	public void setLatestShipmentDate(Date latestShipmentDate) {
		this.latestShipmentDate = latestShipmentDate;
	}

	public long getTenorPeriod() {
		return tenorPeriod;
	}

	public void setTenorPeriod(long tenorPeriod) {
		this.tenorPeriod = tenorPeriod;
	}

	public long getDocumentationDays() {
		return documentationDays;
	}

	public void setDocumentationDays(long documentationDays) {
		this.documentationDays = documentationDays;
	}

	public Date getMaturityDate() {
		return maturityDate;
	}

	public void setMaturityDate(Date maturityDate) {
		this.maturityDate = maturityDate;
	}

	public long getDealTenor() {
		return dealTenor;
	}

	public void setDealTenor(long dealTenor) {
		this.dealTenor = dealTenor;
	}

	public Date getFinalPaymentDate() {
		return finalPaymentDate;
	}

	public void setFinalPaymentDate(Date finalPaymentDate) {
		this.finalPaymentDate = finalPaymentDate;
	}

	public long getAutoLiquidateAfter() {
		return autoLiquidateAfter;
	}

	public void setAutoLiquidateAfter(long autoLiquidateAfter) {
		this.autoLiquidateAfter = autoLiquidateAfter;
	}

	public String getOpenEndedTenor() {
		return openEndedTenor;
	}

	public void setOpenEndedTenor(String openEndedTenor) {
		this.openEndedTenor = openEndedTenor;
	}

	public String getMaturityScheduleCreated() {
		return maturityScheduleCreated;
	}

	public void setMaturityScheduleCreated(String maturityScheduleCreated) {
		this.maturityScheduleCreated = maturityScheduleCreated;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public BigDecimal getCustGrossExpAmountTransCCY() {
		return custGrossExpAmountTransCCY;
	}

	public void setCustGrossExpAmountTransCCY(BigDecimal custGrossExpAmountTransCCY) {
		this.custGrossExpAmountTransCCY = custGrossExpAmountTransCCY;
	}

	public BigDecimal getCustGrossExpAmountCV() {
		return custGrossExpAmountCV;
	}

	public void setCustGrossExpAmountCV(BigDecimal custGrossExpAmountCV) {
		this.custGrossExpAmountCV = custGrossExpAmountCV;
	}

	public BigDecimal getCustNetExpAmountTransCCY() {
		return custNetExpAmountTransCCY;
	}

	public void setCustNetExpAmountTransCCY(BigDecimal custNetExpAmountTransCCY) {
		this.custNetExpAmountTransCCY = custNetExpAmountTransCCY;
	}

	public BigDecimal getCustNetExpAmountCV() {
		return custNetExpAmountCV;
	}

	public void setCustNetExpAmountCV(BigDecimal custNetExpAmountCV) {
		this.custNetExpAmountCV = custNetExpAmountCV;
	}

	public BigDecimal getPrntOfcGrossExpAmountTransCCY() {
		return prntOfcGrossExpAmountTransCCY;
	}

	public void setPrntOfcGrossExpAmountTransCCY(BigDecimal prntOfcGrossExpAmountTransCCY) {
		this.prntOfcGrossExpAmountTransCCY = prntOfcGrossExpAmountTransCCY;
	}

	public BigDecimal getPrntOfcGrossExpAmountCV() {
		return prntOfcGrossExpAmountCV;
	}

	public void setPrntOfcGrossExpAmountCV(BigDecimal prntOfcGrossExpAmountCV) {
		this.prntOfcGrossExpAmountCV = prntOfcGrossExpAmountCV;
	}

	public BigDecimal getPrntOfcNetExpAmountTransCCY() {
		return prntOfcNetExpAmountTransCCY;
	}

	public void setPrntOfcNetExpAmountTransCCY(BigDecimal prntOfcNetExpAmountTransCCY) {
		this.prntOfcNetExpAmountTransCCY = prntOfcNetExpAmountTransCCY;
	}

	public BigDecimal getPrntOfcNetExpAmountCV() {
		return prntOfcNetExpAmountCV;
	}

	public void setPrntOfcNetExpAmountCV(BigDecimal prntOfcNetExpAmountCV) {
		this.prntOfcNetExpAmountCV = prntOfcNetExpAmountCV;
	}

	
	public BigDecimal getDcrGrossExpAmountTransCCY() {
		return dcrGrossExpAmountTransCCY;
	}

	public void setDcrGrossExpAmountTransCCY(BigDecimal dcrGrossExpAmountTransCCY) {
		this.dcrGrossExpAmountTransCCY = dcrGrossExpAmountTransCCY;
	}

	public BigDecimal getDcrGrossExpAmountCV() {
		return dcrGrossExpAmountCV;
	}

	public void setDcrGrossExpAmountCV(BigDecimal dcrGrossExpAmountCV) {
		this.dcrGrossExpAmountCV = dcrGrossExpAmountCV;
	}

	public BigDecimal getDcrNetExpAmountTransCCY() {
		return dcrNetExpAmountTransCCY;
	}

	public void setDcrNetExpAmountTransCCY(BigDecimal dcrNetExpAmountTransCCY) {
		this.dcrNetExpAmountTransCCY = dcrNetExpAmountTransCCY;
	}

	public BigDecimal getDcrNetExpAmountCV() {
		return dcrNetExpAmountCV;
	}

	public void setDcrNetExpAmountCV(BigDecimal dcrNetExpAmountCV) {
		this.dcrNetExpAmountCV = dcrNetExpAmountCV;
	}

	public BigDecimal getIcrGrossExpAmountTransCCY() {
		return icrGrossExpAmountTransCCY;
	}

	public void setIcrGrossExpAmountTransCCY(BigDecimal icrGrossExpAmountTransCCY) {
		this.icrGrossExpAmountTransCCY = icrGrossExpAmountTransCCY;
	}

	public BigDecimal getIcrGrossExpAmountCV() {
		return icrGrossExpAmountCV;
	}

	public void setIcrGrossExpAmountCV(BigDecimal icrGrossExpAmountCV) {
		this.icrGrossExpAmountCV = icrGrossExpAmountCV;
	}

	public BigDecimal getIcrNetExpAmountTransCCY() {
		return icrNetExpAmountTransCCY;
	}

	public void setIcrNetExpAmountTransCCY(BigDecimal icrNetExpAmountTransCCY) {
		this.icrNetExpAmountTransCCY = icrNetExpAmountTransCCY;
	}

	public BigDecimal getIcrNetExpAmountCV() {
		return icrNetExpAmountCV;
	}

	public void setIcrNetExpAmountCV(BigDecimal icrNetExpAmountCV) {
		this.icrNetExpAmountCV = icrNetExpAmountCV;
	}

	public BigDecimal getIcr2GrossExpAmountTransCCY() {
		return icr2GrossExpAmountTransCCY;
	}

	public void setIcr2GrossExpAmountTransCCY(BigDecimal icr2GrossExpAmountTransCCY) {
		this.icr2GrossExpAmountTransCCY = icr2GrossExpAmountTransCCY;
	}

	public BigDecimal getIcr2GrossExpAmountCV() {
		return icr2GrossExpAmountCV;
	}

	public void setIcr2GrossExpAmountCV(BigDecimal icr2GrossExpAmountCV) {
		this.icr2GrossExpAmountCV = icr2GrossExpAmountCV;
	}

	public BigDecimal getIcr2NetExpAmountTransCCY() {
		return icr2NetExpAmountTransCCY;
	}

	public void setIcr2NetExpAmountTransCCY(BigDecimal icr2NetExpAmountTransCCY) {
		this.icr2NetExpAmountTransCCY = icr2NetExpAmountTransCCY;
	}

	public BigDecimal getIcr2NetExpAmountCV() {
		return icr2NetExpAmountCV;
	}

	public void setIcr2NetExpAmountCV(BigDecimal icr2NetExpAmountCV) {
		this.icr2NetExpAmountCV = icr2NetExpAmountCV;
	}

	public BigDecimal getFeeAmountinUSD() {
		return feeAmountinUSD;
	}

	public void setFeeAmountinUSD(BigDecimal feeAmountinUSD) {
		this.feeAmountinUSD = feeAmountinUSD;
	}

	public BigDecimal getAnnualizedFeeBPPS() {
		return annualizedFeeBPPS;
	}

	public void setAnnualizedFeeBPPS(BigDecimal annualizedFeeBPPS) {
		this.annualizedFeeBPPS = annualizedFeeBPPS;
	}

	public BigDecimal getAnnualizedFeeAmountinUSD() {
		return annualizedFeeAmountinUSD;
	}

	public void setAnnualizedFeeAmountinUSD(BigDecimal annualizedFeeAmountinUSD) {
		this.annualizedFeeAmountinUSD = annualizedFeeAmountinUSD;
	}

	public BigDecimal getGrossTotalMarginAmountinUSD() {
		return grossTotalMarginAmountinUSD;
	}

	public void setGrossTotalMarginAmountinUSD(BigDecimal grossTotalMarginAmountinUSD) {
		this.grossTotalMarginAmountinUSD = grossTotalMarginAmountinUSD;
	}

	public BigDecimal getNetTotalMarginAmountinUSD() {
		return netTotalMarginAmountinUSD;
	}

	public void setNetTotalMarginAmountinUSD(BigDecimal netTotalMarginAmountinUSD) {
		this.netTotalMarginAmountinUSD = netTotalMarginAmountinUSD;
	}

	public long getDistibutionsWithThisDeal() {
		return distibutionsWithThisDeal;
	}

	public void setDistibutionsWithThisDeal(long distibutionsWithThisDeal) {
		this.distibutionsWithThisDeal = distibutionsWithThisDeal;
	}

	public long getPaymentsInProcess() {
		return paymentsInProcess;
	}

	public void setPaymentsInProcess(long paymentsInProcess) {
		this.paymentsInProcess = paymentsInProcess;
	}

	public long getApprovedAndPostedPayments() {
		return approvedAndPostedPayments;
	}

	public void setApprovedAndPostedPayments(long approvedAndPostedPayments) {
		this.approvedAndPostedPayments = approvedAndPostedPayments;
	}

	public String getGoodsCommodityName() {
		return goodsCommodityName;
	}

	public void setGoodsCommodityName(String goodsCommodityName) {
		this.goodsCommodityName = goodsCommodityName;
	}

	public String getSectorDeskName() {
		return sectorDeskName;
	}

	public void setSectorDeskName(String sectorDeskName) {
		this.sectorDeskName = sectorDeskName;
	}

	public String getApplicantName() {
		return applicantName;
	}

	public void setApplicantName(String applicantName) {
		this.applicantName = applicantName;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getBeneficiaryHOCountry() {
		return beneficiaryHOCountry;
	}

	public void setBeneficiaryHOCountry(String beneficiaryHOCountry) {
		this.beneficiaryHOCountry = beneficiaryHOCountry;
	}

	public String getClientType() {
		return clientType;
	}

	public void setClientType(String clientType) {
		this.clientType = clientType;
	}

	
	public String getAdvisingBank() {
		return advisingBank;
	}

	public void setAdvisingBank(String advisingBank) {
		this.advisingBank = advisingBank;
	}

	public String getLgdCode() {
		return lgdCode;
	}

	public void setLgdCode(String lgdCode) {
		this.lgdCode = lgdCode;
	}

	public String getFirstApproverUID() {
		return firstApproverUID;
	}

	public void setFirstApproverUID(String firstApproverUID) {
		this.firstApproverUID = firstApproverUID;
	}

	public Date getFirstApprovalDate() {
		return firstApprovalDate;
	}

	public void setFirstApprovalDate(Date firstApprovalDate) {
		this.firstApprovalDate = firstApprovalDate;
	}

	public String getSecondApproverUID() {
		return secondApproverUID;
	}

	public void setSecondApproverUID(String secondApproverUID) {
		this.secondApproverUID = secondApproverUID;
	}

	public Date getSecondApprovalDate() {
		return secondApprovalDate;
	}

	public void setSecondApprovalDate(Date secondApprovalDate) {
		this.secondApprovalDate = secondApprovalDate;
	}

	public Date getValidityOfApprovalDate() {
		return validityOfApprovalDate;
	}

	public void setValidityOfApprovalDate(Date validityOfApprovalDate) {
		this.validityOfApprovalDate = validityOfApprovalDate;
	}

	
	public String getSellerRefNo() {
		return sellerRefNo;
	}

	public void setSellerRefNo(String sellerRefNo) {
		this.sellerRefNo = sellerRefNo;
	}

	public BigDecimal getMaxTrxAmountinTransCcy() {
		return maxTrxAmountinTransCcy;
	}

	public void setMaxTrxAmountinTransCcy(BigDecimal maxTrxAmountinTransCcy) {
		this.maxTrxAmountinTransCcy = maxTrxAmountinTransCcy;
	}

	public BigDecimal getMaxTrxAmountCVinUSD() {
		return maxTrxAmountCVinUSD;
	}

	public void setMaxTrxAmountCVinUSD(BigDecimal maxTrxAmountCVinUSD) {
		this.maxTrxAmountCVinUSD = maxTrxAmountCVinUSD;
	}

	public BigDecimal getPercentageBought() {
		return percentageBought;
	}

	public void setPercentageBought(BigDecimal percentageBought) {
		this.percentageBought = percentageBought;
	}

	public BigDecimal getParticipationAmount() {
		return participationAmount;
	}

	public void setParticipationAmount(BigDecimal participationAmount) {
		this.participationAmount = participationAmount;
	}

	public BigDecimal getPartAmountCVinSysBaseCCY() {
		return partAmountCVinSysBaseCCY;
	}

	public void setPartAmountCVinSysBaseCCY(BigDecimal partAmountCVinSysBaseCCY) {
		this.partAmountCVinSysBaseCCY = partAmountCVinSysBaseCCY;
	}

	public BigDecimal getPrevPartBalAmountCVinDealCCY() {
		return prevPartBalAmountCVinDealCCY;
	}

	public void setPrevPartBalAmountCVinDealCCY(BigDecimal prevPartBalAmountCVinDealCCY) {
		this.prevPartBalAmountCVinDealCCY = prevPartBalAmountCVinDealCCY;
	}

	

	public BigDecimal getPrevPartBalAmntCVSysBaseCCY() {
		return prevPartBalAmntCVSysBaseCCY;
	}

	public void setPrevPartBalAmntCVSysBaseCCY(BigDecimal prevPartBalAmntCVSysBaseCCY) {
		this.prevPartBalAmntCVSysBaseCCY = prevPartBalAmntCVSysBaseCCY;
	}

	public BigDecimal getPartBalAmountCVinDealCCY() {
		return partBalAmountCVinDealCCY;
	}

	public void setPartBalAmountCVinDealCCY(BigDecimal partBalAmountCVinDealCCY) {
		this.partBalAmountCVinDealCCY = partBalAmountCVinDealCCY;
	}

	public BigDecimal getPartBalAmountCVinSysBaseCCY() {
		return partBalAmountCVinSysBaseCCY;
	}

	public void setPartBalAmountCVinSysBaseCCY(BigDecimal partBalAmountCVinSysBaseCCY) {
		this.partBalAmountCVinSysBaseCCY = partBalAmountCVinSysBaseCCY;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	

	
}
