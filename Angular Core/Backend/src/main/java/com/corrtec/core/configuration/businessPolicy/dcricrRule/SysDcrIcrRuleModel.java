package com.corrtec.core.configuration.businessPolicy.dcricrRule;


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


import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;


@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name="DCR_ICR_RULE", schema="CRLMTMETA") 
public class SysDcrIcrRuleModel  extends BaseModel implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
			@Id
			//@GeneratedValue(strategy=GenerationType.AUTO)
			@Column(name="SYS_SEQ")
			private long sysSeq;
			
			//FK
			@NotNull
			@Column(name="RULE_TYPE")
			private long ruleType;
			
			
			@Column(name="DCR")
			private long DCR;
			
			//FK
			
			@Column(name="ICR")
			private long ICR;
						
			
			@Column(name="ICR2")
			private long ICR2;
			
		
			
			@NotNull
			@Column(name="SYSTEM_SEQ_NO")
			private Long systemSysSeq;
			
			
			//JOIN With SYSTEM
			@ManyToOne(optional=true)
			@JoinColumn(name="SYSTEM_SEQ_NO", referencedColumnName="SYSTEM_SEQ_NO", insertable=false, updatable=false)
			private SysSystemModel systemModel;


			@Column(name="CORPDCR")
			private long CORPDCR;
			
			//FK
			
			@Column(name="CORPICR")
			private long CORPICR;
						
			
			@Column(name="CORPICR2")
			private long CORPICR2;


			public long getSysSeq() {
				return sysSeq;
			}


			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}


			public long getRuleType() {
				return ruleType;
			}


			public void setRuleType(long ruleType) {
				this.ruleType = ruleType;
			}


			public long getDCR() {
				return DCR;
			}


			public void setDCR(long dCR) {
				DCR = dCR;
			}


			public long getICR() {
				return ICR;
			}


			public void setICR(long iCR) {
				ICR = iCR;
			}


			public long getICR2() {
				return ICR2;
			}


			public void setICR2(long iCR2) {
				ICR2 = iCR2;
			}


			public Long getSystemSysSeq() {
				return systemSysSeq;
			}


			public void setSystemSysSeq(Long systemSysSeq) {
				this.systemSysSeq = systemSysSeq;
			}


			public SysSystemModel getSystemModel() {
				return systemModel;
			}


			public void setSystemModel(SysSystemModel systemModel) {
				this.systemModel = systemModel;
			}


			public long getCORPDCR() {
				return CORPDCR;
			}


			public void setCORPDCR(long cORPDCR) {
				CORPDCR = cORPDCR;
			}


			public long getCORPICR() {
				return CORPICR;
			}


			public void setCORPICR(long cORPICR) {
				CORPICR = cORPICR;
			}


			public long getCORPICR2() {
				return CORPICR2;
			}


			public void setCORPICR2(long cORPICR2) {
				CORPICR2 = cORPICR2;
			}


			public static long getSerialversionuid() {
				return serialVersionUID;
			}


			

			
			

}
			