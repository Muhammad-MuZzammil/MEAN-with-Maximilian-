package com.corrtec.corrrisk.maturityschedule;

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

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

@Entity
@Table(name = "MTRTY_SCH", schema="corrriskadmin")
public class MaturityScheduleModel {


	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "MTRY_SYSSEQ")
	private Long sysSeq;
	
	@Column(name = "MTRY_REFNO")
	private String maturityRefNo;
	
	@Column(name = "SEQNO")
	private Integer seqNo;
	
	@Column(name =	"TRX_SYS_SEQ")
	private Long trxSysSeq;
	
	
	@Column(name = "TRX_PB_SYS_SEQ")
	private Long partBoughtSysSeq;
	
	@Column(name = "DL_TYPE_SYS_SEQ")
	private Long dealTypeSysSeq;
	
	
	@Column(name = "MTRY_TYPE")
	private Long maturityType;
	
	@Column(name = "CCY_SYS_SEQ")
	private Long ccySysSeq;
	
	@Column(name = "CCY_RATE")
	private BigDecimal ccyRate;
	
	@Column(name = "RSK_AMT")
	private BigDecimal riskAmt;
	
	@Column(name = "RSK_AMT_CV")
	private BigDecimal riskAmtCV;
	
	@Column(name = "MTRY_DATE")
	private Date maturityDate;
	
	
	@Column(name = "COMENTS")
	private String comments;
	
	@Column(name = "GRCE_DAYS")
	private Integer graceDays;
	
	@Column(name = "PROD_SYS_SEQ")
	private Long prodSysSeq;
	
	@Column(name = "VAL_DATE")
	private Date valueDate;
	
	@Column(name = "EXPCTD_PAY_DATE")
	private Date expPaymentDate;
	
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
	
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "PROD_SYS_SEQ", referencedColumnName = "PRD_SYS_SEQ", insertable = false, updatable = false)
	private ProductModel productModel;
	
	
	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getMaturityRefNo() {
		return maturityRefNo;
	}

	public void setMaturityRefNo(String maturityRefNo) {
		this.maturityRefNo = maturityRefNo;
	}

	public Integer getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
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

	public Long getMaturityType() {
		return maturityType;
	}

	public void setMaturityType(Long maturityType) {
		this.maturityType = maturityType;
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

	public BigDecimal getRiskAmt() {
		return riskAmt;
	}

	public void setRiskAmt(BigDecimal riskAmt) {
		this.riskAmt = riskAmt;
	}

	public BigDecimal getRiskAmtCV() {
		return riskAmtCV;
	}

	public void setRiskAmtCV(BigDecimal riskAmtCV) {
		this.riskAmtCV = riskAmtCV;
	}

	public Date getMaturityDate() {
		return maturityDate;
	}

	public void setMaturityDate(Date maturityDate) {
		this.maturityDate = maturityDate;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Integer getGraceDays() {
		return graceDays;
	}

	public void setGraceDays(Integer graceDays) {
		this.graceDays = graceDays;
	}

	public Long getProdSysSeq() {
		return prodSysSeq;
	}

	public void setProdSysSeq(Long prodSysSeq) {
		this.prodSysSeq = prodSysSeq;
	}

	public Date getValueDate() {
		return valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	public Date getExpPaymentDate() {
		return expPaymentDate;
	}

	public void setExpPaymentDate(Date expPaymentDate) {
		this.expPaymentDate = expPaymentDate;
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

	public SysDealtypeModel getSysDealtypeModel() {
		return sysDealtypeModel;
	}

	public void setSysDealtypeModel(SysDealtypeModel sysDealtypeModel) {
		this.sysDealtypeModel = sysDealtypeModel;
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

	public ProductModel getProductModel() {
		return productModel;
	}

	public void setProductModel(ProductModel productModel) {
		this.productModel = productModel;
	}
	

	
	
}
