package com.corrtec.corrrisk.payment;

import java.math.BigDecimal;
import java.util.Date;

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
import javax.persistence.Transient;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.setup.counterpartytier.CounterPartyTierModel;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

@Entity
@Table(name = "PRTIAL_PYMENT", schema="corrriskadmin")

public class PaymentModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PRTIAL_PYMENT_SYSSEQ")
	private Long sysSeq;
	
	@Column(name = "PRTIAL_PYMENT_REFNO")
	private String paymentRefNo;
	
	@Column(name =	"TRX_SYS_SEQ")
	private Long trxSysSeq;
	
	
	@Column(name = "TRX_PB_SYS_SEQ")
	private Long partBoughtSysSeq;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private Long dealTypeSysSeq;
	
	@Column(name = "PYMENT_AMT")
	private BigDecimal paymentAmt;
	
	@Column(name = "PYMENT_AMT_CV")
	private BigDecimal paymentAmtCV;

	
	@Column(name = "PYMENT_CCY")
	private Long ccySysSeq;
	
	@Column(name = "PYMENT_CCY_RATE")
	private BigDecimal ccyRate;
	
	
	@Column(name = "PYMENT_DATE")
	private Date paymentDate;
	
	@Column(name = "MTRY_SYSSEQ")
	private Long maturitySysSeq;
	
	@Column(name = "DL_BALANCE_AMT")
	private BigDecimal dealBalanceAmt;
	
	@Column(name = "DL_BALANCE_AMT_CV")
	private BigDecimal dealBalanceAmtCV;
	
	@Column(name = "IS_EFT_MODIFY")
	private Integer isEffectsModified;
			
	@Column(name = "STATUS")
	private long status;
	
	@Column(name = "VERSION_NO")
	private int versionNo;
	
	
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transactionModel;
	
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_PB_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;
	
	
	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel sysDealtypeModel;
	
	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "MTRY_SYSSEQ", referencedColumnName = "MTRY_SYSSEQ", insertable = false, updatable = false)
	private MaturityScheduleModel marutityScheduleModel;
	
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
			
	
	

	public Long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}


	public String getPaymentRefNo() {
		return paymentRefNo;
	}


	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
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


	public SysDealtypeModel getSysDealtypeModel() {
		return sysDealtypeModel;
	}


	public void setSysDealtypeModel(SysDealtypeModel sysDealtypeModel) {
		this.sysDealtypeModel = sysDealtypeModel;
	}

	public BigDecimal getPaymentAmt() {
		return paymentAmt;
	}


	public void setPaymentAmt(BigDecimal paymentAmt) {
		this.paymentAmt = paymentAmt;
	}


	


	public BigDecimal getPaymentAmtCV() {
		return paymentAmtCV;
	}


	public void setPaymentAmtCV(BigDecimal paymentAmtCV) {
		this.paymentAmtCV = paymentAmtCV;
	}


	public Long getCcySysSeq() {
		return ccySysSeq;
	}


	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}


	public BigDecimal getCcyRate() {
		return ccyRate;
	}


	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}


	public Date getPaymentDate() {
		return paymentDate;
	}


	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}


	public Long getMaturitySysSeq() {
		return maturitySysSeq;
	}


	public void setMaturitySysSeq(Long maturitySysSeq) {
		this.maturitySysSeq = maturitySysSeq;
	}


	public BigDecimal getDealBalanceAmt() {
		return dealBalanceAmt;
	}


	public void setDealBalanceAmt(BigDecimal dealBalanceAmt) {
		this.dealBalanceAmt = dealBalanceAmt;
	}


	public BigDecimal getDealBalanceAmtCV() {
		return dealBalanceAmtCV;
	}


	public void setDealBalanceAmtCV(BigDecimal dealBalanceAmtCV) {
		this.dealBalanceAmtCV = dealBalanceAmtCV;
	}


	public Integer getIsEffectsModified() {
		return isEffectsModified;
	}


	public void setIsEffectsModified(Integer isEffectsModified) {
		this.isEffectsModified = isEffectsModified;
	}


	public long getStatus() {
		return status;
	}


	public void setStatus(long status) {
		this.status = status;
	}


	public int getVersionNo() {
		return versionNo;
	}


	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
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


	public MaturityScheduleModel getMarutityScheduleModel() {
		return marutityScheduleModel;
	}


	public void setMarutityScheduleModel(MaturityScheduleModel marutityScheduleModel) {
		this.marutityScheduleModel = marutityScheduleModel;
	}


	public StatusModel getStatusModel() {
		return statusModel;
	}


	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}



	
}
