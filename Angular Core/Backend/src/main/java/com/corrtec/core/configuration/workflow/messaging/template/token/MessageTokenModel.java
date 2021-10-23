package com.corrtec.core.configuration.workflow.messaging.template.token;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

@Entity
@Table(schema = "crlmtmeta", name = "SYS_DL_ACTION_MSG_TOKN")
public class MessageTokenModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TOKN_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "TOKN_CODE", length = 16, nullable = false)
	private String tokenCode;

	@Column(name = "TOKN_DESC", length = 50, nullable = true)
	private String tokenDescr;

	@Column(name = "DL_TYPE_SYS_SEQ", nullable = false)
	private Integer dealTypeSysSeq;

	@Column(name = "FLD_SYS_SEQ", nullable = false)
	private Integer fieldSysSeq;

	@Version
	@Column(name = "VERSION_NO", nullable = false)
	private int versionNo;

	@Column(name = "STATUS", nullable = false)
	private int status;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getTokenCode() {
		return tokenCode;
	}

	public void setTokenCode(String tokenCode) {
		this.tokenCode = tokenCode;
	}

	public String getTokenDescr() {
		return tokenDescr;
	}

	public void setTokenDescr(String tokenDescr) {
		this.tokenDescr = tokenDescr;
	}

	public Integer getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(Integer dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public Integer getFieldSysSeq() {
		return fieldSysSeq;
	}

	public void setFieldSysSeq(Integer fieldSysSeq) {
		this.fieldSysSeq = fieldSysSeq;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
