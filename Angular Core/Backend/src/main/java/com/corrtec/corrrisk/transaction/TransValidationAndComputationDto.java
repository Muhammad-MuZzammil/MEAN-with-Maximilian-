/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;

/**
 * A common Dto for performing Validations and Computations on all four type of
 * deals in Operations Modules (Trans, Trans Amend, Dist, Dist Amend)
 * 
 * @author Asad Sheikh
 *
 */

@SuppressWarnings("serial")
public class TransValidationAndComputationDto implements Serializable {

	private long sysSeq;

	private BigDecimal amount;
	private BigDecimal amountCv;

	private BigDecimal balAmount;
	private BigDecimal balAmountCv;

	private Long prodSysSeq;
	private Long cpSysSeq;

	private Date stDate;
	private Date expDate;
	private Date origStDate;
	private Date matDate;

	private int versionNo;
	private int status;

	/*
	 * 
	 * private Long branchSysSeq;
	 * 
	 * 
	 * private Long ccySysSeq; private BigDecimal ccyRate;
	 * 
	 * private Long cuSysSeq; private Long leSysSeq;
	 * 
	 * private int isReservationReq;
	 * 
	 * private Long cpSysSeq; private Long custSysSeq; private Long dcrSysSeq;
	 * private Long icrSysSeq; private Long icr2SysSeq; private Long pcpSysSeq;
	 * private Long regnSysSeq;
	 * 
	 * private Long cpCbtierSysSeq; private Long custCbtierSysSeq; private Long
	 * dcrCbtierSysSeq; private Long icrCbtierSysSeq; private Long icr2CbtierSysSeq;
	 * private Long pcpCbtierSysSeq;
	 * 
	 * private Long cpCustGrpSysSeq; private int cpIsLclRisk;
	 * 
	 * private Long custCustGrpSysSeq; private int custIsLclRisk;
	 * 
	 * private Long dcrCustGrpSysSeq; private int dcrIsLclRisk;
	 * 
	 * private Long icrCustGrpSysSeq; private int icrIsLclRisk;
	 * 
	 * private Long icr2CustGrpSysSeq; private int icr2IsLclRisk;
	 * 
	 * private Long pcpCustGrpSysSeq; private int pcpIsLclRisk;
	 * 
	 * private int isInterfaceDeal;
	 * 
	 * 
	 */

	public TransValidationAndComputationDto() {

	}

	public TransValidationAndComputationDto(long sysSeq, BigDecimal amount, BigDecimal amountCv, BigDecimal balAmount,
			BigDecimal balAmountCv, Long prodSysSeq, Long cpSysSeq, Date stDate, Date expDate, Date origStDate,
			Date matDate, int versionNo, int status) {
		super();
		this.sysSeq = sysSeq;
		this.amount = amount;
		this.amountCv = amountCv;
		this.balAmount = balAmount;
		this.balAmountCv = balAmountCv;
		this.prodSysSeq = prodSysSeq;
		this.cpSysSeq = cpSysSeq;
		this.stDate = stDate;
		this.expDate = expDate;
		this.origStDate = origStDate;
		this.matDate = matDate;
		this.versionNo = versionNo;
		this.status = status;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getAmountCv() {
		return amountCv;
	}

	public void setAmountCv(BigDecimal amountCv) {
		this.amountCv = amountCv;
	}

	public BigDecimal getBalAmount() {
		return balAmount;
	}

	public void setBalAmount(BigDecimal balAmount) {
		this.balAmount = balAmount;
	}

	public BigDecimal getBalAmountCv() {
		return balAmountCv;
	}

	public void setBalAmountCv(BigDecimal balAmountCv) {
		this.balAmountCv = balAmountCv;
	}

	public Long getProdSysSeq() {
		return prodSysSeq;
	}

	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}

	public Long getCpSysSeq() {
		return cpSysSeq;
	}

	public void setCpSysSeq(Long cpSysSeq) {
		this.cpSysSeq = cpSysSeq;
	}

	public Date getStDate() {
		return stDate;
	}

	public void setStDate(Date stDate) {
		this.stDate = stDate;
	}

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Date getOrigStDate() {
		return origStDate;
	}

	public void setOrigStDate(Date origStDate) {
		this.origStDate = origStDate;
	}

	public Date getMatDate() {
		return matDate;
	}

	public void setMatDate(Date matDate) {
		this.matDate = matDate;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

}
