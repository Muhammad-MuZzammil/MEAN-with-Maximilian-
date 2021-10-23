package com.corrtec.corrrisk.distamend;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.corrtec.corrrisk.distribution.uw.prtcpnt.UWPrtcpntDto;

@SuppressWarnings("serial")
public class DistributionAmendDetailDto {

	private long sysSeq;

	private long trxDistSysSeq;
	private Long trxSysSeq;
	private Long trxPbSysSeq;
	private Long trxAmdSysSeq;
	private Long trxPbAmdSysSeq;
	private int distType;

	private Integer isReserveReq;

	private long enteredBySysSeq;

	private long brSysSeq;

	private String distAmendRefNo;

	private Long cpSysSeq;
	private String cpCode;
	private String cpName;

	private Long custSysSeq;
	private String custCode;
	private String custName;

	private Long pcpSysSeq;
	private String pcpCode;
	private String pcpName;

	private Long dcrSysSeq;
	private String dcrCode;
	private String dcrName;

	private Long icrSysSeq;
	private String icrCode;
	private String icrName;

	private Long icr2SysSeq;
	private String icr2Code;
	private String icr2Name;

	private String cpBranchName;

	private long leSysSeq;
	private String leCode;
	private String leName;

	private Long cuSysSeq;
	private String cuCode;
	private String cuName;

	private long ccySysSeq;
	private String ccyCode;
	private String ccyName;

	private BigDecimal ccyRate;

	private Long regnSysSeq;
	private String regnCode;
	private String regnName;

	private Date origStDate;
	private Date stDate;
	private Date matDate;
	private Integer isCntrGuarDeal;
	private Integer extTnrDays;
	private Date exMatDate;
	private Long agrmtSysSeq;
	private Long facltySysSeq;
	private Long uwSysSeq;
	private Integer isSettle;
	private Date settleDate;
	private Date settledOnDate;
	private Date valueDt;
	private Date valOfAppDt;
	private BigDecimal matGraceDays;
	private BigDecimal tnrDays;
	private Long reqstSysSeq;
	private int isEffctAppl;
	private Date expSettleDate;
	private BigDecimal distPcnt;
	private BigDecimal amount;
	private BigDecimal amountCv;
	private BigDecimal balAmount;
	private BigDecimal balAmountCv;
	private BigDecimal prevBalAmount;
	private BigDecimal prevBalAmountCv;
	private Integer isFunded;
	private int coverType;
	private Integer isResrvLmt;
	private Date resrvLmtUpTo;
	private String comments;

	private int status;
	private String statusDescr;

	private String prntDlType;
	private int cpIsLclRisk;
	private Integer custIsLclRisk;
	private Integer pcpIsLclRisk;
	private int dcrIsLclRisk;
	private Integer icrIsLclRisk;
	private Integer icr2IsLclRisk;

	private Long cpCustGrpSysSeq;
	private String cpCustGrpName;

	private Long custCustGrpSysSeq;
	private String custCustGrpName;

	private Long pcpCustGrpSysSeq;
	private String pcpCustGrpName;

	private Long dcrCustGrpSysSeq;
	private String dcrCustGrpName;

	private Long icrCustGrpSysSeq;
	private String icrCustGrpName;

	private Long icr2CustGrpSysSeq;
	private String icr2CustGrpName;

	private Long cpCbtierSysSeq;
	private String cpCbtierCode;
	private String cpCbtierName;

	private Long custCbtierSysSeq;
	private String custCbtierCode;
	private String custCbtierName;

	private Long pcpCbtierSysSeq;
	private String pcpCbtierCode;
	private String pcpCbtierName;

	private Long dcrCbtierSysSeq;
	private String dcrCbtierCode;
	private String dcrCbtierName;

	private Long icrCbtierSysSeq;
	private String icrCbtierCode;
	private String icrCbtierName;

	private Long icr2CbtierSysSeq;
	private String icr2CbtierCode;
	private String icr2CbtierName;

	private Long secStatus;
	private String secStatusDescr;

	private Long firstApprUserSysSeq;
	private String firstApprUserName;

	private Timestamp firstApprDate;

	private Long secndApprUserSysSeq;
	private String secndApprUserName;

	private Timestamp secndApprDate;

	private Integer isApprStp;

	private Long stpRuleSysSeq;

	private Integer isRefrReq;

	private Integer isDetached;

	private Long bidTrxDistSysSeq;
	private BigDecimal bidDetchAmount;
	private BigDecimal bidDetchAmountCv;
	
	private int amdMode;
	private BigDecimal amdModeAmountCv;
	private BigDecimal amdModeAmount;
	private Date prntDlStDate;
	private Integer isSettleWithPrnt;
	private Integer isMerged;

