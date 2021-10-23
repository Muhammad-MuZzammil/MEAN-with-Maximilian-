package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

import java.io.Serializable;

/**
 * @author m. ali
 *
 */
@SuppressWarnings("serial")
public class PortfolioConditionSetDetailDto implements Serializable {

	private Long sysSeq;

	// private Long portfolioSysSeq;
	private Long parentSysSeq;

	private String condOperator;

	private Integer isExclusive;
	
	private String condDescr;
	
	//private String pfLimitCondSet;
	private String condSetName;

	public PortfolioConditionSetDetailDto() {

	}

	
	public PortfolioConditionSetDetailDto(Long sysSeq, Long parentSysSeq, String condOperator, Integer isExclusive,
			String condDescr, String condSetName) {
		super();
		this.sysSeq = sysSeq;
		this.parentSysSeq = parentSysSeq;
		this.condOperator = condOperator;
		this.isExclusive = isExclusive;
		this.condDescr = condDescr;
		this.condSetName = condSetName;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	

	public Long getParentSysSeq() {
		return parentSysSeq;
	}


	public void setParentSysSeq(Long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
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

	public String getCondDescr() {
		return condDescr;
	}

	public void setCondDescr(String condDescr) {
		this.condDescr = condDescr;
	}


	public String getCondSetName() {
		return condSetName;
	}


	public void setCondSetName(String condSetName) {
		this.condSetName = condSetName;
	}

	
	
	

}
