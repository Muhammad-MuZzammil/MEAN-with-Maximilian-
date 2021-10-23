package com.corrtec.corrrisk.violations.common.pf;

import java.io.Serializable;
import java.math.BigDecimal;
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
import com.corrtec.corrrisk.violations.common.LimitMasterViolationModel;
import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;

@Entity
@Table(schema = "corrriskadmin", name = "DL_VIOLATION_PF_LIMIT")
public class PfLimitViolationModel extends LimitMasterViolationModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_SEQ")
	private long pfLimitViolationSysSeq;

	@Column(name = "PF_LMT_SYS_SEQ", nullable = false, precision = 10)
	private long pfLimitSysSeq;

	@Column(name = "CCY_RATE", nullable = false, precision = 18, scale = 9)
	private BigDecimal ccyRate;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 10)
	private Long ccySysSeq;


	@Column(name = "CU_SYS_SEQ", precision = 10)
	private Long cuSysSeq;


	@Column(name = "IS_PROCESS_REQRD", precision = 1)
	private int isProcessRequired;

	@Column(name = "LE_SYS_SEQ", nullable = false, precision = 10)
	private Long leSysSeq;


	@Column(name = "PF_LMT_CODE", nullable = false, length = 16)
	private String portfolioCode;

	@Column(name = "PF_LMT_NAME", length = 100)
	private String portfolioName;

	@Column(name = "RUL_MOD_APP_SYS_SEQ", precision = 10)
	private Long rulModAppSysSeq;

	@Column(name = "STATUS", nullable = false, precision = 10)
	private int status;

	@Column(name = "USE_EXP_OF", nullable = false)
	private int useExposureOf;

	@Column(name = "VERSION_NO", nullable = false, precision = 10)
	private int versionNo;

	@Column(name = "WHERE_CLAUSE", length = 400)
	private String whereClause;

	@Column(name = "WHERE_CLAUSE_DESCR", length = 1000)
	private String whereClauseDescr;
	
	@Column(name = "COND_SET_OPTR", length = 10)
	private String ConditionSetOperator;

	@Column(name = "IS_STATUS_VL", nullable = false, precision = 1)
	private Byte isStatusViolation;

	@Column(name = "ACTOR_TYPE_SYS_SEQ", nullable = false, precision = 10)
	private Long actorTypeSysSeq;
	
	@Column(name="IS_REPORT")
	private Byte isReport;
	
	//////////////////////////////////////////////////////////
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_VIOLATION_SYS_SEQ", nullable = false, insertable = true, updatable = false)
	private DealViolationModel dealViolation;

	@OneToMany(mappedBy = "dealViolationPfLimitModel", cascade = CascadeType.ALL)
	private Set<PfLimitDetailViolationModel> dealViolationPfLimitDetails = new HashSet<>();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ACTOR_TYPE_SYS_SEQ", nullable=false, insertable = false, updatable = false)
	private SysActortypeModel actorType;

	public PfLimitViolationModel() {
	}

	public void addPfLimitDetailViolationRow(PfLimitDetailViolationModel violation) {
		this.dealViolationPfLimitDetails.add(violation);
		violation.setDealViolationPfLimitModel(this);
	}

	public void removePfLimitDetailViolationRow(PfLimitDetailViolationModel violation) {
		this.dealViolationPfLimitDetails.remove(violation);
		violation.setDealViolationPfLimitModel(null);
	}

	public long getPfLimitViolationSysSeq() {
		return pfLimitViolationSysSeq;
	}

	public void setPfLimitViolationSysSeq(long pfLimitViolationSysSeq) {
		this.pfLimitViolationSysSeq = pfLimitViolationSysSeq;
	}

	public long getPfLimitSysSeq() {
		return pfLimitSysSeq;
	}

	public void setPfLimitSysSeq(long pfLimitSysSeq) {
		this.pfLimitSysSeq = pfLimitSysSeq;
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

	public int getIsProcessRequired() {
		return isProcessRequired;
	}

	public void setIsProcessRequired(int isProcessRequired) {
		this.isProcessRequired = isProcessRequired;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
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

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getUseExposureOf() {
		return useExposureOf;
	}

	public void setUseExposureOf(int useExposureOf) {
		this.useExposureOf = useExposureOf;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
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

	public Byte getIsStatusViolation() {
		return isStatusViolation;
	}

	public void setIsStatusViolation(Byte isStatusViolation) {
		this.isStatusViolation = isStatusViolation;
	}

	public Long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(Long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public Byte getIsReport() {
		return isReport;
	}

	public void setIsReport(Byte isReport) {
		this.isReport = isReport;
	}

	public DealViolationModel getDealViolation() {
		return dealViolation;
	}

	public void setDealViolation(DealViolationModel dealViolation) {
		this.dealViolation = dealViolation;
	}

	public Set<PfLimitDetailViolationModel> getDealViolationPfLimitDetails() {
		return dealViolationPfLimitDetails;
	}

	public void setDealViolationPfLimitDetails(Set<PfLimitDetailViolationModel> dealViolationPfLimitDetails) {
		this.dealViolationPfLimitDetails = dealViolationPfLimitDetails;
	}

	public SysActortypeModel getActorType() {
		return actorType;
	}

	public void setActorType(SysActortypeModel actorType) {
		this.actorType = actorType;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((ConditionSetOperator == null) ? 0 : ConditionSetOperator.hashCode());
		result = prime * result + ((actorType == null) ? 0 : actorType.hashCode());
		result = prime * result + ((actorTypeSysSeq == null) ? 0 : actorTypeSysSeq.hashCode());
		result = prime * result + ((ccyRate == null) ? 0 : ccyRate.hashCode());
		result = prime * result + ((ccySysSeq == null) ? 0 : ccySysSeq.hashCode());
		result = prime * result + ((cuSysSeq == null) ? 0 : cuSysSeq.hashCode());
		result = prime * result + ((dealViolation == null) ? 0 : dealViolation.hashCode());
		//result = prime * result + ((dealViolationPfLimitDetails == null) ? 0 : dealViolationPfLimitDetails.hashCode());
		result = prime * result + isProcessRequired;
		result = prime * result + ((isReport == null) ? 0 : isReport.hashCode());
		result = prime * result + ((isStatusViolation == null) ? 0 : isStatusViolation.hashCode());
		result = prime * result + ((leSysSeq == null) ? 0 : leSysSeq.hashCode());
		result = prime * result + (int) (pfLimitSysSeq ^ (pfLimitSysSeq >>> 32));
		result = prime * result + (int) (pfLimitViolationSysSeq ^ (pfLimitViolationSysSeq >>> 32));
		result = prime * result + ((portfolioCode == null) ? 0 : portfolioCode.hashCode());
		result = prime * result + ((portfolioName == null) ? 0 : portfolioName.hashCode());
		result = prime * result + ((rulModAppSysSeq == null) ? 0 : rulModAppSysSeq.hashCode());
		result = prime * result + status;
		result = prime * result + useExposureOf;
		result = prime * result + versionNo;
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
		PfLimitViolationModel other = (PfLimitViolationModel) obj;
		if (ConditionSetOperator == null) {
			if (other.ConditionSetOperator != null)
				return false;
		} else if (!ConditionSetOperator.equals(other.ConditionSetOperator))
			return false;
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
		if (cuSysSeq == null) {
			if (other.cuSysSeq != null)
				return false;
		} else if (!cuSysSeq.equals(other.cuSysSeq))
			return false;
		if (dealViolation == null) {
			if (other.dealViolation != null)
				return false;
		} else if (!dealViolation.equals(other.dealViolation))
			return false;
		if (dealViolationPfLimitDetails == null) {
			if (other.dealViolationPfLimitDetails != null)
				return false;
		} else if (!dealViolationPfLimitDetails.equals(other.dealViolationPfLimitDetails))
			return false;
		if (isProcessRequired != other.isProcessRequired)
			return false;
		if (isReport == null) {
			if (other.isReport != null)
				return false;
		} else if (!isReport.equals(other.isReport))
			return false;
		if (isStatusViolation == null) {
			if (other.isStatusViolation != null)
				return false;
		} else if (!isStatusViolation.equals(other.isStatusViolation))
			return false;
		if (leSysSeq == null) {
			if (other.leSysSeq != null)
				return false;
		} else if (!leSysSeq.equals(other.leSysSeq))
			return false;
		if (pfLimitSysSeq != other.pfLimitSysSeq)
			return false;
		if (pfLimitViolationSysSeq != other.pfLimitViolationSysSeq)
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
		if (rulModAppSysSeq == null) {
			if (other.rulModAppSysSeq != null)
				return false;
		} else if (!rulModAppSysSeq.equals(other.rulModAppSysSeq))
			return false;
		if (status != other.status)
			return false;
		if (useExposureOf != other.useExposureOf)
			return false;
		if (versionNo != other.versionNo)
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
