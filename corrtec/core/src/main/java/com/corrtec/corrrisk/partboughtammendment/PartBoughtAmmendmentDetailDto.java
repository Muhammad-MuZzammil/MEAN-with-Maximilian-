package com.corrtec.corrrisk.partboughtammendment;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.hibernate.validator.constraints.Range;

import com.corrtec.core.setup.counterparty.CounterPartyModel;

@SuppressWarnings("serial")
public class PartBoughtAmmendmentDetailDto implements Serializable {

	private Long sysSeq;
	private long parentPbSysSeq;

	private Long advCbSysSeq;
	private String advCbCode;
	private String advCbName;

	@NotNull(message = "{partBought.amount.notBlank}")
	private BigDecimal amount;
	private BigDecimal amountCv;

	private Integer amendmentMode;
	private BigDecimal amendmentModeAmount;
	private BigDecimal amendmentModeAmountCv;
	
//	private Integer pbIntInfoSysSeq;

	private Date appValDate;

	private String applFreeTxtName;

	private Long applSysSeq;

//	@NotBlank(message = "{partBought.applCode.notBlank}")
	private String applCode;
	private String applName;

	private Integer autoLqdtDays;

	private BigDecimal balAmount;

	private BigDecimal balAmountCv;

	private String beneFreeTxtName;

	private Long beneSysSeq;

	@NotBlank(message = "{partBought.beneCode.notBlank}")
	private String beneCode;
	private String beneName;

	private Long bidTrxSysSeq;

	private Long branchSysSeq;

	@NotBlank(message = "{partBought.branchCode.notBlank}")
	private String branchCode;
	private String branchName;

	private Long enteredBySysSeq;
	private String enteredByCode;
	private String enteredByName;

	private BigDecimal ccyRate;

	private Long ccySysSeq;
	private String ccyName;
	private String ccyCode;

	@NotBlank(message = "{partBought.contrRefNo.notBlank}")
	private String contrRefNo;

	private String cpBranchName;

	private Long cpSysSeq;
	private String cpCode;
	private String cpName;

	// No need for code field
	private Long cttypeSysSeq;

	@NotBlank(message = "{partBought.cttypeCode.notBlank}")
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

	@NotNull(message = "{partBought.expDate.notBlank}")
	private Date expDate;

	private Date extMatDate;

	private Integer extTnrDays;

	private Long gdsSysSeq;

//	@NotBlank(message = "{partBought.gdsCode.notBlank}")
	private String gdsCode;
	private String gdsName;
	private Byte gdsIsRequiredComments;

	private Long icrSysSeq;
	private String icrCode;
	private String icrName;

	private Long icr2SysSeq;
	private String icr2Code;
	private String icr2Name;

	private Integer incdntDlIndctr;

	private Long indSysSeq;
	private String indCode;
	private String indName;

	private Integer isAutoLqdt;

	private Integer isFunded;

	private Integer isOpenEnd;

	private Integer isResrvLmt;

	private Integer isReservationReq;

//	@NotNull(message = "{partBought.lastShipDate.notBlank}")
	private Date lastShipDate;

	private Long leSysSeq;
	private String leCode;
	private String leName;

	private Long lgdSysSeq;
	private String lgdCode;
	private String lgdName;

	@NotNull(message = "{partBought.matDate.notBlank}")
	private Date matDate;

	private BigDecimal maxTrxAmount;

	private BigDecimal maxTrxAmountCv;
	
	@Range(min=0, max=100, message="{partBought.Tlrnce.zeroToHundred}")
	private BigDecimal negtvTlrnce;

	private Date origStDate;

	private String othRefNo;

	private Long pcpSysSeq;
	private String pcpCode;
	private String pcpName;

	@Range(min=0, max=100, message = "{partBought.Tlrnce.zeroToHundred}")
	private BigDecimal postvTlrnce;

	private BigDecimal prevBalAmount;

	private BigDecimal prevBalAmountCv;

	private Long prodSysSeq;

	@NotBlank(message = "{partBought.prodCode.notBlank}")
	private String prodCode;
	private String prodName;

	private Long regnSysSeq;
	private String regnCode;
	private String regnName;

	private Date resrvLmtUpto;

	private Long sctrSysSeq;

//	@NotBlank(message = "{partBought.sctrCode.notBlank}")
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

//	@NotBlank(message = "{partBought.tfsRefNo.notBlank}")
	private String tfsRefNo;

	private String trxType;

	private Date valueDate;

	private int status;
	private String statusDescr;

	private BigDecimal bidDetchAmount;

	private BigDecimal bidDetchAmountCv;
	
	private BigDecimal bidInprocessAmount;
	private BigDecimal bidInprocessAmountCv;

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

	private Timestamp secndApprDate;

	private Long secndApprUserSysSeq;
	private String secndApprUserName;

