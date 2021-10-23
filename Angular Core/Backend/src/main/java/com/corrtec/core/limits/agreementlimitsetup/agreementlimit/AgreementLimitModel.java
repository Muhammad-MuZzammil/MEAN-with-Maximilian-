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
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureParameter;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.currency.CurrencyModel;


/**
 * @author M. ALI
 *
 */

@NamedStoredProcedureQueries({
	@NamedStoredProcedureQuery(
		name = AgreementLimitModel.SEARCH_APP_AGREEMENT_LOOKUP, 
		procedureName = "CORRRISKADMIN.SEARCH_APP_CONTG_AGR", 
		resultClasses = AgreementLimitModel.class,
		parameters = {
					@StoredProcedureParameter(type = Long.class, name = "V_TRX_SYS_SEQ", mode = ParameterMode.IN),
					@StoredProcedureParameter(type = Integer.class, name = "V_DL_TYPE_SYS_SEQ", mode = ParameterMode.IN),
					@StoredProcedureParameter(type = void.class, name = "P_AGREEMENT_SET", mode = ParameterMode.REF_CURSOR),
					@StoredProcedureParameter(type = Long.class, name = "V_ORETVAL", mode = ParameterMode.OUT) 
			}
	)})		 

@Entity
@Table(name = "AGR_LMT", schema = "crlmtadmin")
public class AgreementLimitModel extends BaseModel{
	
	public static final String SEARCH_APP_AGREEMENT_LOOKUP = "SEARCH_APP_AGREEMENT_LOOKUP";
	
	@Id
	// // // @GeneratedValue(strategy = GenerationType.AUTO)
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

	public CounterPartyModel getCounterPartyModel() {
		return counterPartyModel;
	}

