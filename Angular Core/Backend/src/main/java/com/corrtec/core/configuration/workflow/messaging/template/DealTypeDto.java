package com.corrtec.core.configuration.workflow.messaging.template;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

public class DealTypeDto {
	
	private long sysSeq;
	private String dealTypeName;
	private String dealTypeCode;


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public String getDealTypeCode() {
		return dealTypeCode;
	}


	public void setDealTypeCode(String dealTypeCode) {
		this.dealTypeCode = dealTypeCode;
	}


	public String getDealTypeName() {
		return dealTypeName;
	}


	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}
	
	
}
