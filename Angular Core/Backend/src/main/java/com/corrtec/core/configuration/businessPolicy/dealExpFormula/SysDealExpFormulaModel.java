package com.corrtec.core.configuration.businessPolicy.dealExpFormula;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name="SYS_DL_EXP_FRM",schema = "CRLMTMETA")
public class SysDealExpFormulaModel implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="SYS_DL_EXP_FRM_SYSSEQ")
	private long sysSeq;
	
	@NotNull
	@Column(name="DL_EXP_FRM_DESC")
	private String dealExpFromulaDesc;
	
	@NotNull
	@Column(name="DL_TYPE_SYS_SEQ")
	private long dealTypeSysSeq;
	
	//FK
	@NotNull
	@Column(name="IS_FOR_GRSS_LMT")
	private Byte isForGrossLmt;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getDealExpFromulaDesc() {
		return dealExpFromulaDesc;
	}

	public void setDealExpFromulaDesc(String dealExpFromulaDesc) {
		this.dealExpFromulaDesc = dealExpFromulaDesc;
	}

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public Byte getIsForGrossLmt() {
		return isForGrossLmt;
	}

	public void setIsForGrossLmt(Byte isForGrossLmt) {
		this.isForGrossLmt = isForGrossLmt;
	}
	
	
	
	
	
	

}
