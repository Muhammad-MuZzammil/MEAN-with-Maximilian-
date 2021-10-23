package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class TransactionAmendmentGridDto {

	private long sysSeq;

	private BigDecimal amount;
	private BigDecimal amountCv;

	private BigDecimal maxTrxAmount;
	private BigDecimal maxTrxAmountCv;

	private Long brSysSeq;
	private String brSiteName;

	private Long ccySysSeq;
	private String ccyCode;

	private String contrRefNo;

	private Long cpSysSeq;
	private String cpCode;
	private String cpName;

	private Long cuSysSeq;
	private String cuName;

	private Long dcrSysSeq;
	private String dcrName;

	private Long leSysSeq;
	private String leName;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date matDate;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date origStDate;

	private String tfsRefNo;
	private String trxType;

	private int status;
	private String statusDescr;

	private Integer isBidDeal;
	private String bid_Credit_Deal;

	private Integer isDetached;

	private Integer isInterfaceDeal;

	private Long secStatus;
	private String secStatusDescr;

	// FOR DEAL LOCKING MECHANISM BY NK
	private int islockByOtherUser;
	private int isLock;
	private int isAllowedLinkedToBid;

	public TransactionAmendmentGridDto() {
	}

	public TransactionAmendmentGridDto(long sysSeq, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv,
			BigDecimal amount, BigDecimal amountCv, Long brSysSeq, String brSiteName, Long ccySysSeq, String ccyCode,
			String contrRefNo, Long cpSysSeq, String cpCode, String cpName, Long cuSysSeq, String cuName,
			Long dcrSysSeq, String dcrName, Long leSysSeq, String leName, Date matDate, Date origStDate,
			String tfsRefNo, String trxType, int status, String statusDescr, Integer isBidDeal, String bid_Credit_Deal,
			Integer isDetached, Integer isInterfaceDeal, Long secStatus, String secStatusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.amount = amount;
		this.amountCv = amountCv;
		this.brSysSeq = brSysSeq;
		this.brSiteName = brSiteName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.contrRefNo = contrRefNo;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cuSysSeq = cuSysSeq;
		this.cuName = cuName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrName = dcrName;
		this.leSysSeq = leSysSeq;
		this.leName = leName;
		this.matDate = matDate;
		this.origStDate = origStDate;
		this.tfsRefNo = tfsRefNo;
		this.trxType = trxType;
		this.status = status;
		this.statusDescr = statusDescr;
		this.isBidDeal = isBidDeal;
		this.bid_Credit_Deal = bid_Credit_Deal;
		this.isDetached = isDetached;
		this.isInterfaceDeal = isInterfaceDeal;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
	}

	public TransactionAmendmentGridDto(long sysSeq, BigDecimal amount, BigDecimal amountCv, BigDecimal maxTrxAmount,
			BigDecimal maxTrxAmountCv, Long brSysSeq, String brSiteName, Long ccySysSeq, String ccyCode,
			String contrRefNo, Long cpSysSeq, String cpCode, String cpName, Long cuSysSeq, String cuName,
			Long dcrSysSeq, String dcrName, Long leSysSeq, String leName, Date matDate, Date origStDate,
			String tfsRefNo, String trxType, int status, String statusDescr, Integer isBidDeal, String bid_Credit_Deal,
			Integer isDetached, Integer isInterfaceDeal, Long secStatus, String secStatusDescr, int islockByOtherUser,
			int isLock) {
		super();
		this.sysSeq = sysSeq;
		this.amount = amount;
		this.amountCv = amountCv;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.brSysSeq = brSysSeq;
		this.brSiteName = brSiteName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.contrRefNo = contrRefNo;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cuSysSeq = cuSysSeq;
		this.cuName = cuName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrName = dcrName;
		this.leSysSeq = leSysSeq;
		this.leName = leName;
		this.matDate = matDate;
		this.origStDate = origStDate;
		this.tfsRefNo = tfsRefNo;
		this.trxType = trxType;
		this.status = status;
		this.statusDescr = statusDescr;
		this.isBidDeal = isBidDeal;
		this.bid_Credit_Deal = bid_Credit_Deal;
		this.isDetached = isDetached;
		this.isInterfaceDeal = isInterfaceDeal;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
		this.islockByOtherUser = islockByOtherUser;
		this.isLock = isLock;
	}

	public TransactionAmendmentGridDto(long sysSeq, BigDecimal amount, BigDecimal amountCv, BigDecimal maxTrxAmount,
			BigDecimal maxTrxAmountCv, Long brSysSeq, String brSiteName, Long ccySysSeq, String ccyCode,
			String contrRefNo, Long cpSysSeq, String cpCode, String cpName, Long cuSysSeq, String cuName,
			Long dcrSysSeq, String dcrName, Long leSysSeq, String leName, Date matDate, Date origStDate,
			String tfsRefNo, String trxType, int status, String statusDescr, Integer isBidDeal, String bid_Credit_Deal,
			Integer isDetached, Integer isInterfaceDeal, Long secStatus, String secStatusDescr, int islockByOtherUser,
			int isLock, int allowLinkToBid) {
		super();
		this.sysSeq = sysSeq;
		this.amount = amount;
		this.amountCv = amountCv;
		this.maxTrxAmount = maxTrxAmount;
		this.maxTrxAmountCv = maxTrxAmountCv;
		this.brSysSeq = brSysSeq;
		this.brSiteName = brSiteName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.contrRefNo = contrRefNo;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cuSysSeq = cuSysSeq;
		this.cuName = cuName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrName = dcrName;
		this.leSysSeq = leSysSeq;
		this.leName = leName;
		this.matDate = matDate;
		this.origStDate = origStDate;
		this.tfsRefNo = tfsRefNo;
		this.trxType = trxType;
		this.status = status;
		this.statusDescr = statusDescr;
		this.isBidDeal = isBidDeal;
		this.bid_Credit_Deal = bid_Credit_Deal;
		this.isDetached = isDetached;
		this.isInterfaceDeal = isInterfaceDeal;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
		this.islockByOtherUser = islockByOtherUser;
		this.isLock = isLock;
		this.isAllowedLinkedToBid = allowLinkToBid;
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

	public Long getBrSysSeq() {
		return brSysSeq;
	}

	public void setBrSysSeq(Long brSysSeq) {
		this.brSysSeq = brSysSeq;
	}

	public String getBrSiteName() {
		return brSiteName;
	}

	public void setBrSiteName(String brSiteName) {
		this.brSiteName = brSiteName;
	}

	public Long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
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

	public Long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
	}

	public Long getDcrSysSeq() {
		return dcrSysSeq;
	}

	public void setDcrSysSeq(Long dcrSysSeq) {
		this.dcrSysSeq = dcrSysSeq;
	}

	public String getDcrName() {
		return dcrName;
	}

	public void setDcrName(String dcrName) {
		this.dcrName = dcrName;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
	}

	public Date getMatDate() {
		return matDate;
	}

	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}

	public Date getOrigStDate() {
		return origStDate;
	}

	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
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

	public Integer getIsBidDeal() {
		return isBidDeal;
	}

	public void setIsBidDeal(Integer isBidDeal) {
		this.isBidDeal = isBidDeal;
	}

	public String getBid_Credit_Deal() {
		return bid_Credit_Deal;
	}

	public void setBid_Credit_Deal(String bid_Credit_Deal) {
		this.bid_Credit_Deal = bid_Credit_Deal;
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

	public int getIslockByOtherUser() {
		return islockByOtherUser;
	}

	public void setIslockByOtherUser(int islockByOtherUser) {
		this.islockByOtherUser = islockByOtherUser;
	}

	public int getIsLock() {
		return isLock;
	}

	public void setIsLock(int isLock) {
		this.isLock = isLock;
	}

	public int getIsAllowedLinkedToBid() {
		return isAllowedLinkedToBid;
	}

	public void setIsAllowedLinkedToBid(int isAllowedLinkedToBid) {
		this.isAllowedLinkedToBid = isAllowedLinkedToBid;
	}

}
