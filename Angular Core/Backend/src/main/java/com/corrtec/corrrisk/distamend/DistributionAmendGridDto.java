/**
 * 
 */
package com.corrtec.corrrisk.distamend;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@SuppressWarnings("serial")
public class DistributionAmendGridDto implements Serializable {

	private long sysSeq;

	private Long brSysSeq;
	private String brsiteCode;
	private String brSiteName;

	private Long secStatus;
	private String secStatusDescr;

	private String distAmendRefNo;

	private long trxDistSysSeq;
	private Long trxSysSeq;
	private Long trxPbSysSeq;
	private Long trxAmdSysSeq;
	private Long trxPbAmdSysSeq;

	private String prntDlType;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date origStDate;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date stDate;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
	private Date matDate;

	private Long cpSysSeq;
	private String cpCode;
	private String cpName;

	private Long cuSysSeq;
	private String cuCode;
	private String cuName;

	private Long dcrSysSeq;
	private String dcrCode;
	private String dcrName;

	private Long ccySysSeq;
	private String ccyCode;
	private String ccyName;

	private String distType;

	private int status;
	private String statusDescr;

	private BigDecimal amount;
	private BigDecimal amountCv;

	private Long leSysSeq;
	private String leName;
	private String prntContrRefNo;

	private String agreementName;

	// FOR DEAL LOCKING MECHANISM BY NK
	private int islockByOtherUser;
	private int isLock;

	public DistributionAmendGridDto(long sysSeq, Long brSysSeq, String brsiteCode, String brSiteName, Long secStatus,
			String secStatusDescr, String distAmendRefNo, long trxDistSysSeq, Long trxSysSeq, Long trxPbSysSeq,
			Long trxAmdSysSeq, Long trxPbAmdSysSeq, String prntDlType, Date origStDate, Date stDate, Date matDate,
			Long cpSysSeq, String cpCode, String cpName, Long cuSysSeq, String cuCode, String cuName, Long dcrSysSeq,
			String dcrCode, String dcrName, Long ccySysSeq, String ccyCode, String ccyName, String distType, int status,
			String statusDescr, BigDecimal amount, BigDecimal amountCv, Long leSysSeq, String leName,
			String prntContrRefNo, String agreementName, int islockByOtherUser, int isLock) {
		super();
		this.sysSeq = sysSeq;
		this.brSysSeq = brSysSeq;
		this.brsiteCode = brsiteCode;
		this.brSiteName = brSiteName;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
		this.distAmendRefNo = distAmendRefNo;
		this.trxDistSysSeq = trxDistSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.prntDlType = prntDlType;
		this.origStDate = origStDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.dcrName = dcrName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.ccyName = ccyName;
		this.distType = distType;
		this.status = status;
		this.statusDescr = statusDescr;
		this.amount = amount;
		this.amountCv = amountCv;
		this.leSysSeq = leSysSeq;
		this.leName = leName;
		this.prntContrRefNo = prntContrRefNo;
		this.agreementName = agreementName;
		this.islockByOtherUser = islockByOtherUser;
		this.isLock = isLock;
	}

