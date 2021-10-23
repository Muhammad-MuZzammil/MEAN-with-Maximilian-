package com.corrtec.core.configuration.businessPolicy.system;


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

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name="SYSTEMS", schema="CRLMTMETA") 
public class SysSystemModel  extends BaseModel implements Serializable {
		
		
		
	private static final long serialVersionUID = 1L;
	
	@Id
	//@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="SYSTEM_SEQ_NO")
	private long sysSeq;
	
	@NotNull
	@Column(name="SYSTEM_CODE")
	private String systemCode;
	
	
	@NotNull
	@Column(name="SYSTEM_NAME")
	private String systemName;

	public SysSystemModel() {
		
	}


	public SysSystemModel(long sysSeq, @NotNull String systemCode, @NotNull String systemName) {
		super();
		this.sysSeq = sysSeq;
		this.systemCode = systemCode;
		this.systemName = systemName;
	}


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public String getSystemCode() {
		return systemCode;
	}


	public void setSystemCode(String systemCode) {
		this.systemCode = systemCode;
	}


	public String getSystemName() {
		return systemName;
	}


	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}
			
}
			