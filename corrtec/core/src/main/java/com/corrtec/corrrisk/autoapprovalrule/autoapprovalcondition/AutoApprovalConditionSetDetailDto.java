/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/**
 * @author asadsheikh
 *
 */
@SuppressWarnings("serial")
public class AutoApprovalConditionSetDetailDto implements Serializable {

	private Long sysSeq;

	private Long parentSysSeq;

	private String condOperator;

	private Integer isExclusive;

	private String condDescr;

	private String condSetName;

	private String condSetComments;

	public AutoApprovalConditionSetDetailDto() {
	}

	public AutoApprovalConditionSetDetailDto(Long sysSeq, Long parentSysSeq, String condOperator, Integer isExclusive,
			String condDescr, String condSetName, String condSetComments) {
		super();
		this.sysSeq = sysSeq;
		this.parentSysSeq = parentSysSeq;
		this.condOperator = condOperator;
		this.isExclusive = isExclusive;
		this.condDescr = condDescr;
		this.condSetName = condSetName;
		this.condSetComments = condSetComments;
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

	public String getCondSetComments() {
		return condSetComments;
	}

	public void setCondSetComments(String condSetComments) {
		this.condSetComments = condSetComments;
	}

}
