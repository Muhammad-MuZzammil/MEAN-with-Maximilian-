/**
 * 
 */
package com.corrtec.core.configuration.params.sysParams;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CacheConcurrencyStrategy;
//import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.cache.annotation.Cacheable;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.currency.CurrencyModel;

/**
 * @author asad
 *
 */

@Entity
//@Cacheable   -- SBC Lookup Field Value Was Getting Lost Because Of It [08-30-2019] --
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "sysparams", schema = "crsetupadmin")
public class SysParamsModel extends BaseModel implements Serializable {

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_PARAM_SEQ")
	private long sysSeq;

	@Column(name = "VERSION_NO")
	private int versionNo;

	@Column(name = "USRLANG")
	private int userLanguage;

	@Column(name = "TNOR")
	private int tenor;

	@Column(name = "TNRTYP")
	private int tenorType;

	public int getTenorType() {
		return tenorType;
	}

	public void setTenorType(int tenorType) {
		this.tenorType = tenorType;
	}

	@Column(name = "SBC")
	private Long sbc;

	@ManyToOne(optional = true)
	@JoinColumn(name = "SBC", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currencyModel;

	public CurrencyModel getCurrencyModel() {
		return currencyModel;
	}

	public void setCurrencyModel(CurrencyModel currencyModel) {
		this.currencyModel = currencyModel;
	}

	@Column(name = "ServerGMT", length = 10)
	private String serverGMT;

	@NotNull
	@Column(name = "ALLOSELECOFCP")
	private byte allowSelectionOfCounterParty;

	@NotNull
	@Column(name = "ALLOSELECOFCUST")
	private byte allowSelectionOfCustomer;

	@NotNull
	@Column(name = "ISALLOATOSUBMT")
	private byte IsAllowAutoSubmit;

	@NotNull
	@Column(name = "RSTRCDEALCNCLIFUNAPPCHLD")
	private byte restrictDealCancelationIfUnApprovedChildExist;

	@NotNull
	@Column(name = "SHORSVRTNSELECONSUBMIT")
	private byte showReservationSelectionOnSubmit;

	@NotNull
	@Column(name = "SHORSVRTNSELECONPNDDEAL")
	private byte showReservationSelectionOnPendingDeal;

	@NotNull
	@Column(name = "SHORSVRTNSELECONRBNDRSVR")
	private byte showReservationSelectionOnReboundWithReserve;

	@NotNull
	@Column(name = "SHORSVRSELECONFRSTAPP")
	private byte showReservationSelectionOnFirstApprove;

	@NotNull
	@Column(name = "SHORSVRSELECONAPP")
	private byte showReservationSelectionOnApprove;

	@NotNull
	@Column(name = "DFLTSCRNLOGON")
	private int defaultScreenAfterLogON;

	@Column(name = "NOOFRECINGRD")
	private int noOfRecordsInGrid;

	@Column(name = "DFLTAMT4LMTATOCR")
	private BigDecimal defaultAmountForLimitAutoCreation;

	@Column(name = "DFLTVOADT4INQBSDON")
	private int defaultVOADateForInquirryBasedOn;

	@Column(name = "CALCVOAONDT")
	private int calculateVOAOnDate;

	@Column(name = "ISSHOVOAONINQRY")
	private byte isShowValidityOfApprovalOnInquiry;

	@Column(name = "ISSHOAPPVLDTYUPNAPPONDEAL")
	private byte isShowApprovalValidityUponApprovalOnDeals;

	@Column(name = "VOADYZ4INQRY")
	private int validityOfApprovalDaysForIquiries;

	@Column(name = "VOADYZ4DEAL")
	private int validityOfApprovalDaysForDeal;

	@Column(name = "VOADYZ4OPNENDINQRY")
	private int validityofApprovalDaysForOpenEndedInquiries;

	@Column(name = "VOADAYZ4OPNENDDEAL")
	private int validityofApprovalDaysForOpenEndedDeals;

	@Column(name = "DSHBRDURL", length = 255)
	private String dashBoardURL;

	@Column(name = "SYSTHRSHOLD4CUSTLMT")
	private BigDecimal systemLevelThresholdforCustomerLimits;

	@Column(name = "SYSTHRSHOLD4CTRYLMT")
	private BigDecimal systemLevelThresholdforCountryLimits;

	@Column(name = "ISDMNMOD")
	private byte isDomainMode;

	@Column(name = "MNGMNTRPTURL", length = 255)
	private String managementReportingURL;

	@Column(name = "ISATOBKTRANS")
	private byte isAutoBookTransaction;

	@Column(name = "BS4TRANSVALUDT")
	private int basisForTransValueDate;

	@Column(name = "ISATOBOKDIST")
	private byte isAutoBookDistribution;

	@Column(name = "BAS4DISTVALUDT")
	private int basisForDistValueDate;

	@Column(name = "ALOWATOBOK4AMEND")
	private byte allowAutoBookForAmendment;

	@Column(name = "BAS4TRANSAMENDVALUDT")
	private int basisForTransAmendValueDate;

	@Column(name = "ATOBOK4DISTAMEND")
	private byte autoBookForDistAmend;

	@Column(name = "BAS4DISTAMENDVALUDT")
	private int basisForDistAmendValueDate;

	@Column(name = "MINLEN4GDCOMCMNTAPPFIELD")
	private int minLen4GoodOrCommCommentAndApplicantField;

	@Column(name = "HIDDACTVRECFRMLOKUP")
	private byte hideDeactivatedRecordsFromTheirLookupLists;

	@Column(name = "LINEDECDIGITS")
	private byte linesDecimalDigits;

	@Column(name = "DEALDECDIGITS")
	private byte dealsDecimalDigits;

	@Column(name = "FEEBPSDECDIGITS")
	private byte feeBPSDecimalDigits;

	@Column(name = "PCNTDECDIGITS")
	private byte pcntDecimalDigits;

	@Column(name = "CCYRATEDECDIGITS")
	private byte ccyRateDecimalDigits;

	@Column(name = "SHOLINEAMTIN")
	private int showLinesAmountIn;

	@Column(name = "RSTRCTATOLIQUIFUNAPPCHLDEXIS")
	private byte restrictAutoLiquidationIfUnApprovedChidExist;

	@Column(name = "USRTHEME")
	private int userTheme;

	@Column(name = "ATOLIQUAFTR")
	private int autoLiquidateAfter;

	@Column(name = "ATOLIQUWITHDRAWDOWN")
	private byte autoLiquidateWithDrawDown;

	@Column(name = "DFLTMAT4LMTATOCRTN4NORSKCTRY")
	private BigDecimal defaultAmountForLimitAutoCreationForNonRiskCountry;

	@Column(name = "DFLTDAYZ4LMTATOCRTN4NORSKCUST")
	private int defaultDaysForLimitAutoCreationForNonRiskCustomer;

	@Column(name = "DFLTMAT4LMTATOCRTN4NORSKCUST ")
	private BigDecimal defaultAmountForLimitAutoCreationForNonRiskCustomer;

	@Column(name = "RSTAMENDAPPIFUNAPPPYMENTEXIST")
	private byte restrictAmendApprovalIfUnAppPaymentExists;

	@Column(name = "RSTAMENDAPPIFUNAPPPYMAKNGTVEXP")
	private byte restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure;

	@Column(name = "ISRSTPYMENTPOSTIFCHLDGOTNGTV")
	private byte isRestrictPaymentPostingIfChildGotNegative;

	@Column(name = "ISRSTPAYPOSTUPNDISTUNAPPAMEND")
	private byte isRestrictPaymentPostingUponDistributedUnApproveAmend;

	@Column(name = "ISALLOAPPDEAL4RSTRCTPRD")
	private byte isAllowToApproveDealForRestrictedProduct;

	@Column(name = "ISSENDTRANSAMENDNOTETODISTUNIT")
	private byte isSendTransAmendNotificationToDistUnit;

	@Column(name = "ISDSPLYSINGLNOTEQUEUE")
	private byte isDisplaySingleNotificationQueue;

	@Column(name = "ISALLOAPPOFDISTAGNSTUNAPPAMEND")
	private byte isAllowAppOfDistAgainstUnAppAmend;

	@Column(name = "ISALLOAPPUWLMTSETUP4CPBRNCH")
	private byte isAllowUWLimitSetup4CPBranch;

	@Column(name = "ISALOAPPUWBANKLMTSETUP4CPBRNCH")
	private byte isAllowUWBankLimitSetup4CPBranch;

	@Column(name = "ISALLODEALAPPAFTRLMTEXPR")
	private byte isAllowDealApprovalAfterLimitExpiry;

	@Column(name = "DSPLYCORPTCBTYP4RPT")
	private byte displayCooperateCBTypeForReport;

	@Column(name = "ALOUPDTLGDLRSMANULCHGDINDEAL")
	private byte allowUpdateLGDLRSIfMannuallyChangedInDeal;

	@Column(name = "ALOUPDTRWFLGDLRSMANULCHGDINDEL")
	private byte allowUpdateRWFIfMannuallyChangedInDeal;

	@Column(name = "ISSHOOTHRINFOTAB")
	private byte isShowOtherInfoTab;

	@Column(name = "TOLRNC4AMTCOMPRE")
	private byte tolerenceForAmtCompare;

	@Column(name = "MAXTNR")
	private int maxTenor;

	@Column(name = "ISWRTEXPINDB")
	private byte isWriteExceptionInDB;

	@Column(name = "ISWRTEXPINFILE")
	private byte isWriteExceptionInFile;

	@Column(name = "ISALLOHOINSELLER")
	private byte allowHOInSeller;

	@Column(name = "ISALLOBOINSELLER")
	private byte allowBOInSeller;

	@Column(name = "AUTHENTYPE")
	private byte authenticationType;

	@Column(name = "ISALLOGRTROPENDTBIZ")
	private byte isApplyGreaterOpeningDateBizns;

	@Column(name = "VALOFAPPDYZ4DEALOPTN")
	private int validityOfApprovalDaysForDealOptions;

	@Column(name = "VALOFAPPDYZ4OPNENDINQU")
	private int validityofApprovalDaysForOpenEndedInquiriesOptions;

	@Column(name = "VALOFAPPDYZ4OPNENDDEALOPTN")
	private int validityofApprovalDaysForOpenEndedDealsOptions;

	@Column(name = "TNRNONRSKCTRY")
	private int tenorNonRiskCountry;

	@Column(name = "TNRNONRSKCTRYOPTN")
	private int tenorNonRiskCountryOptions;

	@Column(name = "MAXTNROPTN")
	private int maxTenorOptions;

	@Column(name = "DEFVOADT4DEALBSDON")
	private int defaultVOADateForDealBasedOn;

	@Column(name = "STATUS")
	private int status;

	@Column(name = "IS_REDUC_GUAR_AMT")
	private Byte isReduceGuarantorAmt;

	@Column(name = "IS_REDUC_COLL_AMT")
	private Byte isReduceCollateralAmt;
//	------------------------------
	@NotNull
	@Column(name = "MAIL_HOST")
	private String host;

	@NotNull
	@Column(name = "MAIL_IS_AUTH")
	private Byte isAuth;

	@Column(name = "MAIL_USRNAME")
	private String username;

	@Column(name = "MAIL_PWD")
	private String password;

	@NotNull
	@Column(name = "MAIL_IS_TLS")
	private Byte isTls;

	@Column(name = "MAIL_TLS_PORT")
	private Integer tlsPort;

	@NotNull
	@Column(name = "MAIL_IS_SSL")
	private Byte isSSL;
	
	@NotNull
	@Column(name = "MAIL_IS_SEND_EMAIL")
	private Byte isEmailSent;
	
	@Column(name = "MAIL_SSL_PORT")
	private Integer sslPort;
	
	
	@Column(name = "IS_ALLOW_ATOBOOK_DIST")
	private Integer isAllowAutoBookDist;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@Column(name = "DU_ODU_PR2PAY_MATUTY")
	private Integer dueOverDuePrPymnt;
	
//	LOGS PROCESS WORK --
	@Column(name="PRCSS_LOG_FLDR")
	private String processLogFolder;
	
	@Column(name="PRCSS_LOG_HIST_FLDR")
	private String processLogHistoryFolder;
	
	@Column(name="PRCSS_MOV_HIST_XNO_DYS")
	private Long processLogMoveToHistoryAfterDays;

	
	@Column(name="CCYRATE_TOLERANCE")
	private BigDecimal ccyRateTolerance;
	
	@Column(name="SNDVOAMSGAFTRXDAYS")
	private Long sendVOAMsgAfterXDays;

	
	
	public Long getSendVOAMsgAfterXDays() {
		return sendVOAMsgAfterXDays;
	}

	public void setSendVOAMsgAfterXDays(Long sendVOAMsgAfterXDays) {
		this.sendVOAMsgAfterXDays = sendVOAMsgAfterXDays;
	}

	public String getProcessLogFolder() {
		return processLogFolder;
	}

	public void setProcessLogFolder(String processLogFolder) {
		this.processLogFolder = processLogFolder;
	}

	public String getProcessLogHistoryFolder() {
		return processLogHistoryFolder;
	}

	public void setProcessLogHistoryFolder(String processLogHistoryFolder) {
		this.processLogHistoryFolder = processLogHistoryFolder;
	}

	public Long getProcessLogMoveToHistoryAfterDays() {
		return processLogMoveToHistoryAfterDays;
	}

	public void setProcessLogMoveToHistoryAfterDays(Long processLogMoveToHistoryAfterDays) {
		this.processLogMoveToHistoryAfterDays = processLogMoveToHistoryAfterDays;
	}
	
//	
	
	

	public Integer getDueOverDuePrPymnt() {
		return dueOverDuePrPymnt;
	}

	public void setDueOverDuePrPymnt(Integer dueOverDuePrPymnt) {
		this.dueOverDuePrPymnt = dueOverDuePrPymnt;
	}

	public Byte getIsEmailSent() {
		return isEmailSent;
	}

	public void setIsEmailSent(Byte isEmailSent) {
		this.isEmailSent = isEmailSent;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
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

	public Long getSbc() {
		return sbc;
	}

	public void setSbc(Long sbc) {
		this.sbc = sbc;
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

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getDefaultVOADateForDealBasedOn() {
		return defaultVOADateForDealBasedOn;
	}

	public void setDefaultVOADateForDealBasedOn(int defaultVOADateForDealBasedOn) {
		this.defaultVOADateForDealBasedOn = defaultVOADateForDealBasedOn;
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

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public Byte getIsAuth() {
		return isAuth;
	}

	public void setIsAuth(Byte isAuth) {
		this.isAuth = isAuth;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Byte getIsTls() {
		return isTls;
	}

	public void setIsTls(Byte isTls) {
		this.isTls = isTls;
	}

	public Byte getIsSSL() {
		return isSSL;
	}

	public void setIsSSL(Byte isSSL) {
		this.isSSL = isSSL;
	}

	public Integer getTlsPort() {
		return tlsPort;
	}

	public void setTlsPort(Integer tlsPort) {
		this.tlsPort = tlsPort;
	}

	public Integer getSslPort() {
		return sslPort;
	}

	public void setSslPort(Integer sslPort) {
		this.sslPort = sslPort;
	}

	public Integer getIsAllowAutoBookDist() {
		return isAllowAutoBookDist;
	}

	public void setIsAllowAutoBookDist(Integer isAllowAutoBookDist) {
		this.isAllowAutoBookDist = isAllowAutoBookDist;
	}

	public BigDecimal getCcyRateTolerance() {
		return ccyRateTolerance;
	}

	public void setCcyRateTolerance(BigDecimal ccyRateTolerance) {
		this.ccyRateTolerance = ccyRateTolerance;
	}


	

}