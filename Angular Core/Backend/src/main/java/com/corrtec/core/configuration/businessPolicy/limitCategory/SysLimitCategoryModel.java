package com.corrtec.core.configuration.businessPolicy.limitCategory;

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
import com.corrtec.core.setup.region.RegionModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name="LMT_CATG", schema="CRLMTMETA") 
public class SysLimitCategoryModel extends BaseModel implements Serializable {
		
		
	public SysLimitCategoryModel(long sysSeq, @NotNull String lmtCategoryCode, @NotNull String lmtCategoryName,
			@NotNull Long systemSysSeq, Byte isAutoCreationAllowed, SysSystemModel systemModel) {
		super();
		this.sysSeq = sysSeq;
		this.lmtCategoryCode = lmtCategoryCode;
		this.lmtCategoryName = lmtCategoryName;
		this.systemSysSeq = systemSysSeq;
		this.isAutoCreationAllowed = isAutoCreationAllowed;
		this.systemModel = systemModel;
	}

	public SysLimitCategoryModel(SysLimitCategoryModel obj) {
		this(obj.getSysSeq(), obj.getLmtCategoryCode(), obj.getLmtCategoryName(),
				obj.getSystemSysSeq(), obj.isAutoCreationAllowed, obj.getSystemModel());
	}
	
	public SysLimitCategoryModel() {
		
	}
	
	private static final long serialVersionUID = 1L;
			
			@Id
			//@GeneratedValue(strategy=GenerationType.AUTO)
			@Column(name="LMT_CATG_SYS_SEQ")
			private long sysSeq;
			
			@NotNull
			@Column(name="LMT_CATG_CODE")
			private String lmtCategoryCode;
			
			@NotNull
			@Column(name="LMT_CATG_NAME")
			private String lmtCategoryName;
			
			//FK
			@NotNull
			@Column(name="SYSTEM_SEQ_NO")
			private Long systemSysSeq;
			
		
			@Column(name="IS_AUTO_CREATE_ALLOW")
			private Byte isAutoCreationAllowed;

			
			
			@ManyToOne(optional=true)
			@JoinColumn(name="SYSTEM_SEQ_NO", referencedColumnName="SYSTEM_SEQ_NO", insertable=false, updatable=false)
			private SysSystemModel systemModel;


			public long getSysSeq() {
				return sysSeq;
			}

			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}

			public SysSystemModel getSystemModel() {
				return systemModel;
			}

			
			public Byte getIsAutoCreationAllowed() {
				return isAutoCreationAllowed;
			}

			public void setIsAutoCreationAllowed(Byte isAutoCreationAllowed) {
				this.isAutoCreationAllowed = isAutoCreationAllowed;
			}

			public void setSystemModel(SysSystemModel systemModel) {
				this.systemModel = systemModel;
			}

			public String getLmtCategoryCode() {
				return lmtCategoryCode;
			}

			public void setLmtCategoryCode(String lmtCategoryCode) {
				this.lmtCategoryCode = lmtCategoryCode;
			}

			public String getLmtCategoryName() {
				return lmtCategoryName;
			}

			public void setLmtCategoryName(String lmtCategoryName) {
				this.lmtCategoryName = lmtCategoryName;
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
			
			



}
