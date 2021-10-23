/**
 * 
 */
package com.corrtec.corrrisk.distamend;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@SuppressWarnings("serial")
public class DistributionAmendDetailGridDto implements Serializable {

	private long sysSeq;
	private String cpName;
	private String custName;
	private BigDecimal distPcnt;
	private BigDecimal amount;
	private BigDecimal amountCv;
	private String coverType;
	private String distType;
	private String isFunded;
	private String statusDescr;
	private String secStatusDescr;
	private String distAmendRefNo;

	private long trxDistSysSeq;
	private Long trxSysSeq;
	private Long trxPbSysSeq;
	private Long trxAmdSysSeq;
	private Long trxPbAmdSysSeq;
	private String prntDlType;
	private int distTypeNum;
	private Long agrmntSysSeq;
	private String agrmntName;

	public DistributionAmendDetailGridDto(long sysSeq, String cpName, String custName, BigDecimal distPcnt,
			BigDecimal amount, BigDecimal amountCv, String coverType, String distType, String isFunded,
			String statusDescr, String secStatusDescr, String distAmendRefNo, long trxDistSysSeq, Long trxSysSeq,
			Long trxPbSysSeq, Long trxAmdSysSeq, Long trxPbAmdSysSeq, String prntDlType, int distTypeNum,
			Long agrmntSysSeq, String agrmntName) {
		super();
		this.sysSeq = sysSeq;
		this.cpName = cpName;
		this.custName = custName;
		this.distPcnt = distPcnt;
		this.amount = amount;
		this.amountCv = amountCv;
		this.coverType = coverType;
		this.distType = distType;
		this.isFunded = isFunded;
		this.statusDescr = statusDescr;
		this.secStatusDescr = secStatusDescr;
		this.distAmendRefNo = distAmendRefNo;
		this.trxDistSysSeq = trxDistSysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.trxPbAmdSysSeq = trxPbAmdSysSeq;
		this.prntDlType = prntDlType;
		this.distTypeNum = distTypeNum;
		this.agrmntName = agrmntName;
		this.agrmntSysSeq = agrmntSysSeq;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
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

	public String getCoverType() {
		return coverType;
	}

	public void setCoverType(String coverType) {
		this.coverType = coverType;
	}

	public String getDistType() {
		return distType;
	}

	public void setDistType(String distType) {
		this.distType = distType;
	}

	public String getIsFunded() {
		return isFunded;
	}

	public void setIsFunded(String isFunded) {
		this.isFunded = isFunded;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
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

	public int getDistTypeNum() {
		return distTypeNum;
	}

	public void setDistTypeNum(int distTypeNum) {
		this.distTypeNum = distTypeNum;
	}

	public Long getAgrmntSysSeq() {
		return agrmntSysSeq;
	}

	public void setAgrmntSysSeq(Long agrmntSysSeq) {
		this.agrmntSysSeq = agrmntSysSeq;
	}

	public String getAgrmntName() {
		return agrmntName;
	}

	public void setAgrmntName(String agrmntName) {
		this.agrmntName = agrmntName;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((agrmntName == null) ? 0 : agrmntName.hashCode());
		result = prime * result + ((agrmntSysSeq == null) ? 0 : agrmntSysSeq.hashCode());
		result = prime * result + ((amount == null) ? 0 : amount.hashCode());
		result = prime * result + ((amountCv == null) ? 0 : amountCv.hashCode());
		result = prime * result + ((coverType == null) ? 0 : coverType.hashCode());
		result = prime * result + ((cpName == null) ? 0 : cpName.hashCode());
		result = prime * result + ((custName == null) ? 0 : custName.hashCode());
		result = prime * result + ((distAmendRefNo == null) ? 0 : distAmendRefNo.hashCode());
		result = prime * result + ((distPcnt == null) ? 0 : distPcnt.hashCode());
		result = prime * result + ((distType == null) ? 0 : distType.hashCode());
		result = prime * result + distTypeNum;
		result = prime * result + ((isFunded == null) ? 0 : isFunded.hashCode());
		result = prime * result + ((prntDlType == null) ? 0 : prntDlType.hashCode());
		result = prime * result + ((secStatusDescr == null) ? 0 : secStatusDescr.hashCode());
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
		DistributionAmendDetailGridDto other = (DistributionAmendDetailGridDto) obj;
		if (agrmntName == null) {
			if (other.agrmntName != null)
				return false;
		} else if (!agrmntName.equals(other.agrmntName))
			return false;
		if (agrmntSysSeq == null) {
			if (other.agrmntSysSeq != null)
				return false;
		} else if (!agrmntSysSeq.equals(other.agrmntSysSeq))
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
		if (coverType == null) {
			if (other.coverType != null)
				return false;
		} else if (!coverType.equals(other.coverType))
			return false;
		if (cpName == null) {
			if (other.cpName != null)
				return false;
		} else if (!cpName.equals(other.cpName))
			return false;
		if (custName == null) {
			if (other.custName != null)
				return false;
		} else if (!custName.equals(other.custName))
			return false;
		if (distAmendRefNo == null) {
			if (other.distAmendRefNo != null)
				return false;
		} else if (!distAmendRefNo.equals(other.distAmendRefNo))
			return false;
		if (distPcnt == null) {
			if (other.distPcnt != null)
				return false;
		} else if (!distPcnt.equals(other.distPcnt))
			return false;
		if (distType == null) {
			if (other.distType != null)
				return false;
		} else if (!distType.equals(other.distType))
			return false;
		if (distTypeNum != other.distTypeNum)
			return false;
		if (isFunded == null) {
			if (other.isFunded != null)
				return false;
		} else if (!isFunded.equals(other.isFunded))
			return false;
		if (prntDlType == null) {
			if (other.prntDlType != null)
				return false;
		} else if (!prntDlType.equals(other.prntDlType))
			return false;
		if (secStatusDescr == null) {
			if (other.secStatusDescr != null)
				return false;
		} else if (!secStatusDescr.equals(other.secStatusDescr))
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
