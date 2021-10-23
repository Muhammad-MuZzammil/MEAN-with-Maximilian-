package com.corrtec.core.configuration.ruleEngine.rulemode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;

/**
* 
* @author m. ali
*
*/
@Entity
@Table(name = "SYS_RUL_MOD", schema = "crlmtmeta")

public class RuleModeModel extends BaseModel{

	@Id
	@Column(name = "RUL_MOD_CODE")
	private Long sysSeq;

	@Column(name = "RUL_MOD_DESC")
	private String ruleModeDesc;
	
	@Column(name = "DL_TYP_SYSSEQ")
	private Long dealType;


	@ManyToOne(optional = true)
	@JoinColumn(name = "DL_TYP_SYSSEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel sysDealTypeModel;
	


	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public String getRuleModeDesc() {
		return ruleModeDesc;
	}


	public void setRuleModeDesc(String ruleModeDesc) {
		this.ruleModeDesc = ruleModeDesc;
	}


	public Long getDealType() {
		return dealType;
	}


	public void setDealType(Long dealType) {
		this.dealType = dealType;
	}


	public SysDealtypeModel getSysDealTypeModel() {
		return sysDealTypeModel;
	}


	public void setSysDealTypeModel(SysDealtypeModel sysDealTypeModel) {
		this.sysDealTypeModel = sysDealTypeModel;
	}
	
	

}