	public void setCounterPartyModel(CounterPartyModel counterPartyModel) {
		this.counterPartyModel = counterPartyModel;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((adminComments == null) ? 0 : adminComments.hashCode());
		result = prime * result + ((agreementAmount == null) ? 0 : agreementAmount.hashCode());
		result = prime * result + ((agreementAmountCV == null) ? 0 : agreementAmountCV.hashCode());
		result = prime * result + (int) (agreementCcy ^ (agreementCcy >>> 32));
		result = prime * result + ((agreementCcyRate == null) ? 0 : agreementCcyRate.hashCode());
		result = prime * result + ((agreementCode == null) ? 0 : agreementCode.hashCode());
		result = prime * result + ((agreementName == null) ? 0 : agreementName.hashCode());
		result = prime * result + ((agreementPriority == null) ? 0 : agreementPriority.hashCode());
		result = prime * result + ((agreementPriorityNo == null) ? 0 : agreementPriorityNo.hashCode());
		result = prime * result + ((appFeeBPS == null) ? 0 : appFeeBPS.hashCode());
		result = prime * result + ((bankSharePcnt == null) ? 0 : bankSharePcnt.hashCode());
		result = prime * result + ((brockAddrss == null) ? 0 : brockAddrss.hashCode());
		result = prime * result + ((brockBank == null) ? 0 : brockBank.hashCode());
		result = prime * result + ((brockComments == null) ? 0 : brockComments.hashCode());
		result = prime * result + ((brockEmail == null) ? 0 : brockEmail.hashCode());
		result = prime * result + ((brockLocation == null) ? 0 : brockLocation.hashCode());
		result = prime * result + ((brockPhone == null) ? 0 : brockPhone.hashCode());
		result = prime * result + ((counterPartyModel == null) ? 0 : counterPartyModel.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((currencyModelAgrCcy == null) ? 0 : currencyModelAgrCcy.hashCode());
		result = prime * result + ((currencyModelMinExpAmtCcy == null) ? 0 : currencyModelMinExpAmtCcy.hashCode());
		result = prime * result + ((dealAgreement == null) ? 0 : dealAgreement.hashCode());
		result = prime * result + ((dealUpTenor == null) ? 0 : dealUpTenor.hashCode());
		result = prime * result + ((dealUpTenorType == null) ? 0 : dealUpTenorType.hashCode());
		result = prime * result + ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result + ((excepRestrictions == null) ? 0 : excepRestrictions.hashCode());
		result = prime * result + ((expiryDate == null) ? 0 : expiryDate.hashCode());
		result = prime * result + ((feeBasis == null) ? 0 : feeBasis.hashCode());
		result = prime * result + ((genNoteAfterNoOfDays == null) ? 0 : genNoteAfterNoOfDays.hashCode());
		result = prime * result + ((genRestrictions == null) ? 0 : genRestrictions.hashCode());
		result = prime * result + ((invstrShare == null) ? 0 : invstrShare.hashCode());
		result = prime * result + ((minExposureAmt == null) ? 0 : minExposureAmt.hashCode());
		result = prime * result + ((minExposureAmtCV == null) ? 0 : minExposureAmtCV.hashCode());
		result = prime * result + (int) (minExposureCcy ^ (minExposureCcy >>> 32));
		result = prime * result + ((notifyInvestorNoOfDays == null) ? 0 : notifyInvestorNoOfDays.hashCode());
		result = prime * result + ((prodType == null) ? 0 : prodType.hashCode());
		result = prime * result + ((reviewDate == null) ? 0 : reviewDate.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
		result = prime * result + versionNo;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		AgreementLimitModel other = (AgreementLimitModel) obj;
		if (adminComments == null) {
			if (other.adminComments != null)
				return false;
		} else if (!adminComments.equals(other.adminComments))
			return false;
		if (agreementAmount == null) {
			if (other.agreementAmount != null)
				return false;
		} else if (!agreementAmount.equals(other.agreementAmount))
			return false;
		if (agreementAmountCV == null) {
			if (other.agreementAmountCV != null)
				return false;
		} else if (!agreementAmountCV.equals(other.agreementAmountCV))
			return false;
		if (agreementCcy != other.agreementCcy)
			return false;
		if (agreementCcyRate == null) {
			if (other.agreementCcyRate != null)
				return false;
		} else if (!agreementCcyRate.equals(other.agreementCcyRate))
			return false;
		if (agreementCode == null) {
			if (other.agreementCode != null)
				return false;
		} else if (!agreementCode.equals(other.agreementCode))
			return false;
		if (agreementName == null) {
			if (other.agreementName != null)
				return false;
		} else if (!agreementName.equals(other.agreementName))
			return false;
		if (agreementPriority == null) {
			if (other.agreementPriority != null)
				return false;
		} else if (!agreementPriority.equals(other.agreementPriority))
			return false;
		if (agreementPriorityNo == null) {
			if (other.agreementPriorityNo != null)
				return false;
		} else if (!agreementPriorityNo.equals(other.agreementPriorityNo))
			return false;
		if (appFeeBPS == null) {
			if (other.appFeeBPS != null)
				return false;
		} else if (!appFeeBPS.equals(other.appFeeBPS))
			return false;
		if (bankSharePcnt == null) {
			if (other.bankSharePcnt != null)
				return false;
		} else if (!bankSharePcnt.equals(other.bankSharePcnt))
			return false;
		if (brockAddrss == null) {
			if (other.brockAddrss != null)
				return false;
		} else if (!brockAddrss.equals(other.brockAddrss))
			return false;
		if (brockBank == null) {
			if (other.brockBank != null)
				return false;
		} else if (!brockBank.equals(other.brockBank))
			return false;
		if (brockComments == null) {
			if (other.brockComments != null)
				return false;
		} else if (!brockComments.equals(other.brockComments))
			return false;
		if (brockEmail == null) {
			if (other.brockEmail != null)
				return false;
		} else if (!brockEmail.equals(other.brockEmail))
			return false;
		if (brockLocation == null) {
			if (other.brockLocation != null)
				return false;
		} else if (!brockLocation.equals(other.brockLocation))
			return false;
		if (brockPhone == null) {
			if (other.brockPhone != null)
				return false;
		} else if (!brockPhone.equals(other.brockPhone))
			return false;
		if (counterPartyModel == null) {
			if (other.counterPartyModel != null)
				return false;
		} else if (!counterPartyModel.equals(other.counterPartyModel))
			return false;
		if (createDate == null) {
			if (other.createDate != null)
				return false;
		} else if (!createDate.equals(other.createDate))
			return false;
		if (currencyModelAgrCcy == null) {
			if (other.currencyModelAgrCcy != null)
				return false;
		} else if (!currencyModelAgrCcy.equals(other.currencyModelAgrCcy))
			return false;
		if (currencyModelMinExpAmtCcy == null) {
			if (other.currencyModelMinExpAmtCcy != null)
				return false;
		} else if (!currencyModelMinExpAmtCcy.equals(other.currencyModelMinExpAmtCcy))
			return false;
		if (dealAgreement == null) {
			if (other.dealAgreement != null)
				return false;
		} else if (!dealAgreement.equals(other.dealAgreement))
			return false;
		if (dealUpTenor == null) {
			if (other.dealUpTenor != null)
				return false;
		} else if (!dealUpTenor.equals(other.dealUpTenor))
			return false;
		if (dealUpTenorType == null) {
			if (other.dealUpTenorType != null)
				return false;
		} else if (!dealUpTenorType.equals(other.dealUpTenorType))
			return false;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (excepRestrictions == null) {
			if (other.excepRestrictions != null)
				return false;
		} else if (!excepRestrictions.equals(other.excepRestrictions))
			return false;
		if (expiryDate == null) {
			if (other.expiryDate != null)
				return false;
		} else if (!expiryDate.equals(other.expiryDate))
			return false;
		if (feeBasis == null) {
			if (other.feeBasis != null)
				return false;
		} else if (!feeBasis.equals(other.feeBasis))
			return false;
		if (genNoteAfterNoOfDays == null) {
			if (other.genNoteAfterNoOfDays != null)
				return false;
		} else if (!genNoteAfterNoOfDays.equals(other.genNoteAfterNoOfDays))
			return false;
		if (genRestrictions == null) {
			if (other.genRestrictions != null)
				return false;
		} else if (!genRestrictions.equals(other.genRestrictions))
			return false;
		if (invstrShare == null) {
			if (other.invstrShare != null)
				return false;
		} else if (!invstrShare.equals(other.invstrShare))
			return false;
		if (minExposureAmt == null) {
			if (other.minExposureAmt != null)
				return false;
		} else if (!minExposureAmt.equals(other.minExposureAmt))
			return false;
		if (minExposureAmtCV == null) {
			if (other.minExposureAmtCV != null)
				return false;
		} else if (!minExposureAmtCV.equals(other.minExposureAmtCV))
			return false;
		if (minExposureCcy != other.minExposureCcy)
			return false;
		if (notifyInvestorNoOfDays == null) {
			if (other.notifyInvestorNoOfDays != null)
				return false;
		} else if (!notifyInvestorNoOfDays.equals(other.notifyInvestorNoOfDays))
			return false;
		if (prodType == null) {
			if (other.prodType != null)
				return false;
		} else if (!prodType.equals(other.prodType))
			return false;
		if (reviewDate == null) {
			if (other.reviewDate != null)
				return false;
		} else if (!reviewDate.equals(other.reviewDate))
			return false;
		if (status != other.status)
			return false;
		if (statusModel == null) {
			if (other.statusModel != null)
				return false;
		} else if (!statusModel.equals(other.statusModel))
			return false;
		if (sysSeq == null) {
			if (other.sysSeq != null)
				return false;
		} else if (!sysSeq.equals(other.sysSeq))
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}

	
	

	
}
