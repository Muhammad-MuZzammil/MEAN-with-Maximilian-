package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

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
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.currency.CurrencyModel;


/**
 * @author M. ALI
 *
 */

@Entity
@Table(name = "AGR_LMT_UV", schema = "crlmtadmin")

public class AgreementLimitUVModel extends BaseModel{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "AGR_LMT_SYSSEQ")
	private Long sysSeq;

	@Column(name = "AGR_PRODTYPE")
	private Integer prodType;
	

	@Column(name = "AGR_CODE")
	private String agreementCode;
	
	@Column(name = "AGR_NAME")
	private String agreementName;
	
	@Column(name = "CRTION_DT")
	private Date createDate;
	
	@Column(name = "EFETV_DT")
	private Date effectiveDate;
	
	@Column(name = "AGR_PRIORTY")
	private Integer agreementPriority;

	@Column(name = "AGR_CCY_SYSSEQ")
	private long agreementCcy;

	@ManyToOne(optional = true)
	@JoinColumn(name = "AGR_CCY_SYSSEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currencyModelAgrCcy;
	
	
	@Column(name = "AGR_AMT")
	private BigDecimal agreementAmount;
	
	@Column(name = "AGR_AMT_CV")
	private BigDecimal agreementAmountCV;
	
	
	@Column(name = "REV_DT")
	private Date reviewDate;	
	
	@Column(name = "EXP_DT")
	private Date expiryDate;		
	
	@Column(name = "AGR_PRIORTY_NO")
	private Integer agreementPriorityNo;

	@Column(name = "AGR_CCY_RATE")
	private BigDecimal agreementCcyRate;
	
	@Column(name = "DEAL_UP_TENOR")
	private Long dealUpTenor;
	
	@Column(name = "DEEAL_UP_TENOR_TYPE")
	private String dealUpTenorType;
	
	@Column(name = "MIN_EXP_AMT")
	private BigDecimal minExposureAmt;
	
	@Column(name = "MIN_EXP_AMT_CCY")
	private long minExposureCcy;
	@ManyToOne(optional = true)
	@JoinColumn(name = "MIN_EXP_AMT_CCY", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currencyModelMinExpAmtCcy;	
	
	@Column(name = "MIN_EXP_AMT_CV")
	private BigDecimal minExposureAmtCV;
	
	@Column(name = "BNK_SHR_PCNT")
	private BigDecimal bankSharePcnt;
	
	@Column(name = "FEE_BASIS")
	private Integer feeBasis;

	@Column(name = "STATUS")
	private int status;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
	@Column (name ="VERSION_NO")
	private int versionNo;
	
	@Column (name ="BRK_BNK")
	private Long brockBank;
	
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "BRK_BNK", referencedColumnName = "CB_SYS_SEQ", insertable = false, updatable = false)
	private CounterPartyModel counterPartyModel;
	
	@Column (name ="BRK_LOC")
	private String brockLocation;
	
	@Column (name ="BRK_EMAIL")
	private String brockEmail;
	
	@Column (name ="BRK_ADD")
	private String brockAddrss;
	
	@Column (name ="BRK_PHON")
	private String brockPhone;
	
	@Column (name ="INVSTR_NOTE_DAYS")
	private Integer notifyInvestorNoOfDays;
	
	@Column (name ="NOTE_AFTR_DAYS")
	private Integer genNoteAfterNoOfDays;
	
	@Column (name ="ADMN_COMMENT")
	private String adminComments;
	
	@Column (name ="GENRL_RES")
	private String genRestrictions;
	
	@Column (name ="EXCEP_RES")
	private String excepRestrictions;	
	
	@Column(name = "INVSTR_SHARE")
	private BigDecimal invstrShare;	

	@Column(name = "APPFEE_BPS")
	private BigDecimal appFeeBPS;
	
	@Column(name = "BROK_COMMENTS")
	private String brockComments;
	
	@Column(name = "DEAL_AGREMENT")
	private Integer dealAgreement;

	@Column(name = "GLBL_INT_AMT")
	private BigDecimal globalInternalAmount;

	@Column(name = "GLBL_INT_AMT_CV")
	private BigDecimal globalInternalAmountCV;
	
	
	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Integer getProdType() {
		return prodType;
	}

	public void setProdType(Integer prodType) {
		this.prodType = prodType;
	}

	public String getAgreementCode() {
		return agreementCode;
	}

	public void setAgreementCode(String agreementCode) {
		this.agreementCode = agreementCode;
	}

	public String getAgreementName() {
		return agreementName;
	}

	public void setAgreementName(String agreementName) {
		this.agreementName = agreementName;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public Integer getAgreementPriority() {
		return agreementPriority;
	}

	public void setAgreementPriority(Integer agreementPriority) {
		this.agreementPriority = agreementPriority;
	}

	public long getAgreementCcy() {
		return agreementCcy;
	}

	public void setAgreementCcy(long agreementCcy) {
		this.agreementCcy = agreementCcy;
	}

	public CurrencyModel getCurrencyModelAgrCcy() {
		return currencyModelAgrCcy;
	}

	public void setCurrencyModelAgrCcy(CurrencyModel currencyModelAgrCcy) {
		this.currencyModelAgrCcy = currencyModelAgrCcy;
	}

	public BigDecimal getAgreementAmount() {
		return agreementAmount;
	}

	public void setAgreementAmount(BigDecimal agreementAmount) {
		this.agreementAmount = agreementAmount;
	}

	
	public BigDecimal getAgreementAmountCV() {
		return agreementAmountCV;
	}

	public void setAgreementAmountCV(BigDecimal agreementAmountCV) {
		this.agreementAmountCV = agreementAmountCV;
	}

	public Date getReviewDate() {
		return reviewDate;
	}

	public void setReviewDate(Date reviewDate) {
		this.reviewDate = reviewDate;
	}

	
	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Integer getAgreementPriorityNo() {
		return agreementPriorityNo;
	}

	public void setAgreementPriorityNo(Integer agreementPriorityNo) {
		this.agreementPriorityNo = agreementPriorityNo;
	}

	public BigDecimal getAgreementCcyRate() {
		return agreementCcyRate;
	}

	public void setAgreementCcyRate(BigDecimal agreementCcyRate) {
		this.agreementCcyRate = agreementCcyRate;
	}

	public Long getDealUpTenor() {
		return dealUpTenor;
	}

	public void setDealUpTenor(Long dealUpTenor) {
		this.dealUpTenor = dealUpTenor;
	}

	public String getDealUpTenorType() {
		return dealUpTenorType;
	}

	public void setDealUpTenorType(String dealUpTenorType) {
		this.dealUpTenorType = dealUpTenorType;
	}

	public BigDecimal getMinExposureAmt() {
		return minExposureAmt;
	}

	public void setMinExposureAmt(BigDecimal minExposureAmt) {
		this.minExposureAmt = minExposureAmt;
	}

	public long getMinExposureCcy() {
		return minExposureCcy;
	}

	public void setMinExposureCcy(long minExposureCcy) {
		this.minExposureCcy = minExposureCcy;
	}

	public CurrencyModel getCurrencyModelMinExpAmtCcy() {
		return currencyModelMinExpAmtCcy;
	}

	public void setCurrencyModelMinExpAmtCcy(CurrencyModel currencyModelMinExpAmtCcy) {
		this.currencyModelMinExpAmtCcy = currencyModelMinExpAmtCcy;
	}

	public BigDecimal getMinExposureAmtCV() {
		return minExposureAmtCV;
	}

	public void setMinExposureAmtCV(BigDecimal minExposureAmtCV) {
		this.minExposureAmtCV = minExposureAmtCV;
	}

	public BigDecimal getBankSharePcnt() {
		return bankSharePcnt;
	}

	public void setBankSharePcnt(BigDecimal bankSharePcnt) {
		this.bankSharePcnt = bankSharePcnt;
	}

	public Integer getFeeBasis() {
		return feeBasis;
	}

	public void setFeeBasis(Integer feeBasis) {
		this.feeBasis = feeBasis;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public Long getBrockBank() {
		return brockBank;
	}

	public void setBrockBank(Long brockBank) {
		this.brockBank = brockBank;
	}

	public CounterPartyModel getCounterPartyModel() {
		return counterPartyModel;
	}

	public void setCounterPartyModel(CounterPartyModel counterPartyModel) {
		this.counterPartyModel = counterPartyModel;
	}

	public String getBrockLocation() {
		return brockLocation;
	}

	public void setBrockLocation(String brockLocation) {
		this.brockLocation = brockLocation;
	}

	public String getBrockEmail() {
		return brockEmail;
	}

	public void setBrockEmail(String brockEmail) {
		this.brockEmail = brockEmail;
	}

	public String getBrockAddrss() {
		return brockAddrss;
	}

	public void setBrockAddrss(String brockAddrss) {
		this.brockAddrss = brockAddrss;
	}

	public String getBrockPhone() {
		return brockPhone;
	}

	public void setBrockPhone(String brockPhone) {
		this.brockPhone = brockPhone;
	}

	public Integer getNotifyInvestorNoOfDays() {
		return notifyInvestorNoOfDays;
	}

	public void setNotifyInvestorNoOfDays(Integer notifyInvestorNoOfDays) {
		this.notifyInvestorNoOfDays = notifyInvestorNoOfDays;
	}

	public Integer getGenNoteAfterNoOfDays() {
		return genNoteAfterNoOfDays;
	}

	public void setGenNoteAfterNoOfDays(Integer genNoteAfterNoOfDays) {
		this.genNoteAfterNoOfDays = genNoteAfterNoOfDays;
	}

	public String getAdminComments() {
		return adminComments;
	}

	public void setAdminComments(String adminComments) {
		this.adminComments = adminComments;
	}

	public String getGenRestrictions() {
		return genRestrictions;
	}

	public void setGenRestrictions(String genRestrictions) {
		this.genRestrictions = genRestrictions;
	}

	public String getExcepRestrictions() {
		return excepRestrictions;
	}

	public void setExcepRestrictions(String excepRestrictions) {
		this.excepRestrictions = excepRestrictions;
	}

	public BigDecimal getInvstrShare() {
		return invstrShare;
	}

	public void setInvstrShare(BigDecimal invstrShare) {
		this.invstrShare = invstrShare;
	}

	public BigDecimal getAppFeeBPS() {
		return appFeeBPS;
	}

	public void setAppFeeBPS(BigDecimal appFeeBPS) {
		this.appFeeBPS = appFeeBPS;
	}

	public String getBrockComments() {
		return brockComments;
	}

	public void setBrockComments(String brockComments) {
		this.brockComments = brockComments;
	}

	public Integer getDealAgreement() {
		return dealAgreement;
	}

	public void setDealAgreement(Integer dealAgreement) {
		this.dealAgreement = dealAgreement;
	}

	public BigDecimal getGlobalInternalAmount() {
		return globalInternalAmount;
	}

	public void setGlobalInternalAmount(BigDecimal globalInternalAmount) {
		this.globalInternalAmount = globalInternalAmount;
	}

	public BigDecimal getGlobalInternalAmountCV() {
		return globalInternalAmountCV;
	}

	public void setGlobalInternalAmountCV(BigDecimal globalInternalAmountCV) {
		this.globalInternalAmountCV = globalInternalAmountCV;
	}

	
	

	
}
