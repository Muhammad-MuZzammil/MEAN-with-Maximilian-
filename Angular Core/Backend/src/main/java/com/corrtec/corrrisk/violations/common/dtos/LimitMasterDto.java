package com.corrtec.corrrisk.violations.common.dtos;

import java.math.BigDecimal;
import java.util.Date;

public class LimitMasterDto {

	private Long sysSeq;
	private Long actorSysSeq;
	private BigDecimal ccyRate;
	private Long ccySysSeq;
	private Long cuSysSeq;
	private Date expireOn;
	private Byte isAutoAppAllow;
	private Byte isAutpLiqd;
	private Byte isRestrict;
	private Byte isUnlmtd;
	private Long leSysSeq;
	private String lmtComments;
	private String lmtGenRestrc;
	private String lmtStdRestrc;
	private Date reviewOn;
	private Byte limitNature;
	private Integer committedLimitCcySysSeq;
	private BigDecimal committedLimitCcyRate;
	private BigDecimal committedLimitAmt;
	private BigDecimal committedLimitAmtCV;
	private String committedLimitComments;
	private int status;

	private int isProcessRequired;
	private String portfolioCode;
	private String portfolioName;
	private Long rulModAppSysSeq;
	private int useExposureOf;
	private String whereClause;
	private String whereClauseDescr;
	private String ConditionSetOperator;

	public LimitMasterDto() {
		super();
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getActorSysSeq() {
		return actorSysSeq;
	}

	public void setActorSysSeq(Long actorSysSeq) {
		this.actorSysSeq = actorSysSeq;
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

	public int getIsProcessRequired() {
		return isProcessRequired;
	}

	public void setIsProcessRequired(int isProcessRequired) {
		this.isProcessRequired = isProcessRequired;
	}

	public String getPortfolioCode() {
		return portfolioCode;
	}

	public void setPortfolioCode(String portfolioCode) {
		this.portfolioCode = portfolioCode;
	}

	public String getPortfolioName() {
		return portfolioName;
	}

	public void setPortfolioName(String portfolioName) {
		this.portfolioName = portfolioName;
	}

	public Long getRulModAppSysSeq() {
		return rulModAppSysSeq;
	}

	public void setRulModAppSysSeq(Long rulModAppSysSeq) {
		this.rulModAppSysSeq = rulModAppSysSeq;
	}

	public int getUseExposureOf() {
		return useExposureOf;
	}

	public void setUseExposureOf(int useExposureOf) {
		this.useExposureOf = useExposureOf;
	}

	public String getWhereClause() {
		return whereClause;
	}

	public void setWhereClause(String whereClause) {
		this.whereClause = whereClause;
	}

	public String getWhereClauseDescr() {
		return whereClauseDescr;
	}

	public void setWhereClauseDescr(String whereClauseDescr) {
		this.whereClauseDescr = whereClauseDescr;
	}

	public String getConditionSetOperator() {
		return ConditionSetOperator;
	}

	public void setConditionSetOperator(String conditionSetOperator) {
		ConditionSetOperator = conditionSetOperator;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((ConditionSetOperator == null) ? 0 : ConditionSetOperator.hashCode());
		result = prime * result + ((actorSysSeq == null) ? 0 : actorSysSeq.hashCode());
		result = prime * result + ((ccyRate == null) ? 0 : ccyRate.hashCode());
		result = prime * result + ((ccySysSeq == null) ? 0 : ccySysSeq.hashCode());
		result = prime * result + ((committedLimitAmt == null) ? 0 : committedLimitAmt.hashCode());
		result = prime * result + ((committedLimitAmtCV == null) ? 0 : committedLimitAmtCV.hashCode());
		result = prime * result + ((committedLimitCcyRate == null) ? 0 : committedLimitCcyRate.hashCode());
		result = prime * result + ((committedLimitCcySysSeq == null) ? 0 : committedLimitCcySysSeq.hashCode());
		result = prime * result + ((committedLimitComments == null) ? 0 : committedLimitComments.hashCode());
		result = prime * result + ((cuSysSeq == null) ? 0 : cuSysSeq.hashCode());
		result = prime * result + ((expireOn == null) ? 0 : expireOn.hashCode());
		result = prime * result + ((isAutoAppAllow == null) ? 0 : isAutoAppAllow.hashCode());
		result = prime * result + ((isAutpLiqd == null) ? 0 : isAutpLiqd.hashCode());
		result = prime * result + isProcessRequired;
		result = prime * result + ((isRestrict == null) ? 0 : isRestrict.hashCode());
		result = prime * result + ((isUnlmtd == null) ? 0 : isUnlmtd.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + ((limitNature == null) ? 0 : limitNature.hashCode());
		result = prime * result + ((lmtComments == null) ? 0 : lmtComments.hashCode());
		result = prime * result + ((lmtGenRestrc == null) ? 0 : lmtGenRestrc.hashCode());
		result = prime * result + ((lmtStdRestrc == null) ? 0 : lmtStdRestrc.hashCode());
		result = prime * result + ((portfolioCode == null) ? 0 : portfolioCode.hashCode());
		result = prime * result + ((portfolioName == null) ? 0 : portfolioName.hashCode());
		result = prime * result + ((reviewOn == null) ? 0 : reviewOn.hashCode());
		result = prime * result + ((rulModAppSysSeq == null) ? 0 : rulModAppSysSeq.hashCode());
		result = prime * result + status;
		result = prime * result + ((sysSeq == null) ? 0 : sysSeq.hashCode());
		result = prime * result + useExposureOf;
		result = prime * result + ((whereClause == null) ? 0 : whereClause.hashCode());
		result = prime * result + ((whereClauseDescr == null) ? 0 : whereClauseDescr.hashCode());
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
		LimitMasterDto other = (LimitMasterDto) obj;
		if (ConditionSetOperator == null) {
			if (other.ConditionSetOperator != null)
				return false;
		} else if (!ConditionSetOperator.equals(other.ConditionSetOperator))
			return false;
		if (actorSysSeq == null) {
			if (other.actorSysSeq != null)
				return false;
		} else if (!actorSysSeq.equals(other.actorSysSeq))
			return false;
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
		if (cuSysSeq == null) {
			if (other.cuSysSeq != null)
				return false;
		} else if (!cuSysSeq.equals(other.cuSysSeq))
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
		if (isProcessRequired != other.isProcessRequired)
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
		if (portfolioCode == null) {
			if (other.portfolioCode != null)
				return false;
		} else if (!portfolioCode.equals(other.portfolioCode))
			return false;
		if (portfolioName == null) {
			if (other.portfolioName != null)
				return false;
		} else if (!portfolioName.equals(other.portfolioName))
			return false;
		if (reviewOn == null) {
			if (other.reviewOn != null)
				return false;
		} else if (!reviewOn.equals(other.reviewOn))
			return false;
		if (rulModAppSysSeq == null) {
			if (other.rulModAppSysSeq != null)
				return false;
		} else if (!rulModAppSysSeq.equals(other.rulModAppSysSeq))
			return false;
		if (status != other.status)
			return false;
		if (sysSeq == null) {
			if (other.sysSeq != null)
				return false;
		} else if (!sysSeq.equals(other.sysSeq))
			return false;
		if (useExposureOf != other.useExposureOf)
			return false;
		if (whereClause == null) {
			if (other.whereClause != null)
				return false;
		} else if (!whereClause.equals(other.whereClause))
			return false;
		if (whereClauseDescr == null) {
			if (other.whereClauseDescr != null)
				return false;
		} else if (!whereClauseDescr.equals(other.whereClauseDescr))
			return false;
		return true;
	}

}
