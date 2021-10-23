/**
 * 
 */
package com.corrtec.corrrisk.distribution;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@SuppressWarnings("serial")
public class DistributionLookupDto implements Serializable {

	private long sysSeq;

	private String distRefNo;
	private Long trxSysSeq;
	private Long trxPbSysSeq;
	private String prntDlType;
	
	private Long cpSysSeq;
	private String cpCode;
	private String cpName;

	private String dcrCode;
	
	private String ccyCode;

	private String statusDescr;	

	private BigDecimal amount;

	public DistributionLookupDto(long sysSeq, String distRefNo, Long trxSysSeq, Long trxPbSysSeq, String prntDlType,
			Long cpSysSeq, String cpCode, String cpName, String dcrCode, String ccyCode, String statusDescr,
			BigDecimal amount) {
		super();
		this.sysSeq = sysSeq;
		this.distRefNo = distRefNo;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.prntDlType = prntDlType;
		this.cpSysSeq = cpSysSeq;
		this.cpCode = cpCode;
		this.cpName = cpName;
		this.dcrCode = dcrCode;
		this.ccyCode = ccyCode;
		this.statusDescr = statusDescr;
		this.amount = amount;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getDistRefNo() {
		return distRefNo;
	}

	public void setDistRefNo(String distRefNo) {
		this.distRefNo = distRefNo;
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

	public String getPrntDlType() {
		return prntDlType;
	}

	public void setPrntDlType(String prntDlType) {
		this.prntDlType = prntDlType;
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

	public String getDcrCode() {
		return dcrCode;
	}

	public void setDcrCode(String dcrCode) {
		this.dcrCode = dcrCode;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((amount == null) ? 0 : amount.hashCode());
		result = prime * result + ((ccyCode == null) ? 0 : ccyCode.hashCode());
		result = prime * result + ((cpCode == null) ? 0 : cpCode.hashCode());
		result = prime * result + ((cpName == null) ? 0 : cpName.hashCode());
		result = prime * result + ((cpSysSeq == null) ? 0 : cpSysSeq.hashCode());
		result = prime * result + ((dcrCode == null) ? 0 : dcrCode.hashCode());
		result = prime * result + ((distRefNo == null) ? 0 : distRefNo.hashCode());
		result = prime * result + ((prntDlType == null) ? 0 : prntDlType.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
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
		DistributionLookupDto other = (DistributionLookupDto) obj;
		if (amount == null) {
			if (other.amount != null)
				return false;
		} else if (!amount.equals(other.amount))
			return false;
		if (ccyCode == null) {
			if (other.ccyCode != null)
				return false;
		} else if (!ccyCode.equals(other.ccyCode))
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
		if (dcrCode == null) {
			if (other.dcrCode != null)
				return false;
		} else if (!dcrCode.equals(other.dcrCode))
			return false;
		if (distRefNo == null) {
			if (other.distRefNo != null)
				return false;
		} else if (!distRefNo.equals(other.distRefNo))
			return false;
		if (prntDlType == null) {
			if (other.prntDlType != null)
				return false;
		} else if (!prntDlType.equals(other.prntDlType))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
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
