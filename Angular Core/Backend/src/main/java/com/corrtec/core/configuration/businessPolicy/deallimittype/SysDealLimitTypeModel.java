package com.corrtec.core.configuration.businessPolicy.deallimittype;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "DL_LMT_TYPE", schema = "CRLMTMETA")
public class SysDealLimitTypeModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "DL_LMT_TYPE_SYS_SEQ")
	private long sysSeq;
	
	
	
	@Column(name = "LMT_TYPE_SYS_SEQ")
	private long lmtTypeSysSeq;

	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	
	@Column(name = "DL_LMT_TYPE_RULE_SYS_SEQ")
	private Long dealTypeRuleSysSeq;
	
	
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "LMT_TYPE_SYS_SEQ",referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
	private SysLimittypeModel sysLimittypeMode;
	
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel sysDealtypeModel;


	public long getSysSeq() {
		return sysSeq;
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


	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}


	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}




	public Long getDealTypeRuleSysSeq() {
		return dealTypeRuleSysSeq;
	}


	public void setDealTypeRuleSysSeq(Long dealTypeRuleSysSeq) {
		this.dealTypeRuleSysSeq = dealTypeRuleSysSeq;
	}


	public SysLimittypeModel getSysLimittypeMode() {
		return sysLimittypeMode;
	}


	public void setSysLimittypeMode(SysLimittypeModel sysLimittypeMode) {
		this.sysLimittypeMode = sysLimittypeMode;
	}


	public SysDealtypeModel getSysDealtypeModel() {
		return sysDealtypeModel;
	}


	public void setSysDealtypeModel(SysDealtypeModel sysDealtypeModel) {
		this.sysDealtypeModel = sysDealtypeModel;
	}

	
	
	
	

	

}
