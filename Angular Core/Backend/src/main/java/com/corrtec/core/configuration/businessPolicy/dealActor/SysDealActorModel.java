package com.corrtec.core.configuration.businessPolicy.dealActor;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "DL_ACTR", schema = "CRLMTMETA")
public class SysDealActorModel extends BaseModel implements Serializable {

	public SysDealActorModel(long sysSeq, @NotNull long dealTypeSysSeq, SysDealtypeModel dealTypeModel,
			@NotNull long actorTypeSysSeq, SysActortypeModel actorTypeModel, @NotNull byte isMandatory,
			@NotNull byte isBlockLimit, Long dealActorRule, String dealActorRuleDESC) {
		super();
		this.sysSeq = sysSeq;
		this.dealTypeSysSeq = dealTypeSysSeq;
		this.dealTypeModel = new SysDealtypeModel(dealTypeModel);
		this.actorTypeSysSeq = actorTypeSysSeq;
		this.actorTypeModel = new SysActortypeModel(actorTypeModel);
		this.isMandatory = isMandatory;
		this.isBlockLimit = isBlockLimit;
		this.dealActorRule = dealActorRule;
		this.dealActorRuleDESC = dealActorRuleDESC;
	}

	public SysDealActorModel(SysDealActorModel obj) {
		this(obj.getSysSeq(), obj.getDealTypeSysSeq(), 
				obj.getDealTypeModel(), obj.getActorTypeSysSeq(), obj.getActorTypeModel(), 
				obj.isMandatory, obj.isBlockLimit, obj.getDealActorRule(), obj.getDealActorRuleDESC());
	}
	
	public SysDealActorModel() {
		
	}

	private static final long serialVersionUID = 1L;

	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private long sysSeq;

	// FK
	@NotNull
	@Column(name = "DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;

	@ManyToOne(optional = true)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel dealTypeModel;

	@NotNull
	@Column(name = "ACTR_TYPE_SYS_SEQ")
	private long actorTypeSysSeq;

	@ManyToOne(optional = true)
	@JoinColumn(name = "ACTR_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysActortypeModel actorTypeModel;

	// FK
	@NotNull
	@Column(name = "IS_MAND")
	private byte isMandatory;

	@NotNull
	@Column(name = "IS_BLK_LMT")
	private byte isBlockLimit;

	// @NotNull
	@Column(name = "DL_ACTR_RULE_SYS_SEQ")
	private Long dealActorRule;

	@Column(name = "DL_ACTR_RULE_DESC")
	private String dealActorRuleDESC;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public byte getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(byte isMandatory) {
		this.isMandatory = isMandatory;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SysDealtypeModel getDealTypeModel() {
		return dealTypeModel;
	}

	public void setDealTypeModel(SysDealtypeModel dealTypeModel) {
		this.dealTypeModel = dealTypeModel;
	}

	public SysActortypeModel getActorTypeModel() {
		return actorTypeModel;
	}

	public void setActorTypeModel(SysActortypeModel actorTypeModel) {
		this.actorTypeModel = actorTypeModel;
	}

	public Long getDealActorRule() {
		return dealActorRule;
	}

	public void setDealActorRule(Long dealActorRule) {
		this.dealActorRule = dealActorRule;
	}

	public String getDealActorRuleDESC() {
		return dealActorRuleDESC;
	}

	public void setDealActorRuleDESC(String dealActorRuleDESC) {
		this.dealActorRuleDESC = dealActorRuleDESC;
	}

}
