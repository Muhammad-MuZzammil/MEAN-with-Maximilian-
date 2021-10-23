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

public class AgreementLimitLookupDto implements Serializable {
	private Long sysSeq;
	private String agreementCode;
	private String agreementName;
	private long status;
	private String statusDescr;

	public AgreementLimitLookupDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AgreementLimitLookupDto(Long sysSeq, String agreementCode, String agreementName, long status,
			String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.agreementCode = agreementCode;
		this.agreementName = agreementName;
		this.status = status;
		this.statusDescr = statusDescr;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((agreementCode == null) ? 0 : agreementCode.hashCode());
		result = prime * result + ((agreementName == null) ? 0 : agreementName.hashCode());
		result = prime * result + (int) (status ^ (status >>> 32));
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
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
		AgreementLimitLookupDto other = (AgreementLimitLookupDto) obj;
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
		if (status != other.status)
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq == null) {
			if (other.sysSeq != null)
				return false;
		} else if (!sysSeq.equals(other.sysSeq))
			return false;
		return true;
	}



	
}
