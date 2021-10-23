package com.corrtec.core.configuration.businessPolicy.dealtype;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.cache.annotation.Cacheable;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "DL_TYPE", schema = "CRLMTMETA")
public class SysDealtypeModel extends BaseModel implements Serializable {

	public SysDealtypeModel(long sysSeq, @NotNull String dealTypeCode, @NotNull String dealTypeName,
			SysSystemModel systemModel, @NotNull Long systemSysSeq) {
		super();
		this.sysSeq = sysSeq;
		this.dealTypeCode = dealTypeCode;
		this.dealTypeName = dealTypeName;
		this.systemModel = systemModel;
		this.systemSysSeq = systemSysSeq;
	}

	public SysDealtypeModel(SysDealtypeModel obj) {
		this(obj.getSysSeq(), obj.getDealTypeCode(), obj.getDealTypeName(), obj.getSystemModel(),
				obj.getSystemSysSeq());
	}

	public SysDealtypeModel() {
		
	}
	private static final long serialVersionUID = 1L;

	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private long sysSeq;

	@NotNull
	@Column(name = "DL_TYPE_CODE")
	private String dealTypeCode;

	@NotNull
	@Column(name = "DL_TYPE_NAME")
	private String dealTypeName;

	// JOIN With SYSTEM
	@ManyToOne(optional = true)
	@JoinColumn(name = "SYSTEM_SEQ_NO", referencedColumnName = "SYSTEM_SEQ_NO", insertable = false, updatable = false)
	private SysSystemModel systemModel;

	@NotNull
	@Column(name = "SYSTEM_SEQ_NO")
	private Long systemSysSeq;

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

	public Long getSystemSysSeq() {
		return systemSysSeq;
	}

	public void setSystemSysSeq(Long systemSysSeq) {
		this.systemSysSeq = systemSysSeq;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SysSystemModel getSystemModel() {
		return systemModel;
	}

	public void setSystemModel(SysSystemModel systemModel) {
		this.systemModel = systemModel;
	}

}
