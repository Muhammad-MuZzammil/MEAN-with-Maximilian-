package com.corrtec.core.configuration.businessPolicy.actortype;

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
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryModel;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;
import com.corrtec.core.setup.country.CountryModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "ACTR_TYPE", schema = "CRLMTMETA")
public class SysActortypeModel extends BaseModel implements Serializable {

	public SysActortypeModel(long sysSeq, @NotNull String actorCode, @NotNull String actorName,
			SysSystemModel systemModel, Long systemSysSeq, SysLimitCategoryModel lmtCategoryModel,
			Long lmtCategorySysSeq, Integer sortOrder) {
		super();
		this.sysSeq = sysSeq;
		this.actorCode = actorCode;
		this.actorName = actorName;
		this.systemModel = systemModel;
		this.systemSysSeq = systemSysSeq;
		this.lmtCategoryModel = new SysLimitCategoryModel(lmtCategoryModel);
		this.lmtCategorySysSeq = lmtCategorySysSeq;
		this.sortOrder = sortOrder;
	}

	public SysActortypeModel(SysActortypeModel obj) {
		this(obj.getSysSeq(), obj.getActorCode(), obj.getActorName(), obj.getSystemModel(), obj.getSystemSysSeq(),
				obj.getLmtCategoryModel(), obj.getLmtCategorySysSeq(), obj.getSortOrder());
	}

	public SysActortypeModel() {
		
	}
	private static final long serialVersionUID = 1L;

	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private long sysSeq;

	@NotNull
	@Column(name = "ACTR_CODE")
	private String actorCode;

	@NotNull
	@Column(name = "ACTR_NAME")
	private String actorName;

	// JOIN With SYSTEM
	@ManyToOne(optional = true)
	@JoinColumn(name = "SYSTEM_SEQ_NO", referencedColumnName = "SYSTEM_SEQ_NO", insertable = false, updatable = false)
	private SysSystemModel systemModel;

	@Column(name = "SYSTEM_SEQ_NO")
	private Long systemSysSeq;

	// JOIN With Limit Category
	@ManyToOne(optional = true)
	@JoinColumn(name = "LMT_CATG_SEQ_NO", referencedColumnName = "LMT_CATG_SYS_SEQ", insertable = false, updatable = false)
	private SysLimitCategoryModel lmtCategoryModel;

	@Column(name = "LMT_CATG_SEQ_NO")
	private Long lmtCategorySysSeq;

	@Column(name = "SORT_ORDER")
	private Integer sortOrder;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getActorCode() {
		return actorCode;
	}

	public void setActorCode(String actorCode) {
		this.actorCode = actorCode;
	}

	public String getActorName() {
		return actorName;
	}

	public void setActorName(String actorName) {
		this.actorName = actorName;
	}

	public SysSystemModel getSystemModel() {
		return systemModel;
	}

	public void setSystemModel(SysSystemModel systemModel) {
		this.systemModel = systemModel;
	}

	public SysLimitCategoryModel getLmtCategoryModel() {
		return lmtCategoryModel;
	}

	public void setLmtCategoryModel(SysLimitCategoryModel lmtCategoryModel) {
		this.lmtCategoryModel = lmtCategoryModel;
	}

	public Long getSystemSysSeq() {
		return systemSysSeq;
	}

	public void setSystemSysSeq(Long systemSysSeq) {
		this.systemSysSeq = systemSysSeq;
	}

	public Long getLmtCategorySysSeq() {
		return lmtCategorySysSeq;
	}

	public void setLmtCategorySysSeq(Long lmtCategorySysSeq) {
		this.lmtCategorySysSeq = lmtCategorySysSeq;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getSortOrder() {
		return sortOrder;
	}

	public void setSortOrder(Integer sortOrder) {
		this.sortOrder = sortOrder;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((actorCode == null) ? 0 : actorCode.hashCode());
		result = prime * result + ((actorName == null) ? 0 : actorName.hashCode());
		result = prime * result + ((lmtCategoryModel == null) ? 0 : lmtCategoryModel.hashCode());
		result = prime * result + ((lmtCategorySysSeq == null) ? 0 : lmtCategorySysSeq.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((systemModel == null) ? 0 : systemModel.hashCode());
		result = prime * result + ((systemSysSeq == null) ? 0 : systemSysSeq.hashCode());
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
		SysActortypeModel other = (SysActortypeModel) obj;
		if (actorCode == null) {
			if (other.actorCode != null)
				return false;
		} else if (!actorCode.equals(other.actorCode))
			return false;
		if (actorName == null) {
			if (other.actorName != null)
				return false;
		} else if (!actorName.equals(other.actorName))
			return false;
		if (lmtCategoryModel == null) {
			if (other.lmtCategoryModel != null)
				return false;
		} else if (!lmtCategoryModel.equals(other.lmtCategoryModel))
			return false;
		if (lmtCategorySysSeq == null) {
			if (other.lmtCategorySysSeq != null)
				return false;
		} else if (!lmtCategorySysSeq.equals(other.lmtCategorySysSeq))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (systemModel == null) {
			if (other.systemModel != null)
				return false;
		} else if (!systemModel.equals(other.systemModel))
			return false;
		if (systemSysSeq == null) {
			if (other.systemSysSeq != null)
				return false;
		} else if (!systemSysSeq.equals(other.systemSysSeq))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "SysActortypeModel [sysSeq=" + sysSeq + ", actorCode=" + actorCode + ", actorName=" + actorName
				+ ", systemModel=" + systemModel + ", systemSysSeq=" + systemSysSeq + ", lmtCategoryModel="
				+ lmtCategoryModel + ", lmtCategorySysSeq=" + lmtCategorySysSeq + "]";
	}

}
