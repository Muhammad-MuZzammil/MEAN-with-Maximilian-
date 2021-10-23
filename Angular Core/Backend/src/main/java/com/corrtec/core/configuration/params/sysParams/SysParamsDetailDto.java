package com.corrtec.core.configuration.params.sysParams;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;


public class SysParamsDetailDto {


	private long sysSeq;
	
	private int versionNo;

	private int userLanguage;
	
	private int tenor;
	
	private int tenorType;

	private Long sbc;
	
	private String sbcCode;

	private String sbcName;
	
	private BigDecimal avgRate;
		
	private String serverGMT;
	
	private byte allowSelectionOfCounterParty;
	
	private byte allowSelectionOfCustomer;

	private byte IsAllowAutoSubmit;

	private byte restrictDealCancelationIfUnApprovedChildExist;

	private byte showReservationSelectionOnSubmit;

	private byte showReservationSelectionOnPendingDeal;

	private byte showReservationSelectionOnReboundWithReserve;

	private byte showReservationSelectionOnFirstApprove;

	private byte showReservationSelectionOnApprove;

	private int defaultScreenAfterLogON;
	
	private int noOfRecordsInGrid;

	private BigDecimal defaultAmountForLimitAutoCreation;
	
	private int defaultVOADateForInquirryBasedOn;

	private int calculateVOAOnDate;

	private byte isShowValidityOfApprovalOnInquiry;
	
	private byte isShowApprovalValidityUponApprovalOnDeals;

	private int validityOfApprovalDaysForIquiries;

	private int validityOfApprovalDaysForDeal;

	private int validityofApprovalDaysForOpenEndedInquiries;

	private int validityofApprovalDaysForOpenEndedDeals;
	
	private String dashBoardURL ;
	
	private BigDecimal systemLevelThresholdforCustomerLimits;
	
	private BigDecimal systemLevelThresholdforCountryLimits ;

	private byte isDomainMode;

	private String managementReportingURL;
	
	private byte isAutoBookTransaction;
	
	private int basisForTransValueDate;
	
	private byte isAutoBookDistribution;

	private int basisForDistValueDate;

	private byte allowAutoBookForAmendment;
	
	private int basisForTransAmendValueDate;

	private byte autoBookForDistAmend;
	
	private int basisForDistAmendValueDate;

	private int minLen4GoodOrCommCommentAndApplicantField;

	private byte hideDeactivatedRecordsFromTheirLookupLists;

	private byte linesDecimalDigits;

	private byte dealsDecimalDigits;
	
	private byte feeBPSDecimalDigits;

	private byte pcntDecimalDigits;

	private byte ccyRateDecimalDigits;

	private int showLinesAmountIn;

	private byte restrictAutoLiquidationIfUnApprovedChidExist;

	private int userTheme;

	private int autoLiquidateAfter;

	private byte autoLiquidateWithDrawDown;

	private BigDecimal defaultAmountForLimitAutoCreationForNonRiskCountry;

	private int defaultDaysForLimitAutoCreationForNonRiskCustomer;

	private BigDecimal defaultAmountForLimitAutoCreationForNonRiskCustomer;

	private byte restrictAmendApprovalIfUnAppPaymentExists;

	private byte restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure;

	private byte isRestrictPaymentPostingIfChildGotNegative;
	
	private byte isRestrictPaymentPostingUponDistributedUnApproveAmend;

	private byte isAllowToApproveDealForRestrictedProduct;
	
	private byte isSendTransAmendNotificationToDistUnit;
	
	private byte isDisplaySingleNotificationQueue;

	private byte isAllowAppOfDistAgainstUnAppAmend;
	
	private byte isAllowUWLimitSetup4CPBranch;
	
	private byte isAllowUWBankLimitSetup4CPBranch;
	
	private byte isAllowDealApprovalAfterLimitExpiry;				 

	private byte displayCooperateCBTypeForReport;
	
	private byte allowUpdateLGDLRSIfMannuallyChangedInDeal;
	
