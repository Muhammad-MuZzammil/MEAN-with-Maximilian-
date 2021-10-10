package com.corrtec.core.configuration.ruleEngine.portfoliocondition;

import javax.persistence.Column;
import javax.persistence.Id;

import java.io.Serializable;

/**
 * @author m. ali
 *
 */
@SuppressWarnings("serial")

public class PortfolioConditionDetailDto implements Serializable {

	private Long sysSeq;
	private Long condSetSysSeq;
	private Long leftFieldSysSeq;
	private Long rightFieldSysSeq;
	private String compareOperator;
	private Integer condType;
	private String compareValue;
	private Long compareValueForDiff;
	private String condDescription;
	private Integer isExclusive;	
	private String compareValueDescription;	
	private String leftFieldCaption;
	private String rightFieldCaption;
	
	
	public PortfolioConditionDetailDto() {

	}

	

	public PortfolioConditionDetailDto(Long sysSeq, Long condSetSysSeq, Long leftFieldSysSeq, Long rightFieldSysSeq,
			String compareOperator, Integer condType, String compareValue, Long compareValueForDiff,
			String condDescription, Integer isExclusive, String compareValueDescription,String leftFieldCaption,String rightFieldCaption ) {
		super();
		this.sysSeq = sysSeq;
		this.condSetSysSeq = condSetSysSeq;
		this.leftFieldSysSeq = leftFieldSysSeq;
		this.rightFieldSysSeq = rightFieldSysSeq;
		this.compareOperator = compareOperator;
		this.condType = condType;
		this.compareValue = compareValue;
		this.compareValueForDiff = compareValueForDiff;
		this.condDescription = condDescription;
		this.isExclusive = isExclusive;
		this.compareValueDescription = compareValueDescription;
		this.leftFieldCaption = leftFieldCaption;
		this.rightFieldCaption = rightFieldCaption;
	}



	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getCondSetSysSeq() {
		return condSetSysSeq;
	}


	public void setCondSetSysSeq(Long condSetSysSeq) {
		this.condSetSysSeq = condSetSysSeq;
	}


	public Long getLeftFieldSysSeq() {
		return leftFieldSysSeq;
	}


	public void setLeftFieldSysSeq(Long leftFieldSysSeq) {
		this.leftFieldSysSeq = leftFieldSysSeq;
	}


	public Long getRightFieldSysSeq() {
		return rightFieldSysSeq;
	}


	public void setRightFieldSysSeq(Long rightFieldSysSeq) {
		this.rightFieldSysSeq = rightFieldSysSeq;
	}


	public String getCompareOperator() {
		return compareOperator;
	}


	public void setCompareOperator(String compareOperator) {
		this.compareOperator = compareOperator;
	}


	public Integer getCondType() {
		return condType;
	}


	public void setCondType(Integer condType) {
		this.condType = condType;
	}


	public String getCompareValue() {
		return compareValue;
	}


	public void setCompareValue(String compareValue) {
		this.compareValue = compareValue;
	}


	public Long getCompareValueForDiff() {
		return compareValueForDiff;
	}


	public void setCompareValueForDiff(Long compareValueForDiff) {
		this.compareValueForDiff = compareValueForDiff;
	}


	public String getCondDescription() {
		return condDescription;
	}


	public void setCondDescription(String condDescription) {
		this.condDescription = condDescription;
	}


	public Integer getIsExclusive() {
		return isExclusive;
	}


	public void setIsExclusive(Integer isExclusive) {
		this.isExclusive = isExclusive;
	}


	public String getCompareValueDescription() {
		return compareValueDescription;
	}


	public void setCompareValueDescription(String compareValueDescription) {
		this.compareValueDescription = compareValueDescription;
	}



	public String getLeftFieldCaption() {
		return leftFieldCaption;
	}



	public void setLeftFieldCaption(String leftFieldCaption) {
		this.leftFieldCaption = leftFieldCaption;
	}



	public String getRightFieldCaption() {
		return rightFieldCaption;
	}



	public void setRightFieldCaption(String rightFieldCaption) {
		this.rightFieldCaption = rightFieldCaption;
	}


	
	
}
