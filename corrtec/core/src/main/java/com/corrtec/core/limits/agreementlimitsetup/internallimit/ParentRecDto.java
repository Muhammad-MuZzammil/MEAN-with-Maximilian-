package com.corrtec.core.limits.agreementlimitsetup.internallimit;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;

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

public class ParentRecDto implements Serializable {
	
	private Long sysSeq;

	
	
	public ParentRecDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public ParentRecDto(Long sysSeq) {
		super();
		this.sysSeq = sysSeq;
		
	}



	public Long getSysSeq() {
		return sysSeq;
	}



	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}



	

	
	
	
}
