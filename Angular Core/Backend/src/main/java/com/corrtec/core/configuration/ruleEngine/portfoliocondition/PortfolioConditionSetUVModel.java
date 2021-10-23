package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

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
import javax.persistence.UniqueConstraint;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;

/**
 * @author m. ali
 *
 */
@Entity
@Table(name = "PF_LIMIT_COND_SET_UV", schema = "crlmtadmin",uniqueConstraints = {
		@UniqueConstraint(
				columnNames = { "CONDSET_NAME", "PF_LMT_SYS_SEQ"  },
				name = "PF_LIMIT_COND_SET_UV_UN"
				)
		})

public class PortfolioConditionSetUVModel extends BaseModel{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PF_CONDSET_SYS_SEQ")
	private Long sysSeq;

	/*Relationship with PORTFOLIOLIMIT*/
	@Column(name = "PF_LMT_SYS_SEQ")
	private Long portfolioSysSeq;
	

	@Column(name = "COND_RELATON")
	private String condOperator;
	
	@Column(name = "IS_EX")
	private Integer isExclusive;
	
	@Column(name = "COND_DESCR")
	private String condDescr;
	
	@Column(name = "CONDSET_NAME")
	private String pfLimitCondSet;
	
	@ManyToOne(optional = true)
	@JoinColumn(name="PF_LMT_SYS_SEQ",referencedColumnName ="PF_LMT_SYS_SEQ",insertable = false, updatable=false)
	private PortfolioLimitModel portfolioLimitModel;


	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getPortfolioSysSeq() {
		return portfolioSysSeq;
	}


	public void setPortfolioSysSeq(Long portfolioSysSeq) {
		this.portfolioSysSeq = portfolioSysSeq;
	}


	public String getCondOperator() {
		return condOperator;
	}


	public void setCondOperator(String condOperator) {
		this.condOperator = condOperator;
	}


	public Integer getIsExclusive() {
		return isExclusive;
	}


	public void setIsExclusive(Integer isExclusive) {
		this.isExclusive = isExclusive;
	}


	public PortfolioLimitModel getPortfolioLimitModel() {
		return portfolioLimitModel;
	}


	public void setPortfolioLimitModel(PortfolioLimitModel portfolioLimitModel) {
		this.portfolioLimitModel = portfolioLimitModel;
	}


	public String getCondDescr() {
		return condDescr;
	}


	public void setCondDescr(String condDescr) {
		this.condDescr = condDescr;
	}


	public String getPfLimitCondSet() {
		return pfLimitCondSet;
	}


	public void setPfLimitCondSet(String pfLimitCondSet) {
		this.pfLimitCondSet = pfLimitCondSet;
	}
	

	
}
