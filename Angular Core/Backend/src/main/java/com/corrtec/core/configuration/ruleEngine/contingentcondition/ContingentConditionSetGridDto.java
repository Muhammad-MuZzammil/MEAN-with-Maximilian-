/**
 * 
 */
package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;

/**
 * @author asadsheikh
 *
 */
@SuppressWarnings("serial")
public class ContingentConditionSetGridDto implements Serializable {

	private Long sysSeq;

	private Long parentSysSeq; // This should be the underwriter ext limit sys seq

	private Long underWriterSysSeq; // This should be the underwriter sys sequence

	private String underWriterName; // This should be the underwriter bank name (Grouping on it)

	private String condDescr;

	private String condSetName; // Name to be displayed grid

	private String whereClauseDescr;

	private BigDecimal cummAlloc;

	private BigDecimal cummAllocCV;

	private BigDecimal utlzAmtCV;

	private BigDecimal blkAmtCV;

	private BigDecimal submitAmtCV;

	private BigDecimal availAmtCV;

	public ContingentConditionSetGridDto() {

	}

	public ContingentConditionSetGridDto(Long sysSeq, Long parentSysSeq, Long underWriterSysSeq,
			String underWriterName, String condDescr, String condSetName, String whereClauseDescr, BigDecimal cummAlloc,
			BigDecimal cummAllocCV, BigDecimal utlzAmtCV, BigDecimal blkAmtCV, BigDecimal submitAmtCV,
			BigDecimal availAmtCV) {
		super();
		this.sysSeq = sysSeq;
		this.parentSysSeq = parentSysSeq;
		this.underWriterSysSeq = underWriterSysSeq;
		this.underWriterName = underWriterName;
		this.condDescr = condDescr;
		this.condSetName = condSetName;
		this.whereClauseDescr = whereClauseDescr;
		this.cummAlloc = cummAlloc;
		this.cummAllocCV = cummAllocCV;
		this.utlzAmtCV = utlzAmtCV;
		this.blkAmtCV = blkAmtCV;
		this.submitAmtCV = submitAmtCV;
		this.availAmtCV = availAmtCV;
	}

	public Long getUnderWriterSysSeq() {
		return underWriterSysSeq;
	}

	public void setUnderWriterSysSeq(Long underWriterSysSeq) {
		this.underWriterSysSeq = underWriterSysSeq;
	}

	public String getUnderWriterName() {
		return underWriterName;
	}

	public void setUnderWriterName(String underWriterName) {
		this.underWriterName = underWriterName;
	}

	public String getWhereClauseDescr() {
		return this.whereClauseDescr;
	}

	public void setWhereClauseDescr(String whereClauseDescr) {
		this.whereClauseDescr = whereClauseDescr;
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

	public BigDecimal getAvailAmtCV() {
		return availAmtCV;
	}

	public void setAvailAmtCV(BigDecimal availAmtCV) {
		this.availAmtCV = availAmtCV;
	}

}