	public DistributionAmendGridDto(long sysSeq, Long brSysSeq, String brsiteCode, String brSiteName, Long secStatus,
			String secStatusDescr, String distAmendRefNo, long trxDistSysSeq, Long trxSysSeq, Long trxPbSysSeq,
			Long trxAmdSysSeq, Long trxPbAmdSysSeq, String prntDlType, Date origStDate, Date stDate, Date matDate,
			Long cpSysSeq, String cpCode, String cpName, Long cuSysSeq, String cuCode, String cuName, Long dcrSysSeq,
			String dcrCode, String dcrName, Long ccySysSeq, String ccyCode, String ccyName, String distType, int status,
			String statusDescr, BigDecimal amount, BigDecimal amountCv, Long leSysSeq, String leName,
			String prntContrRefNo, String agreementName) {
		super();
		this.sysSeq = sysSeq;
		this.brSysSeq = brSysSeq;
		this.brsiteCode = brsiteCode;
		this.brSiteName = brSiteName;
		this.secStatus = secStatus;
		this.secStatusDescr = secStatusDescr;
		this.distAmendRefNo = distAmendRefNo;
		this.trxDistSysSeq = trxDistSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.prntDlType = prntDlType;
		this.origStDate = origStDate;
		this.stDate = stDate;
		this.matDate = matDate;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.cuSysSeq = cuSysSeq;
		this.cuCode = cuCode;
		this.cuName = cuName;
		this.dcrSysSeq = dcrSysSeq;
		this.dcrCode = dcrCode;
		this.dcrName = dcrName;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.ccyName = ccyName;
		this.distType = distType;
		this.status = status;
		this.statusDescr = statusDescr;
		this.amount = amount;
		this.amountCv = amountCv;
		this.leSysSeq = leSysSeq;
		this.leName = leName;
		this.prntContrRefNo = prntContrRefNo;
		this.agreementName = agreementName;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getBrSysSeq() {
		return brSysSeq;
	}

	public void setBrSysSeq(Long brSysSeq) {
		this.brSysSeq = brSysSeq;
	}

	public String getBrsiteCode() {
		return brsiteCode;
	}

	public void setBrsiteCode(String brsiteCode) {
		this.brsiteCode = brsiteCode;
	}

	public String getBrSiteName() {
		return brSiteName;
	}

	public void setBrSiteName(String brSiteName) {
		this.brSiteName = brSiteName;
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

	public String getDistAmendRefNo() {
		return distAmendRefNo;
	}

	public void setDistAmendRefNo(String distAmendRefNo) {
		this.distAmendRefNo = distAmendRefNo;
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

	public String getPrntDlType() {
		return prntDlType;
	}

	public void setPrntDlType(String prntDlType) {
		this.prntDlType = prntDlType;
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

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public String getDistType() {
		return distType;
	}

	public void setDistType(String distType) {
		this.distType = distType;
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

	public String getPrntContrRefNo() {
		return prntContrRefNo;
	}

	public void setPrntContrRefNo(String prntContrRefNo) {
		this.prntContrRefNo = prntContrRefNo;
	}

	public String getAgreementName() {
		return agreementName;
	}

	public void setAgreementName(String agreementName) {
		this.agreementName = agreementName;
	}

	public int getIsLock() {
		return isLock;
	}

	public void setIsLock(int isLock) {
		this.isLock = isLock;
	}

	public int getIslockByOtherUser() {
		return islockByOtherUser;
	}

	public void setIslockByOtherUser(int islockByOtherUser) {
		this.islockByOtherUser = islockByOtherUser;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((agreementName == null) ? 0 : agreementName.hashCode());
		result = prime * result + ((amount == null) ? 0 : amount.hashCode());
		result = prime * result + ((amountCv == null) ? 0 : amountCv.hashCode());
		result = prime * result + ((brSiteName == null) ? 0 : brSiteName.hashCode());
		result = prime * result + ((brSysSeq == null) ? 0 : brSysSeq.hashCode());
		result = prime * result + ((brsiteCode == null) ? 0 : brsiteCode.hashCode());
		result = prime * result + ((ccyCode == null) ? 0 : ccyCode.hashCode());
		result = prime * result + ((ccyName == null) ? 0 : ccyName.hashCode());
		result = prime * result + ((ccySysSeq == null) ? 0 : ccySysSeq.hashCode());
		result = prime * result + ((cpCode == null) ? 0 : cpCode.hashCode());
		result = prime * result + ((cpName == null) ? 0 : cpName.hashCode());
		result = prime * result + ((cpSysSeq == null) ? 0 : cpSysSeq.hashCode());
		result = prime * result + ((cuCode == null) ? 0 : cuCode.hashCode());
		result = prime * result + ((cuName == null) ? 0 : cuName.hashCode());
		result = prime * result + ((cuSysSeq == null) ? 0 : cuSysSeq.hashCode());
		result = prime * result + ((dcrCode == null) ? 0 : dcrCode.hashCode());
		result = prime * result + ((dcrName == null) ? 0 : dcrName.hashCode());
		result = prime * result + ((dcrSysSeq == null) ? 0 : dcrSysSeq.hashCode());
		result = prime * result + ((distAmendRefNo == null) ? 0 : distAmendRefNo.hashCode());
		result = prime * result + ((distType == null) ? 0 : distType.hashCode());
		result = prime * result + isLock;
		result = prime * result + islockByOtherUser;
		result = prime * result + ((leName == null) ? 0 : leName.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + ((matDate == null) ? 0 : matDate.hashCode());
		result = prime * result + ((origStDate == null) ? 0 : origStDate.hashCode());
		result = prime * result + ((prntContrRefNo == null) ? 0 : prntContrRefNo.hashCode());
		result = prime * result + ((prntDlType == null) ? 0 : prntDlType.hashCode());
		result = prime * result + ((secStatus == null) ? 0 : secStatus.hashCode());
		result = prime * result + ((secStatusDescr == null) ? 0 : secStatusDescr.hashCode());
		result = prime * result + ((stDate == null) ? 0 : stDate.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((trxAmdSysSeq == null) ? 0 : trxAmdSysSeq.hashCode());
		result = prime * result + (int) (trxDistSysSeq ^ (trxDistSysSeq >>> 32));
		result = prime * result + ((trxPbAmdSysSeq == null) ? 0 : trxPbAmdSysSeq.hashCode());
		result = prime * result + ((trxPbSysSeq == null) ? 0 : trxPbSysSeq.hashCode());
		result = prime * result + ((trxSysSeq == null) ? 0 : trxSysSeq.hashCode());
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
		DistributionAmendGridDto other = (DistributionAmendGridDto) obj;
		if (agreementName == null) {
			if (other.agreementName != null)
				return false;
		} else if (!agreementName.equals(other.agreementName))
			return false;
		if (amount == null) {
			if (other.amount != null)
				return false;
		} else if (!amount.equals(other.amount))
			return false;
		if (amountCv == null) {
			if (other.amountCv != null)
				return false;
		} else if (!amountCv.equals(other.amountCv))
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
		if (brsiteCode == null) {
			if (other.brsiteCode != null)
				return false;
		} else if (!brsiteCode.equals(other.brsiteCode))
			return false;
		if (ccyCode == null) {
			if (other.ccyCode != null)
				return false;
		} else if (!ccyCode.equals(other.ccyCode))
			return false;
		if (ccyName == null) {
			if (other.ccyName != null)
				return false;
		} else if (!ccyName.equals(other.ccyName))
			return false;
		if (ccySysSeq == null) {
			if (other.ccySysSeq != null)
				return false;
		} else if (!ccySysSeq.equals(other.ccySysSeq))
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
		if (cuCode == null) {
			if (other.cuCode != null)
				return false;
		} else if (!cuCode.equals(other.cuCode))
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
		if (dcrCode == null) {
			if (other.dcrCode != null)
				return false;
		} else if (!dcrCode.equals(other.dcrCode))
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
		if (distAmendRefNo == null) {
			if (other.distAmendRefNo != null)
				return false;
		} else if (!distAmendRefNo.equals(other.distAmendRefNo))
			return false;
		if (distType == null) {
			if (other.distType != null)
				return false;
		} else if (!distType.equals(other.distType))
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
		if (origStDate == null) {
			if (other.origStDate != null)
				return false;
		} else if (!origStDate.equals(other.origStDate))
			return false;
		if (prntContrRefNo == null) {
			if (other.prntContrRefNo != null)
				return false;
		} else if (!prntContrRefNo.equals(other.prntContrRefNo))
			return false;
		if (prntDlType == null) {
			if (other.prntDlType != null)
				return false;
		} else if (!prntDlType.equals(other.prntDlType))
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
		if (stDate == null) {
			if (other.stDate != null)
				return false;
		} else if (!stDate.equals(other.stDate))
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
		if (trxAmdSysSeq == null) {
			if (other.trxAmdSysSeq != null)
				return false;
		} else if (!trxAmdSysSeq.equals(other.trxAmdSysSeq))
			return false;
		if (trxDistSysSeq != other.trxDistSysSeq)
			return false;
		if (trxPbAmdSysSeq == null) {
			if (other.trxPbAmdSysSeq != null)
				return false;
		} else if (!trxPbAmdSysSeq.equals(other.trxPbAmdSysSeq))
			return false;
		if (trxPbSysSeq == null) {
			if (other.trxPbSysSeq != null)
				return false;
		} else if (!trxPbSysSeq.equals(other.trxPbSysSeq))
			return false;
		if (trxSysSeq == null) {
			if (other.trxSysSeq != null)
				return false;
		} else if (!trxSysSeq.equals(other.trxSysSeq))
			return false;
		return true;
	}

}
