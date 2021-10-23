package com.corrtec.core.configuration.businessPolicy.workflowLimitBlockRule;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "WF_DL_LMT_BLK_RULE", schema = "CRLMTMETA")
public class WorkflowLimitBlockRuleModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_LMT_BLK_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "LMT_HEAD_CODE", precision = 10)
	private int limitHeadCode;
	
	@Column(name = "LMT_HEAD_NAME", length = 35)
	private String limitHeadName;

	@Column(name = "IS_GROSS", precision = 1)
	private int isGross;

	@Column(name = "HIT_BY_GROSS_EXP", precision = 1)
	private int hitByGrossExp;

	@Column(name = "HIT_BY_NET_EXP", precision = 1)
	private int hitByNetExp;

	@Column(name = "GUAR_EFFECT", precision = 1)
	private int guarEffect;

	@Column(name = "CLTRL_EFFECT", precision = 1)
	private int cltrlEffect;

	@Column(name = "UNAPP_DIST_EFFECT", precision = 1)
	private int unAppDistEffect;

	@Column(name = "APP_DIST_EFFECT", precision = 1)
	private int AppDistEffect;
	public WorkflowLimitBlockRuleModel()
	{
		
	}
	public WorkflowLimitBlockRuleModel(long sysSeq, int limitHeadCode, String limitHeadName, int isGross,
			int hitByGrossExp, int hitByNetExp, int guarEffect, int cltrlEffect,
			int unAppDistEffect, int appDistEffect) {
		super();
		this.sysSeq = sysSeq;
		this.limitHeadCode = limitHeadCode;
		this.limitHeadName = limitHeadName;
		this.isGross = isGross;
		this.hitByGrossExp = hitByGrossExp;
		this.hitByNetExp = hitByNetExp;
		this.guarEffect = guarEffect;
		this.cltrlEffect = cltrlEffect;
		this.unAppDistEffect = unAppDistEffect;
		AppDistEffect = appDistEffect;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public int getLimitHeadCode() {
		return limitHeadCode;
	}
	public void setLimitHeadCode(int limitHeadCode) {
		this.limitHeadCode = limitHeadCode;
	}
	public String getLimitHeadName() {
		return limitHeadName;
	}
	public void setLimitHeadName(String limitHeadName) {
		this.limitHeadName = limitHeadName;
	}
	public int getIsGross() {
		return isGross;
	}
	public void setIsGross(int isGross) {
		this.isGross = isGross;
	}
	public int getHitByGrossExp() {
		return hitByGrossExp;
	}
	public void setHitByGrossExp(int hitByGrossExp) {
		this.hitByGrossExp = hitByGrossExp;
	}
	public int getHitByNetExp() {
		return hitByNetExp;
	}
	public void setHitByNetExp(int hitByNetExp) {
		this.hitByNetExp = hitByNetExp;
	}
	public int getGuarEffect() {
		return guarEffect;
	}
	public void setGuarEffect(int guarEffect) {
		this.guarEffect = guarEffect;
	}
	public int getCltrlEffect() {
		return cltrlEffect;
	}
	public void setCltrlEffect(int cltrlEffect) {
		this.cltrlEffect = cltrlEffect;
	}
	public int getUnAppDistEffect() {
		return unAppDistEffect;
	}
	public void setUnAppDistEffect(int unAppDistEffect) {
		this.unAppDistEffect = unAppDistEffect;
	}
	public int getAppDistEffect() {
		return AppDistEffect;
	}
	public void setAppDistEffect(int appDistEffect) {
		AppDistEffect = appDistEffect;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
