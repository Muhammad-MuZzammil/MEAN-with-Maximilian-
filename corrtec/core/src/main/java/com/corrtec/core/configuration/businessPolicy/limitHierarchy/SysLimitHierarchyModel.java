package com.corrtec.core.configuration.businessPolicy.limitHierarchy;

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
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name="LMT_HRCHY", schema="CRLMTMETA") 
public class SysLimitHierarchyModel extends BaseModel implements Serializable {
		
	private static final long serialVersionUID = 1L;
			
			@Id
			//@GeneratedValue(strategy=GenerationType.AUTO)
			@Column(name="LMT_HRCHY_SYS_SEQ")
			private long sysSeq;
			
			@NotNull
			@Column(name="LMT_TYPE_SYS_SEQ")
			private long lmtTypeSysSeq;
			
			@NotNull
			@Column(name="LMT_ENTY_SYS_SEQ")
			private long lmtEntitySysSeq;
			
			@NotNull
			@Column(name="LMT_HRCHY_ORDER")
			private long lmtHrchyOrder;

			public long getLmtHrchyOrder() {
				return lmtHrchyOrder;
			}

			public void setLmtHrchyOrder(long lmtHrchyOrder) {
				this.lmtHrchyOrder = lmtHrchyOrder;
			}

			public long getSysSeq() {
				return sysSeq;
			}
			
			
			@ManyToOne(optional= true)
			@JoinColumn(name="LMT_TYPE_SYS_SEQ",referencedColumnName="LMT_TYPE_SYS_SEQ", insertable=false, updatable=false)
			private SysLimittypeModel sysLimitTypeModel;
			
			
			@ManyToOne(optional=true)
			@JoinColumn(name="LMT_ENTY_SYS_SEQ", referencedColumnName="LMT_ENTY_SYS_SEQ", insertable=false, updatable=false)
			private SysLimitEntityModel sysLimitEntityModel;

			

			public SysLimittypeModel getSysLimitTypeModel() {
				return sysLimitTypeModel;
			}

			public void setSysLimitTypeModel(SysLimittypeModel sysLimitTypeModel) {
				this.sysLimitTypeModel = sysLimitTypeModel;
			}

			public SysLimitEntityModel getSysLimitEntityModel() {
				return sysLimitEntityModel;
			}

			public void setSysLimitEntityModel(SysLimitEntityModel sysLimitEntityModel) {
				this.sysLimitEntityModel = sysLimitEntityModel;
			}

			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}

			public long getLmtTypeSysSeq() {
				return lmtTypeSysSeq;
			}

			public void setLmtTypeSysSeq(long lmtTypeSysSeq) {
				this.lmtTypeSysSeq = lmtTypeSysSeq;
			}

			public long getLmtEntitySysSeq() {
				return lmtEntitySysSeq;
			}

			public void setLmtEntitySysSeq(long lmtEntitySysSeq) {
				this.lmtEntitySysSeq = lmtEntitySysSeq;
			}


			public static long getSerialversionuid() {
				return serialVersionUID;
			}

						


}