	private Timestamp moveToHistDate;
	private Integer isInterfaceDeal;
	private int versionNo;

	// Insurance premium amount
	private BigDecimal insPremAmt;

	// Insurance premium amount Counter Value
	private BigDecimal insPremAmtCntrval;

	// Annualize insurance premium bppa
	private BigDecimal anulizeInsPremBppa;

	// Insurance skim bppa
	private BigDecimal insSkimBppa;

	// Asset annualize fee bpppa
	private BigDecimal asstAnulizeFeeBppa;

	// Insurance skim amount
	private BigDecimal insSkimAmt;

	// Insurance skim amount counter value
	private BigDecimal insSkimAmtCntrval;

	// Transaction Fields required for validtion

	private BigDecimal trxMaxAmount;
	private BigDecimal trxMaxAmountCv;
	private Date trxexpDate;
	private Date trxmatDate;
	private Long lstActnStatus;

	private String agreementCode;
	private String agreementName;
	private List<UWPrtcpntDto> uwPrtcpnt;

	// FIELDS FOR DEAL LOCK Mechanism
	private int isLock;

	private Long lockBySysSeq;

	private String lockByUsername;

	private Date lockOn;

	private int lockId;
	private int isLockByOtherUser;
	private int isLockByMe;
	private int isExplicitLock;
	private String name;
	////// END FIELDS DEAL LOCK//

	// in Case of Deal isBid
	private Integer isBidDeal;
	private BigDecimal bidInprocessAmount;
	private BigDecimal bidInprocessAmountCv;
	private BigDecimal totallinkedAmount;
	private BigDecimal totallinkedAmountCv;

	// Payment Info on dist Screen
	private BigDecimal postedPaymentAmount;
	private BigDecimal postedPaymentAmountCv;
	private Long inProcessPaymentCount;

	private BigDecimal bankSharePcnt;

	public DistributionAmendDetailDto() {

	}

