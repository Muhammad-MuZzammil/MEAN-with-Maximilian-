package com.corrtec.core.configuration.businessPolicy.limittypeDisplay;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;


@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name="LMT_TYPE_DISPLAY", schema="CRLMTMETA")
public class LimittypeDisplayModel  extends BaseModel implements Serializable {
	
	
 	
private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="LMT_TYPE_DISPLAY_SYS_SEQ")
	private long sysSeq;

	
	@Column(name="LMT_TYPE_SYS_SEQ")
	private Long lmttypeSysSeq;


	
	@Column(name="LMT_CATG_SYS_SEQ")
	private Long lmtCatgSysSeq;
	
	@Column(name="INDENT_LEVEL")
	private Integer indentLevel;
	
	@Column(name="SORT_ORDER")
	private Integer sortOrder;
	
	@Column(name="DISPLAY_NAME")
	private String displayName;
	
	
	@Column(name="GROUP_NAME")
	private String groupName;

	@Column(name="SORT_GRP_INDEX")
	private Integer sortOrderIndex;

	

	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getLmttypeSysSeq() {
		return lmttypeSysSeq;
	}


	public void setLmttypeSysSeq(Long lmttypeSysSeq) {
		this.lmttypeSysSeq = lmttypeSysSeq;
	}


	public Long getLmtCatgSysSeq() {
		return lmtCatgSysSeq;
	}


	public void setLmtCatgSysSeq(Long lmtCatgSysSeq) {
		this.lmtCatgSysSeq = lmtCatgSysSeq;
	}


	public Integer getIndentLevel() {
		return indentLevel;
	}


	public void setIndentLevel(Integer indentLevel) {
		this.indentLevel = indentLevel;
	}


	public Integer getSortOrder() {
		return sortOrder;
	}


	public void setSortOrder(Integer sortOrder) {
		this.sortOrder = sortOrder;
	}


	public String getDisplayName() {
		return displayName;
	}


	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}


	public String getGroupName() {
		return groupName;
	}


	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	public Integer getSortOrderIndex() {
		return sortOrderIndex;
	}


	public void setSortOrderIndex(Integer sortOrderIndex) {
		this.sortOrderIndex = sortOrderIndex;
	}
	
	
	
	
	
	
		
}
		