	private Long stpRuleSysSeq;

	private String sellerRefNo;
	private Long sellerCpSysSeq;
	private String sellerCpCode;
	private String sellerCpName;
	private String sellerCpBranchName;
	private String sellerCtry;

	private Date origPurchaseDate;
	private Date purchaseDate;
	private Date purchaseMatDate;

	private Integer purchaseIsOpenEnded;

	@Range(min = 0, max = 100, message = "{partBought.purchasePcntBought.zeroToHundred}")
	private BigDecimal purchasePcntBought;

	private BigDecimal purchaseAmount;
	private BigDecimal purchaseAmountCv;
	
	private BigDecimal tolAmount;
	private BigDecimal tolAmountCv;

	private int versionNo;
	
	private String cityName;
	
	// Income summary Accordion 
	private BigDecimal feeAmt;
	// Fee amount cv
	private BigDecimal feeAmtCntrval;

	// annualized fee bppa
	private BigDecimal anulizeFeeBpa;

	// annualized fee amount
	private BigDecimal anulizeFee;

	// annualized fee amount
	private BigDecimal anulizeFeeCntrval;

	// gross total margin amount
	private BigDecimal totalGrosMrgn;

	// gross total margin amount cv
	private BigDecimal totalGrosMrgnCntrval;

	// net total margin amount
	private BigDecimal totalNetMrgn;

	// net total margin amount cv
	private BigDecimal totalNetMrgnCntrval;
	
	private Long lstActnStatus;
	
	private Integer prodIncdntDlIndctr;

	public PartBoughtAmmendmentDetailDto() {}
	

	//FIELDS FOR DEAL LOCK Mechanism
	private int isLock;
	
	private Long lockBySysSeq;
	
	private String lockByUsername;
	
	private Date lockOn;
	
	private int lockId;
	
	private int isLockByOtherUser;
	
	private int isLockByMe;
	
	private String beneComments;
	
	private String appComments;
	
	private int isExplicitLock;
	
	private String name;
	//////END FIELDS DEAL LOCK//
	
	//later change with actual field
	private int dlDistReqCounts;
		
	public PartBoughtAmmendmentDetailDto(long sysSeq, BigDecimal balAmount, BigDecimal balAmountCv, int versionNo, long leSysSeq) {
		super();
		this.sysSeq = sysSeq;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.versionNo = versionNo;
		this.leSysSeq = leSysSeq;
	}

	

