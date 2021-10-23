package com.corrtec.corrrisk.violations.common.cust;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.core.configuration.businessPolicy.actortype.SysActortypeModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.corrrisk.violations.common.LimitMasterViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;

/**
 * The persistent class for the DL_VIOLATION_CB_LIMIT database table.
 * 
 * @author Asad Sheikh
 *
 */

@Entity
@Table(schema = "corrriskadmin", name = "DL_VIOLATION_CB_LIMIT")
public class CustLimitViolationModel extends LimitMasterViolationModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private long custLimitViolationSysSeq;

	@Column(name = "CB_LIMIT_SYS_SEQ", nullable = false, precision = 10)
	private long cbLimitSysSeq;

	@Column(name = "CB_SYS_SEQ", nullable = false, precision = 10)
	private long cbSysSeq;

	@Column(name = "CCY_RATE", nullable = false, precision = 16, scale = 9)
	private BigDecimal ccyRate;

	@Column(name = "CCY_SYS_SEQ", nullable = false)
	private long ccySysSeq;

	@Column(name = "CU_SYS_SEQ", nullable = false, precision = 10)
	private long cuSysSeq;

	@Column(name = "EXP_DT")
	private Date expiryDate;

	@Column(name = "EXPIRE_ON")
	private Date expireOn;

	@Column(name = "IS_AUTO_APP_ALLOW", nullable = false, precision = 1)
	private Byte isAutoAppAllow;

	@Column(name = "IS_AUTO_LIQD", nullable = false, precision = 1)
	private Byte isAutoLiqd;

	@Column(name = "IS_EXP_DT_VL", nullable = false)
	private Byte isExpiryDateViolation;

	@Column(name = "IS_RESTRICT", nullable = false, precision = 1)
	private Byte isRestrict;

	@Column(name = "IS_RESTRTED_VL", nullable = false, precision = 1)
	private Byte isRestrictedViolation;

	@Column(name = "IS_RSTR_VL", nullable = false)
	private Byte isExcRestrictionViolation;

	@Column(name = "IS_STATUS_VL", nullable = false, precision = 1)
	private Byte isStatusViolation;

	@Column(name = "IS_UNLMTD", nullable = false, precision = 1)
	private Byte isUnlimited;

	@Column(name = "LE_SYS_SEQ", nullable = false, precision = 10)
	private int leSysSeq;

	@Column(name = "ACTOR_TYPE_SYS_SEQ", nullable = false, precision = 10)
	private Long actorTypeSysSeq;

	@Column(name = "LMT_COMMENTS", length = 4000)
	private String lmtComments;

	@Column(name = "LMT_GEN_RESTRC", length = 4000)
	private String lmtGenRestrc;

	@Column(name = "LMT_NATURE", precision = 2)
	private BigDecimal lmtNature;

	@Column(name = "LMT_STD_RESTRC", length = 4000)
	private String lmtStdRestrc;

	@Column(name = "REVIEW_ON")
	private Date reviewOn;

	@Column(nullable = false, precision = 10)
	private int status;

	@Column(name = "VERSION_NO", precision = 10)
	private int versionNo;

	@Column(name = "IS_REPORT")
	private Byte isReport;

	@Column(name = "COMTD_LMT_CCYSYSSEQ")
	private Integer committedLimitCcySysSeq;

	@Column(name = "COMTD_LMT_CCYSRATE")
	private BigDecimal committedLimitCcyRate;

	@Column(name = "COMTD_LMT_AMT")
	private BigDecimal committedLimitAmt;

	@Column(name = "COMTD_LMT_AMTCV")
	private BigDecimal committedLimitAmtCV;

	@Column(name = "COMTD_LMT_COMENT")
	private String committedLimitComments;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_VIOLATION_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DealViolationModel dealViolation;

	@OneToMany(mappedBy = "dealViolationCustLimitModel", cascade = CascadeType.ALL)
	private Set<CustLimitDetailViolationModel> dealViolationCustLimitDetails = new HashSet<>();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTOR_TYPE_SYS_SEQ", nullable = false, insertable = false, updatable = false)
	private SysActortypeModel actorType;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CB_SYS_SEQ", nullable = false, insertable = false, updatable = false)
	private CounterPartyModel counterParty;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "COMTD_LMT_CCYSYSSEQ", nullable = false, insertable = false, updatable = false)
	private CurrencyModel ccyModel;

	public CustLimitViolationModel() {
	}

	public void addCustLimitDetailViolationRow(CustLimitDetailViolationModel violation) {
		this.dealViolationCustLimitDetails.add(violation);
		violation.setDealViolationCustLimitModel(this);
	}

	public void removeCustLimitDetailViolationRow(CustLimitDetailViolationModel violation) {
		this.dealViolationCustLimitDetails.remove(violation);
		violation.setDealViolationCustLimitModel(null);
	}

	public Set<CustLimitDetailViolationModel> getDealViolationCustLimitDetails() {
		return dealViolationCustLimitDetails;
	}

	public void setDealViolationCustLimitDetails(Set<CustLimitDetailViolationModel> deallViolationCustLimitDetails) {
		this.dealViolationCustLimitDetails = deallViolationCustLimitDetails;
	}

	public long getCustLimitViolationSysSeq() {
		return custLimitViolationSysSeq;
	}

	public void setCustLimitViolationSysSeq(long sysSeq) {
		this.custLimitViolationSysSeq = sysSeq;
	}

	public long getCbLimitSysSeq() {
		return cbLimitSysSeq;
	}

	public void setCbLimitSysSeq(long cbLimitSysSeq) {
		this.cbLimitSysSeq = cbLimitSysSeq;
	}

	public long getCbSysSeq() {
		return cbSysSeq;
	}

	public void setCbSysSeq(long cbSysSeq) {
		this.cbSysSeq = cbSysSeq;
	}

	public BigDecimal getCcyRate() {
		return ccyRate;
	}

	public Long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(Long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Date getExpireOn() {
		return expireOn;
	}

	public void setExpireOn(Date expireOn) {
		this.expireOn = expireOn;
	}

	public Byte getIsAutoAppAllow() {
		return isAutoAppAllow;
	}

	public void setIsAutoAppAllow(Byte isAutoAppAllow) {
		this.isAutoAppAllow = isAutoAppAllow;
	}

	public Byte getIsAutoLiqd() {
		return isAutoLiqd;
	}

	public void setIsAutoLiqd(Byte isAutoLiqd) {
		this.isAutoLiqd = isAutoLiqd;
	}

	public Byte getIsExpiryDateViolation() {
		return isExpiryDateViolation;
	}

	public void setIsExpiryDateViolation(Byte isExpiryDateViolation) {
		this.isExpiryDateViolation = isExpiryDateViolation;
	}

	public Byte getIsRestrict() {
		return isRestrict;
	}

	public void setIsRestrict(Byte isRestrict) {
		this.isRestrict = isRestrict;
	}

	public Byte getIsRestrictedViolation() {
		return isRestrictedViolation;
	}

	public void setIsRestrictedViolation(Byte isRestrictedViolation) {
		this.isRestrictedViolation = isRestrictedViolation;
	}

	public Byte getIsExcRestrictionViolation() {
		return isExcRestrictionViolation;
	}

	public void setIsExcRestrictionViolation(Byte isExcRestrictionViolation) {
		this.isExcRestrictionViolation = isExcRestrictionViolation;
	}

	public Byte getIsStatusViolation() {
		return isStatusViolation;
	}

	public void setIsStatusViolation(Byte isStatusViolation) {
		this.isStatusViolation = isStatusViolation;
	}

	public Byte getIsUnlimited() {
		return isUnlimited;
	}

	public void setIsUnlimited(Byte isUnlimited) {
		this.isUnlimited = isUnlimited;
	}

	public int getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(int leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public String getLmtComments() {
		return lmtComments;
	}

	public void setLmtComments(String lmtComments) {
		this.lmtComments = lmtComments;
	}

	public String getLmtGenRestrc() {
		return lmtGenRestrc;
	}

	public void setLmtGenRestrc(String lmtGenRestrc) {
		this.lmtGenRestrc = lmtGenRestrc;
	}

	public BigDecimal getLmtNature() {
		return lmtNature;
	}

	public void setLmtNature(BigDecimal lmtNature) {
		this.lmtNature = lmtNature;
	}

	public String getLmtStdRestrc() {
		return lmtStdRestrc;
	}

	public void setLmtStdRestrc(String lmtStdRestrc) {
		this.lmtStdRestrc = lmtStdRestrc;
	}

	public Date getReviewOn() {
		return reviewOn;
	}

	public void setReviewOn(Date reviewOn) {
		this.reviewOn = reviewOn;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public DealViolationModel getDealViolation() {
		return dealViolation;
	}

	public void setDealViolation(DealViolationModel dealViolation) {
		this.dealViolation = dealViolation;
	}

	public Byte getIsReport() {
		return isReport;
	}

	public void setIsReport(Byte isReport) {
		this.isReport = isReport;
	}

	public Integer getCommittedLimitCcySysSeq() {
		return committedLimitCcySysSeq;
	}

	public void setCommittedLimitCcySysSeq(Integer committedLimitCcySysSeq) {
		this.committedLimitCcySysSeq = committedLimitCcySysSeq;
	}

	public BigDecimal getCommittedLimitCcyRate() {
		return committedLimitCcyRate;
	}

	public void setCommittedLimitCcyRate(BigDecimal committedLimitCcyRate) {
		this.committedLimitCcyRate = committedLimitCcyRate;
	}

	public BigDecimal getCommittedLimitAmt() {
		return committedLimitAmt;
	}

	public void setCommittedLimitAmt(BigDecimal committedLimitAmt) {
		this.committedLimitAmt = committedLimitAmt;
	}

	public BigDecimal getCommittedLimitAmtCV() {
		return committedLimitAmtCV;
	}

	public void setCommittedLimitAmtCV(BigDecimal committedLimitAmtCV) {
		this.committedLimitAmtCV = committedLimitAmtCV;
	}

	public String getCommittedLimitComments() {
		return committedLimitComments;
	}

	public void setCommittedLimitComments(String committedLimitComments) {
		this.committedLimitComments = committedLimitComments;
	}

	public SysActortypeModel getActorType() {
		return actorType;
	}

	public void setActorType(SysActortypeModel actorType) {
		this.actorType = actorType;
	}

	public CounterPartyModel getCounterParty() {
		return counterParty;
	}

	public void setCounterParty(CounterPartyModel counterParty) {
		this.counterParty = counterParty;
	}
	
	
	

	public CurrencyModel getCcyModel() {
		return ccyModel;
	}

	public void setCcyModel(CurrencyModel ccyModel) {
		this.ccyModel = ccyModel;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((actorType == null) ? 0 : actorType.hashCode());
		result = prime * result + ((actorTypeSysSeq == null) ? 0 : actorTypeSysSeq.hashCode());
		result = prime * result + (int) (cbLimitSysSeq ^ (cbLimitSysSeq >>> 32));
		result = prime * result + (int) (cbSysSeq ^ (cbSysSeq >>> 32));
		result = prime * result + ((ccyRate == null) ? 0 : ccyRate.hashCode());
		result = prime * result + (int) (ccySysSeq ^ (ccySysSeq >>> 32));
		result = prime * result + ((committedLimitAmt == null) ? 0 : committedLimitAmt.hashCode());
		result = prime * result + ((committedLimitAmtCV == null) ? 0 : committedLimitAmtCV.hashCode());
		result = prime * result + ((committedLimitCcyRate == null) ? 0 : committedLimitCcyRate.hashCode());
		result = prime * result + ((committedLimitCcySysSeq == null) ? 0 : committedLimitCcySysSeq.hashCode());
		result = prime * result + ((committedLimitComments == null) ? 0 : committedLimitComments.hashCode());
		result = prime * result + ((counterParty == null) ? 0 : counterParty.hashCode());
		result = prime * result + (int) (cuSysSeq ^ (cuSysSeq >>> 32));
		result = prime * result + (int) (custLimitViolationSysSeq ^ (custLimitViolationSysSeq >>> 32));
		result = prime * result + ((dealViolation == null) ? 0 : dealViolation.hashCode());
//		result = prime * result
//				+ ((dealViolationCustLimitDetails == null) ? 0 : dealViolationCustLimitDetails.hashCode());
		result = prime * result + ((expireOn == null) ? 0 : expireOn.hashCode());
		result = prime * result + ((expiryDate == null) ? 0 : expiryDate.hashCode());
		result = prime * result + ((isAutoAppAllow == null) ? 0 : isAutoAppAllow.hashCode());
		result = prime * result + ((isAutoLiqd == null) ? 0 : isAutoLiqd.hashCode());
		result = prime * result + ((isExcRestrictionViolation == null) ? 0 : isExcRestrictionViolation.hashCode());
		result = prime * result + ((isExpiryDateViolation == null) ? 0 : isExpiryDateViolation.hashCode());
		result = prime * result + ((isReport == null) ? 0 : isReport.hashCode());
		result = prime * result + ((isRestrict == null) ? 0 : isRestrict.hashCode());
		result = prime * result + ((isRestrictedViolation == null) ? 0 : isRestrictedViolation.hashCode());
		result = prime * result + ((isStatusViolation == null) ? 0 : isStatusViolation.hashCode());
		result = prime * result + ((isUnlimited == null) ? 0 : isUnlimited.hashCode());
		result = prime * result + leSysSeq;
		result = prime * result + ((lmtComments == null) ? 0 : lmtComments.hashCode());
		result = prime * result + ((lmtGenRestrc == null) ? 0 : lmtGenRestrc.hashCode());
		result = prime * result + ((lmtNature == null) ? 0 : lmtNature.hashCode());
		result = prime * result + ((lmtStdRestrc == null) ? 0 : lmtStdRestrc.hashCode());
		result = prime * result + ((reviewOn == null) ? 0 : reviewOn.hashCode());
		result = prime * result + status;
		result = prime * result + versionNo;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CustLimitViolationModel other = (CustLimitViolationModel) obj;
		if (actorType == null) {
			if (other.actorType != null)
				return false;
		} else if (!actorType.equals(other.actorType))
			return false;
		if (actorTypeSysSeq == null) {
			if (other.actorTypeSysSeq != null)
				return false;
		} else if (!actorTypeSysSeq.equals(other.actorTypeSysSeq))
			return false;
		if (cbLimitSysSeq != other.cbLimitSysSeq)
			return false;
		if (cbSysSeq != other.cbSysSeq)
			return false;
		if (ccyRate == null) {
			if (other.ccyRate != null)
				return false;
		} else if (!ccyRate.equals(other.ccyRate))
			return false;
		if (ccySysSeq != other.ccySysSeq)
			return false;
		if (committedLimitAmt == null) {
			if (other.committedLimitAmt != null)
				return false;
		} else if (!committedLimitAmt.equals(other.committedLimitAmt))
			return false;
		if (committedLimitAmtCV == null) {
			if (other.committedLimitAmtCV != null)
				return false;
		} else if (!committedLimitAmtCV.equals(other.committedLimitAmtCV))
			return false;
		if (committedLimitCcyRate == null) {
			if (other.committedLimitCcyRate != null)
				return false;
		} else if (!committedLimitCcyRate.equals(other.committedLimitCcyRate))
			return false;
		if (committedLimitCcySysSeq == null) {
			if (other.committedLimitCcySysSeq != null)
				return false;
		} else if (!committedLimitCcySysSeq.equals(other.committedLimitCcySysSeq))
			return false;
		if (committedLimitComments == null) {
			if (other.committedLimitComments != null)
				return false;
		} else if (!committedLimitComments.equals(other.committedLimitComments))
			return false;
		if (counterParty == null) {
			if (other.counterParty != null)
				return false;
		} else if (!counterParty.equals(other.counterParty))
			return false;
		if (cuSysSeq != other.cuSysSeq)
			return false;
		if (custLimitViolationSysSeq != other.custLimitViolationSysSeq)
			return false;
		if (dealViolation == null) {
			if (other.dealViolation != null)
				return false;
		} else if (!dealViolation.equals(other.dealViolation))
			return false;
		if (dealViolationCustLimitDetails == null) {
			if (other.dealViolationCustLimitDetails != null)
				return false;
		} else if (!dealViolationCustLimitDetails.equals(other.dealViolationCustLimitDetails))
			return false;
		if (expireOn == null) {
			if (other.expireOn != null)
				return false;
		} else if (!expireOn.equals(other.expireOn))
			return false;
		if (expiryDate == null) {
			if (other.expiryDate != null)
				return false;
		} else if (!expiryDate.equals(other.expiryDate))
			return false;
		if (isAutoAppAllow == null) {
			if (other.isAutoAppAllow != null)
				return false;
		} else if (!isAutoAppAllow.equals(other.isAutoAppAllow))
			return false;
		if (isAutoLiqd == null) {
			if (other.isAutoLiqd != null)
				return false;
		} else if (!isAutoLiqd.equals(other.isAutoLiqd))
			return false;
		if (isExcRestrictionViolation == null) {
			if (other.isExcRestrictionViolation != null)
				return false;
		} else if (!isExcRestrictionViolation.equals(other.isExcRestrictionViolation))
			return false;
		if (isExpiryDateViolation == null) {
			if (other.isExpiryDateViolation != null)
				return false;
		} else if (!isExpiryDateViolation.equals(other.isExpiryDateViolation))
			return false;
		if (isReport == null) {
			if (other.isReport != null)
				return false;
		} else if (!isReport.equals(other.isReport))
			return false;
		if (isRestrict == null) {
			if (other.isRestrict != null)
				return false;
		} else if (!isRestrict.equals(other.isRestrict))
			return false;
		if (isRestrictedViolation == null) {
			if (other.isRestrictedViolation != null)
				return false;
		} else if (!isRestrictedViolation.equals(other.isRestrictedViolation))
			return false;
		if (isStatusViolation == null) {
			if (other.isStatusViolation != null)
				return false;
		} else if (!isStatusViolation.equals(other.isStatusViolation))
			return false;
		if (isUnlimited == null) {
			if (other.isUnlimited != null)
				return false;
		} else if (!isUnlimited.equals(other.isUnlimited))
			return false;
		if (leSysSeq != other.leSysSeq)
			return false;
		if (lmtComments == null) {
			if (other.lmtComments != null)
				return false;
		} else if (!lmtComments.equals(other.lmtComments))
			return false;
		if (lmtGenRestrc == null) {
			if (other.lmtGenRestrc != null)
				return false;
		} else if (!lmtGenRestrc.equals(other.lmtGenRestrc))
			return false;
		if (lmtNature == null) {
			if (other.lmtNature != null)
				return false;
		} else if (!lmtNature.equals(other.lmtNature))
			return false;
		if (lmtStdRestrc == null) {
			if (other.lmtStdRestrc != null)
				return false;
		} else if (!lmtStdRestrc.equals(other.lmtStdRestrc))
			return false;
		if (reviewOn == null) {
			if (other.reviewOn != null)
				return false;
		} else if (!reviewOn.equals(other.reviewOn))
			return false;
		if (status != other.status)
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}

}