package com.corrtec.corrrisk.common.statusmodepolicy;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;

@Entity
@Table(schema = "CRLMTMETA", name = "STATUS_MOD_POLICY")
public class StatusModePolicyModel  implements Serializable {
	
	

//	private static final long serialVersionUID = 1L;
	
	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private long sysSeq;
	

	@Column(name = "STATUS_MOD_CODE",nullable = false)
	private long statusModeCode;

	
	@Column(name = "DEAL_STATUS")
	private String dealStatus;

	
	
	public StatusModePolicyModel() {
		
	}
	
	
	public StatusModePolicyModel(long sysSeq,long statusModeCode,String dealstatus) {
		super();
		this.sysSeq = sysSeq;
		this.statusModeCode = statusModeCode;
		this.dealStatus = dealstatus;
	}
	
	
	
	
	


	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getStatusModeCode() {
		return statusModeCode;
	}

	public void setStatusModeCode(long statusModeCode) {
		this.statusModeCode = statusModeCode;
	}

	public String getDealStatus() {
		return dealStatus;
	}

	public void setDealStatus(String dealStatus) {
		this.dealStatus = dealStatus;
	}

	

	

	
	
	
	}
