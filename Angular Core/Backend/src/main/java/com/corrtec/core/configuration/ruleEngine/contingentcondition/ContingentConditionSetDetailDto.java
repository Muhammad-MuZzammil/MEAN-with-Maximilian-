package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;

/**
 * @author m. ali
 *
 */
@SuppressWarnings("serial")
public class ContingentConditionSetDetailDto implements Serializable {

	private Long sysSeq;

	private Long parentSysSeq;

	private String condOperator;

	private Integer isExclusive;

	private String condDescr;

	private String condSetName;

	private BigDecimal cummAlloc;

	private BigDecimal cummAllocCV;

	private BigDecimal utlzAmtCV;

	private BigDecimal blkAmtCV;

	private BigDecimal submitAmtCV;

	private String code;

	private String codeValue;

	private String codeValueDesc;

	private String whereClause;
	
	public ContingentConditionSetDetailDto() {

	}

	public ContingentConditionSetDetailDto(Long sysSeq, Long parentSysSeq, String condOperator, Integer isExclusive,
			String condDescr, String condSetName, BigDecimal cummAlloc, BigDecimal cummAllocCV, BigDecimal utlzAmtCV,
			BigDecimal blkAmtCV, BigDecimal submitAmtCV, String code, String codeValue, String codeValueDesc,
			String whereClause) {
		super();
		this.sysSeq = sysSeq;
		this.parentSysSeq = parentSysSeq;
		this.condOperator = condOperator;
		this.isExclusive = isExclusive;
		this.condDescr = condDescr;
		this.condSetName = condSetName;
		this.cummAlloc = cummAlloc;
		this.cummAllocCV = cummAllocCV;
		this.utlzAmtCV = utlzAmtCV;
		this.blkAmtCV = blkAmtCV;
		this.submitAmtCV = submitAmtCV;
		this.code = code;
		this.codeValue = codeValue;
		this.codeValueDesc = codeValueDesc;
		this.whereClause = whereClause;
	}



	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public BigDecimal getUtlzAmtCV() {
		return utlzAmtCV;
	}

	public void setUtlzAmtCV(BigDecimal utlzAmtCV) {
		this.utlzAmtCV = utlzAmtCV;
	}

	public BigDecimal getBlkAmtCV() {
		return blkAmtCV;
	}

	public void setBlkAmtCV(BigDecimal blkAmtCV) {
		this.blkAmtCV = blkAmtCV;
	}

	public BigDecimal getSubmitAmtCV() {
		return submitAmtCV;
	}

	public void setSubmitAmtCV(BigDecimal submitAmtCV) {
		this.submitAmtCV = submitAmtCV;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCodeValue() {
		return codeValue;
	}

	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}

	public String getCodeValueDesc() {
		return codeValueDesc;
	}

	public void setCodeValueDesc(String codeValueDesc) {
		this.codeValueDesc = codeValueDesc;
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

	public BigDecimal getCummAlloc() {
		return cummAlloc;
	}

	public void setCummAlloc(BigDecimal cummAlloc) {
		this.cummAlloc = cummAlloc;
	}

	public BigDecimal getCummAllocCV() {
		return cummAllocCV;
	}

	public void setCummAllocCV(BigDecimal cummAllocCV) {
		this.cummAllocCV = cummAllocCV;
	}

	public String getWhereClause() {
		return whereClause;
	}

	public void setWhereClause(String whereClause) {
		this.whereClause = whereClause;
	}

}
