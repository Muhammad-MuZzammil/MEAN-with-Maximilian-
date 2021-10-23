package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import javax.persistence.Column;
import javax.persistence.Id;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

/**
 * @author M. ALI
 *
 */

@SuppressWarnings("serial")

public class AgreementLimitDto implements Serializable {

	private Long sysSeq;
	private Integer prodType;
	private String agreementCode;
	private String agreementName;
	private Date createDate;
	private Date effectiveDate;
	private Integer agreementPriority;
	private long agreementCcy;
	private String agreementCcyCode;
	private BigDecimal agreementAmount;
	private BigDecimal agreementAmountCV;
	private Date reviewDate;
	private Date expiryDate; 
	private Integer agreementPriorityNo;	
	private BigDecimal agreementCcyRate;
	private Long dealUpTenor;
	private String dealUpTenorType;
	private BigDecimal minExposureAmt;
	private long minExposureCcy;
	private String minExposureCcyCode;
	private BigDecimal minExposureAmtCV;
	private BigDecimal bankSharePcnt;
	private Integer feeBasis;
	private int status;
	private String statusDescr;
	private int versionNo;
	
	private Long brockBank;
	private String brockLocation;
	private String brockEmail;
	private String brockAddrss;
	private String brockPhone;
	private Integer notifyInvestorNoOfDays;
	private Integer genNoteAfterNoOfDays;
	private String adminComments;
	private String genRestrictions;
	private String excepRestrictions;	
	
	private BigDecimal invstrShare;	
	private BigDecimal appFeeBPS;
	private String brockCode ;
	
	private String brockComments;
	private Integer dealAgreement;
	
	private BigDecimal globalInternalAmount;
	private BigDecimal globalInternalAmountCV;

	
	public AgreementLimitDto() {

	}

   	
	public AgreementLimitDto(Long sysSeq, Integer prodType, String agreementCode, String agreementName, Date createDate,
			Date effectiveDate, Integer agreementPriority, long agreementCcy, String agreementCcyCode,
			BigDecimal agreementAmount, BigDecimal agreementAmountCV, Date reviewDate, Date expiryDate,
			Integer agreementPriorityNo, BigDecimal agreementCcyRate, Long dealUpTenor, String dealUpTenorType,
			BigDecimal minExposureAmt, long minExposureCcy, String minExposureCcyCode, BigDecimal minExposureAmtCV,
			BigDecimal bankSharePcnt, Integer feeBasis, int status, String statusDescr, int versionNo, Long brockBank,
			String brockLocation, String brockEmail, String brockAddrss, String brockPhone,
			Integer notifyInvestorNoOfDays, Integer genNoteAfterNoOfDays, String adminComments, String genRestrictions,
			String excepRestrictions, BigDecimal invstrShare, BigDecimal appFeeBPS, String brockCode, String brockComments, Integer dealAgreement,
			BigDecimal globalInternalAmount, BigDecimal globalInternalAmountCV) {
		super();
		this.sysSeq = sysSeq;
		this.prodType = prodType;
		this.agreementCode = agreementCode;
		this.agreementName = agreementName;
		this.createDate = createDate;
		this.effectiveDate = effectiveDate;
		this.agreementPriority = agreementPriority;
		this.agreementCcy = agreementCcy;
		this.agreementCcyCode = agreementCcyCode;
		this.agreementAmount = agreementAmount;
		this.agreementAmountCV = agreementAmountCV;
		this.reviewDate = reviewDate;
		this.expiryDate = expiryDate;
		this.agreementPriorityNo = agreementPriorityNo;
		this.agreementCcyRate = agreementCcyRate;
		this.dealUpTenor = dealUpTenor;
		this.dealUpTenorType = dealUpTenorType;
		this.minExposureAmt = minExposureAmt;
		this.minExposureCcy = minExposureCcy;
		this.minExposureCcyCode = minExposureCcyCode;
		this.minExposureAmtCV = minExposureAmtCV;
		this.bankSharePcnt = bankSharePcnt;
		this.feeBasis = feeBasis;
		this.status = status;
		this.statusDescr = statusDescr;
		this.versionNo = versionNo;
		this.brockBank = brockBank;
		this.brockLocation = brockLocation;
		this.brockEmail = brockEmail;
		this.brockAddrss = brockAddrss;
		this.brockPhone = brockPhone;
		this.notifyInvestorNoOfDays = notifyInvestorNoOfDays;
		this.genNoteAfterNoOfDays = genNoteAfterNoOfDays;
		this.adminComments = adminComments;
		this.genRestrictions = genRestrictions;
		this.excepRestrictions = excepRestrictions;
		this.invstrShare = invstrShare;
		this.appFeeBPS = appFeeBPS;
		this.brockCode = brockCode;
		this.brockComments = brockComments;
		this.dealAgreement = dealAgreement;
		this.globalInternalAmount = globalInternalAmount;
		this.globalInternalAmountCV = globalInternalAmountCV;
	}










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


	public String getAgreementCcyCode() {
		return agreementCcyCode;
	}


	public void setAgreementCcyCode(String agreementCcyCode) {
		this.agreementCcyCode = agreementCcyCode;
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


	public String getMinExposureCcyCode() {
		return minExposureCcyCode;
	}


	public void setMinExposureCcyCode(String minExposureCcyCode) {
		this.minExposureCcyCode = minExposureCcyCode;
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



	public String getStatusDescr() {
		return statusDescr;
	}



	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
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










	public String getBrockCode() {
		return brockCode;
	}










	public void setBrockCode(String brockCode) {
		this.brockCode = brockCode;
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

	