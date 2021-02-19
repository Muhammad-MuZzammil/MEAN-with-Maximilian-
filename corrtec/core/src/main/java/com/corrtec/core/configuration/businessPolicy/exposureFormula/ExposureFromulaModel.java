package com.corrtec.core.configuration.businessPolicy.exposureFormula;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="EXP_FRML_PRNT",schema="CRLMTMETA")
public class ExposureFromulaModel {

	@Id
	@Column(name="EXP_FRML_SYS_SEQ")
	private long sysSeq;
		
	@Column(name="FRML_DESCRIPTION")
	private String frmulaDescr;
		
	@Column(name ="FRML_SHORT_NAME")
	private String frmulaName;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getFrmulaDescr() {
		return frmulaDescr;
	}

	public void setFrmulaDescr(String frmulaDescr) {
		this.frmulaDescr = frmulaDescr;
	}

	public String getFrmulaName() {
		return frmulaName;
	}

	public void setFrmulaName(String frmulaName) {
		this.frmulaName = frmulaName;
	}
	
	
	
}
