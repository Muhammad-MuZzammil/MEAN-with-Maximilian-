package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class TransactionAmendmentDetailDto {

	private long sysSeq; // Amendment sysSeq

	private long parentTrxSysSeq; // Parent Transaction SysSeq

	private Integer amendmentMode;
	private BigDecimal amendmentModeAmount;
	private BigDecimal amendmentModeAmountCv;
	private Integer trxIntInfoSysSeq;

	private Long advCbSysSeq;
	private String advCbCode;
	private String advCbName;

	@NotNull(message = "{transaction.amount.notBlank}")
	private BigDecimal amount;
	private BigDecimal amountCv;

	private Date appValDate;

	private String applFreeTxtName;
	private Long applSysSeq;
	private String applCode;
	private String applName;

	private Integer autoLqdtDays;

	private BigDecimal balAmount;

	private BigDecimal balAmountCv;

	private String beneFreeTxtName;
	private Long beneSysSeq;
	@NotBlank(message = "{transaction.beneCode.notBlank}")
	private String beneCode;
	private String beneName;

	private Long bidTrxSysSeq;
	private BigDecimal bidInprocessAmount;
	private BigDecimal bidInprocessAmountCv;

	private Long branchSysSeq;
	@NotBlank(message = "{transaction.branchCode.notBlank}")
	private String branchCode;
	private String branchName;

	private Long enteredBySysSeq;
	private String enteredByCode;
	private String enteredByName;

	private BigDecimal ccyRate;
	private Long ccySysSeq;
	private String ccyName;

	@NotBlank(message = "{transaction.contrRefNo.notBlank}")
	private String contrRefNo;

	private String cpBranchName;
	private Long cpSysSeq;
	private String cpCode;
	private String cpName;

	private Long cttypeSysSeq;

	@NotBlank(message = "{transaction.cttypeCode.notBlank}")
	private String cttypeCode;
	private String ctTypeName;

	private Long cuSysSeq;
	private String cuCode;
	private String cuName;

	private Long custSysSeq;
	private String custCode;
	private String custName;

	private Long dcrSysSeq;
	private String dcrCode;
	private String dcrName;

	private Long deffPyDays;
	private Long docDays;
	@NotNull(message = "{transaction.expDate.notBlank}")
	private Date expDate;

	private Date extMatDate;
	private Integer extTnrDays;

	private Long gdsSysSeq;
	private String gdsCode;
	private String gdsName;
	private Byte gdsIsRequiredComments;

	private Long icrSysSeq;
	private String icrCode;
	private String icrName;

	private Long icr2SysSeq;
	private String icr2Code;
	private String icr2Name;

	private Integer incdntDlIndctr; // incidental deal indicator

	private Long indSysSeq;
	private String indCode;
	private String indName;

	private Integer isAutoLqdt;

	private Integer isFunded;

	private Integer isOpenEnd;

	private Integer isResrvLmt;

	private Integer isReservationReq;

	private Date lastShipDate;

	private Long leSysSeq;
	private String leCode;
	private String leName;

	private Long lgdSysSeq;
	private String lgdCode;
	private String lgdName;

	@NotNull(message = "{transaction.matDate.notBlank}")
	private Date matDate;

	private BigDecimal maxTrxAmount;
	private BigDecimal maxTrxAmountCv;

	private BigDecimal negtvTlrnce;
	private BigDecimal postvTlrnce;

	private Date origStDate;

	private String othRefNo;

	private Long pcpSysSeq;
	private String pcpCode;
	private String pcpName;

	private BigDecimal prevBalAmount;
	private BigDecimal prevBalAmountCv;

	private Long prodSysSeq;
	private Integer prodIncdntDlIndctr; // product incidental deal indicator
	@NotBlank(message = "{transaction.prodCode.notBlank}")
	private String prodCode;
	private String prodName;

	private Long regnSysSeq;
	private String regnCode;
	private String regnName;

	private Date resrvLmtUpto;

	private Long sctrSysSeq;
	private String sctrCode;
	private String sctrName;

	private String shipComments;
	private Date shipDate;

	private Long shipFinlDestCtrySysSeq;
	private String shipFinlDestCtryCode;
	private String shipFinlDestCtryName;

	private Long shipFromCtrySysSeq;
	private String shipFromCtryCode;
	private String shipFromCtryName;

	private Long shipToCtrySysSeq;
	private String shipToCtryCode;
	private String shipToCtryName;

	private Long shipViaCtrySysSeq;
	private String shipViaCtryCode;
	private String shipViaCtryName;

	private Date stDate;

	private String tfsRefNo;

	private String trxType;

	private Date valueDate;

	private int status;
	private String statusDescr;

	private BigDecimal bidDetchAmount;
	private BigDecimal bidDetchAmountCv;

	// The Counter Party Tier Name needs NOT TO BE fetched from the repository
	// Unless there is a special need, there is no need for the CBTier Name in the
	// Dto
	// No need for "code field" for CBTier and Customer Group data
	private Long cpCbtierSysSeq;
	private Long custCbtierSysSeq;
	private Long dcrCbtierSysSeq;
	private Long icrCbtierSysSeq;
	private Long icr2CbtierSysSeq;
	private Long pcpCbtierSysSeq;

	private Long cpCustGrpSysSeq;
	private String cpCustGrpName;
	private int cpIsLclRisk;

	private Long custCustGrpSysSeq;
	private String custCustGrpName;
	private Integer custIsLclRisk;

	private Long dcrCustGrpSysSeq;
	private String dcrCustGrpName;
	private int dcrIsLclRisk;

	private Timestamp firstApprDate;
	private Long firstApprUserSysSeq;
	private String firstApprUserName;

	private Timestamp secndApprDate;
	private Long secndApprUserSysSeq;
	private String secndApprUserName;

	private Long icrCustGrpSysSeq;
	private String icrCustGrpName;
	private Integer icrIsLclRisk;

	private Long icr2CustGrpSysSeq;
	private String icr2CustGrpName;
	private Integer icr2IsLclRisk;

	private Integer isApprStp;

	private Integer isCntrGuarDeal;

	private Integer isBidDeal;

	private Integer isDetached;

	private Integer isInterfaceDeal;

	private Integer isRefrReq;

	private Timestamp moveToHistDate;

	private Long pcpCustGrpSysSeq;
	private String pcpCustGrpName;
	private Integer pcpIsLclRisk;

	private Long secStatus;
	private String secStatusDescr;

	private BigDecimal cumCollateralAmt;
	private BigDecimal cumCollateralAmtCv;

	private BigDecimal cumGuarantorAmt;
	private BigDecimal cumGuarantorAmtCv;

	private BigDecimal tolAmount;
	private BigDecimal tolAmountCv;

	private Long stpRuleSysSeq;

	private int versionNo;

	private String cityName;

	// Income summary Accordion
	private BigDecimal feeAmt;
	private BigDecimal feeAmtCntrval;

	// annualized fee bppa
	private BigDecimal anulizeFeeBpa;
	private BigDecimal anulizeFee;
	private BigDecimal anulizeFeeCntrval;

	// gross total margin amount
	private BigDecimal totalGrosMrgn;
	private BigDecimal totalGrosMrgnCntrval;

	// net total margin amount
	private BigDecimal totalNetMrgn;
	private BigDecimal totalNetMrgnCntrval;

	private Long lstActnStatus;

	// FIELDS FOR DEAL LOCK MECHANISM
	private int isLock;

	private Long lockBySysSeq;

	private String lockByUsername;

	private Date lockOn;

	private int lockId;

	private int isLockByOtherUser;

	private int isLockByMe;

	private int isExplicitLock;

	private String name;
	// END FIELDS DEAL LOCK

	private String beneComments;

	private String appComments;

	private Long isDistReq;

	// later change with actual field
	private int dlDistReqCounts;

	public TransactionAmendmentDetailDto() {
	}

	public TransactionAmendmentDetailDto(long sysSeq, long parentTrxSysSeq, Integer amendmentMode,
			BigDecimal amendmentModeAmount, BigDecimal amendmentModeAmountCv, Integer trxIntInfoSysSeq,
			Long advCbSysSeq, String advCbCode, String advCbName,
			@NotNull(message = "{transaction.amount.notBlank}") BigDecimal amount, BigDecimal amountCv, Date appValDate,
			String applFreeTxtName, Long applSysSeq, String applCode, String applName, Integer autoLqdtDays,
			BigDecimal balAmount, BigDecimal balAmountCv, String beneFreeTxtName, Long beneSysSeq,
			@NotBlank(message = "{transaction.beneCode.notBlank}") String beneCode, String beneName, Long bidTrxSysSeq,
			BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv, Long branchSysSeq,
			@NotBlank(message = "{transaction.branchCode.notBlank}") String branchCode, String branchName,
			Long enteredBySysSeq, String enteredByCode, String enteredByName, BigDecimal ccyRate, Long ccySysSeq,
			String ccyName, @NotBlank(message = "{transaction.contrRefNo.notBlank}") String contrRefNo,
			String cpBranchName, Long cpSysSeq, String cpCode, String cpName, Long cttypeSysSeq,
			@NotBlank(message = "{transaction.cttypeCode.notBlank}") String cttypeCode, String ctTypeName,
			Long cuSysSeq, String cuCode, String cuName, Long custSysSeq, String custCode, String custName,
			Long dcrSysSeq, String dcrCode, String dcrName, Long deffPyDays, Long docDays,
			@NotNull(message = "{transaction.expDate.notBlank}") Date expDate, Date extMatDate, Integer extTnrDays,
			Long gdsSysSeq, String gdsCode, String gdsName, Byte gdsIsRequiredComments, Long icrSysSeq, String icrCode,
			String icrName, Long icr2SysSeq, String icr2Code, String icr2Name, Integer incdntDlIndctr, Long indSysSeq,
			String indCode, String indName, Integer isAutoLqdt, Integer isFunded, Integer isOpenEnd, Integer isResrvLmt,
			Integer isReservationReq, Date lastShipDate, Long leSysSeq, String leCode, String leName, Long lgdSysSeq,
			String lgdCode, String lgdName, @NotNull(message = "{transaction.matDate.notBlank}") Date matDate,
			BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv, BigDecimal negtvTlrnce, BigDecimal postvTlrnce,
			Date origStDate, String othRefNo, Long pcpSysSeq, String pcpCode, String pcpName, BigDecimal prevBalAmount,
			BigDecimal prevBalAmountCv, Long prodSysSeq, Integer prodIncdntDlIndctr,
			@NotBlank(message = "{transaction.prodCode.notBlank}") String prodCode, String prodName, Long regnSysSeq,
			String regnCode, String regnName, Date resrvLmtUpto, Long sctrSysSeq, String sctrCode, String sctrName,
			String shipComments, Date shipDate, Long shipFinlDestCtrySysSeq, String shipFinlDestCtryCode,
			String shipFinlDestCtryName, Long shipFromCtrySysSeq, String shipFromCtryCode, String shipFromCtryName,
			Long shipToCtrySysSeq, String shipToCtryCode, String shipToCtryName, Long shipViaCtrySysSeq,
			String shipViaCtryCode, String shipViaCtryName, Date stDate, String tfsRefNo, String trxType,
			Date valueDate, int status, String statusDescr, BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv,
			Long cpCbtierSysSeq, Long custCbtierSysSeq, Long dcrCbtierSysSeq, Long icrCbtierSysSeq,
			Long icr2CbtierSysSeq, Long pcpCbtierSysSeq, Long cpCustGrpSysSeq, String cpCustGrpName, int cpIsLclRisk,
			Long custCustGrpSysSeq, String custCustGrpName, Integer custIsLclRisk, Long dcrCustGrpSysSeq,
			String dcrCustGrpName, int dcrIsLclRisk, Timestamp firstApprDate, Long firstApprUserSysSeq,
			String firstApprUserName, Timestamp secndApprDate, Long secndApprUserSysSeq, String secndApprUserName,
			Long icrCustGrpSysSeq, String icrCustGrpName, Integer icrIsLclRisk, Long icr2CustGrpSysSeq,
			String icr2CustGrpName, Integer icr2IsLclRisk, Integer isApprStp, Integer isCntrGuarDeal, Integer isBidDeal,
			Integer isDetached, Integer isInterfaceDeal, Integer isRefrReq, Timestamp moveToHistDate,
			Long pcpCustGrpSysSeq, String pcpCustGrpName, Integer pcpIsLclRisk, Long secStatus, String secStatusDescr,
			BigDecimal cumCollateralAmt, BigDecimal cumCollateralAmtCv, BigDecimal cumGuarantorAmt,
			BigDecimal cumGuarantorAmtCv, BigDecimal tolAmount, BigDecimal tolAmountCv, Long stpRuleSysSeq,
			int versionNo, String cityName, BigDecimal feeAmt, BigDecimal feeAmtCntrval, BigDecimal anulizeFeeBpa,
			BigDecimal anulizeFee, BigDecimal anulizeFeeCntrval, BigDecimal totalGrosMrgn,
			BigDecimal totalGrosMrgnCntrval, BigDecimal totalNetMrgn, BigDecimal totalNetMrgnCntrval,
			Long lstActnStatus, int isLock, Long lockBySysSeq, String lockByUsername, Date lockOn, int lockId,
			int isLockByOtherUser, int isLockByMe, int isExplicitLock, String name, String beneComments,
			String appComments, Long isDistReq, int dlDistReqCounts) {
		super();
		this.sysSeq = sysSeq;
		this.parentTrxSysSeq = parentTrxSysSeq;
		this.amendmentMode = amendmentMode;
		this.amendmentModeAmount = amendmentModeAmount;
		this.amendmentModeAmountCv = amendmentModeAmountCv;
		this.trxIntInfoSysSeq = trxIntInfoSysSeq;
		this.advCbSysSeq = advCbSysSeq;
		this.advCbCode = advCbCode;
		this.advCbName = advCbName;
		this.amount = amount;
		this.amountCv = amountCv;
		this.appValDate = appValDate;
		this.applFreeTxtName = applFreeTxtName;
		this.applSysSeq = applSysSeq;
		this.applCode = applCode;
		this.applName = applName;
		this.autoLqdtDays = autoLqdtDays;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.beneFreeTxtName = beneFreeTxtName;
		this.beneSysSeq = beneSysSeq;
		this.beneCode = beneCode;
		this.beneName = beneName;
		this.bidTrxSysSeq = bidTrxSysSeq;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.branchSysSeq = branchSysSeq;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.enteredBySysSeq = enteredBySysSeq;
		this.enteredByCode = enteredByCode;
		this.enteredByName = enteredByName;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.ccyName = ccyName;
		this.contrRefNo = contrRefNo;
		this.cpBranchName = cpBranchName;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cttypeSysSeq = cttypeSysSeq;
		this.cttypeCode = cttypeCode;
		this.ctTypeName = ctTypeName;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.custSysSeq = custSysSeq;
		this.custCode = custCode;
		this.custName = custName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.dcrName = dcrName;
		this.deffPyDays = deffPyDays;
		this.docDays = docDays;
		this.expDate = expDate;
		this.extMatDate = extMatDate;
		this.extTnrDays = extTnrDays;
		this.gdsSysSeq = gdsSysSeq;
		this.gdsCode = gdsCode;
		this.gdsName = gdsName;
		this.gdsIsRequiredComments = gdsIsRequiredComments;
		this.icrSysSeq = icrSysSeq;
		this.icrCode = icrCode;
		this.icrName = icrName;
		this.icr2SysSeq = icr2SysSeq;
		this.icr2Code = icr2Code;
		this.icr2Name = icr2Name;
		this.incdntDlIndctr = incdntDlIndctr;
		this.indSysSeq = indSysSeq;
		this.indCode = indCode;
		this.indName = indName;
		this.isAutoLqdt = isAutoLqdt;
		this.isFunded = isFunded;
		this.isOpenEnd = isOpenEnd;
		this.isResrvLmt = isResrvLmt;
		this.isReservationReq = isReservationReq;
		this.lastShipDate = lastShipDate;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.lgdSysSeq = lgdSysSeq;
		this.lgdCode = lgdCode;
		this.lgdName = lgdName;
		this.matDate = matDate;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.negtvTlrnce = negtvTlrnce;
		this.postvTlrnce = postvTlrnce;
		this.origStDate = origStDate;
		this.othRefNo = othRefNo;
		this.pcpSysSeq = pcpSysSeq;
		this.pcpCode = pcpCode;
		this.pcpName = pcpName;
		this.prevBalAmount = prevBalAmount;
		this.prevBalAmountCv = prevBalAmountCv;
		this.prodSysSeq = prodSysSeq;
		this.prodIncdntDlIndctr = prodIncdntDlIndctr;
		this.prodCode = prodCode;
		this.prodName = prodName;
		this.regnSysSeq = regnSysSeq;
		this.regnCode = regnCode;
		this.regnName = regnName;
		this.resrvLmtUpto = resrvLmtUpto;
		this.sctrSysSeq = sctrSysSeq;
		this.sctrCode = sctrCode;
		this.sctrName = sctrName;
		this.shipComments = shipComments;
		this.shipDate = shipDate;
		this.shipFinlDestCtrySysSeq = shipFinlDestCtrySysSeq;
		this.shipFinlDestCtryCode = shipFinlDestCtryCode;
		this.shipFinlDestCtryName = shipFinlDestCtryName;
		this.shipFromCtrySysSeq = shipFromCtrySysSeq;
		this.shipFromCtryCode = shipFromCtryCode;
		this.shipFromCtryName = shipFromCtryName;
		this.shipToCtrySysSeq = shipToCtrySysSeq;
		this.shipToCtryCode = shipToCtryCode;
		this.shipToCtryName = shipToCtryName;
		this.shipViaCtrySysSeq = shipViaCtrySysSeq;
		this.shipViaCtryCode = shipViaCtryCode;
		this.shipViaCtryName = shipViaCtryName;
		this.stDate = stDate;
		this.tfsRefNo = tfsRefNo;
		this.trxType = trxType;
		this.valueDate = valueDate;
		this.status = status;
		this.statusDescr = statusDescr;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.cpCbtierSysSeq = cpCbtierSysSeq;
		this.custCbtierSysSeq = custCbtierSysSeq;
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
		this.icrCbtierSysSeq = icrCbtierSysSeq;
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
		this.cpCustGrpName = cpCustGrpName;
		this.cpIsLclRisk = cpIsLclRisk;
		this.custCustGrpSysSeq = custCustGrpSysSeq;
		this.custCustGrpName = custCustGrpName;
		this.custIsLclRisk = custIsLclRisk;
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
		this.dcrCustGrpName = dcrCustGrpName;
		this.dcrIsLclRisk = dcrIsLclRisk;
		this.firstApprDate = firstApprDate;
		this.firstApprUserSysSeq = firstApprUserSysSeq;
		this.firstApprUserName = firstApprUserName;
		this.secndApprDate = secndApprDate;
		this.secndApprUserSysSeq = secndApprUserSysSeq;
		this.secndApprUserName = secndApprUserName;
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
		this.icrCustGrpName = icrCustGrpName;
		this.icrIsLclRisk = icrIsLclRisk;
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
		this.icr2CustGrpName = icr2CustGrpName;
		this.icr2IsLclRisk = icr2IsLclRisk;
		this.isApprStp = isApprStp;
		this.isCntrGuarDeal = isCntrGuarDeal;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.isInterfaceDeal = isInterfaceDeal;
		this.isRefrReq = isRefrReq;
		this.moveToHistDate = moveToHistDate;
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
		this.pcpCustGrpName = pcpCustGrpName;
		this.pcpIsLclRisk = pcpIsLclRisk;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
		this.cumCollateralAmt = cumCollateralAmt;
		this.cumCollateralAmtCv = cumCollateralAmtCv;
		this.cumGuarantorAmt = cumGuarantorAmt;
		this.cumGuarantorAmtCv = cumGuarantorAmtCv;
		this.tolAmount = tolAmount;
		this.tolAmountCv = tolAmountCv;
		this.stpRuleSysSeq = stpRuleSysSeq;
		this.versionNo = versionNo;
		this.cityName = cityName;
		this.feeAmt = feeAmt;
		this.feeAmtCntrval = feeAmtCntrval;
		this.anulizeFeeBpa = anulizeFeeBpa;
		this.anulizeFee = anulizeFee;
		this.anulizeFeeCntrval = anulizeFeeCntrval;
		this.totalGrosMrgn = totalGrosMrgn;
		this.totalGrosMrgnCntrval = totalGrosMrgnCntrval;
		this.totalNetMrgn = totalNetMrgn;
		this.totalNetMrgnCntrval = totalNetMrgnCntrval;
		this.lstActnStatus = lstActnStatus;
		this.isLock = isLock;
		this.lockBySysSeq = lockBySysSeq;
		this.lockByUsername = lockByUsername;
		this.lockOn = lockOn;
		this.lockId = lockId;
		this.isLockByOtherUser = isLockByOtherUser;
		this.isLockByMe = isLockByMe;
		this.isExplicitLock = isExplicitLock;
		this.name = name;
		this.beneComments = beneComments;
		this.appComments = appComments;
		this.isDistReq = isDistReq;
		this.dlDistReqCounts = dlDistReqCounts;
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

	public Long getAdvCbSysSeq() {
		return advCbSysSeq;
	}

	public void setAdvCbSysSeq(Long advCbSysSeq) {
		this.advCbSysSeq = advCbSysSeq;
	}

	public String getAdvCbCode() {
		return advCbCode;
	}

	public void setAdvCbCode(String advCbCode) {
		this.advCbCode = advCbCode;
	}

	public String getAdvCbName() {
		return advCbName;
	}

	public void setAdvCbName(String advCbName) {
		this.advCbName = advCbName;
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

	public Date getAppValDate() {
		return appValDate;
	}

	public void setAppValDate(Date appValDate) {
		this.appValDate = appValDate;
	}

	public String getApplFreeTxtName() {
		return applFreeTxtName;
	}

	public void setApplFreeTxtName(String applFreeTxtName) {
		this.applFreeTxtName = applFreeTxtName;
	}

	public Long getApplSysSeq() {
		return applSysSeq;
	}

	public void setApplSysSeq(Long applSysSeq) {
		this.applSysSeq = applSysSeq;
	}

	public String getApplCode() {
		return applCode;
	}

	public void setApplCode(String applCode) {
		this.applCode = applCode;
	}

	public String getApplName() {
		return applName;
	}

	public void setApplName(String applName) {
		this.applName = applName;
	}

	public Integer getAutoLqdtDays() {
		return autoLqdtDays;
	}

	public void setAutoLqdtDays(Integer autoLqdtDays) {
		this.autoLqdtDays = autoLqdtDays;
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

	public String getBeneFreeTxtName() {
		return beneFreeTxtName;
	}

	public void setBeneFreeTxtName(String beneFreeTxtName) {
		this.beneFreeTxtName = beneFreeTxtName;
	}

	public Long getBeneSysSeq() {
		return beneSysSeq;
	}

	public void setBeneSysSeq(Long beneSysSeq) {
		this.beneSysSeq = beneSysSeq;
	}

	public String getBeneCode() {
		return beneCode;
	}

	public void setBeneCode(String beneCode) {
		this.beneCode = beneCode;
	}

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public Long getBidTrxSysSeq() {
		return bidTrxSysSeq;
	}

	public void setBidTrxSysSeq(Long bidTrxSysSeq) {
		this.bidTrxSysSeq = bidTrxSysSeq;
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

	public Long getBranchSysSeq() {
		return branchSysSeq;
	}

	public void setBranchSysSeq(Long branchSysSeq) {
		this.branchSysSeq = branchSysSeq;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public Long getEnteredBySysSeq() {
		return enteredBySysSeq;
	}

	public void setEnteredBySysSeq(Long enteredBySysSeq) {
		this.enteredBySysSeq = enteredBySysSeq;
	}

	public String getEnteredByCode() {
		return enteredByCode;
	}

	public void setEnteredByCode(String enteredByCode) {
		this.enteredByCode = enteredByCode;
	}

	public String getEnteredByName() {
		return enteredByName;
	}

	public void setEnteredByName(String enteredByName) {
		this.enteredByName = enteredByName;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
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

	public String getCpBranchName() {
		return cpBranchName;
	}

	public void setCpBranchName(String cpBranchName) {
		this.cpBranchName = cpBranchName;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public String getCpCode() {
		return cpCode;
	}

	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public Long getCttypeSysSeq() {
		return cttypeSysSeq;
	}

	public void setCttypeSysSeq(Long cttypeSysSeq) {
		this.cttypeSysSeq = cttypeSysSeq;
	}

	public String getCttypeCode() {
		return cttypeCode;
	}

	public void setCttypeCode(String cttypeCode) {
		this.cttypeCode = cttypeCode;
	}

	public String getCtTypeName() {
		return ctTypeName;
	}

	public void setCtTypeName(String ctTypeName) {
		this.ctTypeName = ctTypeName;
	}

	public Long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public String getCuCode() {
		return cuCode;
	}

	public void setCuCode(String cuCode) {
		this.cuCode = cuCode;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public Long getCustSysSeq() {
		return custSysSeq;
	}

	public void setCustSysSeq(Long custSysSeq) {
		this.custSysSeq = custSysSeq;
	}

	public String getCustCode() {
		return custCode;
	}

	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}

	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}

	public String getDcrCode() {
		return dcrCode;
	}

	public void setDcrCode(String dcrCode) {
		this.dcrCode = dcrCode;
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

	public Integer getExtTnrDays() {
		return extTnrDays;
	}

	public void setExtTnrDays(Integer extTnrDays) {
		this.extTnrDays = extTnrDays;
	}

	public Long getGdsSysSeq() {
		return gdsSysSeq;
	}

	public void setGdsSysSeq(Long gdsSysSeq) {
		this.gdsSysSeq = gdsSysSeq;
	}

	public String getGdsCode() {
		return gdsCode;
	}

	public void setGdsCode(String gdsCode) {
		this.gdsCode = gdsCode;
	}

	public String getGdsName() {
		return gdsName;
	}

	public void setGdsName(String gdsName) {
		this.gdsName = gdsName;
	}

	public Byte getGdsIsRequiredComments() {
		return gdsIsRequiredComments;
	}

	public void setGdsIsRequiredComments(Byte gdsIsRequiredComments) {
		this.gdsIsRequiredComments = gdsIsRequiredComments;
	}

	public Long getIcrSysSeq() {
		return icrSysSeq;
	}

	public void setIcrSysSeq(Long icrSysSeq) {
		this.icrSysSeq = icrSysSeq;
	}

	public String getIcrCode() {
		return icrCode;
	}

	public void setIcrCode(String icrCode) {
		this.icrCode = icrCode;
	}

	public String getIcrName() {
		return icrName;
	}

	public void setIcrName(String icrName) {
		this.icrName = icrName;
	}

	public Long getIcr2SysSeq() {
		return icr2SysSeq;
	}

	public void setIcr2SysSeq(Long icr2SysSeq) {
		this.icr2SysSeq = icr2SysSeq;
	}

	public String getIcr2Code() {
		return icr2Code;
	}

	public void setIcr2Code(String icr2Code) {
		this.icr2Code = icr2Code;
	}

	public String getIcr2Name() {
		return icr2Name;
	}

	public void setIcr2Name(String icr2Name) {
		this.icr2Name = icr2Name;
	}

	public Integer getIncdntDlIndctr() {
		return incdntDlIndctr;
	}

	public void setIncdntDlIndctr(Integer incdntDlIndctr) {
		this.incdntDlIndctr = incdntDlIndctr;
	}

	public Long getIndSysSeq() {
		return indSysSeq;
	}

	public void setIndSysSeq(Long indSysSeq) {
		this.indSysSeq = indSysSeq;
	}

	public String getIndCode() {
		return indCode;
	}

	public void setIndCode(String indCode) {
		this.indCode = indCode;
	}

	public String getIndName() {
		return indName;
	}

	public void setIndName(String indName) {
		this.indName = indName;
	}

	public Integer getIsAutoLqdt() {
		return isAutoLqdt;
	}

	public void setIsAutoLqdt(Integer isAutoLqdt) {
		this.isAutoLqdt = isAutoLqdt;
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

	public Date getLastShipDate() {
		return lastShipDate;
	}

	public void setLastShipDate(Date lastShipDate) {
		this.lastShipDate = lastShipDate;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLeCode() {
		return leCode;
	}

	public void setLeCode(String leCode) {
		this.leCode = leCode;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public Long getLgdSysSeq() {
		return lgdSysSeq;
	}

	public void setLgdSysSeq(Long lgdSysSeq) {
		this.lgdSysSeq = lgdSysSeq;
	}

	public String getLgdCode() {
		return lgdCode;
	}

	public void setLgdCode(String lgdCode) {
		this.lgdCode = lgdCode;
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

	public Long getPcpSysSeq() {
		return pcpSysSeq;
	}

	public void setPcpSysSeq(Long pcpSysSeq) {
		this.pcpSysSeq = pcpSysSeq;
	}

	public String getPcpCode() {
		return pcpCode;
	}

	public void setPcpCode(String pcpCode) {
		this.pcpCode = pcpCode;
	}

	public String getPcpName() {
		return pcpName;
	}

	public void setPcpName(String pcpName) {
		this.pcpName = pcpName;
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

	public Long getProdSysSeq() {
		return prodSysSeq;
	}

	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}

	public Integer getProdIncdntDlIndctr() {
		return prodIncdntDlIndctr;
	}

	public void setProdIncdntDlIndctr(Integer prodIncdntDlIndctr) {
		this.prodIncdntDlIndctr = prodIncdntDlIndctr;
	}

	public String getProdCode() {
		return prodCode;
	}

	public void setProdCode(String prodCode) {
		this.prodCode = prodCode;
	}

	public String getProdName() {
		return prodName;
	}

	public void setProdName(String prodName) {
		this.prodName = prodName;
	}

	public Long getRegnSysSeq() {
		return regnSysSeq;
	}

	public void setRegnSysSeq(Long regnSysSeq) {
		this.regnSysSeq = regnSysSeq;
	}

	public String getRegnCode() {
		return regnCode;
	}

	public void setRegnCode(String regnCode) {
		this.regnCode = regnCode;
	}

	public String getRegnName() {
		return regnName;
	}

	public void setRegnName(String regnName) {
		this.regnName = regnName;
	}

	public Date getResrvLmtUpto() {
		return resrvLmtUpto;
	}

	public void setResrvLmtUpto(Date resrvLmtUpto) {
		this.resrvLmtUpto = resrvLmtUpto;
	}

	public Long getSctrSysSeq() {
		return sctrSysSeq;
	}

	public void setSctrSysSeq(Long sctrSysSeq) {
		this.sctrSysSeq = sctrSysSeq;
	}

	public String getSctrCode() {
		return sctrCode;
	}

	public void setSctrCode(String sctrCode) {
		this.sctrCode = sctrCode;
	}

	public String getSctrName() {
		return sctrName;
	}

	public void setSctrName(String sctrName) {
		this.sctrName = sctrName;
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

	public Long getShipFinlDestCtrySysSeq() {
		return shipFinlDestCtrySysSeq;
	}

	public void setShipFinlDestCtrySysSeq(Long shipFinlDestCtrySysSeq) {
		this.shipFinlDestCtrySysSeq = shipFinlDestCtrySysSeq;
	}

	public String getShipFinlDestCtryCode() {
		return shipFinlDestCtryCode;
	}

	public void setShipFinlDestCtryCode(String shipFinlDestCtryCode) {
		this.shipFinlDestCtryCode = shipFinlDestCtryCode;
	}

	public String getShipFinlDestCtryName() {
		return shipFinlDestCtryName;
	}

	public void setShipFinlDestCtryName(String shipFinlDestCtryName) {
		this.shipFinlDestCtryName = shipFinlDestCtryName;
	}

	public Long getShipFromCtrySysSeq() {
		return shipFromCtrySysSeq;
	}

	public void setShipFromCtrySysSeq(Long shipFromCtrySysSeq) {
		this.shipFromCtrySysSeq = shipFromCtrySysSeq;
	}

	public String getShipFromCtryCode() {
		return shipFromCtryCode;
	}

	public void setShipFromCtryCode(String shipFromCtryCode) {
		this.shipFromCtryCode = shipFromCtryCode;
	}

	public String getShipFromCtryName() {
		return shipFromCtryName;
	}

	public void setShipFromCtryName(String shipFromCtryName) {
		this.shipFromCtryName = shipFromCtryName;
	}

	public Long getShipToCtrySysSeq() {
		return shipToCtrySysSeq;
	}

	public void setShipToCtrySysSeq(Long shipToCtrySysSeq) {
		this.shipToCtrySysSeq = shipToCtrySysSeq;
	}

	public String getShipToCtryCode() {
		return shipToCtryCode;
	}

	public void setShipToCtryCode(String shipToCtryCode) {
		this.shipToCtryCode = shipToCtryCode;
	}

	public String getShipToCtryName() {
		return shipToCtryName;
	}

	public void setShipToCtryName(String shipToCtryName) {
		this.shipToCtryName = shipToCtryName;
	}

	public Long getShipViaCtrySysSeq() {
		return shipViaCtrySysSeq;
	}

	public void setShipViaCtrySysSeq(Long shipViaCtrySysSeq) {
		this.shipViaCtrySysSeq = shipViaCtrySysSeq;
	}

	public String getShipViaCtryCode() {
		return shipViaCtryCode;
	}

	public void setShipViaCtryCode(String shipViaCtryCode) {
		this.shipViaCtryCode = shipViaCtryCode;
	}

	public String getShipViaCtryName() {
		return shipViaCtryName;
	}

	public void setShipViaCtryName(String shipViaCtryName) {
		this.shipViaCtryName = shipViaCtryName;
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

	public String getTrxType() {
		return trxType;
	}

	public void setTrxType(String trxType) {
		this.trxType = trxType;
	}

	public Date getValueDate() {
		return valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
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

	public Long getCpCbtierSysSeq() {
		return cpCbtierSysSeq;
	}

	public void setCpCbtierSysSeq(Long cpCbtierSysSeq) {
		this.cpCbtierSysSeq = cpCbtierSysSeq;
	}

	public Long getCustCbtierSysSeq() {
		return custCbtierSysSeq;
	}

	public void setCustCbtierSysSeq(Long custCbtierSysSeq) {
		this.custCbtierSysSeq = custCbtierSysSeq;
	}

	public Long getDcrCbtierSysSeq() {
		return dcrCbtierSysSeq;
	}

	public void setDcrCbtierSysSeq(Long dcrCbtierSysSeq) {
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
	}

	public Long getIcrCbtierSysSeq() {
		return icrCbtierSysSeq;
	}

	public void setIcrCbtierSysSeq(Long icrCbtierSysSeq) {
		this.icrCbtierSysSeq = icrCbtierSysSeq;
	}

	public Long getIcr2CbtierSysSeq() {
		return icr2CbtierSysSeq;
	}

	public void setIcr2CbtierSysSeq(Long icr2CbtierSysSeq) {
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
	}

	public Long getPcpCbtierSysSeq() {
		return pcpCbtierSysSeq;
	}

	public void setPcpCbtierSysSeq(Long pcpCbtierSysSeq) {
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
	}

	public Long getCpCustGrpSysSeq() {
		return cpCustGrpSysSeq;
	}

	public void setCpCustGrpSysSeq(Long cpCustGrpSysSeq) {
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
	}

	public String getCpCustGrpName() {
		return cpCustGrpName;
	}

	public void setCpCustGrpName(String cpCustGrpName) {
		this.cpCustGrpName = cpCustGrpName;
	}

	public int getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(int cpIsLclRisk) {
		this.cpIsLclRisk = cpIsLclRisk;
	}

	public Long getCustCustGrpSysSeq() {
		return custCustGrpSysSeq;
	}

	public void setCustCustGrpSysSeq(Long custCustGrpSysSeq) {
		this.custCustGrpSysSeq = custCustGrpSysSeq;
	}

	public String getCustCustGrpName() {
		return custCustGrpName;
	}

	public void setCustCustGrpName(String custCustGrpName) {
		this.custCustGrpName = custCustGrpName;
	}

	public Integer getCustIsLclRisk() {
		return custIsLclRisk;
	}

	public void setCustIsLclRisk(Integer custIsLclRisk) {
		this.custIsLclRisk = custIsLclRisk;
	}

	public Long getDcrCustGrpSysSeq() {
		return dcrCustGrpSysSeq;
	}

	public void setDcrCustGrpSysSeq(Long dcrCustGrpSysSeq) {
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
	}

	public String getDcrCustGrpName() {
		return dcrCustGrpName;
	}

	public void setDcrCustGrpName(String dcrCustGrpName) {
		this.dcrCustGrpName = dcrCustGrpName;
	}

	public int getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(int dcrIsLclRisk) {
		this.dcrIsLclRisk = dcrIsLclRisk;
	}

	public Timestamp getFirstApprDate() {
		return firstApprDate;
	}

	public void setFirstApprDate(Timestamp firstApprDate) {
		this.firstApprDate = firstApprDate;
	}

	public Long getFirstApprUserSysSeq() {
		return firstApprUserSysSeq;
	}

	public void setFirstApprUserSysSeq(Long firstApprUserSysSeq) {
		this.firstApprUserSysSeq = firstApprUserSysSeq;
	}

	public String getFirstApprUserName() {
		return firstApprUserName;
	}

	public void setFirstApprUserName(String firstApprUserName) {
		this.firstApprUserName = firstApprUserName;
	}

	public Timestamp getSecndApprDate() {
		return secndApprDate;
	}

	public void setSecndApprDate(Timestamp secndApprDate) {
		this.secndApprDate = secndApprDate;
	}

	public Long getSecndApprUserSysSeq() {
		return secndApprUserSysSeq;
	}

	public void setSecndApprUserSysSeq(Long secndApprUserSysSeq) {
		this.secndApprUserSysSeq = secndApprUserSysSeq;
	}

	public String getSecndApprUserName() {
		return secndApprUserName;
	}

	public void setSecndApprUserName(String secndApprUserName) {
		this.secndApprUserName = secndApprUserName;
	}

	public Long getIcrCustGrpSysSeq() {
		return icrCustGrpSysSeq;
	}

	public void setIcrCustGrpSysSeq(Long icrCustGrpSysSeq) {
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
	}

	public String getIcrCustGrpName() {
		return icrCustGrpName;
	}

	public void setIcrCustGrpName(String icrCustGrpName) {
		this.icrCustGrpName = icrCustGrpName;
	}

	public Integer getIcrIsLclRisk() {
		return icrIsLclRisk;
	}

	public void setIcrIsLclRisk(Integer icrIsLclRisk) {
		this.icrIsLclRisk = icrIsLclRisk;
	}

	public Long getIcr2CustGrpSysSeq() {
		return icr2CustGrpSysSeq;
	}

	public void setIcr2CustGrpSysSeq(Long icr2CustGrpSysSeq) {
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
	}

	public String getIcr2CustGrpName() {
		return icr2CustGrpName;
	}

	public void setIcr2CustGrpName(String icr2CustGrpName) {
		this.icr2CustGrpName = icr2CustGrpName;
	}

	public Integer getIcr2IsLclRisk() {
		return icr2IsLclRisk;
	}

	public void setIcr2IsLclRisk(Integer icr2IsLclRisk) {
		this.icr2IsLclRisk = icr2IsLclRisk;
	}

	public Integer getIsApprStp() {
		return isApprStp;
	}

	public void setIsApprStp(Integer isApprStp) {
		this.isApprStp = isApprStp;
	}

	public Integer getIsCntrGuarDeal() {
		return isCntrGuarDeal;
	}

	public void setIsCntrGuarDeal(Integer isCntrGuarDeal) {
		this.isCntrGuarDeal = isCntrGuarDeal;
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

	public Integer getIsInterfaceDeal() {
		return isInterfaceDeal;
	}

	public void setIsInterfaceDeal(Integer isInterfaceDeal) {
		this.isInterfaceDeal = isInterfaceDeal;
	}

	public Integer getIsRefrReq() {
		return isRefrReq;
	}

	public void setIsRefrReq(Integer isRefrReq) {
		this.isRefrReq = isRefrReq;
	}

	public Timestamp getMoveToHistDate() {
		return moveToHistDate;
	}

	public void setMoveToHistDate(Timestamp moveToHistDate) {
		this.moveToHistDate = moveToHistDate;
	}

	public Long getPcpCustGrpSysSeq() {
		return pcpCustGrpSysSeq;
	}

	public void setPcpCustGrpSysSeq(Long pcpCustGrpSysSeq) {
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
	}

	public String getPcpCustGrpName() {
		return pcpCustGrpName;
	}

	public void setPcpCustGrpName(String pcpCustGrpName) {
		this.pcpCustGrpName = pcpCustGrpName;
	}

	public Integer getPcpIsLclRisk() {
		return pcpIsLclRisk;
	}

	public void setPcpIsLclRisk(Integer pcpIsLclRisk) {
		this.pcpIsLclRisk = pcpIsLclRisk;
	}

	public Long getSecStatus() {
		return secStatus;
	}

	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}

	public String getSecStatusDescr() {
		return secStatusDescr;
	}

	public void setSecStatusDescr(String secStatusDescr) {
		this.secStatusDescr = secStatusDescr;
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

	public Long getStpRuleSysSeq() {
		return stpRuleSysSeq;
	}

	public void setStpRuleSysSeq(Long stpRuleSysSeq) {
		this.stpRuleSysSeq = stpRuleSysSeq;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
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

	public BigDecimal getTotalGrosMrgn() {
		return totalGrosMrgn;
	}

	public void setTotalGrosMrgn(BigDecimal totalGrosMrgn) {
		this.totalGrosMrgn = totalGrosMrgn;
	}

	public BigDecimal getTotalGrosMrgnCntrval() {
		return totalGrosMrgnCntrval;
	}

	public void setTotalGrosMrgnCntrval(BigDecimal totalGrosMrgnCntrval) {
		this.totalGrosMrgnCntrval = totalGrosMrgnCntrval;
	}

	public BigDecimal getTotalNetMrgn() {
		return totalNetMrgn;
	}

	public void setTotalNetMrgn(BigDecimal totalNetMrgn) {
		this.totalNetMrgn = totalNetMrgn;
	}

	public BigDecimal getTotalNetMrgnCntrval() {
		return totalNetMrgnCntrval;
	}

	public void setTotalNetMrgnCntrval(BigDecimal totalNetMrgnCntrval) {
		this.totalNetMrgnCntrval = totalNetMrgnCntrval;
	}

	public Long getLstActnStatus() {
		return lstActnStatus;
	}

	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}

	public int getIsLock() {
		return isLock;
	}

	public void setIsLock(int isLock) {
		this.isLock = isLock;
	}

	public Long getLockBySysSeq() {
		return lockBySysSeq;
	}

	public void setLockBySysSeq(Long lockBySysSeq) {
		this.lockBySysSeq = lockBySysSeq;
	}

	public String getLockByUsername() {
		return lockByUsername;
	}

	public void setLockByUsername(String lockByUsername) {
		this.lockByUsername = lockByUsername;
	}

	public Date getLockOn() {
		return lockOn;
	}

	public void setLockOn(Date lockOn) {
		this.lockOn = lockOn;
	}

	public int getLockId() {
		return lockId;
	}

	public void setLockId(int lockId) {
		this.lockId = lockId;
	}

	public int getIsLockByOtherUser() {
		return isLockByOtherUser;
	}

	public void setIsLockByOtherUser(int isLockByOtherUser) {
		this.isLockByOtherUser = isLockByOtherUser;
	}

	public int getIsLockByMe() {
		return isLockByMe;
	}

	public void setIsLockByMe(int isLockByMe) {
		this.isLockByMe = isLockByMe;
	}

	public int getIsExplicitLock() {
		return isExplicitLock;
	}

	public void setIsExplicitLock(int isExplicitLock) {
		this.isExplicitLock = isExplicitLock;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBeneComments() {
		return beneComments;
	}

	public void setBeneComments(String beneComments) {
		this.beneComments = beneComments;
	}

	public String getAppComments() {
		return appComments;
	}

	public void setAppComments(String appComments) {
		this.appComments = appComments;
	}

	public Long getIsDistReq() {
		return isDistReq;
	}

	public void setIsDistReq(Long isDistReq) {
		this.isDistReq = isDistReq;
	}

	public int getDlDistReqCounts() {
		return dlDistReqCounts;
	}

	public void setDlDistReqCounts(int dlDistReqCounts) {
		this.dlDistReqCounts = dlDistReqCounts;
	}

	@Override
	public String toString() {
		return "TransactionAmendmentDetailDto [sysSeq=" + sysSeq + ", parentTrxSysSeq=" + parentTrxSysSeq
				+ ", amendmentMode=" + amendmentMode + ", amendmentModeAmount=" + amendmentModeAmount
				+ ", amendmentModeAmountCv=" + amendmentModeAmountCv + ", trxIntInfoSysSeq=" + trxIntInfoSysSeq
				+ ", advCbSysSeq=" + advCbSysSeq + ", advCbCode=" + advCbCode + ", advCbName=" + advCbName + ", amount="
				+ amount + ", amountCv=" + amountCv + ", appValDate=" + appValDate + ", applFreeTxtName="
				+ applFreeTxtName + ", applSysSeq=" + applSysSeq + ", applCode=" + applCode + ", applName=" + applName
				+ ", autoLqdtDays=" + autoLqdtDays + ", balAmount=" + balAmount + ", balAmountCv=" + balAmountCv
				+ ", beneFreeTxtName=" + beneFreeTxtName + ", beneSysSeq=" + beneSysSeq + ", beneCode=" + beneCode
				+ ", beneName=" + beneName + ", bidTrxSysSeq=" + bidTrxSysSeq + ", bidInprocessAmount="
				+ bidInprocessAmount + ", bidInprocessAmountCv=" + bidInprocessAmountCv + ", branchSysSeq="
				+ branchSysSeq + ", branchCode=" + branchCode + ", branchName=" + branchName + ", enteredBySysSeq="
				+ enteredBySysSeq + ", enteredByCode=" + enteredByCode + ", enteredByName=" + enteredByName
				+ ", ccyRate=" + ccyRate + ", ccySysSeq=" + ccySysSeq + ", ccyName=" + ccyName + ", contrRefNo="
				+ contrRefNo + ", cpBranchName=" + cpBranchName + ", cpSysSeq=" + cpSysSeq + ", cpCode=" + cpCode
				+ ", cpName=" + cpName + ", cttypeSysSeq=" + cttypeSysSeq + ", cttypeCode=" + cttypeCode
				+ ", ctTypeName=" + ctTypeName + ", cuSysSeq=" + cuSysSeq + ", cuCode=" + cuCode + ", cuName=" + cuName
				+ ", custSysSeq=" + custSysSeq + ", custCode=" + custCode + ", custName=" + custName + ", dcrSysSeq="
				+ dcrSysSeq + ", dcrCode=" + dcrCode + ", dcrName=" + dcrName + ", deffPyDays=" + deffPyDays
				+ ", docDays=" + docDays + ", expDate=" + expDate + ", extMatDate=" + extMatDate + ", extTnrDays="
				+ extTnrDays + ", gdsSysSeq=" + gdsSysSeq + ", gdsCode=" + gdsCode + ", gdsName=" + gdsName
				+ ", gdsIsRequiredComments=" + gdsIsRequiredComments + ", icrSysSeq=" + icrSysSeq + ", icrCode="
				+ icrCode + ", icrName=" + icrName + ", icr2SysSeq=" + icr2SysSeq + ", icr2Code=" + icr2Code
				+ ", icr2Name=" + icr2Name + ", incdntDlIndctr=" + incdntDlIndctr + ", indSysSeq=" + indSysSeq
				+ ", indCode=" + indCode + ", indName=" + indName + ", isAutoLqdt=" + isAutoLqdt + ", isFunded="
				+ isFunded + ", isOpenEnd=" + isOpenEnd + ", isResrvLmt=" + isResrvLmt + ", isReservationReq="
				+ isReservationReq + ", lastShipDate=" + lastShipDate + ", leSysSeq=" + leSysSeq + ", leCode=" + leCode
				+ ", leName=" + leName + ", lgdSysSeq=" + lgdSysSeq + ", lgdCode=" + lgdCode + ", lgdName=" + lgdName
				+ ", matDate=" + matDate + ", maxTrxAmount=" + maxTrxAmount + ", maxTrxAmountCv=" + maxTrxAmountCv
				+ ", negtvTlrnce=" + negtvTlrnce + ", postvTlrnce=" + postvTlrnce + ", origStDate=" + origStDate
				+ ", othRefNo=" + othRefNo + ", pcpSysSeq=" + pcpSysSeq + ", pcpCode=" + pcpCode + ", pcpName="
				+ pcpName + ", prevBalAmount=" + prevBalAmount + ", prevBalAmountCv=" + prevBalAmountCv
				+ ", prodSysSeq=" + prodSysSeq + ", prodIncdntDlIndctr=" + prodIncdntDlIndctr + ", prodCode=" + prodCode
				+ ", prodName=" + prodName + ", regnSysSeq=" + regnSysSeq + ", regnCode=" + regnCode + ", regnName="
				+ regnName + ", resrvLmtUpto=" + resrvLmtUpto + ", sctrSysSeq=" + sctrSysSeq + ", sctrCode=" + sctrCode
				+ ", sctrName=" + sctrName + ", shipComments=" + shipComments + ", shipDate=" + shipDate
				+ ", shipFinlDestCtrySysSeq=" + shipFinlDestCtrySysSeq + ", shipFinlDestCtryCode="
				+ shipFinlDestCtryCode + ", shipFinlDestCtryName=" + shipFinlDestCtryName + ", shipFromCtrySysSeq="
				+ shipFromCtrySysSeq + ", shipFromCtryCode=" + shipFromCtryCode + ", shipFromCtryName="
				+ shipFromCtryName + ", shipToCtrySysSeq=" + shipToCtrySysSeq + ", shipToCtryCode=" + shipToCtryCode
				+ ", shipToCtryName=" + shipToCtryName + ", shipViaCtrySysSeq=" + shipViaCtrySysSeq
				+ ", shipViaCtryCode=" + shipViaCtryCode + ", shipViaCtryName=" + shipViaCtryName + ", stDate=" + stDate
				+ ", tfsRefNo=" + tfsRefNo + ", trxType=" + trxType + ", valueDate=" + valueDate + ", status=" + status
				+ ", statusDescr=" + statusDescr + ", bidDetchAmount=" + bidDetchAmount + ", bidDetchAmountCv="
				+ bidDetchAmountCv + ", cpCbtierSysSeq=" + cpCbtierSysSeq + ", custCbtierSysSeq=" + custCbtierSysSeq
				+ ", dcrCbtierSysSeq=" + dcrCbtierSysSeq + ", icrCbtierSysSeq=" + icrCbtierSysSeq
				+ ", icr2CbtierSysSeq=" + icr2CbtierSysSeq + ", pcpCbtierSysSeq=" + pcpCbtierSysSeq
				+ ", cpCustGrpSysSeq=" + cpCustGrpSysSeq + ", cpCustGrpName=" + cpCustGrpName + ", cpIsLclRisk="
				+ cpIsLclRisk + ", custCustGrpSysSeq=" + custCustGrpSysSeq + ", custCustGrpName=" + custCustGrpName
				+ ", custIsLclRisk=" + custIsLclRisk + ", dcrCustGrpSysSeq=" + dcrCustGrpSysSeq + ", dcrCustGrpName="
				+ dcrCustGrpName + ", dcrIsLclRisk=" + dcrIsLclRisk + ", firstApprDate=" + firstApprDate
				+ ", firstApprUserSysSeq=" + firstApprUserSysSeq + ", firstApprUserName=" + firstApprUserName
				+ ", secndApprDate=" + secndApprDate + ", secndApprUserSysSeq=" + secndApprUserSysSeq
				+ ", secndApprUserName=" + secndApprUserName + ", icrCustGrpSysSeq=" + icrCustGrpSysSeq
				+ ", icrCustGrpName=" + icrCustGrpName + ", icrIsLclRisk=" + icrIsLclRisk + ", icr2CustGrpSysSeq="
				+ icr2CustGrpSysSeq + ", icr2CustGrpName=" + icr2CustGrpName + ", icr2IsLclRisk=" + icr2IsLclRisk
				+ ", isApprStp=" + isApprStp + ", isCntrGuarDeal=" + isCntrGuarDeal + ", isBidDeal=" + isBidDeal
				+ ", isDetached=" + isDetached + ", isInterfaceDeal=" + isInterfaceDeal + ", isRefrReq=" + isRefrReq
				+ ", moveToHistDate=" + moveToHistDate + ", pcpCustGrpSysSeq=" + pcpCustGrpSysSeq + ", pcpCustGrpName="
				+ pcpCustGrpName + ", pcpIsLclRisk=" + pcpIsLclRisk + ", secStatus=" + secStatus + ", secStatusDescr="
				+ secStatusDescr + ", cumCollateralAmt=" + cumCollateralAmt + ", cumCollateralAmtCv="
				+ cumCollateralAmtCv + ", cumGuarantorAmt=" + cumGuarantorAmt + ", cumGuarantorAmtCv="
				+ cumGuarantorAmtCv + ", tolAmount=" + tolAmount + ", tolAmountCv=" + tolAmountCv + ", stpRuleSysSeq="
				+ stpRuleSysSeq + ", versionNo=" + versionNo + ", cityName=" + cityName + ", feeAmt=" + feeAmt
				+ ", feeAmtCntrval=" + feeAmtCntrval + ", anulizeFeeBpa=" + anulizeFeeBpa + ", anulizeFee=" + anulizeFee
				+ ", anulizeFeeCntrval=" + anulizeFeeCntrval + ", totalGrosMrgn=" + totalGrosMrgn
				+ ", totalGrosMrgnCntrval=" + totalGrosMrgnCntrval + ", totalNetMrgn=" + totalNetMrgn
				+ ", totalNetMrgnCntrval=" + totalNetMrgnCntrval + ", lstActnStatus=" + lstActnStatus + ", isLock="
				+ isLock + ", lockBySysSeq=" + lockBySysSeq + ", lockByUsername=" + lockByUsername + ", lockOn="
				+ lockOn + ", lockId=" + lockId + ", isLockByOtherUser=" + isLockByOtherUser + ", isLockByMe="
				+ isLockByMe + ", isExplicitLock=" + isExplicitLock + ", name=" + name + ", beneComments="
				+ beneComments + ", appComments=" + appComments + ", isDistReq=" + isDistReq + ", dlDistReqCounts="
				+ dlDistReqCounts + ", getSysSeq()=" + getSysSeq() + ", getParentTrxSysSeq()=" + getParentTrxSysSeq()
				+ ", getAmendmentMode()=" + getAmendmentMode() + ", getAmendmentModeAmount()="
				+ getAmendmentModeAmount() + ", getAmendmentModeAmountCv()=" + getAmendmentModeAmountCv()
				+ ", getTrxIntInfoSysSeq()=" + getTrxIntInfoSysSeq() + ", getAdvCbSysSeq()=" + getAdvCbSysSeq()
				+ ", getAdvCbCode()=" + getAdvCbCode() + ", getAdvCbName()=" + getAdvCbName() + ", getAmount()="
				+ getAmount() + ", getAmountCv()=" + getAmountCv() + ", getAppValDate()=" + getAppValDate()
				+ ", getApplFreeTxtName()=" + getApplFreeTxtName() + ", getApplSysSeq()=" + getApplSysSeq()
				+ ", getApplCode()=" + getApplCode() + ", getApplName()=" + getApplName() + ", getAutoLqdtDays()="
				+ getAutoLqdtDays() + ", getBalAmount()=" + getBalAmount() + ", getBalAmountCv()=" + getBalAmountCv()
				+ ", getBeneFreeTxtName()=" + getBeneFreeTxtName() + ", getBeneSysSeq()=" + getBeneSysSeq()
				+ ", getBeneCode()=" + getBeneCode() + ", getBeneName()=" + getBeneName() + ", getBidTrxSysSeq()="
				+ getBidTrxSysSeq() + ", getBidInprocessAmount()=" + getBidInprocessAmount()
				+ ", getBidInprocessAmountCv()=" + getBidInprocessAmountCv() + ", getBranchSysSeq()="
				+ getBranchSysSeq() + ", getBranchCode()=" + getBranchCode() + ", getBranchName()=" + getBranchName()
				+ ", getEnteredBySysSeq()=" + getEnteredBySysSeq() + ", getEnteredByCode()=" + getEnteredByCode()
				+ ", getEnteredByName()=" + getEnteredByName() + ", getCcyRate()=" + getCcyRate() + ", getCcySysSeq()="
				+ getCcySysSeq() + ", getCcyName()=" + getCcyName() + ", getContrRefNo()=" + getContrRefNo()
				+ ", getCpBranchName()=" + getCpBranchName() + ", getCpSysSeq()=" + getCpSysSeq() + ", getCpCode()="
				+ getCpCode() + ", getCpName()=" + getCpName() + ", getCttypeSysSeq()=" + getCttypeSysSeq()
				+ ", getCttypeCode()=" + getCttypeCode() + ", getCtTypeName()=" + getCtTypeName() + ", getCuSysSeq()="
				+ getCuSysSeq() + ", getCuCode()=" + getCuCode() + ", getCuName()=" + getCuName() + ", getCustSysSeq()="
				+ getCustSysSeq() + ", getCustCode()=" + getCustCode() + ", getCustName()=" + getCustName()
				+ ", getDcrSysSeq()=" + getDcrSysSeq() + ", getDcrCode()=" + getDcrCode() + ", getDcrName()="
				+ getDcrName() + ", getDeffPyDays()=" + getDeffPyDays() + ", getDocDays()=" + getDocDays()
				+ ", getExpDate()=" + getExpDate() + ", getExtMatDate()=" + getExtMatDate() + ", getExtTnrDays()="
				+ getExtTnrDays() + ", getGdsSysSeq()=" + getGdsSysSeq() + ", getGdsCode()=" + getGdsCode()
				+ ", getGdsName()=" + getGdsName() + ", getGdsIsRequiredComments()=" + getGdsIsRequiredComments()
				+ ", getIcrSysSeq()=" + getIcrSysSeq() + ", getIcrCode()=" + getIcrCode() + ", getIcrName()="
				+ getIcrName() + ", getIcr2SysSeq()=" + getIcr2SysSeq() + ", getIcr2Code()=" + getIcr2Code()
				+ ", getIcr2Name()=" + getIcr2Name() + ", getIncdntDlIndctr()=" + getIncdntDlIndctr()
				+ ", getIndSysSeq()=" + getIndSysSeq() + ", getIndCode()=" + getIndCode() + ", getIndName()="
				+ getIndName() + ", getIsAutoLqdt()=" + getIsAutoLqdt() + ", getIsFunded()=" + getIsFunded()
				+ ", getIsOpenEnd()=" + getIsOpenEnd() + ", getIsResrvLmt()=" + getIsResrvLmt()
				+ ", getIsReservationReq()=" + getIsReservationReq() + ", getLastShipDate()=" + getLastShipDate()
				+ ", getLeSysSeq()=" + getLeSysSeq() + ", getLeCode()=" + getLeCode() + ", getLeName()=" + getLeName()
				+ ", getLgdSysSeq()=" + getLgdSysSeq() + ", getLgdCode()=" + getLgdCode() + ", getLgdName()="
				+ getLgdName() + ", getMatDate()=" + getMatDate() + ", getMaxTrxAmount()=" + getMaxTrxAmount()
				+ ", getMaxTrxAmountCv()=" + getMaxTrxAmountCv() + ", getNegtvTlrnce()=" + getNegtvTlrnce()
				+ ", getPostvTlrnce()=" + getPostvTlrnce() + ", getOrigStDate()=" + getOrigStDate() + ", getOthRefNo()="
				+ getOthRefNo() + ", getPcpSysSeq()=" + getPcpSysSeq() + ", getPcpCode()=" + getPcpCode()
				+ ", getPcpName()=" + getPcpName() + ", getPrevBalAmount()=" + getPrevBalAmount()
				+ ", getPrevBalAmountCv()=" + getPrevBalAmountCv() + ", getProdSysSeq()=" + getProdSysSeq()
				+ ", getProdIncdntDlIndctr()=" + getProdIncdntDlIndctr() + ", getProdCode()=" + getProdCode()
				+ ", getProdName()=" + getProdName() + ", getRegnSysSeq()=" + getRegnSysSeq() + ", getRegnCode()="
				+ getRegnCode() + ", getRegnName()=" + getRegnName() + ", getResrvLmtUpto()=" + getResrvLmtUpto()
				+ ", getSctrSysSeq()=" + getSctrSysSeq() + ", getSctrCode()=" + getSctrCode() + ", getSctrName()="
				+ getSctrName() + ", getShipComments()=" + getShipComments() + ", getShipDate()=" + getShipDate()
				+ ", getShipFinlDestCtrySysSeq()=" + getShipFinlDestCtrySysSeq() + ", getShipFinlDestCtryCode()="
				+ getShipFinlDestCtryCode() + ", getShipFinlDestCtryName()=" + getShipFinlDestCtryName()
				+ ", getShipFromCtrySysSeq()=" + getShipFromCtrySysSeq() + ", getShipFromCtryCode()="
				+ getShipFromCtryCode() + ", getShipFromCtryName()=" + getShipFromCtryName()
				+ ", getShipToCtrySysSeq()=" + getShipToCtrySysSeq() + ", getShipToCtryCode()=" + getShipToCtryCode()
				+ ", getShipToCtryName()=" + getShipToCtryName() + ", getShipViaCtrySysSeq()=" + getShipViaCtrySysSeq()
				+ ", getShipViaCtryCode()=" + getShipViaCtryCode() + ", getShipViaCtryName()=" + getShipViaCtryName()
				+ ", getStDate()=" + getStDate() + ", getTfsRefNo()=" + getTfsRefNo() + ", getTrxType()=" + getTrxType()
				+ ", getValueDate()=" + getValueDate() + ", getStatus()=" + getStatus() + ", getStatusDescr()="
				+ getStatusDescr() + ", getBidDetchAmount()=" + getBidDetchAmount() + ", getBidDetchAmountCv()="
				+ getBidDetchAmountCv() + ", getCpCbtierSysSeq()=" + getCpCbtierSysSeq() + ", getCustCbtierSysSeq()="
				+ getCustCbtierSysSeq() + ", getDcrCbtierSysSeq()=" + getDcrCbtierSysSeq() + ", getIcrCbtierSysSeq()="
				+ getIcrCbtierSysSeq() + ", getIcr2CbtierSysSeq()=" + getIcr2CbtierSysSeq() + ", getPcpCbtierSysSeq()="
				+ getPcpCbtierSysSeq() + ", getCpCustGrpSysSeq()=" + getCpCustGrpSysSeq() + ", getCpCustGrpName()="
				+ getCpCustGrpName() + ", getCpIsLclRisk()=" + getCpIsLclRisk() + ", getCustCustGrpSysSeq()="
				+ getCustCustGrpSysSeq() + ", getCustCustGrpName()=" + getCustCustGrpName() + ", getCustIsLclRisk()="
				+ getCustIsLclRisk() + ", getDcrCustGrpSysSeq()=" + getDcrCustGrpSysSeq() + ", getDcrCustGrpName()="
				+ getDcrCustGrpName() + ", getDcrIsLclRisk()=" + getDcrIsLclRisk() + ", getFirstApprDate()="
				+ getFirstApprDate() + ", getFirstApprUserSysSeq()=" + getFirstApprUserSysSeq()
				+ ", getFirstApprUserName()=" + getFirstApprUserName() + ", getSecndApprDate()=" + getSecndApprDate()
				+ ", getSecndApprUserSysSeq()=" + getSecndApprUserSysSeq() + ", getSecndApprUserName()="
				+ getSecndApprUserName() + ", getIcrCustGrpSysSeq()=" + getIcrCustGrpSysSeq() + ", getIcrCustGrpName()="
				+ getIcrCustGrpName() + ", getIcrIsLclRisk()=" + getIcrIsLclRisk() + ", getIcr2CustGrpSysSeq()="
				+ getIcr2CustGrpSysSeq() + ", getIcr2CustGrpName()=" + getIcr2CustGrpName() + ", getIcr2IsLclRisk()="
				+ getIcr2IsLclRisk() + ", getIsApprStp()=" + getIsApprStp() + ", getIsCntrGuarDeal()="
				+ getIsCntrGuarDeal() + ", getIsBidDeal()=" + getIsBidDeal() + ", getIsDetached()=" + getIsDetached()
				+ ", getIsInterfaceDeal()=" + getIsInterfaceDeal() + ", getIsRefrReq()=" + getIsRefrReq()
				+ ", getMoveToHistDate()=" + getMoveToHistDate() + ", getPcpCustGrpSysSeq()=" + getPcpCustGrpSysSeq()
				+ ", getPcpCustGrpName()=" + getPcpCustGrpName() + ", getPcpIsLclRisk()=" + getPcpIsLclRisk()
				+ ", getSecStatus()=" + getSecStatus() + ", getSecStatusDescr()=" + getSecStatusDescr()
				+ ", getCumCollateralAmt()=" + getCumCollateralAmt() + ", getCumCollateralAmtCv()="
				+ getCumCollateralAmtCv() + ", getCumGuarantorAmt()=" + getCumGuarantorAmt()
				+ ", getCumGuarantorAmtCv()=" + getCumGuarantorAmtCv() + ", getTolAmount()=" + getTolAmount()
				+ ", getTolAmountCv()=" + getTolAmountCv() + ", getStpRuleSysSeq()=" + getStpRuleSysSeq()
				+ ", getVersionNo()=" + getVersionNo() + ", getCityName()=" + getCityName() + ", getFeeAmt()="
				+ getFeeAmt() + ", getFeeAmtCntrval()=" + getFeeAmtCntrval() + ", getAnulizeFeeBpa()="
				+ getAnulizeFeeBpa() + ", getAnulizeFee()=" + getAnulizeFee() + ", getAnulizeFeeCntrval()="
				+ getAnulizeFeeCntrval() + ", getTotalGrosMrgn()=" + getTotalGrosMrgn() + ", getTotalGrosMrgnCntrval()="
				+ getTotalGrosMrgnCntrval() + ", getTotalNetMrgn()=" + getTotalNetMrgn() + ", getTotalNetMrgnCntrval()="
				+ getTotalNetMrgnCntrval() + ", getLstActnStatus()=" + getLstActnStatus() + ", getIsLock()="
				+ getIsLock() + ", getLockBySysSeq()=" + getLockBySysSeq() + ", getLockByUsername()="
				+ getLockByUsername() + ", getLockOn()=" + getLockOn() + ", getLockId()=" + getLockId()
				+ ", getIsLockByOtherUser()=" + getIsLockByOtherUser() + ", getIsLockByMe()=" + getIsLockByMe()
				+ ", getIsExplicitLock()=" + getIsExplicitLock() + ", getName()=" + getName() + ", getBeneComments()="
				+ getBeneComments() + ", getAppComments()=" + getAppComments() + ", getIsDistReq()=" + getIsDistReq()
				+ ", getDlDistReqCounts()=" + getDlDistReqCounts() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

	
}
