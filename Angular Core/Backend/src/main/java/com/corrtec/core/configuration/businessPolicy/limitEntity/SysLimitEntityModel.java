package com.corrtec.core.configuration.businessPolicy.limitEntity;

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
@Table(name="LMT_ENTY", schema="CRLMTMETA") 
public class SysLimitEntityModel extends BaseModel implements Serializable {
		
	
	
	private static final long serialVersionUID = 1L;
			
			@Id
			//@GeneratedValue(strategy=GenerationType.AUTO)
			@Column(name="LMT_ENTY_SYS_SEQ")
			private long sysSeq;
			
			@NotNull
			@Column(name="LMT_ENTY_CODE")
			private String lmtEntityCode;
			
			@NotNull
			@Column(name="LMT_ENTY_DESCR")
			private String lmtEntityName;
			
			//FK
			@NotNull
			@Column(name="LMT_ENTY_LOOKUP_ID")
			private String lmtEntityLookupId;

			public long getSysSeq() {
				return sysSeq;
			}

			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}

			public String getLmtEntityCode() {
				return lmtEntityCode;
			}

			public void setLmtEntityCode(String lmtEntityCode) {
				this.lmtEntityCode = lmtEntityCode;
			}

			public String getLmtEntityName() {
				return lmtEntityName;
			}

			public void setLmtEntityName(String lmtEntityName) {
				this.lmtEntityName = lmtEntityName;
			}

			public String getLmtEntityLookupId() {
				return lmtEntityLookupId;
			}

			public void setLmtEntityLookupId(String lmtEntityLookupId) {
				this.lmtEntityLookupId = lmtEntityLookupId;
			}

			public static long getSerialversionuid() {
				return serialVersionUID;
			}

			


}