	public PartBoughtAmmendmentDetailDto(Long sysSeq, long parentPbSysSeq, Long advCbSysSeq, String advCbCode,
			String advCbName, @NotNull(message = "{partBought.amount.notBlank}") BigDecimal amount, BigDecimal amountCv,
			Integer amendmentMode, BigDecimal amendmentModeAmount, BigDecimal amendmentModeAmountCv, Date appValDate,
			String applFreeTxtName, Long applSysSeq, String applCode, String applName, Integer autoLqdtDays,
			BigDecimal balAmount, BigDecimal balAmountCv, String beneFreeTxtName, Long beneSysSeq,
			@NotBlank(message = "{partBought.beneCode.notBlank}") String beneCode, String beneName, Long bidTrxSysSeq,
			Long branchSysSeq, @NotBlank(message = "{partBought.branchCode.notBlank}") String branchCode,
			String branchName, Long enteredBySysSeq, String enteredByCode, String enteredByName, BigDecimal ccyRate,
			Long ccySysSeq, String ccyName, String ccyCode,
			@NotBlank(message = "{partBought.contrRefNo.notBlank}") String contrRefNo, String cpBranchName,
			Long cpSysSeq, String cpCode, String cpName, Long cttypeSysSeq,
			@NotBlank(message = "{partBought.cttypeCode.notBlank}") String cttypeCode, String ctTypeName, Long cuSysSeq,
			String cuCode, String cuName, Long custSysSeq, String custCode, String custName, Long dcrSysSeq,
			String dcrCode, String dcrName, Long deffPyDays, Long docDays,
			@NotNull(message = "{partBought.expDate.notBlank}") Date expDate, Date extMatDate, Integer extTnrDays,
			Long gdsSysSeq, String gdsCode, String gdsName, Byte gdsIsRequiredComments, Long icrSysSeq, String icrCode,
			String icrName, Long icr2SysSeq, String icr2Code, String icr2Name, Integer incdntDlIndctr, Long indSysSeq,
			String indCode, String indName, Integer isAutoLqdt, Integer isFunded, Integer isOpenEnd, Integer isResrvLmt,
			Integer isReservationReq, Date lastShipDate, Long leSysSeq, String leCode, String leName, Long lgdSysSeq,
			String lgdCode, String lgdName, @NotNull(message = "{partBought.matDate.notBlank}") Date matDate,
			BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv,
			@Range(min = 0, max = 100, message = "{partBought.Tlrnce.zeroToHundred}") BigDecimal negtvTlrnce,
			Date origStDate, String othRefNo, Long pcpSysSeq, String pcpCode, String pcpName,
			@Range(min = 0, max = 100, message = "{partBought.Tlrnce.zeroToHundred}") BigDecimal postvTlrnce,
			BigDecimal prevBalAmount, BigDecimal prevBalAmountCv, Long prodSysSeq,
			@NotBlank(message = "{partBought.prodCode.notBlank}") String prodCode, String prodName, Long regnSysSeq,
			String regnCode, String regnName, Date resrvLmtUpto, Long sctrSysSeq, String sctrCode, String sctrName,
			String shipComments, Date shipDate, Long shipFinlDestCtrySysSeq, String shipFinlDestCtryCode,
			String shipFinlDestCtryName, Long shipFromCtrySysSeq, String shipFromCtryCode, String shipFromCtryName,
			Long shipToCtrySysSeq, String shipToCtryCode, String shipToCtryName, Long shipViaCtrySysSeq,
			String shipViaCtryCode, String shipViaCtryName, Date stDate, String tfsRefNo, String trxType,
			Date valueDate, int status, String statusDescr, BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv,
			BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv, Long cpCbtierSysSeq, Long custCbtierSysSeq,
			Long dcrCbtierSysSeq, Long icrCbtierSysSeq, Long icr2CbtierSysSeq, Long pcpCbtierSysSeq,
			Long cpCustGrpSysSeq, String cpCustGrpName, int cpIsLclRisk, Long custCustGrpSysSeq, String custCustGrpName,
			Integer custIsLclRisk, Long dcrCustGrpSysSeq, String dcrCustGrpName, int dcrIsLclRisk,
			Timestamp firstApprDate, Long firstApprUserSysSeq, String firstApprUserName, Long icrCustGrpSysSeq,
			String icrCustGrpName, Integer icrIsLclRisk, Long icr2CustGrpSysSeq, String icr2CustGrpName,
			Integer icr2IsLclRisk, Integer isApprStp, Integer isCntrGuarDeal, Integer isBidDeal, Integer isDetached,
			Integer isInterfaceDeal, Integer isRefrReq, Timestamp moveToHistDate, Long pcpCustGrpSysSeq,
			String pcpCustGrpName, Integer pcpIsLclRisk, Long secStatus, String secStatusDescr, Timestamp secndApprDate,
			Long secndApprUserSysSeq, String secndApprUserName, Long stpRuleSysSeq, String sellerRefNo,
			Long sellerCpSysSeq, String sellerCpCode, String sellerCpName, String sellerCpBranchName, String sellerCtry,
			Date origPurchaseDate, Date purchaseDate, Date purchaseMatDate, Integer purchaseIsOpenEnded,
			@Range(min = 0, max = 100, message = "{partBought.purchasePcntBought.zeroToHundred}") BigDecimal purchasePcntBought,
			BigDecimal purchaseAmount, BigDecimal purchaseAmountCv, BigDecimal tolAmount, BigDecimal tolAmountCv,
			int versionNo, String cityName, BigDecimal feeAmt, BigDecimal feeAmtCntrval, BigDecimal anulizeFeeBpa,
			BigDecimal anulizeFee, BigDecimal anulizeFeeCntrval, BigDecimal totalGrosMrgn,
			BigDecimal totalGrosMrgnCntrval, BigDecimal totalNetMrgn, BigDecimal totalNetMrgnCntrval,
			Long lstActnStatus, Integer prodIncdntDlIndctr, int isLock, Long lockBySysSeq, String lockByUsername,
			Date lockOn, int lockId, int isLockByOtherUser, int isLockByMe, String beneComments, String appComments,
			int isExplicitLock, String name, int dlDistReqCounts) {
		super();
		this.sysSeq = sysSeq;
		this.parentPbSysSeq = parentPbSysSeq;
		this.advCbSysSeq = advCbSysSeq;
		this.advCbCode = advCbCode;
		this.advCbName = advCbName;
		this.amount = amount;
		this.amountCv = amountCv;
		this.amendmentMode = amendmentMode;
		this.amendmentModeAmount = amendmentModeAmount;
		this.amendmentModeAmountCv = amendmentModeAmountCv;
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
		this.branchSysSeq = branchSysSeq;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.enteredBySysSeq = enteredBySysSeq;
		this.enteredByCode = enteredByCode;
		this.enteredByName = enteredByName;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.ccyName = ccyName;
		this.ccyCode = ccyCode;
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
		this.origStDate = origStDate;
		this.othRefNo = othRefNo;
		this.pcpSysSeq = pcpSysSeq;
		this.pcpCode = pcpCode;
		this.pcpName = pcpName;
		this.postvTlrnce = postvTlrnce;
		this.prevBalAmount = prevBalAmount;
		this.prevBalAmountCv = prevBalAmountCv;
		this.prodSysSeq = prodSysSeq;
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
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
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
		this.secndApprDate = secndApprDate;
		this.secndApprUserSysSeq = secndApprUserSysSeq;
		this.secndApprUserName = secndApprUserName;
		this.stpRuleSysSeq = stpRuleSysSeq;
		this.sellerRefNo = sellerRefNo;
		this.sellerCpSysSeq = sellerCpSysSeq;
		this.sellerCpCode = sellerCpCode;
		this.sellerCpName = sellerCpName;
		this.sellerCpBranchName = sellerCpBranchName;
		this.sellerCtry = sellerCtry;
		this.origPurchaseDate = origPurchaseDate;
		this.purchaseDate = purchaseDate;
		this.purchaseMatDate = purchaseMatDate;
		this.purchaseIsOpenEnded = purchaseIsOpenEnded;
		this.purchasePcntBought = purchasePcntBought;
		this.purchaseAmount = purchaseAmount;
		this.purchaseAmountCv = purchaseAmountCv;
		this.tolAmount = tolAmount;
		this.tolAmountCv = tolAmountCv;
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
		this.prodIncdntDlIndctr = prodIncdntDlIndctr;
		this.isLock = isLock;
		this.lockBySysSeq = lockBySysSeq;
		this.lockByUsername = lockByUsername;
		this.lockOn = lockOn;
		this.lockId = lockId;
		this.isLockByOtherUser = isLockByOtherUser;
		this.isLockByMe = isLockByMe;
		this.beneComments = beneComments;
		this.appComments = appComments;
		this.isExplicitLock = isExplicitLock;
		this.name = name;
		this.dlDistReqCounts = dlDistReqCounts;
	}



	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getParentPbSysSeq() {
		return parentPbSysSeq;
	}