	public DistributionAmendDetailDto(long sysSeq, long trxDistSysSeq, Long trxSysSeq, Long trxPbSysSeq,
			Long trxAmdSysSeq, Long trxPbAmdSysSeq, int distType, Integer isReserveReq, long enteredBySysSeq,
			long brSysSeq, String distAmendRefNo, Long cpSysSeq, String cpCode, String cpName, Long custSysSeq,
			String custCode, String custName, Long pcpSysSeq, String pcpCode, String pcpName, Long dcrSysSeq,
			String dcrCode, String dcrName, Long icrSysSeq, String icrCode, String icrName, Long icr2SysSeq,
			String icr2Code, String icr2Name, String cpBranchName, long leSysSeq, String leCode, String leName,
			Long cuSysSeq, String cuCode, String cuName, long ccySysSeq, String ccyCode, String ccyName,
			BigDecimal ccyRate, Long regnSysSeq, String regnCode, String regnName, Date origStDate, Date stDate,
			Date matDate, Integer isCntrGuarDeal, Integer extTnrDays, Date exMatDate, Long agrmtSysSeq,
			Long facltySysSeq, Long uwSysSeq, Integer isSettle, Date settleDate, Date settledOnDate, Date valueDt,
			Date valOfAppDt, BigDecimal matGraceDays, BigDecimal tnrDays, Long reqstSysSeq, int isEffctAppl,
			Date expSettleDate, BigDecimal distPcnt, BigDecimal amount, BigDecimal amountCv, BigDecimal balAmount,
			BigDecimal balAmountCv, BigDecimal prevBalAmount, BigDecimal prevBalAmountCv, Integer isFunded,
			int coverType, Integer isResrvLmt, Date resrvLmtUpTo, String comments, int status, String statusDescr,
			String prntDlType, int cpIsLclRisk, Integer custIsLclRisk, Integer pcpIsLclRisk, int dcrIsLclRisk,
			Integer icrIsLclRisk, Integer icr2IsLclRisk, Long cpCustGrpSysSeq, String cpCustGrpName,
			Long custCustGrpSysSeq, String custCustGrpName, Long pcpCustGrpSysSeq, String pcpCustGrpName,
			Long dcrCustGrpSysSeq, String dcrCustGrpName, Long icrCustGrpSysSeq, String icrCustGrpName,
			Long icr2CustGrpSysSeq, String icr2CustGrpName, Long cpCbtierSysSeq, String cpCbtierCode,
			String cpCbtierName, Long custCbtierSysSeq, String custCbtierCode, String custCbtierName,
			Long pcpCbtierSysSeq, String pcpCbtierCode, String pcpCbtierName, Long dcrCbtierSysSeq,
			String dcrCbtierCode, String dcrCbtierName, Long icrCbtierSysSeq, String icrCbtierCode,
			String icrCbtierName, Long icr2CbtierSysSeq, String icr2CbtierCode, String icr2CbtierName, Long secStatus,
			String secStatusDescr, Long firstApprUserSysSeq, String firstApprUserName, Timestamp firstApprDate,
			Long secndApprUserSysSeq, String secndApprUserName, Timestamp secndApprDate, Integer isApprStp,
			Long stpRuleSysSeq, Integer isRefrReq, Integer isDetached, Long bidTrxDistSysSeq, BigDecimal bidDetchAmount,
			BigDecimal bidDetchAmountCv, int amdMode, BigDecimal amdModeAmountCv, BigDecimal amdModeAmount,
			Date prntDlStDate, Integer isSettleWithPrnt, Integer isMerged, Timestamp moveToHistDate,
			Integer isInterfaceDeal, int versionNo, BigDecimal insPremAmt, BigDecimal insPremAmtCntrval,
			BigDecimal anulizeInsPremBppa, BigDecimal insSkimBppa, BigDecimal asstAnulizeFeeBppa, BigDecimal insSkimAmt,
			BigDecimal insSkimAmtCntrval, BigDecimal trxMaxAmount, BigDecimal trxMaxAmountCv, Date trxexpDate,
			Date trxmatDate, Long lstActnStatus, String agreementCode, String agreementName,
			List<UWPrtcpntDto> uwPrtcpnt, int isLock, Long lockBySysSeq, String lockByUsername, Date lockOn, int lockId,
			int isLockByOtherUser, int isLockByMe, int isExplicitLock, String name, Integer isBidDeal,
			BigDecimal bidInprocessAmount, BigDecimal bidInprocessAmountCv, BigDecimal totallinkedAmount,
			BigDecimal totallinkedAmountCv, BigDecimal postedPaymentAmount, BigDecimal postedPaymentAmountCv,
			Long inProcessPaymentCount, BigDecimal bankSharePcnt) {
		super();
		this.sysSeq = sysSeq;
		this.trxDistSysSeq = trxDistSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.distType = distType;
		this.isReserveReq = isReserveReq;
		this.enteredBySysSeq = enteredBySysSeq;
		this.brSysSeq = brSysSeq;
		this.distAmendRefNo = distAmendRefNo;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.custSysSeq = custSysSeq;
		this.custCode = custCode;
		this.custName = custName;
		this.pcpSysSeq = pcpSysSeq;
		this.pcpCode = pcpCode;
		this.pcpName = pcpName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.dcrName = dcrName;
		this.icrSysSeq = icrSysSeq;
		this.icrCode = icrCode;
		this.icrName = icrName;
		this.icr2SysSeq = icr2SysSeq;
		this.icr2Code = icr2Code;
		this.icr2Name = icr2Name;
		this.cpBranchName = cpBranchName;
		this.leSysSeq = leSysSeq;
		this.leCode = leCode;
		this.leName = leName;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.ccyName = ccyName;
		this.ccyRate = ccyRate;
		this.regnSysSeq = regnSysSeq;
		this.regnCode = regnCode;
		this.regnName = regnName;
		this.origStDate = origStDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.isCntrGuarDeal = isCntrGuarDeal;
		this.extTnrDays = extTnrDays;
		this.exMatDate = exMatDate;
		this.agrmtSysSeq = agrmtSysSeq;
		this.facltySysSeq = facltySysSeq;
		this.uwSysSeq = uwSysSeq;
		this.isSettle = isSettle;
		this.settleDate = settleDate;
		this.settledOnDate = settledOnDate;
		this.valueDt = valueDt;
		this.valOfAppDt = valOfAppDt;
		this.matGraceDays = matGraceDays;
		this.tnrDays = tnrDays;
		this.reqstSysSeq = reqstSysSeq;
		this.isEffctAppl = isEffctAppl;
		this.expSettleDate = expSettleDate;
		this.distPcnt = distPcnt;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.prevBalAmount = prevBalAmount;
		this.prevBalAmountCv = prevBalAmountCv;
		this.isFunded = isFunded;
		this.coverType = coverType;
		this.isResrvLmt = isResrvLmt;
		this.resrvLmtUpTo = resrvLmtUpTo;
		this.comments = comments;
		this.status = status;
		this.statusDescr = statusDescr;
		this.prntDlType = prntDlType;
		this.cpIsLclRisk = cpIsLclRisk;
		this.custIsLclRisk = custIsLclRisk;
		this.pcpIsLclRisk = pcpIsLclRisk;
		this.dcrIsLclRisk = dcrIsLclRisk;
		this.icrIsLclRisk = icrIsLclRisk;
		this.icr2IsLclRisk = icr2IsLclRisk;
		this.cpCustGrpSysSeq = cpCustGrpSysSeq;
		this.cpCustGrpName = cpCustGrpName;
		this.custCustGrpSysSeq = custCustGrpSysSeq;
		this.custCustGrpName = custCustGrpName;
		this.pcpCustGrpSysSeq = pcpCustGrpSysSeq;
		this.pcpCustGrpName = pcpCustGrpName;
		this.dcrCustGrpSysSeq = dcrCustGrpSysSeq;
		this.dcrCustGrpName = dcrCustGrpName;
		this.icrCustGrpSysSeq = icrCustGrpSysSeq;
		this.icrCustGrpName = icrCustGrpName;
		this.icr2CustGrpSysSeq = icr2CustGrpSysSeq;
		this.icr2CustGrpName = icr2CustGrpName;
		this.cpCbtierSysSeq = cpCbtierSysSeq;
		this.cpCbtierCode = cpCbtierCode;
		this.cpCbtierName = cpCbtierName;
		this.custCbtierSysSeq = custCbtierSysSeq;
		this.custCbtierCode = custCbtierCode;
		this.custCbtierName = custCbtierName;
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
		this.pcpCbtierCode = pcpCbtierCode;
		this.pcpCbtierName = pcpCbtierName;
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
		this.dcrCbtierCode = dcrCbtierCode;
		this.dcrCbtierName = dcrCbtierName;
		this.icrCbtierSysSeq = icrCbtierSysSeq;
		this.icrCbtierCode = icrCbtierCode;
		this.icrCbtierName = icrCbtierName;
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
		this.icr2CbtierCode = icr2CbtierCode;
		this.icr2CbtierName = icr2CbtierName;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
		this.firstApprUserSysSeq = firstApprUserSysSeq;
		this.firstApprUserName = firstApprUserName;
		this.firstApprDate = firstApprDate;
		this.secndApprUserSysSeq = secndApprUserSysSeq;
		this.secndApprUserName = secndApprUserName;
		this.secndApprDate = secndApprDate;
		this.isApprStp = isApprStp;
		this.stpRuleSysSeq = stpRuleSysSeq;
		this.isRefrReq = isRefrReq;
		this.isDetached = isDetached;
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		this.amdMode = amdMode;
		this.amdModeAmountCv = amdModeAmountCv;
		this.amdModeAmount = amdModeAmount;
		this.prntDlStDate = prntDlStDate;
		this.isSettleWithPrnt = isSettleWithPrnt;
		this.isMerged = isMerged;
		this.moveToHistDate = moveToHistDate;
		this.isInterfaceDeal = isInterfaceDeal;
		this.versionNo = versionNo;
		this.insPremAmt = insPremAmt;
		this.insPremAmtCntrval = insPremAmtCntrval;
		this.anulizeInsPremBppa = anulizeInsPremBppa;
		this.insSkimBppa = insSkimBppa;
		this.asstAnulizeFeeBppa = asstAnulizeFeeBppa;
		this.insSkimAmt = insSkimAmt;
		this.insSkimAmtCntrval = insSkimAmtCntrval;
		this.trxMaxAmount = trxMaxAmount;
		this.trxMaxAmountCv = trxMaxAmountCv;
		this.trxexpDate = trxexpDate;
		this.trxmatDate = trxmatDate;
		this.lstActnStatus = lstActnStatus;
		this.agreementCode = agreementCode;
		this.agreementName = agreementName;
		this.uwPrtcpnt = uwPrtcpnt;
		this.isLock = isLock;
		this.lockBySysSeq = lockBySysSeq;
		this.lockByUsername = lockByUsername;
		this.lockOn = lockOn;
		this.lockId = lockId;
		this.isLockByOtherUser = isLockByOtherUser;
		this.isLockByMe = isLockByMe;
		this.isExplicitLock = isExplicitLock;
		this.name = name;
		this.isBidDeal = isBidDeal;
		this.bidInprocessAmount = bidInprocessAmount;
		this.bidInprocessAmountCv = bidInprocessAmountCv;
		this.totallinkedAmount = totallinkedAmount;
		this.totallinkedAmountCv = totallinkedAmountCv;
		this.postedPaymentAmount = postedPaymentAmount;
		this.postedPaymentAmountCv = postedPaymentAmountCv;
		this.inProcessPaymentCount = inProcessPaymentCount;
		this.bankSharePcnt = bankSharePcnt;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getTrxDistSysSeq() {
		return trxDistSysSeq;
	}

	public void setTrxDistSysSeq(long trxDistSysSeq) {
		this.trxDistSysSeq = trxDistSysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}

	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}

