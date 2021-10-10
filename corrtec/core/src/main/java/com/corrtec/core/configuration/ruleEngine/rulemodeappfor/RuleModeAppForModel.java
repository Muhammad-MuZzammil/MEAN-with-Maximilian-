package com.corrtec.core.configuration.ruleEngine.rulemodeappfor;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.ruleEngine.rulemode.RuleModeModel;
import com.corrtec.core.configuration.ruleEngine.ruletype.RuleTypeModel;
import com.corrtec.core.common.metaobjects.systable.SysTableModel;


/**
* 
* @author m. ali
*
*/
@Entity
@Table(name = "RUL_MOD_APPFOR", schema = "crlmtmeta")

public class RuleModeAppForModel  extends BaseModel {
	
	            	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RUL_MOD_AF_SYSSEQ")
	private Long sysSeq;
	
	@Column(name = "RUL_TYP_CODE")
	private Long ruleTypeSysSeq;
	
	@Column(name = "RUL_MOD_CODE")
	private Long ruleModeSysSeq;
	
	@Column(name = "TBL_ID")
	private Long tableID;
	
	@Column(name = "ISENBL")
	private Integer isEnable;
	
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "TBL_ID", referencedColumnName="TBL_ID", insertable = false, updatable = false)
	private SysTableModel tableModel;	
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "RUL_MOD_CODE", referencedColumnName="RUL_MOD_CODE", insertable = false, updatable = false)
	private RuleModeModel ruleModeModel;
	
	@ManyToOne(optional=true)
	@JoinColumn(name = "RUL_TYP_CODE", referencedColumnName="RUL_TYP_CODE", insertable = false, updatable = false)
	private RuleTypeModel ruleTypeModel;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getRuleTypeSysSeq() {
		return ruleTypeSysSeq;
	}

	public void setRuleTypeSysSeq(Long ruleTypeSysSeq) {
		this.ruleTypeSysSeq = ruleTypeSysSeq;
	}

	public Long getRuleModeSysSeq() {
		return ruleModeSysSeq;
	}

	public void setRuleModeSysSeq(Long ruleModeSysSeq) {
		this.ruleModeSysSeq = ruleModeSysSeq;
	}

	public Long getTableID() {
		return tableID;
	}

	public void setTableID(Long tableID) {
		this.tableID = tableID;
	}

	public Integer getIsEnable() {
		return isEnable;
	}

	public void setIsEnable(Integer isEnable) {
		this.isEnable = isEnable;
	}

	public SysTableModel getTableModel() {
		return tableModel;
	}

	public void setTableModel(SysTableModel tableModel) {
		this.tableModel = tableModel;
	}

	public RuleModeModel getRuleModeModel() {
		return ruleModeModel;
	}

	public void setRuleModeModel(RuleModeModel ruleModeModel) {
		this.ruleModeModel = ruleModeModel;
	}

	public RuleTypeModel getRuleTypeModel() {
		return ruleTypeModel;
	}

	public void setRuleTypeModel(RuleTypeModel ruleTypeModel) {
		this.ruleTypeModel = ruleTypeModel;
	}
	
	
	

}
