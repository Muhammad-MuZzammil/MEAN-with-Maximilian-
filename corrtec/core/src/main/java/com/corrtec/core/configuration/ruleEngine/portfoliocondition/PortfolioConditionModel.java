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

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.ruleEngine.portfoliocondition.PortfolioConditionSetModel;
import com.corrtec.core.configuration.ruleEngine.sysfield.SysFieldModel;



/**
 * @author m. ali
 *
 */
@Entity
@Table(name = "PF_LIMIT_COND", schema = "crlmtadmin")
public class PortfolioConditionModel extends BaseModel{
	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PF_COND_SYS_SEQ")
	private Long sysSeq;

	/*Relationship with PORTFOLIOLIMIT*/
	@Column(name = "PF_CONDSET_SYS_SEQ")
	private Long condSetSysSeq;
	

	@Column(name = "FELD_SYSSEQ")
	private Long leftFieldSysSeq;
	
	@Column(name = "COMPAR_FELD_SYSSEQ")
	private Long rightFieldSysSeq;
	
	@Column(name = "COMPAR_OP")
	private String compareOperator;
	
	@Column(name = "COND_TYP")
	private Integer condType;
	
	@Column(name = "COMPAR_VAL")
	private String compareValue;
	
	@Column(name = "COMPAR_VAL_DIFF")
	private Long compareValueForDiff;
	
	@Column(name = "COND_DESCR")
	private String condDescription;
	
	@Column(name = "IS_EX")
	private Integer isExclusive;	

	@Column(name = "COMPAR_VAL_DESCR")
	private String compareValueDescription;	
	
	@Column(name = "LEFT_FELD_NAME")
	private String leftFieldCaption;
	
	@Column(name = "RIGHT_FELD_NAME")
	private String rightFieldCaption;
	
	@ManyToOne(optional = true)
	@JoinColumn(name="PF_CONDSET_SYS_SEQ",referencedColumnName ="PF_CONDSET_SYS_SEQ",insertable = false, updatable=false)
	private PortfolioConditionSetModel PortfolioConditionSetModel;
	
	@ManyToOne(optional = true)
	@JoinColumn(name="FELD_SYSSEQ",referencedColumnName ="FELD_SYSSEQ",insertable = false, updatable=false)
	private SysFieldModel sysFieldModel;
	
	@ManyToOne(optional = true)
	@JoinColumn(name="COMPAR_FELD_SYSSEQ",referencedColumnName ="FELD_SYSSEQ",insertable = false, updatable=false)
	private SysFieldModel compareSysFieldModel;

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

	public PortfolioConditionSetModel getPortfolioConditionSetModel() {
		return PortfolioConditionSetModel;
	}

	public void setPortfolioConditionSetModel(PortfolioConditionSetModel portfolioConditionSetModel) {
		PortfolioConditionSetModel = portfolioConditionSetModel;
	}

	public SysFieldModel getSysFieldModel() {
		return sysFieldModel;
	}

	public void setSysFieldModel(SysFieldModel sysFieldModel) {
		this.sysFieldModel = sysFieldModel;
	}

	public SysFieldModel getCompareSysFieldModel() {
		return compareSysFieldModel;
	}

	public void setCompareSysFieldModel(SysFieldModel compareSysFieldModel) {
		this.compareSysFieldModel = compareSysFieldModel;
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








