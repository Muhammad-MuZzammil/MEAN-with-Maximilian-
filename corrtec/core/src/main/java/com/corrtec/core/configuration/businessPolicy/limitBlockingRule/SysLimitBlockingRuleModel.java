package com.corrtec.core.configuration.businessPolicy.limitBlockingRule;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;


@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "LMT_BLK_RULE", schema = "CRLMTMETA")
public class SysLimitBlockingRuleModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "LMT_BLK_RULE_SYS_SEQ")
	private long sysSeq;
	
	
	
	@Column(name = "LMT_TYPE_SYS_SEQ")
	private long lmtTypeSysSeq;

	
	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	
	@Column(name = "RULE_SYS_SEQ")
	private Long ruleSysSeq;

	
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "LMT_TYPE_SYS_SEQ",referencedColumnName = "LMT_TYPE_SYS_SEQ", insertable = false, updatable = false)
	private SysLimittypeModel sysLimittypeMode;

	
	@ManyToOne(optional = false)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel sysActortypeModel;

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


	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}


	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}


	public Long getRuleSysSeq() {
		return ruleSysSeq;
	}


	public void setRuleSysSeq(Long routineSysSeq) {
		this.ruleSysSeq = routineSysSeq;

	}


	public SysLimittypeModel getSysLimittypeMode() {
		return sysLimittypeMode;
	}


	public void setSysLimittypeMode(SysLimittypeModel sysLimittypeMode) {
		this.sysLimittypeMode = sysLimittypeMode;
	}


	public SysActortypeModel getSysActortypeModel() {
		return sysActortypeModel;
	}


	public void setSysActortypeModel(SysActortypeModel sysActortypeModel) {
		this.sysActortypeModel = sysActortypeModel;
	}


	

}
