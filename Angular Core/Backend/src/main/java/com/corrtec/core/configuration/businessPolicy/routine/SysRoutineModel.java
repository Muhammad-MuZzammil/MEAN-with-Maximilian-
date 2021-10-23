package com.corrtec.core.configuration.businessPolicy.routine;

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
@Table(name="ROUTINES", schema="CRLMTMETA") 
public class SysRoutineModel extends BaseModel implements Serializable {
		
	
	
	private static final long serialVersionUID = 1L;
			
			@Id
			//@GeneratedValue(strategy=GenerationType.AUTO)
			@Column(name="SYS_SEQ")
			private long sysSeq;

			@NotNull
			@Column(name="ROUTINE_CODE")
			private String routineCode;

			
			@NotNull
			@Column(name="ROUTINE_DESCR")
			private String routineDescr;
			
			@NotNull
			@Column(name="ROUTINE_CAT")
			private String routineCategory;
			

			public SysRoutineModel() {
				
			}


			public long getSysSeq() {
				return sysSeq;
			}


			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}


			public String getRoutineCode() {
				return routineCode;
			}


			public void setRoutineCode(String routineCode) {
				this.routineCode = routineCode;
			}


			public String getRoutineDescr() {
				return routineDescr;
			}


			public void setRoutineDescr(String routineDescr) {
				this.routineDescr = routineDescr;
			}


			@Override
			public int hashCode() {
				final int prime = 31;
				int result = super.hashCode();
				result = prime * result + ((routineCategory == null) ? 0 : routineCategory.hashCode());
				result = prime * result + ((routineCode == null) ? 0 : routineCode.hashCode());
				result = prime * result + ((routineDescr == null) ? 0 : routineDescr.hashCode());
				result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
				return result;
			}


			@Override
			public boolean equals(Object obj) {
				if (this == obj)
					return true;
				if (!super.equals(obj))
					return false;
				if (getClass() != obj.getClass())
					return false;
				SysRoutineModel other = (SysRoutineModel) obj;
				if (routineCategory == null) {
					if (other.routineCategory != null)
						return false;
				} else if (!routineCategory.equals(other.routineCategory))
					return false;
				if (routineCode == null) {
					if (other.routineCode != null)
						return false;
				} else if (!routineCode.equals(other.routineCode))
					return false;
				if (routineDescr == null) {
					if (other.routineDescr != null)
						return false;
				} else if (!routineDescr.equals(other.routineDescr))
					return false;
				if (sysSeq != other.sysSeq)
					return false;
				return true;
			}


			public String getRoutineCategory() {
				return routineCategory;
			}


			public void setRoutineCategory(String routineCategory) {
				this.routineCategory = routineCategory;
			}
			
			
}
