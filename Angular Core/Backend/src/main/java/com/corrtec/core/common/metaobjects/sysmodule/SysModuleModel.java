package com.corrtec.core.common.metaobjects.sysmodule;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Table(name = "SYSMOD", schema = "crsetupadmin")
@Entity
public class SysModuleModel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="MOD_SYS_SEQ")
	@JsonIgnore
	private long sysSeq;

	@Column(name="MOD_NAME", length = 100)
	private String ModuleName;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getModuleName() {
		return ModuleName;
	}

	public void setModuleName(String moduleName) {
		ModuleName = moduleName;
	}

	@Override
	public String toString() {
		return "SysModuleModel [sysSeq=" + sysSeq + ", ModuleName=" + ModuleName + "]";
	}
	
	
	
	
}
