package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class PartBoghtAmmendmentGridDto {


	private long sysSeq;

	private BigDecimal balAmount;
	private BigDecimal balAmountCv;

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
	
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
//	private Date origStDate;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date origPurchaseDate;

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
	
	
	//FOR DEAL LOCKING MECHANISM BY NK
	private int islockByOtherUser;
	
	private int isLock;
	private int isAllowedLinkedToBid;
		
	public PartBoghtAmmendmentGridDto(long sysSeq, BigDecimal balAmount, BigDecimal balAmountCv, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv, Long brSysSeq, String brSiteName,
			Long ccySysSeq, String ccyCode, String contrRefNo, Long cpSysSeq, String cpCode, String cpName,
			Long cuSysSeq, String cuName, Long dcrSysSeq, String dcrName, Long leSysSeq, String leName, Date matDate,
			Date origPurchaseDate, String tfsRefNo, String trxType, int status, String statusDescr, Integer isBidDeal,
			String bid_Credit_Deal, Integer isDetached, Integer isInterfaceDeal, Long secStatus, String secStatusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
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
		this.origPurchaseDate = origPurchaseDate;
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

	public PartBoghtAmmendmentGridDto(long sysSeq, BigDecimal balAmount, BigDecimal balAmountCv, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv, Long brSysSeq, String brSiteName,
			Long ccySysSeq, String ccyCode, String contrRefNo, Long cpSysSeq, String cpCode, String cpName,
			Long cuSysSeq, String cuName, Long dcrSysSeq, String dcrName, Long leSysSeq, String leName, Date matDate,
			Date origPurchaseDate, String tfsRefNo, String trxType, int status, String statusDescr, Integer isBidDeal,
			String bid_Credit_Deal, Integer isDetached, Integer isInterfaceDeal, Long secStatus, String secStatusDescr,int islockByOtherUser,int isLock) {
		super();
		this.sysSeq = sysSeq;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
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
		this.origPurchaseDate = origPurchaseDate;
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
		this.islockByOtherUser= islockByOtherUser;
		this.isLock= isLock;
	}
	
	public PartBoghtAmmendmentGridDto(long sysSeq, BigDecimal balAmount, BigDecimal balAmountCv, BigDecimal maxTrxAmount, BigDecimal maxTrxAmountCv, Long brSysSeq, String brSiteName,
			Long ccySysSeq, String ccyCode, String contrRefNo, Long cpSysSeq, String cpCode, String cpName,
			Long cuSysSeq, String cuName, Long dcrSysSeq, String dcrName, Long leSysSeq, String leName, Date matDate,
			Date origPurchaseDate, String tfsRefNo, String trxType, int status, String statusDescr, Integer isBidDeal,
			String bid_Credit_Deal, Integer isDetached, Integer isInterfaceDeal, Long secStatus, String secStatusDescr,int islockByOtherUser,int isLock, int allowedLinkedToBid) {
		super();
		this.sysSeq = sysSeq;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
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
		this.origPurchaseDate = origPurchaseDate;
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
		this.islockByOtherUser= islockByOtherUser;
		this.isLock= isLock;
		this.isAllowedLinkedToBid = allowedLinkedToBid;
	}
	
	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public Date getOrigPurchaseDate() {
		return origPurchaseDate;
	}
	public void setOrigPurchaseDate(Date origPurchaseDate) {
		this.origPurchaseDate = origPurchaseDate;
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
//	public Date getOrigStDate() {
//		return origStDate;
//	}
//	public void setOrigStDate(Date origStDate) {
//		this.origStDate = origStDate;
//	}
	public String getTfsRefNo() {
		return tfsRefNo;
	}
	public void setTfsRefNo(String tfsRefNo) {
		this.tfsRefNo = tfsRefNo;
	}
	public String getTrxType() {
		return trxType;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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
	
	public String getCpCode() {
		return cpCode;
	}
	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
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

	public String getBid_Credit_Deal() {
		return bid_Credit_Deal;
	}

	public void setBid_Credit_Deal(String bid_Credit_Deal) {
		this.bid_Credit_Deal = bid_Credit_Deal;
	}

	public int getIsAllowedLinkedToBid() {
		return isAllowedLinkedToBid;
	}

	public void setIsAllowedLinkedToBid(int isAllowedLinkedToBid) {
		this.isAllowedLinkedToBid = isAllowedLinkedToBid;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((balAmount == null) ? 0 : balAmount.hashCode());
		result = prime * result + ((balAmountCv == null) ? 0 : balAmountCv.hashCode());
		result = prime * result + ((bid_Credit_Deal == null) ? 0 : bid_Credit_Deal.hashCode());
		result = prime * result + ((brSiteName == null) ? 0 : brSiteName.hashCode());
		result = prime * result + ((brSysSeq == null) ? 0 : brSysSeq.hashCode());
		result = prime * result + ((ccyCode == null) ? 0 : ccyCode.hashCode());
		result = prime * result + ((ccySysSeq == null) ? 0 : ccySysSeq.hashCode());
		result = prime * result + ((contrRefNo == null) ? 0 : contrRefNo.hashCode());
		result = prime * result + ((cpCode == null) ? 0 : cpCode.hashCode());
		result = prime * result + ((cpName == null) ? 0 : cpName.hashCode());
		result = prime * result + ((cpSysSeq == null) ? 0 : cpSysSeq.hashCode());
		result = prime * result + ((cuName == null) ? 0 : cuName.hashCode());
		result = prime * result + ((cuSysSeq == null) ? 0 : cuSysSeq.hashCode());
		result = prime * result + ((dcrName == null) ? 0 : dcrName.hashCode());
		result = prime * result + ((dcrSysSeq == null) ? 0 : dcrSysSeq.hashCode());
		result = prime * result + ((isBidDeal == null) ? 0 : isBidDeal.hashCode());
		result = prime * result + ((isDetached == null) ? 0 : isDetached.hashCode());
		result = prime * result + ((isInterfaceDeal == null) ? 0 : isInterfaceDeal.hashCode());
		result = prime * result + isLock;
		result = prime * result + islockByOtherUser;
		result = prime * result + ((leName == null) ? 0 : leName.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + ((matDate == null) ? 0 : matDate.hashCode());
		result = prime * result + ((maxTrxAmount == null) ? 0 : maxTrxAmount.hashCode());
		result = prime * result + ((maxTrxAmountCv == null) ? 0 : maxTrxAmountCv.hashCode());
		result = prime * result + ((origPurchaseDate == null) ? 0 : origPurchaseDate.hashCode());
		result = prime * result + ((secStatus == null) ? 0 : secStatus.hashCode());
		result = prime * result + ((secStatusDescr == null) ? 0 : secStatusDescr.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((tfsRefNo == null) ? 0 : tfsRefNo.hashCode());
		result = prime * result + ((trxType == null) ? 0 : trxType.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PartBoghtAmmendmentGridDto other = (PartBoghtAmmendmentGridDto) obj;
		if (balAmount == null) {
			if (other.balAmount != null)
				return false;
		} else if (!balAmount.equals(other.balAmount))
			return false;
		if (balAmountCv == null) {
			if (other.balAmountCv != null)
				return false;
		} else if (!balAmountCv.equals(other.balAmountCv))
			return false;
		if (bid_Credit_Deal == null) {
			if (other.bid_Credit_Deal != null)
				return false;
		} else if (!bid_Credit_Deal.equals(other.bid_Credit_Deal))
			return false;
		if (brSiteName == null) {
			if (other.brSiteName != null)
				return false;
		} else if (!brSiteName.equals(other.brSiteName))
			return false;
		if (brSysSeq == null) {
			if (other.brSysSeq != null)
				return false;
		} else if (!brSysSeq.equals(other.brSysSeq))
			return false;
		if (ccyCode == null) {
			if (other.ccyCode != null)
				return false;
		} else if (!ccyCode.equals(other.ccyCode))
			return false;
		if (ccySysSeq == null) {
			if (other.ccySysSeq != null)
				return false;
		} else if (!ccySysSeq.equals(other.ccySysSeq))
			return false;
		if (contrRefNo == null) {
			if (other.contrRefNo != null)
				return false;
		} else if (!contrRefNo.equals(other.contrRefNo))
			return false;
		if (cpCode == null) {
			if (other.cpCode != null)
				return false;
		} else if (!cpCode.equals(other.cpCode))
			return false;
		if (cpName == null) {
			if (other.cpName != null)
				return false;
		} else if (!cpName.equals(other.cpName))
			return false;
		if (cpSysSeq == null) {
			if (other.cpSysSeq != null)
				return false;
		} else if (!cpSysSeq.equals(other.cpSysSeq))
			return false;
		if (cuName == null) {
			if (other.cuName != null)
				return false;
		} else if (!cuName.equals(other.cuName))
			return false;
		if (cuSysSeq == null) {
			if (other.cuSysSeq != null)
				return false;
		} else if (!cuSysSeq.equals(other.cuSysSeq))
			return false;
		if (dcrName == null) {
			if (other.dcrName != null)
				return false;
		} else if (!dcrName.equals(other.dcrName))
			return false;
		if (dcrSysSeq == null) {
			if (other.dcrSysSeq != null)
				return false;
		} else if (!dcrSysSeq.equals(other.dcrSysSeq))
			return false;
		if (isBidDeal == null) {
			if (other.isBidDeal != null)
				return false;
		} else if (!isBidDeal.equals(other.isBidDeal))
			return false;
		if (isDetached == null) {
			if (other.isDetached != null)
				return false;
		} else if (!isDetached.equals(other.isDetached))
			return false;
		if (isInterfaceDeal == null) {
			if (other.isInterfaceDeal != null)
				return false;
		} else if (!isInterfaceDeal.equals(other.isInterfaceDeal))
			return false;
		if (isLock != other.isLock)
			return false;
		if (islockByOtherUser != other.islockByOtherUser)
			return false;
		if (leName == null) {
			if (other.leName != null)
				return false;
		} else if (!leName.equals(other.leName))
			return false;
		if (leSysSeq == null) {
			if (other.leSysSeq != null)
				return false;
		} else if (!leSysSeq.equals(other.leSysSeq))
			return false;
		if (matDate == null) {
			if (other.matDate != null)
				return false;
		} else if (!matDate.equals(other.matDate))
			return false;
		if (maxTrxAmount == null) {
			if (other.maxTrxAmount != null)
				return false;
		} else if (!maxTrxAmount.equals(other.maxTrxAmount))
			return false;
		if (maxTrxAmountCv == null) {
			if (other.maxTrxAmountCv != null)
				return false;
		} else if (!maxTrxAmountCv.equals(other.maxTrxAmountCv))
			return false;
		if (origPurchaseDate == null) {
			if (other.origPurchaseDate != null)
				return false;
		} else if (!origPurchaseDate.equals(other.origPurchaseDate))
			return false;
		if (secStatus == null) {
			if (other.secStatus != null)
				return false;
		} else if (!secStatus.equals(other.secStatus))
			return false;
		if (secStatusDescr == null) {
			if (other.secStatusDescr != null)
				return false;
		} else if (!secStatusDescr.equals(other.secStatusDescr))
			return false;
		if (status != other.status)
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (tfsRefNo == null) {
			if (other.tfsRefNo != null)
				return false;
		} else if (!tfsRefNo.equals(other.tfsRefNo))
			return false;
		if (trxType == null) {
			if (other.trxType != null)
				return false;
		} else if (!trxType.equals(other.trxType))
			return false;
		return true;
	}
	
}
