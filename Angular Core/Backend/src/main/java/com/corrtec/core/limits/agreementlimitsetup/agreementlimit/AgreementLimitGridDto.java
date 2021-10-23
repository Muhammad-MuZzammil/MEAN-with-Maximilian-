package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import javax.persistence.Column;
import javax.persistence.Id;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

/**
 * @author M. ALI
 *
 */

@SuppressWarnings("serial")

public class AgreementLimitGridDto implements Serializable {
	private Long sysSeq;
	private String agreementCode;
	private String agreementName;
	private BigDecimal allocationAmt;
	private BigDecimal blockAmt;
	private BigDecimal utilizeAmt;
	private BigDecimal availableAmt;
	private BigDecimal submitAmt;
	private long status;
	private String statusDescr;
	private int versionNo;
	private BigDecimal invstrShare;	
	private BigDecimal bankSharePcnt;

	public AgreementLimitGridDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public AgreementLimitGridDto(Long sysSeq, String agreementCode, String agreementName, long status,
			String statusDescr, int versionNo, BigDecimal invstrShare, BigDecimal bankSharePcnt) {
		super();
		this.sysSeq = sysSeq;
		this.agreementCode = agreementCode;
		this.agreementName = agreementName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.versionNo = versionNo;
		this.invstrShare = invstrShare;
		this.bankSharePcnt = bankSharePcnt;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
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

	public BigDecimal getAllocationAmt() {
		return new BigDecimal(0.00);
	}

	public void setAllocationAmt(BigDecimal allocationAmt) {
		this.allocationAmt = allocationAmt;
	}

	public BigDecimal getBlockAmt() {
		return new BigDecimal(0.00);
	}

	public void setBlockAmt(BigDecimal blockAmt) {
		this.blockAmt = blockAmt;
	}

	public BigDecimal getUtilizeAmt() {
		return new BigDecimal(0.00);
	}

	public void setUtilizeAmt(BigDecimal utilizeAmt) {
		this.utilizeAmt = utilizeAmt;
	}

	public BigDecimal getAvailableAmt() {
		return new BigDecimal(0.00);
	}

	public void setAvailableAmt(BigDecimal availableAmt) {
		this.availableAmt = availableAmt;
	}

	public BigDecimal getSubmitAmt() {
		return new BigDecimal(0.00);
	}

	public void setSubmitAmt(BigDecimal submitAmt) {
		this.submitAmt = submitAmt;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	
	public BigDecimal getInvstrShare() {
		return invstrShare;
	}

	public void setInvstrShare(BigDecimal invstrShare) {
		this.invstrShare = invstrShare;
	}

	
	public BigDecimal getBankSharePcnt() {
		return bankSharePcnt;
	}


	public void setBankSharePcnt(BigDecimal bankSharePcnt) {
		this.bankSharePcnt = bankSharePcnt;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((agreementCode == null) ? 0 : agreementCode.hashCode());
		result = prime * result + ((agreementName == null) ? 0 : agreementName.hashCode());
		result = prime * result + ((allocationAmt == null) ? 0 : allocationAmt.hashCode());
		result = prime * result + ((availableAmt == null) ? 0 : availableAmt.hashCode());
		result = prime * result + ((bankSharePcnt == null) ? 0 : bankSharePcnt.hashCode());
		result = prime * result + ((blockAmt == null) ? 0 : blockAmt.hashCode());
		result = prime * result + ((invstrShare == null) ? 0 : invstrShare.hashCode());
		result = prime * result + (int) (status ^ (status >>> 32));
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + ((submitAmt == null) ? 0 : submitAmt.hashCode());
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
		result = prime * result + ((utilizeAmt == null) ? 0 : utilizeAmt.hashCode());
		result = prime * result + versionNo;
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
		AgreementLimitGridDto other = (AgreementLimitGridDto) obj;
		if (agreementCode == null) {
			if (other.agreementCode != null)
				return false;
		} else if (!agreementCode.equals(other.agreementCode))
			return false;
		if (agreementName == null) {
			if (other.agreementName != null)
				return false;
		} else if (!agreementName.equals(other.agreementName))
			return false;
		if (allocationAmt == null) {
			if (other.allocationAmt != null)
				return false;
		} else if (!allocationAmt.equals(other.allocationAmt))
			return false;
		if (availableAmt == null) {
			if (other.availableAmt != null)
				return false;
		} else if (!availableAmt.equals(other.availableAmt))
			return false;
		if (bankSharePcnt == null) {
			if (other.bankSharePcnt != null)
				return false;
		} else if (!bankSharePcnt.equals(other.bankSharePcnt))
			return false;
		if (blockAmt == null) {
			if (other.blockAmt != null)
				return false;
		} else if (!blockAmt.equals(other.blockAmt))
			return false;
		if (invstrShare == null) {
			if (other.invstrShare != null)
				return false;
		} else if (!invstrShare.equals(other.invstrShare))
			return false;
		if (status != other.status)
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (submitAmt == null) {
			if (other.submitAmt != null)
				return false;
		} else if (!submitAmt.equals(other.submitAmt))
			return false;
		if (sysSeq == null) {
			if (other.sysSeq != null)
				return false;
		} else if (!sysSeq.equals(other.sysSeq))
			return false;
		if (utilizeAmt == null) {
			if (other.utilizeAmt != null)
				return false;
		} else if (!utilizeAmt.equals(other.utilizeAmt))
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}



	
}
