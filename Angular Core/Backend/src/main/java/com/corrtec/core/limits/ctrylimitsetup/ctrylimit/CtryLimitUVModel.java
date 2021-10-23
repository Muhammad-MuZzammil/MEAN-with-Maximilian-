package com.corrtec.core.limits.ctrylimitsetup.ctrylimit;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;

/**
 * @author SGD
 *
 */
@Entity
@Table(name = "CTRY_LIMIT_UV", schema = "crlmtadmin")
public class CtryLimitUVModel extends BaseModel implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CTRY_LIMIT_UV_SYS_SEQ")
	private Long sysSeq;

	@NotNull
	@Column(name = "CTRY_SYS_SEQ")
	private Long ctrySysSeq;

	@Column(name = "CCY_RATE", scale = 9, precision = 16)
	private BigDecimal ccyRate;

	@Column(name = "CCY_SYS_SEQ")
	private Long ccySysSeq;

	@Column(name = "CU_SYS_SEQ")
	private Long cuSysSeq;

	@Column(name = "EXPIRE_ON")
	private Date expireOn;

	@Column(name = "IS_AUTO_APP_ALLOW")
	private Byte isAutoAppAllow;

	@Column(name = "IS_AUTO_LIQD")
	private Byte isAutpLiqd;

	@Column(name = "IS_RESTRICT")
	private Byte isRestrict;

	@Column(name = "IS_UNLMTD")
	private Byte isUnlmtd;

	@Column(name = "LE_SYS_SEQ")
	private Long leSysSeq;

	@Column(name = "LMT_COMMENTS", length = 4000)
	private String lmtComments;

	@Column(name = "LMT_GEN_RESTRC", length = 4000)
	private String lmtGenRestrc;

	@Column(name = "LMT_STD_RESTRC", length = 4000)
	private String lmtStdRestrc;

	@Column(name = "REVIEW_ON")
	private Date reviewOn;

	@Column(name = "LMT_NATURE")
	private Byte limitNature;

	@Column(name = "COMTD_LMT_CCYSYSSEQ")
	private Integer committedLimitCcySysSeq;

	@Column(name = "COMTD_LMT_CCYSRATE", scale = 9, precision = 16)
	private BigDecimal committedLimitCcyRate;

	@Column(name = "COMTD_LMT_AMT", scale = 3, precision = 20)
	private BigDecimal committedLimitAmt;

	@Column(name = "COMTD_LMT_AMTCV", scale = 3, precision = 20)
	private BigDecimal committedLimitAmtCV;

	@Column(name = "COMTD_LMT_COMENT", length = 4000)
	private String committedLimitComments;

	@Column(name = "STATUS")
	private int status;

	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	/*
	 * @OneToMany()
	 * 
	 * @JoinColumn(name = "CB_LIMIT_SYS_SEQ", referencedColumnName =
	 * "CB_LIMIT_UV_SYS_SEQ", insertable = false, updatable = false) private
	 * List<CtryLimitDetailUVModel> cbLimitDetailModel;
	 */
	@OneToOne()
	@JoinColumn(name = "CTRY_SYS_SEQ", referencedColumnName = "CTRY_SYS_SEQ", insertable = false, updatable = false)
	private CountryModel countryModel;

	@OneToOne()
	@JoinColumn(name = "LE_SYS_SEQ", referencedColumnName = "LE_SYS_SEQ", insertable = false, updatable = false)
	private LegalEntityModel legalEntityModel;

	@OneToOne()
	@JoinColumn(name = "CU_SYS_SEQ", referencedColumnName = "CU_SYS_SEQ", insertable = false, updatable = false)
	private CUModel cuModel;

	@OneToOne()
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currencyModel;

	@OneToOne()
	@JoinColumn(name = "COMTD_LMT_CCYSYSSEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel committedLmtCurrencyModel;

	@OneToMany()
	@JoinColumn(name = "CTRY_LIMIT_SYS_SEQ", referencedColumnName = "CTRY_LIMIT_UV_SYS_SEQ", insertable = false, updatable = false)
	private List<CtryLimitDetailUVModel> ctryLimitDetailModel;

	public CtryLimitUVModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public Long getSysSeq() {
		return sysSeq;
	}



	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}



	public Long getCtrySysSeq() {
		return ctrySysSeq;
	}



	public void setCtrySysSeq(Long ctrySysSeq) {
		this.ctrySysSeq = ctrySysSeq;
	}



	public BigDecimal getCcyRate() {
		return ccyRate;
	}



	public void setCcyRate(BigDecimal ccyRate) {
		this.ccyRate = ccyRate;
	}



	public Long getCcySysSeq() {
		return ccySysSeq;
	}



	public void setCcySysSeq(Long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}



	public Long getCuSysSeq() {
		return cuSysSeq;
	}



	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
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



	public Byte getIsAutpLiqd() {
		return isAutpLiqd;
	}



	public void setIsAutpLiqd(Byte isAutpLiqd) {
		this.isAutpLiqd = isAutpLiqd;
	}



	public Byte getIsRestrict() {
		return isRestrict;
	}



	public void setIsRestrict(Byte isRestrict) {
		this.isRestrict = isRestrict;
	}



	public Byte getIsUnlmtd() {
		return isUnlmtd;
	}



	public void setIsUnlmtd(Byte isUnlmtd) {
		this.isUnlmtd = isUnlmtd;
	}



	public Long getLeSysSeq() {
		return leSysSeq;
	}



	public void setLeSysSeq(Long leSysSeq) {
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



	public Byte getLimitNature() {
		return limitNature;
	}



	public void setLimitNature(Byte limitNature) {
		this.limitNature = limitNature;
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



	public StatusModel getStatusModel() {
		return statusModel;
	}



	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}



	public CountryModel getCountryModel() {
		return countryModel;
	}



	public void setCountryModel(CountryModel countryModel) {
		this.countryModel = countryModel;
	}



	public LegalEntityModel getLegalEntityModel() {
		return legalEntityModel;
	}



	public void setLegalEntityModel(LegalEntityModel legalEntityModel) {
		this.legalEntityModel = legalEntityModel;
	}



	public CUModel getCuModel() {
		return cuModel;
	}



	public void setCuModel(CUModel cuModel) {
		this.cuModel = cuModel;
	}



	public CurrencyModel getCurrencyModel() {
		return currencyModel;
	}



	public void setCurrencyModel(CurrencyModel currencyModel) {
		this.currencyModel = currencyModel;
	}



	public CurrencyModel getCommittedLmtCurrencyModel() {
		return committedLmtCurrencyModel;
	}



	public void setCommittedLmtCurrencyModel(CurrencyModel committedLmtCurrencyModel) {
		this.committedLmtCurrencyModel = committedLmtCurrencyModel;
	}



	public List<CtryLimitDetailUVModel> getCtryLimitDetailModel() {
		return ctryLimitDetailModel;
	}



	public void setCtryLimitDetailModel(List<CtryLimitDetailUVModel> ctryLimitDetailModel) {
		this.ctryLimitDetailModel = ctryLimitDetailModel;
	}



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((ccyRate == null) ? 0 : ccyRate.hashCode());
		result = prime * result + ((ccySysSeq == null) ? 0 : ccySysSeq.hashCode());
		result = prime * result + ((committedLimitAmt == null) ? 0 : committedLimitAmt.hashCode());
		result = prime * result + ((committedLimitAmtCV == null) ? 0 : committedLimitAmtCV.hashCode());
		result = prime * result + ((committedLimitCcyRate == null) ? 0 : committedLimitCcyRate.hashCode());
		result = prime * result + ((committedLimitCcySysSeq == null) ? 0 : committedLimitCcySysSeq.hashCode());
		result = prime * result + ((committedLimitComments == null) ? 0 : committedLimitComments.hashCode());
		result = prime * result + ((committedLmtCurrencyModel == null) ? 0 : committedLmtCurrencyModel.hashCode());
		result = prime * result + ((countryModel == null) ? 0 : countryModel.hashCode());
		result = prime * result + ((ctryLimitDetailModel == null) ? 0 : ctryLimitDetailModel.hashCode());
		result = prime * result + ((ctrySysSeq == null) ? 0 : ctrySysSeq.hashCode());
		result = prime * result + ((cuModel == null) ? 0 : cuModel.hashCode());
		result = prime * result + ((cuSysSeq == null) ? 0 : cuSysSeq.hashCode());
		result = prime * result + ((currencyModel == null) ? 0 : currencyModel.hashCode());
		result = prime * result + ((expireOn == null) ? 0 : expireOn.hashCode());
		result = prime * result + ((isAutoAppAllow == null) ? 0 : isAutoAppAllow.hashCode());
		result = prime * result + ((isAutpLiqd == null) ? 0 : isAutpLiqd.hashCode());
		result = prime * result + ((isRestrict == null) ? 0 : isRestrict.hashCode());
		result = prime * result + ((isUnlmtd == null) ? 0 : isUnlmtd.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + ((legalEntityModel == null) ? 0 : legalEntityModel.hashCode());
		result = prime * result + ((limitNature == null) ? 0 : limitNature.hashCode());
		result = prime * result + ((lmtComments == null) ? 0 : lmtComments.hashCode());
		result = prime * result + ((lmtGenRestrc == null) ? 0 : lmtGenRestrc.hashCode());
		result = prime * result + ((lmtStdRestrc == null) ? 0 : lmtStdRestrc.hashCode());
		result = prime * result + ((reviewOn == null) ? 0 : reviewOn.hashCode());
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
		CtryLimitUVModel other = (CtryLimitUVModel) obj;
		if (ccyRate == null) {
			if (other.ccyRate != null)
				return false;
		} else if (!ccyRate.equals(other.ccyRate))
			return false;
		if (ccySysSeq == null) {
			if (other.ccySysSeq != null)
				return false;
		} else if (!ccySysSeq.equals(other.ccySysSeq))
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
		if (committedLmtCurrencyModel == null) {
			if (other.committedLmtCurrencyModel != null)
				return false;
		} else if (!committedLmtCurrencyModel.equals(other.committedLmtCurrencyModel))
			return false;
		if (countryModel == null) {
			if (other.countryModel != null)
				return false;
		} else if (!countryModel.equals(other.countryModel))
			return false;
		if (ctryLimitDetailModel == null) {
			if (other.ctryLimitDetailModel != null)
				return false;
		} else if (!ctryLimitDetailModel.equals(other.ctryLimitDetailModel))
			return false;
		if (ctrySysSeq == null) {
			if (other.ctrySysSeq != null)
				return false;
		} else if (!ctrySysSeq.equals(other.ctrySysSeq))
			return false;
		if (cuModel == null) {
			if (other.cuModel != null)
				return false;
		} else if (!cuModel.equals(other.cuModel))
			return false;
		if (cuSysSeq == null) {
			if (other.cuSysSeq != null)
				return false;
		} else if (!cuSysSeq.equals(other.cuSysSeq))
			return false;
		if (currencyModel == null) {
			if (other.currencyModel != null)
				return false;
		} else if (!currencyModel.equals(other.currencyModel))
			return false;
		if (expireOn == null) {
			if (other.expireOn != null)
				return false;
		} else if (!expireOn.equals(other.expireOn))
			return false;
		if (isAutoAppAllow == null) {
			if (other.isAutoAppAllow != null)
				return false;
		} else if (!isAutoAppAllow.equals(other.isAutoAppAllow))
			return false;
		if (isAutpLiqd == null) {
			if (other.isAutpLiqd != null)
				return false;
		} else if (!isAutpLiqd.equals(other.isAutpLiqd))
			return false;
		if (isRestrict == null) {
			if (other.isRestrict != null)
				return false;
		} else if (!isRestrict.equals(other.isRestrict))
			return false;
		if (isUnlmtd == null) {
			if (other.isUnlmtd != null)
				return false;
		} else if (!isUnlmtd.equals(other.isUnlmtd))
			return false;
		if (leSysSeq == null) {
			if (other.leSysSeq != null)
				return false;
		} else if (!leSysSeq.equals(other.leSysSeq))
			return false;
		if (legalEntityModel == null) {
			if (other.legalEntityModel != null)
				return false;
		} else if (!legalEntityModel.equals(other.legalEntityModel))
			return false;
		if (limitNature == null) {
			if (other.limitNature != null)
				return false;
		} else if (!limitNature.equals(other.limitNature))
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
