

package com.corrtec.core.configuration.ruleEngine.ruletype;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import com.corrtec.core.base.BaseModel;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

/**
* 
* @author m. ali
*
*/
@Entity
@Table(name = "SYS_RUL_TYP", schema = "crlmtmeta")


public class RuleTypeModel extends BaseModel{
	
	@Id
	@Column(name = "RUL_TYP_CODE")
	private Long sysSeq;

	@Column(name = "RULE_TYP_DESC")
	private String ruleTypeDesc;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getRuleTypeDesc() {
		return ruleTypeDesc;
	}

	public void setRuleTypeDesc(String ruleTypeDesc) {
		this.ruleTypeDesc = ruleTypeDesc;
	}
	
	
	
}
