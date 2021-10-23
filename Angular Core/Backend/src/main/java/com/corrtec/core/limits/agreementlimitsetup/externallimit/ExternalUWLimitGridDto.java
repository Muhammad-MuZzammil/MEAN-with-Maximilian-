package com.corrtec.core.limits.agreementlimitsetup.externallimit;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

/**
 * @author SMH
 *
 */

@SuppressWarnings("serial")

public class ExternalUWLimitGridDto implements Serializable {
	
	private Long sysSeq;
	private Long agreementSysSeq;
	private String agreementCode;
	private String agreementName;
	
	private Long uwSysSeq;	
	private String cbcode;
	private String cbname;
	
	@Transient
	private BigDecimal uwPcnt;
	private BigDecimal uwAmount;
	private BigDecimal uwAmountCv;
	
	public ExternalUWLimitGridDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	













	public ExternalUWLimitGridDto(Long sysSeq, Long agreementSysSeq, String agreementCode, String agreementName,   Long uwSysSeq, String cbcode,
			String cbname) {
		super();
		this.sysSeq = sysSeq;
		this.agreementSysSeq = agreementSysSeq;
		this.agreementCode = agreementCode;
		this.agreementName = agreementName;
		this.uwSysSeq = uwSysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
	}


	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getAgreementSysSeq() {
		return agreementSysSeq;
	}

	public void setAgreementSysSeq(Long agreementSysSeq) {
		this.agreementSysSeq = agreementSysSeq;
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

	
	public Long getUwSysSeq() {
		return uwSysSeq;
	}

	public void setUwSysSeq(Long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	public String getCbcode() {
		return cbcode;
	}

	public void setCbcode(String cbcode) {
		this.cbcode = cbcode;
	}


	public String getCbname() {
		return cbname;
	}


	public void setCbname(String cbname) {
		this.cbname = cbname;
	}


	public BigDecimal getUwPcnt() {
		return uwPcnt;
	}

	public void setUwPcnt(BigDecimal uwPcnt) {
		this.uwPcnt = uwPcnt;
	}

	public BigDecimal getUwAmount() {
		return uwAmount;
	}

	public void setUwAmount(BigDecimal uwAmount) {
		this.uwAmount = uwAmount;
	}

	public BigDecimal getUwAmountCv() {
		return uwAmountCv;
	}

	public void setUwAmountCv(BigDecimal uwAmountCv) {
		this.uwAmountCv = uwAmountCv;
	}

	



	
	
}