	public void setParentPbSysSeq(long parentPbSysSeq) {
		this.parentPbSysSeq = parentPbSysSeq;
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

//	public Integer getPbIntInfoSysSeq() {
//		return pbIntInfoSysSeq;
//	}
//
//	public void setPbIntInfoSysSeq(Integer pbIntInfoSysSeq) {
//		this.pbIntInfoSysSeq = pbIntInfoSysSeq;
//	}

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

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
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

	public BigDecimal getPostvTlrnce() {
		return postvTlrnce;
	}

	public void setPostvTlrnce(BigDecimal postvTlrnce) {
		this.postvTlrnce = postvTlrnce;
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

	public Long getStpRuleSysSeq() {
		return stpRuleSysSeq;
	}

	public void setStpRuleSysSeq(Long stpRuleSysSeq) {
		this.stpRuleSysSeq = stpRuleSysSeq;
	}

	public String getSellerRefNo() {
		return sellerRefNo;
	}

	public void setSellerRefNo(String sellerRefNo) {
		this.sellerRefNo = sellerRefNo;
	}

	public Long getSellerCpSysSeq() {
		return sellerCpSysSeq;
	}

	public void setSellerCpSysSeq(Long sellerCpSysSeq) {
		this.sellerCpSysSeq = sellerCpSysSeq;
	}

	public String getSellerCpCode() {
		return sellerCpCode;
	}

	public void setSellerCpCode(String sellerCpCode) {
		this.sellerCpCode = sellerCpCode;
	}

	public String getSellerCpName() {
		return sellerCpName;
	}

	public void setSellerCpName(String sellerCpName) {
		this.sellerCpName = sellerCpName;
	}

	public String getSellerCpBranchName() {
		return sellerCpBranchName;
	}

	public void setSellerCpBranchName(String sellerCpBranchName) {
		this.sellerCpBranchName = sellerCpBranchName;
	}

	public String getSellerCtry() {
		return sellerCtry;
	}

	public void setSellerCtry(String sellerCtry) {
		this.sellerCtry = sellerCtry;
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

	public Integer getPurchaseIsOpenEnded() {
		return purchaseIsOpenEnded;
	}

	public void setPurchaseIsOpenEnded(Integer purchaseIsOpenEnded) {
		this.purchaseIsOpenEnded = purchaseIsOpenEnded;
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

	public Integer getProdIncdntDlIndctr() {
		return prodIncdntDlIndctr;
	}

	public void setProdIncdntDlIndctr(Integer prodIncdntDlIndctr) {
		this.prodIncdntDlIndctr = prodIncdntDlIndctr;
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

	public int getDlDistReqCounts() {
		return dlDistReqCounts;
	}

	public void setDlDistReqCounts(int dlDistReqCounts) {
		this.dlDistReqCounts = dlDistReqCounts;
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
	
	

		
}