	public Long getTrxPbAmdSysSeq() {
		return trxPbAmdSysSeq;
	}

	public void setTrxPbAmdSysSeq(Long trxPbAmdSysSeq) {
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
	}

	public int getDistType() {
		return distType;
	}

	public void setDistType(int distType) {
		this.distType = distType;
	}

	public Integer getIsReserveReq() {
		return isReserveReq;
	}

	public void setIsReserveReq(Integer isReserveReq) {
		this.isReserveReq = isReserveReq;
	}

	public long getEnteredBySysSeq() {
		return enteredBySysSeq;
	}

	public void setEnteredBySysSeq(long enteredBySysSeq) {
		this.enteredBySysSeq = enteredBySysSeq;
	}

	public long getBrSysSeq() {
		return brSysSeq;
	}

	public void setBrSysSeq(long brSysSeq) {
		this.brSysSeq = brSysSeq;
	}

	public String getDistAmendRefNo() {
		return distAmendRefNo;
	}

	public void setDistAmendRefNo(String distAmendRefNo) {
		this.distAmendRefNo = distAmendRefNo;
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

	public String getCpBranchName() {
		return cpBranchName;
	}

	public void setCpBranchName(String cpBranchName) {
		this.cpBranchName = cpBranchName;
	}

	public long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(long leSysSeq) {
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

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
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

	public Date getOrigStDate() {
		return origStDate;
	}

	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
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

	public Integer getIsCntrGuarDeal() {
		return isCntrGuarDeal;
	}

	public void setIsCntrGuarDeal(Integer isCntrGuarDeal) {
		this.isCntrGuarDeal = isCntrGuarDeal;
	}

	public Integer getExtTnrDays() {
		return extTnrDays;
	}

	public void setExtTnrDays(Integer extTnrDays) {
		this.extTnrDays = extTnrDays;
	}

	public Date getExMatDate() {
		return exMatDate;
	}

	public void setExMatDate(Date exMatDate) {
		this.exMatDate = exMatDate;
	}

	public Long getAgrmtSysSeq() {
		return agrmtSysSeq;
	}

	public void setAgrmtSysSeq(Long agrmtSysSeq) {
		this.agrmtSysSeq = agrmtSysSeq;
	}

	public Long getFacltySysSeq() {
		return facltySysSeq;
	}

	public void setFacltySysSeq(Long facltySysSeq) {
		this.facltySysSeq = facltySysSeq;
	}

	public Long getUwSysSeq() {
		return uwSysSeq;
	}

	public void setUwSysSeq(Long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	public Integer getIsSettle() {
		return isSettle;
	}

	public void setIsSettle(Integer isSettle) {
		this.isSettle = isSettle;
	}

	public Date getSettleDate() {
		return settleDate;
	}

	public void setSettleDate(Date settleDate) {
		this.settleDate = settleDate;
	}

	public Date getSettledOnDate() {
		return settledOnDate;
	}

	public void setSettledOnDate(Date settledOnDate) {
		this.settledOnDate = settledOnDate;
	}

	public Date getValueDt() {
		return valueDt;
	}

	public void setValueDt(Date valueDt) {
		this.valueDt = valueDt;
	}

	public Date getValOfAppDt() {
		return valOfAppDt;
	}

	public void setValOfAppDt(Date valOfAppDt) {
		this.valOfAppDt = valOfAppDt;
	}

	public BigDecimal getMatGraceDays() {
		return matGraceDays;
	}

	public void setMatGraceDays(BigDecimal matGraceDays) {
		this.matGraceDays = matGraceDays;
	}

	public BigDecimal getTnrDays() {
		return tnrDays;
	}

	public void setTnrDays(BigDecimal tnrDays) {
		this.tnrDays = tnrDays;
	}

	public Long getReqstSysSeq() {
		return reqstSysSeq;
	}

	public void setReqstSysSeq(Long reqstSysSeq) {
		this.reqstSysSeq = reqstSysSeq;
	}

	public int getIsEffctAppl() {
		return isEffctAppl;
	}

	public void setIsEffctAppl(int isEffctAppl) {
		this.isEffctAppl = isEffctAppl;
	}

	public Date getExpSettleDate() {
		return expSettleDate;
	}

	public void setExpSettleDate(Date expSettleDate) {
		this.expSettleDate = expSettleDate;
	}

	public BigDecimal getDistPcnt() {
		return distPcnt;
	}

	public void setDistPcnt(BigDecimal distPcnt) {
		this.distPcnt = distPcnt;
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

	public Integer getIsFunded() {
		return isFunded;
	}

	public void setIsFunded(Integer isFunded) {
		this.isFunded = isFunded;
	}

	public int getCoverType() {
		return coverType;
	}

	public void setCoverType(int coverType) {
		this.coverType = coverType;
	}

	public Integer getIsResrvLmt() {
		return isResrvLmt;
	}

	public void setIsResrvLmt(Integer isResrvLmt) {
		this.isResrvLmt = isResrvLmt;
	}

	public Date getResrvLmtUpTo() {
		return resrvLmtUpTo;
	}

	public void setResrvLmtUpTo(Date resrvLmtUpTo) {
		this.resrvLmtUpTo = resrvLmtUpTo;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public String getPrntDlType() {
		return prntDlType;
	}

	public void setPrntDlType(String prntDlType) {
		this.prntDlType = prntDlType;
	}

	public int getCpIsLclRisk() {
		return cpIsLclRisk;
	}

	public void setCpIsLclRisk(int cpIsLclRisk) {
		this.cpIsLclRisk = cpIsLclRisk;
	}

	public Integer getCustIsLclRisk() {
		return custIsLclRisk;
	}

	public void setCustIsLclRisk(Integer custIsLclRisk) {
		this.custIsLclRisk = custIsLclRisk;
	}

	public Integer getPcpIsLclRisk() {
		return pcpIsLclRisk;
	}

	public void setPcpIsLclRisk(Integer pcpIsLclRisk) {
		this.pcpIsLclRisk = pcpIsLclRisk;
	}

	public int getDcrIsLclRisk() {
		return dcrIsLclRisk;
	}

	public void setDcrIsLclRisk(int dcrIsLclRisk) {
		this.dcrIsLclRisk = dcrIsLclRisk;
	}

	public Integer getIcrIsLclRisk() {
		return icrIsLclRisk;
	}

	public void setIcrIsLclRisk(Integer icrIsLclRisk) {
		this.icrIsLclRisk = icrIsLclRisk;
	}

	public Integer getIcr2IsLclRisk() {
		return icr2IsLclRisk;
	}

	public void setIcr2IsLclRisk(Integer icr2IsLclRisk) {
		this.icr2IsLclRisk = icr2IsLclRisk;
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

	public Long getCpCbtierSysSeq() {
		return cpCbtierSysSeq;
	}

	public void setCpCbtierSysSeq(Long cpCbtierSysSeq) {
		this.cpCbtierSysSeq = cpCbtierSysSeq;
	}

	public String getCpCbtierCode() {
		return cpCbtierCode;
	}

	public void setCpCbtierCode(String cpCbtierCode) {
		this.cpCbtierCode = cpCbtierCode;
	}

	public String getCpCbtierName() {
		return cpCbtierName;
	}

	public void setCpCbtierName(String cpCbtierName) {
		this.cpCbtierName = cpCbtierName;
	}

	public Long getCustCbtierSysSeq() {
		return custCbtierSysSeq;
	}

	public void setCustCbtierSysSeq(Long custCbtierSysSeq) {
		this.custCbtierSysSeq = custCbtierSysSeq;
	}

	public String getCustCbtierCode() {
		return custCbtierCode;
	}

	public void setCustCbtierCode(String custCbtierCode) {
		this.custCbtierCode = custCbtierCode;
	}

	public String getCustCbtierName() {
		return custCbtierName;
	}

	public void setCustCbtierName(String custCbtierName) {
		this.custCbtierName = custCbtierName;
	}

	public Long getPcpCbtierSysSeq() {
		return pcpCbtierSysSeq;
	}

	public void setPcpCbtierSysSeq(Long pcpCbtierSysSeq) {
		this.pcpCbtierSysSeq = pcpCbtierSysSeq;
	}

	public String getPcpCbtierCode() {
		return pcpCbtierCode;
	}

	public void setPcpCbtierCode(String pcpCbtierCode) {
		this.pcpCbtierCode = pcpCbtierCode;
	}

	public String getPcpCbtierName() {
		return pcpCbtierName;
	}

	public void setPcpCbtierName(String pcpCbtierName) {
		this.pcpCbtierName = pcpCbtierName;
	}

	public Long getDcrCbtierSysSeq() {
		return dcrCbtierSysSeq;
	}

	public void setDcrCbtierSysSeq(Long dcrCbtierSysSeq) {
		this.dcrCbtierSysSeq = dcrCbtierSysSeq;
	}

	public String getDcrCbtierCode() {
		return dcrCbtierCode;
	}

	public void setDcrCbtierCode(String dcrCbtierCode) {
		this.dcrCbtierCode = dcrCbtierCode;
	}

	public String getDcrCbtierName() {
		return dcrCbtierName;
	}

	public void setDcrCbtierName(String dcrCbtierName) {
		this.dcrCbtierName = dcrCbtierName;
	}

	public Long getIcrCbtierSysSeq() {
		return icrCbtierSysSeq;
	}

	public void setIcrCbtierSysSeq(Long icrCbtierSysSeq) {
		this.icrCbtierSysSeq = icrCbtierSysSeq;
	}

	public String getIcrCbtierCode() {
		return icrCbtierCode;
	}

	public void setIcrCbtierCode(String icrCbtierCode) {
		this.icrCbtierCode = icrCbtierCode;
	}

	public String getIcrCbtierName() {
		return icrCbtierName;
	}

	public void setIcrCbtierName(String icrCbtierName) {
		this.icrCbtierName = icrCbtierName;
	}

	public Long getIcr2CbtierSysSeq() {
		return icr2CbtierSysSeq;
	}

	public void setIcr2CbtierSysSeq(Long icr2CbtierSysSeq) {
		this.icr2CbtierSysSeq = icr2CbtierSysSeq;
	}

	public String getIcr2CbtierCode() {
		return icr2CbtierCode;
	}

	public void setIcr2CbtierCode(String icr2CbtierCode) {
		this.icr2CbtierCode = icr2CbtierCode;
	}

	public String getIcr2CbtierName() {
		return icr2CbtierName;
	}

	public void setIcr2CbtierName(String icr2CbtierName) {
		this.icr2CbtierName = icr2CbtierName;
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

	public Timestamp getFirstApprDate() {
		return firstApprDate;
	}

	public void setFirstApprDate(Timestamp firstApprDate) {
		this.firstApprDate = firstApprDate;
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

	public Timestamp getSecndApprDate() {
		return secndApprDate;
	}

	public void setSecndApprDate(Timestamp secndApprDate) {
		this.secndApprDate = secndApprDate;
	}

	public Integer getIsApprStp() {
		return isApprStp;
	}

	public void setIsApprStp(Integer isApprStp) {
		this.isApprStp = isApprStp;
	}

	public Long getStpRuleSysSeq() {
		return stpRuleSysSeq;
	}

	public void setStpRuleSysSeq(Long stpRuleSysSeq) {
		this.stpRuleSysSeq = stpRuleSysSeq;
	}

	public Integer getIsRefrReq() {
		return isRefrReq;
	}

	public void setIsRefrReq(Integer isRefrReq) {
		this.isRefrReq = isRefrReq;
	}

	public Integer getIsDetached() {
		return isDetached;
	}

	public void setIsDetached(Integer isDetached) {
		this.isDetached = isDetached;
	}

	public Long getBidTrxDistSysSeq() {
		return bidTrxDistSysSeq;
	}

	public void setBidTrxDistSysSeq(Long bidTrxDistSysSeq) {
		this.bidTrxDistSysSeq = bidTrxDistSysSeq;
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

	public int getAmdMode() {
		return amdMode;
	}

	public void setAmdMode(int amdMode) {
		this.amdMode = amdMode;
	}

	public BigDecimal getAmdModeAmountCv() {
		return amdModeAmountCv;
	}

	public void setAmdModeAmountCv(BigDecimal amdModeAmountCv) {
		this.amdModeAmountCv = amdModeAmountCv;
	}

	public BigDecimal getAmdModeAmount() {
		return amdModeAmount;
	}

	public void setAmdModeAmount(BigDecimal amdModeAmount) {
		this.amdModeAmount = amdModeAmount;
	}

	public Date getPrntDlStDate() {
		return prntDlStDate;
	}

	public void setPrntDlStDate(Date prntDlStDate) {
		this.prntDlStDate = prntDlStDate;
	}

	public Integer getIsSettleWithPrnt() {
		return isSettleWithPrnt;
	}

	public void setIsSettleWithPrnt(Integer isSettleWithPrnt) {
		this.isSettleWithPrnt = isSettleWithPrnt;
	}

	public Integer getIsMerged() {
		return isMerged;
	}

	public void setIsMerged(Integer isMerged) {
		this.isMerged = isMerged;
	}

	public Timestamp getMoveToHistDate() {
		return moveToHistDate;
	}

	public void setMoveToHistDate(Timestamp moveToHistDate) {
		this.moveToHistDate = moveToHistDate;
	}

	public Integer getIsInterfaceDeal() {
		return isInterfaceDeal;
	}

	public void setIsInterfaceDeal(Integer isInterfaceDeal) {
		this.isInterfaceDeal = isInterfaceDeal;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public BigDecimal getInsPremAmt() {
		return insPremAmt;
	}

	public void setInsPremAmt(BigDecimal insPremAmt) {
		this.insPremAmt = insPremAmt;
	}

	public BigDecimal getInsPremAmtCntrval() {
		return insPremAmtCntrval;
	}

	public void setInsPremAmtCntrval(BigDecimal insPremAmtCntrval) {
		this.insPremAmtCntrval = insPremAmtCntrval;
	}

	public BigDecimal getAnulizeInsPremBppa() {
		return anulizeInsPremBppa;
	}

	public void setAnulizeInsPremBppa(BigDecimal anulizeInsPremBppa) {
		this.anulizeInsPremBppa = anulizeInsPremBppa;
	}

	public BigDecimal getInsSkimBppa() {
		return insSkimBppa;
	}

	public void setInsSkimBppa(BigDecimal insSkimBppa) {
		this.insSkimBppa = insSkimBppa;
	}

	public BigDecimal getAsstAnulizeFeeBppa() {
		return asstAnulizeFeeBppa;
	}

	public void setAsstAnulizeFeeBppa(BigDecimal asstAnulizeFeeBppa) {
		this.asstAnulizeFeeBppa = asstAnulizeFeeBppa;
	}

	public BigDecimal getInsSkimAmt() {
		return insSkimAmt;
	}

	public void setInsSkimAmt(BigDecimal insSkimAmt) {
		this.insSkimAmt = insSkimAmt;
	}

	public BigDecimal getInsSkimAmtCntrval() {
		return insSkimAmtCntrval;
	}

	public void setInsSkimAmtCntrval(BigDecimal insSkimAmtCntrval) {
		this.insSkimAmtCntrval = insSkimAmtCntrval;
	}

	public BigDecimal getTrxMaxAmount() {
		return trxMaxAmount;
	}

	public void setTrxMaxAmount(BigDecimal trxMaxAmount) {
		this.trxMaxAmount = trxMaxAmount;
	}

	public BigDecimal getTrxMaxAmountCv() {
		return trxMaxAmountCv;
	}

	public void setTrxMaxAmountCv(BigDecimal trxMaxAmountCv) {
		this.trxMaxAmountCv = trxMaxAmountCv;
	}

	public Date getTrxexpDate() {
		return trxexpDate;
	}

	public void setTrxexpDate(Date trxexpDate) {
		this.trxexpDate = trxexpDate;
	}

	public Date getTrxmatDate() {
		return trxmatDate;
	}

	public void setTrxmatDate(Date trxmatDate) {
		this.trxmatDate = trxmatDate;
	}

	public Long getLstActnStatus() {
		return lstActnStatus;
	}

	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}

	public String getAgreementCode() {
		return agreementCode;
	}

	public void setAgreementCode(String agreementCode) {
		this.agreementCode = agreementCode;
	}

	public String getAgreementName() {
		return agreementName;
	}

	public void setAgreementName(String agreementName) {
		this.agreementName = agreementName;
	}

	public List<UWPrtcpntDto> getUwPrtcpnt() {
		return uwPrtcpnt;
	}

	public void setUwPrtcpnt(List<UWPrtcpntDto> uwPrtcpnt) {
		this.uwPrtcpnt = uwPrtcpnt;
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

	public Integer getIsBidDeal() {
		return isBidDeal;
	}

	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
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

	public BigDecimal getTotallinkedAmount() {
		return totallinkedAmount;
	}

	public void setTotallinkedAmount(BigDecimal totallinkedAmount) {
		this.totallinkedAmount = totallinkedAmount;
	}

	public BigDecimal getTotallinkedAmountCv() {
		return totallinkedAmountCv;
	}

	public void setTotallinkedAmountCv(BigDecimal totallinkedAmountCv) {
		this.totallinkedAmountCv = totallinkedAmountCv;
	}

	public BigDecimal getPostedPaymentAmount() {
		return postedPaymentAmount;
	}

	public void setPostedPaymentAmount(BigDecimal postedPaymentAmount) {
		this.postedPaymentAmount = postedPaymentAmount;
	}

	public BigDecimal getPostedPaymentAmountCv() {
		return postedPaymentAmountCv;
	}

	public void setPostedPaymentAmountCv(BigDecimal postedPaymentAmountCv) {
		this.postedPaymentAmountCv = postedPaymentAmountCv;
	}

	public Long getInProcessPaymentCount() {
		return inProcessPaymentCount;
	}

	public void setInProcessPaymentCount(Long inProcessPaymentCount) {
		this.inProcessPaymentCount = inProcessPaymentCount;
	}

	public BigDecimal getBankSharePcnt() {
		return bankSharePcnt;
	}

	public void setBankSharePcnt(BigDecimal bankSharePcnt) {
		this.bankSharePcnt = bankSharePcnt;
	}
	
	
	
	

	}