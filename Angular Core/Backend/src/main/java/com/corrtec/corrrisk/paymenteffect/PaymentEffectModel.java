package com.corrtec.corrrisk.paymenteffect;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

@Entity
@Table(name = "PAYMENT_EFFECT", schema="corrriskadmin")
public class PaymentEffectModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PAYMENT_EFFECT_SYSSEQ")
	private Long sysSeq;
	 
	
	@Column(name = "PRTIAL_PYMENT_SYSSEQ")
	private Long paymentSysSeq;
	
	@Column(name = "TRX_SYS_SEQ")
	private Long trxSysSeq;
	
	@Column(name = "TRX_PB_SYS_SEQ")
	private Long partBoughtSysSeq;
		
	@Column(name = "COLL_SYS_SEQ")
	private Long collSysSeq;
	
	@Column(name = "GUAR_SYS_SEQ")
	private Long guarSysSeq;
	
	@Column(name = "DIST_SYS_SEQ")
	private Long distSysSeq;
	
	@Column(name = "DL_SYSSEQ")
	private Long dealSysSeq;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private Long dealTypeSysSeq;
	
	@Column(name = "BFR_PAYMENT_EXP_AMT" )
	private BigDecimal beforePaymentExpAmt; 
	
	@Column(name = "BFR_PAYMENT_EXP_AMT_CV")
	private BigDecimal beforePaymentExpAmtCV; 
	
	@Column(name = "REDUCE_BY_AMT") 
	private BigDecimal reduceByAmt;
	
	@Column(name = "REDUCE_BY_AMT_CV")
	private BigDecimal reduceByAmtCV;
	
	@Column(name = "AFTR_PAYMENT_EXP_AMT")
	private BigDecimal afterPaymentExpAmt;
	
	
	
	
	
	
	@Column(name = "AFTR_PAYMENT_EXP_AMT_CV")
	private BigDecimal afterPaymentExpAmtCV;
	
	@Column(name = "PRNT_DL_SYSSEQ")
	private Long parentDealSysSeq;
	
	@Column(name = "CONTR_REF_NO")
	private String dealContractRefNo;
	
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transactionModel;
	
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
	
	
	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel sysDealtypeModel;


	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public Long getPaymentSysSeq() {
		return paymentSysSeq;
	}


	public void setPaymentSysSeq(Long paymentSysSeq) {
		this.paymentSysSeq = paymentSysSeq;
	}


	public Long getTrxSysSeq() {
		return trxSysSeq;
	}


	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}


	public Long getPartBoughtSysSeq() {
		return partBoughtSysSeq;
	}


	public void setPartBoughtSysSeq(Long partBoughtSysSeq) {
		this.partBoughtSysSeq = partBoughtSysSeq;
	}


	public Long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}


	public void setDealTypeSysSeq(Long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}


	public BigDecimal getBeforePaymentExpAmt() {
		return beforePaymentExpAmt;
	}


	public void setBeforePaymentExpAmt(BigDecimal beforePaymentExpAmt) {
		this.beforePaymentExpAmt = beforePaymentExpAmt;
	}


	public BigDecimal getBeforePaymentExpAmtCV() {
		return beforePaymentExpAmtCV;
	}


	public void setBeforePaymentExpAmtCV(BigDecimal beforePaymentExpAmtCV) {
		this.beforePaymentExpAmtCV = beforePaymentExpAmtCV;
	}


	public BigDecimal getReduceByAmt() {
		return reduceByAmt;
	}


	public void setReduceByAmt(BigDecimal reduceByAmt) {
		this.reduceByAmt = reduceByAmt;
	}


	public BigDecimal getReduceByAmtCV() {
		return reduceByAmtCV;
	}


	public void setReduceByAmtCV(BigDecimal reduceByAmtCV) {
		this.reduceByAmtCV = reduceByAmtCV;
	}


	public BigDecimal getAfterPaymentExpAmt() {
		return afterPaymentExpAmt;
	}


	public void setAfterPaymentExpAmt(BigDecimal afterPaymentExpAmt) {
		this.afterPaymentExpAmt = afterPaymentExpAmt;
	}


	public BigDecimal getAfterPaymentExpAmtCV() {
		return afterPaymentExpAmtCV;
	}


	public void setAfterPaymentExpAmtCV(BigDecimal afterPaymentExpAmtCV) {
		this.afterPaymentExpAmtCV = afterPaymentExpAmtCV;
	}


	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}


	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}


	public TransactionModel getTransactionModel() {
		return transactionModel;
	}


	public void setTransactionModel(TransactionModel transactionModel) {
		this.transactionModel = transactionModel;
	}


	public PartBoughtModel getPartBoughtModel() {
		return partBoughtModel;
	}


	public void setPartBoughtModel(PartBoughtModel partBoughtModel) {
		this.partBoughtModel = partBoughtModel;
	}


	public SysDealtypeModel getSysDealtypeModel() {
		return sysDealtypeModel;
	}


	public void setSysDealtypeModel(SysDealtypeModel sysDealtypeModel) {
		this.sysDealtypeModel = sysDealtypeModel;
	}


	public Long getCollSysSeq() {
		return collSysSeq;
	}


	public void setCollSysSeq(Long collSysSeq) {
		this.collSysSeq = collSysSeq;
	}


	public Long getGuarSysSeq() {
		return guarSysSeq;
	}


	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
	}


	public Long getDistSysSeq() {
		return distSysSeq;
	}


	public void setDistSysSeq(Long distSysSeq) {
		this.distSysSeq = distSysSeq;
	}


	public Long getDealSysSeq() {
		return dealSysSeq;
	}


	public void setDealSysSeq(Long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}


	public String getDealContractRefNo() {
		return dealContractRefNo;
	}


	public void setDealContractRefNo(String dealContractRefNo) {
		this.dealContractRefNo = dealContractRefNo;
	}

	
	

}