	private byte allowUpdateRWFIfMannuallyChangedInDeal;

	private byte isShowOtherInfoTab;
	
	private byte tolerenceForAmtCompare;

	private int maxTenor;

	private byte isWriteExceptionInDB;

	private byte isWriteExceptionInFile;

	private byte allowHOInSeller;

	private byte allowBOInSeller;

	private byte authenticationType;

	private byte isApplyGreaterOpeningDateBizns;
	
	private int validityOfApprovalDaysForDealOptions;

	private int validityofApprovalDaysForOpenEndedInquiriesOptions;
	
	private int validityofApprovalDaysForOpenEndedDealsOptions;
	
	private int tenorNonRiskCountry;
	
	private int tenorNonRiskCountryOptions;
	
	private int maxTenorOptions;
	
	private int defaultVOADateForDealBasedOn;
	
	private int status;
	
	private Byte isReduceGuarantorAmt;
	
	private Byte isReduceCollateralAmt;
	
	private String statusDescr;
	
	private int dueOverDuePrPymnt;
	
	
//	private String host;
//
//	
//	private Byte isAuth;
//
//	
//	private String username;
//
//	
//	private String password;
//
//	private Byte isTls;
//
//	private Integer tlsPort;
//
//	private Byte isSSL;
//	
//	private Byte isEmailSent;
	
//	private Integer sslPort;
	
	


	public int getDueOverDuePrPymnt() {
		return dueOverDuePrPymnt;
	}

