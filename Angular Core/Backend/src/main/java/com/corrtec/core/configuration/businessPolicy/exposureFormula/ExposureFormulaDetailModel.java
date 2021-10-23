package com.corrtec.core.configuration.businessPolicy.exposureFormula;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="EXP_FRML_DET",schema="CRLMTMETA")
public class ExposureFormulaDetailModel {
	
	
	@Id
	@Column(name="EXP_FRML_DET_SYS_SEQ")
	private long sysSeq;
	
	
	@Column(name="EXP_FRML_SYS_SEQ")
	private long prntSysSeq;
	
	@Column(name="FRML_DESCRIPTION")
	private String frmulaDescr;
	
	
	@Column(name ="FRML_SHORT_NAME")
	private String frmulaName;
	
	@Column(name="DL_TYPE_SYS_SEQ")
	private long lmtTypeSysSeq;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getPrntSysSeq() {
		return prntSysSeq;
	}

	public void setPrntSysSeq(long prntSysSeq) {
		this.prntSysSeq = prntSysSeq;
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

	public long getLmtTypeSysSeq() {
		return lmtTypeSysSeq;
	}

	public void setLmtTypeSysSeq(long lmtTypeSysSeq) {
		this.lmtTypeSysSeq = lmtTypeSysSeq;
	}
	
	
	

}
