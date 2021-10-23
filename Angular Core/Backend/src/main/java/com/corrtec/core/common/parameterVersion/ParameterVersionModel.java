package com.corrtec.core.common.parameterVersion;

import java.io.Serializable;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

@DynamicUpdate
@Entity
@Table(name = "PARAMETERVERSION", schema = "crsetupadmin")
public class ParameterVersionModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "SYSSEQ")
	private Long sysSeq;

	@Column(name = "SYSPARAMETERVERSION")
	public int sysParameterVersion;

	@Column(name = "LIMITPOLICYVERSION")
	public int limitPolicyVersion;

	@Column(name = "WF_DEALACTION")
	public int wfDealAction;

	@Column(name = "WF_DEALACTION_DETAIL")
	public int wfDealActionDetail;

	@Column(name = "LMT_ENTITY_VERSION")
	public int limitEntityVersion;

	@Column(name = "LMT_HIERARCHY_VERSION")
	public int limitHierarchyVersion;

	@Column(name = "LMT_TYPE_VERSION")
	public int limitTypeVersion;

	@Column(name = "LMT_TYPE_DISPLAY_VERSION")
	public int limitTypeDisplayVersion;

	@Column(name = "LMT_CATEGORY_VERSION")
	public int limitCategoryVersion;

	@Column(name = "LMT_BLOCKING_RULE_VERSION")
	public int limitBlockingRuleVersion;

	@Column(name = "SYS_DL_TYPE_VERSION")
	public int sysDealtypeVersion;
	
	@Column(name = "SYS_DL_LMT_TYPE_VERSION")
	public int sysDealLimitTypeVersion;
	
	@Column(name = "SYS_DL_EXP_FORM_VERSION")
	public int sysDealExpFormulaVersion;
	
	@Column(name = "SYS_DL_ACTOR_VERSION")
	public int sysDealActorVersion;
	
	@Column(name = "SYS_DCR_ICR_RULE_VERSION")
	public int sysDcrIcrRuleVersion;
	
	@Column(name = "SYS_ACTOR_TYPE_VERSION")
	public int sysActortypeVersion;
	
	@Column(name = "SYS_ACTOR_LMT_TYPE_VERSION")
	public int sysActorLimitTypeVersion;

	public ParameterVersionModel() {

	}

	public ParameterVersionModel(Long sysSeq, int sysParameterVersion, int limitPolicyVersion, int wfDealAction,
			int wfDealActionDetail, int limitEntityVersion, int limitHierarchyVersion, int limitTypeVersion,
			int limitTypeDisplayVersion, int limitCategoryVersion, int limitBlockingRuleVersion, int sysDealtypeVersion,
			int sysDealLimitTypeVersion, int sysDealExpFormulaVersion, int sysDealActorVersion,
			int sysDcrIcrRuleVersion, int sysActortypeVersion, int sysActorLimitTypeVersion) {
		super();
		this.sysSeq = sysSeq;
		this.sysParameterVersion = sysParameterVersion;
		this.limitPolicyVersion = limitPolicyVersion;
		this.wfDealAction = wfDealAction;
		this.wfDealActionDetail = wfDealActionDetail;
		this.limitEntityVersion = limitEntityVersion;
		this.limitHierarchyVersion = limitHierarchyVersion;
		this.limitTypeVersion = limitTypeVersion;
		this.limitTypeDisplayVersion = limitTypeDisplayVersion;
		this.limitCategoryVersion = limitCategoryVersion;
		this.limitBlockingRuleVersion = limitBlockingRuleVersion;
		this.sysDealtypeVersion = sysDealtypeVersion;
		this.sysDealLimitTypeVersion = sysDealLimitTypeVersion;
		this.sysDealExpFormulaVersion = sysDealExpFormulaVersion;
		this.sysDealActorVersion = sysDealActorVersion;
		this.sysDcrIcrRuleVersion = sysDcrIcrRuleVersion;
		this.sysActortypeVersion = sysActortypeVersion;
		this.sysActorLimitTypeVersion = sysActorLimitTypeVersion;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public int getSysParameterVersion() {
		return sysParameterVersion;
	}

	public void setSysParameterVersion(int sysParameterVersion) {
		this.sysParameterVersion = sysParameterVersion;
	}

	public int getLimitPolicyVersion() {
		return limitPolicyVersion;
	}

	public void setLimitPolicyVersion(int limitPolicyVersion) {
		this.limitPolicyVersion = limitPolicyVersion;
	}

	public int getWfDealAction() {
		return wfDealAction;
	}

	public void setWfDealAction(int wfDealAction) {
		this.wfDealAction = wfDealAction;
	}

	public int getWfDealActionDetail() {
		return wfDealActionDetail;
	}

	public void setWfDealActionDetail(int wfDealActionDetail) {
		this.wfDealActionDetail = wfDealActionDetail;
	}

	public int getLimitEntityVersion() {
		return limitEntityVersion;
	}

	public void setLimitEntityVersion(int limitEntityVersion) {
		this.limitEntityVersion = limitEntityVersion;
	}

	public int getLimitHierarchyVersion() {
		return limitHierarchyVersion;
	}

	public void setLimitHierarchyVersion(int limitHierarchyVersion) {
		this.limitHierarchyVersion = limitHierarchyVersion;
	}

	public int getLimitTypeVersion() {
		return limitTypeVersion;
	}

	public void setLimitTypeVersion(int limitTypeVersion) {
		this.limitTypeVersion = limitTypeVersion;
	}

	public int getLimitTypeDisplayVersion() {
		return limitTypeDisplayVersion;
	}

	public void setLimitTypeDisplayVersion(int limitTypeDisplayVersion) {
		this.limitTypeDisplayVersion = limitTypeDisplayVersion;
	}

	public int getLimitCategoryVersion() {
		return limitCategoryVersion;
	}

	public void setLimitCategoryVersion(int limitCategoryVersion) {
		this.limitCategoryVersion = limitCategoryVersion;
	}

	public int getLimitBlockingRuleVersion() {
		return limitBlockingRuleVersion;
	}

	public void setLimitBlockingRuleVersion(int limitBlockingRuleVersion) {
		this.limitBlockingRuleVersion = limitBlockingRuleVersion;
	}

	public int getSysDealtypeVersion() {
		return sysDealtypeVersion;
	}

	public void setSysDealtypeVersion(int sysDealtypeVersion) {
		this.sysDealtypeVersion = sysDealtypeVersion;
	}

	public int getSysDealLimitTypeVersion() {
		return sysDealLimitTypeVersion;
	}

	public void setSysDealLimitTypeVersion(int sysDealLimitTypeVersion) {
		this.sysDealLimitTypeVersion = sysDealLimitTypeVersion;
	}

	public int getSysDealExpFormulaVersion() {
		return sysDealExpFormulaVersion;
	}

	public void setSysDealExpFormulaVersion(int sysDealExpFormulaVersion) {
		this.sysDealExpFormulaVersion = sysDealExpFormulaVersion;
	}

	public int getSysDealActorVersion() {
		return sysDealActorVersion;
	}

	public void setSysDealActorVersion(int sysDealActorVersion) {
		this.sysDealActorVersion = sysDealActorVersion;
	}

	public int getSysDcrIcrRuleVersion() {
		return sysDcrIcrRuleVersion;
	}

	public void setSysDcrIcrRuleVersion(int sysDcrIcrRuleVersion) {
		this.sysDcrIcrRuleVersion = sysDcrIcrRuleVersion;
	}

	public int getSysActortypeVersion() {
		return sysActortypeVersion;
	}

	public void setSysActortypeVersion(int sysActortypeVersion) {
		this.sysActortypeVersion = sysActortypeVersion;
	}

	public int getSysActorLimitTypeVersion() {
		return sysActorLimitTypeVersion;
	}

	public void setSysActorLimitTypeVersion(int sysActorLimitTypeVersion) {
		this.sysActorLimitTypeVersion = sysActorLimitTypeVersion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	

}