	public void setDueOverDuePrPymnt(int dueOverDuePrPymnt) {
		this.dueOverDuePrPymnt = dueOverDuePrPymnt;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getUserLanguage() {
		return userLanguage;
	}

	public void setUserLanguage(int userLanguage) {
		this.userLanguage = userLanguage;
	}

	public int getTenor() {
		return tenor;
	}

	public void setTenor(int tenor) {
		this.tenor = tenor;
	}

	public int getTenorType() {
		return tenorType;
	}

	public void setTenorType(int tenorType) {
		this.tenorType = tenorType;
	}

	public Long getSbc() {
		return sbc;
	}

	public void setSbc(Long sbc) {
		this.sbc = sbc;
	}

	public String getSbcCode() {
		return sbcCode;
	}

	public void setSbcCode(String sbcCode) {
		this.sbcCode = sbcCode;
	}

	public String getSbcName() {
		return sbcName;
	}

	public void setSbcName(String sbcName) {
		this.sbcName = sbcName;
	}

	public BigDecimal getAvgRate() {
		return avgRate;
	}

	public void setAvgRate(BigDecimal avgRate) {
		this.avgRate = avgRate;
	}

	public String getServerGMT() {
		return serverGMT;
	}

	public void setServerGMT(String serverGMT) {
		this.serverGMT = serverGMT;
	}

	public byte getAllowSelectionOfCounterParty() {
		return allowSelectionOfCounterParty;
	}

	public void setAllowSelectionOfCounterParty(byte allowSelectionOfCounterParty) {
		this.allowSelectionOfCounterParty = allowSelectionOfCounterParty;
	}

	public byte getAllowSelectionOfCustomer() {
		return allowSelectionOfCustomer;
	}

	public void setAllowSelectionOfCustomer(byte allowSelectionOfCustomer) {
		this.allowSelectionOfCustomer = allowSelectionOfCustomer;
	}

	public byte getIsAllowAutoSubmit() {
		return IsAllowAutoSubmit;
	}

	public void setIsAllowAutoSubmit(byte isAllowAutoSubmit) {
		IsAllowAutoSubmit = isAllowAutoSubmit;
	}

	public byte getRestrictDealCancelationIfUnApprovedChildExist() {
		return restrictDealCancelationIfUnApprovedChildExist;
	}

	public void setRestrictDealCancelationIfUnApprovedChildExist(byte restrictDealCancelationIfUnApprovedChildExist) {
		this.restrictDealCancelationIfUnApprovedChildExist = restrictDealCancelationIfUnApprovedChildExist;
	}

	public byte getShowReservationSelectionOnSubmit() {
		return showReservationSelectionOnSubmit;
	}

	public void setShowReservationSelectionOnSubmit(byte showReservationSelectionOnSubmit) {
		this.showReservationSelectionOnSubmit = showReservationSelectionOnSubmit;
	}

	public byte getShowReservationSelectionOnPendingDeal() {
		return showReservationSelectionOnPendingDeal;
	}

	public void setShowReservationSelectionOnPendingDeal(byte showReservationSelectionOnPendingDeal) {
		this.showReservationSelectionOnPendingDeal = showReservationSelectionOnPendingDeal;
	}

	public byte getShowReservationSelectionOnReboundWithReserve() {
		return showReservationSelectionOnReboundWithReserve;
	}

	public void setShowReservationSelectionOnReboundWithReserve(byte showReservationSelectionOnReboundWithReserve) {
		this.showReservationSelectionOnReboundWithReserve = showReservationSelectionOnReboundWithReserve;
	}

	public byte getShowReservationSelectionOnFirstApprove() {
		return showReservationSelectionOnFirstApprove;
	}

	public void setShowReservationSelectionOnFirstApprove(byte showReservationSelectionOnFirstApprove) {
		this.showReservationSelectionOnFirstApprove = showReservationSelectionOnFirstApprove;
	}

	public byte getShowReservationSelectionOnApprove() {
		return showReservationSelectionOnApprove;
	}

	public void setShowReservationSelectionOnApprove(byte showReservationSelectionOnApprove) {
		this.showReservationSelectionOnApprove = showReservationSelectionOnApprove;
	}

	public int getDefaultScreenAfterLogON() {
		return defaultScreenAfterLogON;
	}

	public void setDefaultScreenAfterLogON(int defaultScreenAfterLogON) {
		this.defaultScreenAfterLogON = defaultScreenAfterLogON;
	}

	public int getNoOfRecordsInGrid() {
		return noOfRecordsInGrid;
	}

	public void setNoOfRecordsInGrid(int noOfRecordsInGrid) {
		this.noOfRecordsInGrid = noOfRecordsInGrid;
	}

	public BigDecimal getDefaultAmountForLimitAutoCreation() {
		return defaultAmountForLimitAutoCreation;
	}

	public void setDefaultAmountForLimitAutoCreation(BigDecimal defaultAmountForLimitAutoCreation) {
		this.defaultAmountForLimitAutoCreation = defaultAmountForLimitAutoCreation;
	}

	public int getDefaultVOADateForInquirryBasedOn() {
		return defaultVOADateForInquirryBasedOn;
	}

	public void setDefaultVOADateForInquirryBasedOn(int defaultVOADateForInquirryBasedOn) {
		this.defaultVOADateForInquirryBasedOn = defaultVOADateForInquirryBasedOn;
	}

	public int getCalculateVOAOnDate() {
		return calculateVOAOnDate;
	}

	public void setCalculateVOAOnDate(int calculateVOAOnDate) {
		this.calculateVOAOnDate = calculateVOAOnDate;
	}

	public byte getIsShowValidityOfApprovalOnInquiry() {
		return isShowValidityOfApprovalOnInquiry;
	}

	public void setIsShowValidityOfApprovalOnInquiry(byte isShowValidityOfApprovalOnInquiry) {
		this.isShowValidityOfApprovalOnInquiry = isShowValidityOfApprovalOnInquiry;
	}

	public byte getIsShowApprovalValidityUponApprovalOnDeals() {
		return isShowApprovalValidityUponApprovalOnDeals;
	}

	public void setIsShowApprovalValidityUponApprovalOnDeals(byte isShowApprovalValidityUponApprovalOnDeals) {
		this.isShowApprovalValidityUponApprovalOnDeals = isShowApprovalValidityUponApprovalOnDeals;
	}

	public int getValidityOfApprovalDaysForIquiries() {
		return validityOfApprovalDaysForIquiries;
	}

	public void setValidityOfApprovalDaysForIquiries(int validityOfApprovalDaysForIquiries) {
		this.validityOfApprovalDaysForIquiries = validityOfApprovalDaysForIquiries;
	}

	public int getValidityOfApprovalDaysForDeal() {
		return validityOfApprovalDaysForDeal;
	}

	public void setValidityOfApprovalDaysForDeal(int validityOfApprovalDaysForDeal) {
		this.validityOfApprovalDaysForDeal = validityOfApprovalDaysForDeal;
	}

	public int getValidityofApprovalDaysForOpenEndedInquiries() {
		return validityofApprovalDaysForOpenEndedInquiries;
	}

	public void setValidityofApprovalDaysForOpenEndedInquiries(int validityofApprovalDaysForOpenEndedInquiries) {
		this.validityofApprovalDaysForOpenEndedInquiries = validityofApprovalDaysForOpenEndedInquiries;
	}

	public int getValidityofApprovalDaysForOpenEndedDeals() {
		return validityofApprovalDaysForOpenEndedDeals;
	}

	public void setValidityofApprovalDaysForOpenEndedDeals(int validityofApprovalDaysForOpenEndedDeals) {
		this.validityofApprovalDaysForOpenEndedDeals = validityofApprovalDaysForOpenEndedDeals;
	}

	public String getDashBoardURL() {
		return dashBoardURL;
	}

	public void setDashBoardURL(String dashBoardURL) {
		this.dashBoardURL = dashBoardURL;
	}

	public BigDecimal getSystemLevelThresholdforCustomerLimits() {
		return systemLevelThresholdforCustomerLimits;
	}

	public void setSystemLevelThresholdforCustomerLimits(BigDecimal systemLevelThresholdforCustomerLimits) {
		this.systemLevelThresholdforCustomerLimits = systemLevelThresholdforCustomerLimits;
	}

	public BigDecimal getSystemLevelThresholdforCountryLimits() {
		return systemLevelThresholdforCountryLimits;
	}

	public void setSystemLevelThresholdforCountryLimits(BigDecimal systemLevelThresholdforCountryLimits) {
		this.systemLevelThresholdforCountryLimits = systemLevelThresholdforCountryLimits;
	}

	public byte getIsDomainMode() {
		return isDomainMode;
	}

	public void setIsDomainMode(byte isDomainMode) {
		this.isDomainMode = isDomainMode;
	}

	public String getManagementReportingURL() {
		return managementReportingURL;
	}

	public void setManagementReportingURL(String managementReportingURL) {
		this.managementReportingURL = managementReportingURL;
	}

	public byte getIsAutoBookTransaction() {
		return isAutoBookTransaction;
	}

	public void setIsAutoBookTransaction(byte isAutoBookTransaction) {
		this.isAutoBookTransaction = isAutoBookTransaction;
	}

	public int getBasisForTransValueDate() {
		return basisForTransValueDate;
	}

	public void setBasisForTransValueDate(int basisForTransValueDate) {
		this.basisForTransValueDate = basisForTransValueDate;
	}

	public byte getIsAutoBookDistribution() {
		return isAutoBookDistribution;
	}

	public void setIsAutoBookDistribution(byte isAutoBookDistribution) {
		this.isAutoBookDistribution = isAutoBookDistribution;
	}

	public int getBasisForDistValueDate() {
		return basisForDistValueDate;
	}

	public void setBasisForDistValueDate(int basisForDistValueDate) {
		this.basisForDistValueDate = basisForDistValueDate;
	}

	public byte getAllowAutoBookForAmendment() {
		return allowAutoBookForAmendment;
	}

	public void setAllowAutoBookForAmendment(byte allowAutoBookForAmendment) {
		this.allowAutoBookForAmendment = allowAutoBookForAmendment;
	}

	public int getBasisForTransAmendValueDate() {
		return basisForTransAmendValueDate;
	}

	public void setBasisForTransAmendValueDate(int basisForTransAmendValueDate) {
		this.basisForTransAmendValueDate = basisForTransAmendValueDate;
	}

	public byte getAutoBookForDistAmend() {
		return autoBookForDistAmend;
	}

	public void setAutoBookForDistAmend(byte autoBookForDistAmend) {
		this.autoBookForDistAmend = autoBookForDistAmend;
	}

	public int getBasisForDistAmendValueDate() {
		return basisForDistAmendValueDate;
	}

	public void setBasisForDistAmendValueDate(int basisForDistAmendValueDate) {
		this.basisForDistAmendValueDate = basisForDistAmendValueDate;
	}

	public int getMinLen4GoodOrCommCommentAndApplicantField() {
		return minLen4GoodOrCommCommentAndApplicantField;
	}

	public void setMinLen4GoodOrCommCommentAndApplicantField(int minLen4GoodOrCommCommentAndApplicantField) {
		this.minLen4GoodOrCommCommentAndApplicantField = minLen4GoodOrCommCommentAndApplicantField;
	}

	public byte getHideDeactivatedRecordsFromTheirLookupLists() {
		return hideDeactivatedRecordsFromTheirLookupLists;
	}

	public void setHideDeactivatedRecordsFromTheirLookupLists(byte hideDeactivatedRecordsFromTheirLookupLists) {
		this.hideDeactivatedRecordsFromTheirLookupLists = hideDeactivatedRecordsFromTheirLookupLists;
	}

	public byte getLinesDecimalDigits() {
		return linesDecimalDigits;
	}

	public void setLinesDecimalDigits(byte linesDecimalDigits) {
		this.linesDecimalDigits = linesDecimalDigits;
	}

	public byte getDealsDecimalDigits() {
		return dealsDecimalDigits;
	}

	public void setDealsDecimalDigits(byte dealsDecimalDigits) {
		this.dealsDecimalDigits = dealsDecimalDigits;
	}

	public byte getFeeBPSDecimalDigits() {
		return feeBPSDecimalDigits;
	}

	public void setFeeBPSDecimalDigits(byte feeBPSDecimalDigits) {
		this.feeBPSDecimalDigits = feeBPSDecimalDigits;
	}

	public byte getPcntDecimalDigits() {
		return pcntDecimalDigits;
	}

	public void setPcntDecimalDigits(byte pcntDecimalDigits) {
		this.pcntDecimalDigits = pcntDecimalDigits;
	}

	public byte getCcyRateDecimalDigits() {
		return ccyRateDecimalDigits;
	}

	public void setCcyRateDecimalDigits(byte ccyRateDecimalDigits) {
		this.ccyRateDecimalDigits = ccyRateDecimalDigits;
	}

	public int getShowLinesAmountIn() {
		return showLinesAmountIn;
	}

	public void setShowLinesAmountIn(int showLinesAmountIn) {
		this.showLinesAmountIn = showLinesAmountIn;
	}

	public byte getRestrictAutoLiquidationIfUnApprovedChidExist() {
		return restrictAutoLiquidationIfUnApprovedChidExist;
	}

	public void setRestrictAutoLiquidationIfUnApprovedChidExist(byte restrictAutoLiquidationIfUnApprovedChidExist) {
		this.restrictAutoLiquidationIfUnApprovedChidExist = restrictAutoLiquidationIfUnApprovedChidExist;
	}

	public int getUserTheme() {
		return userTheme;
	}

	public void setUserTheme(int userTheme) {
		this.userTheme = userTheme;
	}

	public int getAutoLiquidateAfter() {
		return autoLiquidateAfter;
	}

	public void setAutoLiquidateAfter(int autoLiquidateAfter) {
		this.autoLiquidateAfter = autoLiquidateAfter;
	}

	public byte getAutoLiquidateWithDrawDown() {
		return autoLiquidateWithDrawDown;
	}

	public void setAutoLiquidateWithDrawDown(byte autoLiquidateWithDrawDown) {
		this.autoLiquidateWithDrawDown = autoLiquidateWithDrawDown;
	}

	public BigDecimal getDefaultAmountForLimitAutoCreationForNonRiskCountry() {
		return defaultAmountForLimitAutoCreationForNonRiskCountry;
	}

	public void setDefaultAmountForLimitAutoCreationForNonRiskCountry(
			BigDecimal defaultAmountForLimitAutoCreationForNonRiskCountry) {
		this.defaultAmountForLimitAutoCreationForNonRiskCountry = defaultAmountForLimitAutoCreationForNonRiskCountry;
	}

	public int getDefaultDaysForLimitAutoCreationForNonRiskCustomer() {
		return defaultDaysForLimitAutoCreationForNonRiskCustomer;
	}

	public void setDefaultDaysForLimitAutoCreationForNonRiskCustomer(
			int defaultDaysForLimitAutoCreationForNonRiskCustomer) {
		this.defaultDaysForLimitAutoCreationForNonRiskCustomer = defaultDaysForLimitAutoCreationForNonRiskCustomer;
	}

	public BigDecimal getDefaultAmountForLimitAutoCreationForNonRiskCustomer() {
		return defaultAmountForLimitAutoCreationForNonRiskCustomer;
	}

	public void setDefaultAmountForLimitAutoCreationForNonRiskCustomer(
			BigDecimal defaultAmountForLimitAutoCreationForNonRiskCustomer) {
		this.defaultAmountForLimitAutoCreationForNonRiskCustomer = defaultAmountForLimitAutoCreationForNonRiskCustomer;
	}

	public byte getRestrictAmendApprovalIfUnAppPaymentExists() {
		return restrictAmendApprovalIfUnAppPaymentExists;
	}

	public void setRestrictAmendApprovalIfUnAppPaymentExists(byte restrictAmendApprovalIfUnAppPaymentExists) {
		this.restrictAmendApprovalIfUnAppPaymentExists = restrictAmendApprovalIfUnAppPaymentExists;
	}

	public byte getRestrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure() {
		return restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure;
	}

	public void setRestrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure(
			byte restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure) {
		this.restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure = restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure;
	}

	public byte getIsRestrictPaymentPostingIfChildGotNegative() {
		return isRestrictPaymentPostingIfChildGotNegative;
	}

	public void setIsRestrictPaymentPostingIfChildGotNegative(byte isRestrictPaymentPostingIfChildGotNegative) {
		this.isRestrictPaymentPostingIfChildGotNegative = isRestrictPaymentPostingIfChildGotNegative;
	}

	public byte getIsRestrictPaymentPostingUponDistributedUnApproveAmend() {
		return isRestrictPaymentPostingUponDistributedUnApproveAmend;
	}

	public void setIsRestrictPaymentPostingUponDistributedUnApproveAmend(
			byte isRestrictPaymentPostingUponDistributedUnApproveAmend) {
		this.isRestrictPaymentPostingUponDistributedUnApproveAmend = isRestrictPaymentPostingUponDistributedUnApproveAmend;
	}

	public byte getIsAllowToApproveDealForRestrictedProduct() {
		return isAllowToApproveDealForRestrictedProduct;
	}

	public void setIsAllowToApproveDealForRestrictedProduct(byte isAllowToApproveDealForRestrictedProduct) {
		this.isAllowToApproveDealForRestrictedProduct = isAllowToApproveDealForRestrictedProduct;
	}

	public byte getIsSendTransAmendNotificationToDistUnit() {
		return isSendTransAmendNotificationToDistUnit;
	}

	public void setIsSendTransAmendNotificationToDistUnit(byte isSendTransAmendNotificationToDistUnit) {
		this.isSendTransAmendNotificationToDistUnit = isSendTransAmendNotificationToDistUnit;
	}

	public byte getIsDisplaySingleNotificationQueue() {
		return isDisplaySingleNotificationQueue;
	}

	public void setIsDisplaySingleNotificationQueue(byte isDisplaySingleNotificationQueue) {
		this.isDisplaySingleNotificationQueue = isDisplaySingleNotificationQueue;
	}

	public byte getIsAllowAppOfDistAgainstUnAppAmend() {
		return isAllowAppOfDistAgainstUnAppAmend;
	}

	public void setIsAllowAppOfDistAgainstUnAppAmend(byte isAllowAppOfDistAgainstUnAppAmend) {
		this.isAllowAppOfDistAgainstUnAppAmend = isAllowAppOfDistAgainstUnAppAmend;
	}

	public byte getIsAllowUWLimitSetup4CPBranch() {
		return isAllowUWLimitSetup4CPBranch;
	}

	public void setIsAllowUWLimitSetup4CPBranch(byte isAllowUWLimitSetup4CPBranch) {
		this.isAllowUWLimitSetup4CPBranch = isAllowUWLimitSetup4CPBranch;
	}

	public byte getIsAllowUWBankLimitSetup4CPBranch() {
		return isAllowUWBankLimitSetup4CPBranch;
	}

	public void setIsAllowUWBankLimitSetup4CPBranch(byte isAllowUWBankLimitSetup4CPBranch) {
		this.isAllowUWBankLimitSetup4CPBranch = isAllowUWBankLimitSetup4CPBranch;
	}

	public byte getIsAllowDealApprovalAfterLimitExpiry() {
		return isAllowDealApprovalAfterLimitExpiry;
	}

	public void setIsAllowDealApprovalAfterLimitExpiry(byte isAllowDealApprovalAfterLimitExpiry) {
		this.isAllowDealApprovalAfterLimitExpiry = isAllowDealApprovalAfterLimitExpiry;
	}

	public byte getDisplayCooperateCBTypeForReport() {
		return displayCooperateCBTypeForReport;
	}

	public void setDisplayCooperateCBTypeForReport(byte displayCooperateCBTypeForReport) {
		this.displayCooperateCBTypeForReport = displayCooperateCBTypeForReport;
	}

	public byte getAllowUpdateLGDLRSIfMannuallyChangedInDeal() {
		return allowUpdateLGDLRSIfMannuallyChangedInDeal;
	}

	public void setAllowUpdateLGDLRSIfMannuallyChangedInDeal(byte allowUpdateLGDLRSIfMannuallyChangedInDeal) {
		this.allowUpdateLGDLRSIfMannuallyChangedInDeal = allowUpdateLGDLRSIfMannuallyChangedInDeal;
	}

	public byte getAllowUpdateRWFIfMannuallyChangedInDeal() {
		return allowUpdateRWFIfMannuallyChangedInDeal;
	}

	public void setAllowUpdateRWFIfMannuallyChangedInDeal(byte allowUpdateRWFIfMannuallyChangedInDeal) {
		this.allowUpdateRWFIfMannuallyChangedInDeal = allowUpdateRWFIfMannuallyChangedInDeal;
	}

	public byte getIsShowOtherInfoTab() {
		return isShowOtherInfoTab;
	}

	public void setIsShowOtherInfoTab(byte isShowOtherInfoTab) {
		this.isShowOtherInfoTab = isShowOtherInfoTab;
	}

	public byte getTolerenceForAmtCompare() {
		return tolerenceForAmtCompare;
	}

	public void setTolerenceForAmtCompare(byte tolerenceForAmtCompare) {
		this.tolerenceForAmtCompare = tolerenceForAmtCompare;
	}

	public int getMaxTenor() {
		return maxTenor;
	}

	public void setMaxTenor(int maxTenor) {
		this.maxTenor = maxTenor;
	}

	public byte getIsWriteExceptionInDB() {
		return isWriteExceptionInDB;
	}

	public void setIsWriteExceptionInDB(byte isWriteExceptionInDB) {
		this.isWriteExceptionInDB = isWriteExceptionInDB;
	}

	public byte getIsWriteExceptionInFile() {
		return isWriteExceptionInFile;
	}

	public void setIsWriteExceptionInFile(byte isWriteExceptionInFile) {
		this.isWriteExceptionInFile = isWriteExceptionInFile;
	}

	public byte getAllowHOInSeller() {
		return allowHOInSeller;
	}

	public void setAllowHOInSeller(byte allowHOInSeller) {
		this.allowHOInSeller = allowHOInSeller;
	}

	public byte getAllowBOInSeller() {
		return allowBOInSeller;
	}

	public void setAllowBOInSeller(byte allowBOInSeller) {
		this.allowBOInSeller = allowBOInSeller;
	}

	public byte getAuthenticationType() {
		return authenticationType;
	}

	public void setAuthenticationType(byte authenticationType) {
		this.authenticationType = authenticationType;
	}

	public byte getIsApplyGreaterOpeningDateBizns() {
		return isApplyGreaterOpeningDateBizns;
	}

	public void setIsApplyGreaterOpeningDateBizns(byte isApplyGreaterOpeningDateBizns) {
		this.isApplyGreaterOpeningDateBizns = isApplyGreaterOpeningDateBizns;
	}

	public int getValidityOfApprovalDaysForDealOptions() {
		return validityOfApprovalDaysForDealOptions;
	}

	public void setValidityOfApprovalDaysForDealOptions(int validityOfApprovalDaysForDealOptions) {
		this.validityOfApprovalDaysForDealOptions = validityOfApprovalDaysForDealOptions;
	}

	public int getValidityofApprovalDaysForOpenEndedInquiriesOptions() {
		return validityofApprovalDaysForOpenEndedInquiriesOptions;
	}

	public void setValidityofApprovalDaysForOpenEndedInquiriesOptions(
			int validityofApprovalDaysForOpenEndedInquiriesOptions) {
		this.validityofApprovalDaysForOpenEndedInquiriesOptions = validityofApprovalDaysForOpenEndedInquiriesOptions;
	}

	public int getValidityofApprovalDaysForOpenEndedDealsOptions() {
		return validityofApprovalDaysForOpenEndedDealsOptions;
	}

	public void setValidityofApprovalDaysForOpenEndedDealsOptions(int validityofApprovalDaysForOpenEndedDealsOptions) {
		this.validityofApprovalDaysForOpenEndedDealsOptions = validityofApprovalDaysForOpenEndedDealsOptions;
	}

	public int getTenorNonRiskCountry() {
		return tenorNonRiskCountry;
	}

	public void setTenorNonRiskCountry(int tenorNonRiskCountry) {
		this.tenorNonRiskCountry = tenorNonRiskCountry;
	}

	public int getTenorNonRiskCountryOptions() {
		return tenorNonRiskCountryOptions;
	}

	public void setTenorNonRiskCountryOptions(int tenorNonRiskCountryOptions) {
		this.tenorNonRiskCountryOptions = tenorNonRiskCountryOptions;
	}

	public int getMaxTenorOptions() {
		return maxTenorOptions;
	}

	public void setMaxTenorOptions(int maxTenorOptions) {
		this.maxTenorOptions = maxTenorOptions;
	}

	public int getDefaultVOADateForDealBasedOn() {
		return defaultVOADateForDealBasedOn;
	}

	public void setDefaultVOADateForDealBasedOn(int defaultVOADateForDealBasedOn) {
		this.defaultVOADateForDealBasedOn = defaultVOADateForDealBasedOn;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public Byte getIsReduceGuarantorAmt() {
		return isReduceGuarantorAmt;
	}

	public void setIsReduceGuarantorAmt(Byte isReduceGuarantorAmt) {
		this.isReduceGuarantorAmt = isReduceGuarantorAmt;
	}

	public Byte getIsReduceCollateralAmt() {
		return isReduceCollateralAmt;
	}

	public void setIsReduceCollateralAmt(Byte isReduceCollateralAmt) {
		this.isReduceCollateralAmt = isReduceCollateralAmt;
	}


}

