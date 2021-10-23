/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.legalentity.LegalEntityModel;
import com.corrtec.core.configuration.ruleEngine.rulemodeappfor.RuleModeAppForModel;

/**
 * The persistent class for the Portfolio Limit (PF_LIMIT database table).
 * It also has reference to the various RuleEngine stored procedures for executing
 * Dynamic queries. 
 * @author Asad Sheikh
 *
 */
@NamedStoredProcedureQueries({
		@NamedStoredProcedureQuery(
			name = PortfolioLimitUVModel.GENERATE_PCAPS_WHERE_CLAUSE, 
			procedureName = "CORRRISKADMIN.PF_WHERECLAUSE", 
			parameters = {
						@StoredProcedureParameter(type = Long.class, name = "V_PF_LMT_SYS_SEQ", mode = ParameterMode.IN),
						@StoredProcedureParameter(type = String.class, name = "V_WHEREOUT", mode = ParameterMode.OUT),
						@StoredProcedureParameter(type = Long.class, name = "V_ORETVAL", mode = ParameterMode.OUT) 
				}
		)})		 

@Entity
@Table(name = "pf_limit_uv", schema = "crlmtadmin")
public class PortfolioLimitUVModel implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	// Stored Procedure names to be used for NamedStoreProcedureQueries
	public static final String GENERATE_PCAPS_WHERE_CLAUSE = "GENERATE_PF_WHERE_CLAUSE";

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PF_LMT_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "CCY_RATE")
	private BigDecimal ccyRate;

	@Column(name = "CCY_SYS_SEQ", nullable = false, precision = 10)
	private Long ccySysSeq;

	// This join must be eager in nature - Crucial data element
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currency;

	@Column(name = "CU_SYS_SEQ", precision = 10)
	private Long cuSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "CU_SYS_SEQ", referencedColumnName = "CU_SYS_SEQ", insertable = false, updatable = false)
	private CUModel controllingUnit;

	@Column(name = "IS_PROCESS_REQRD", precision = 1)
	private int isProcessRequired;

	@Column(name = "LE_SYS_SEQ", nullable = false, precision = 10)
	private Long leSysSeq;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "LE_SYS_SEQ", referencedColumnName = "LE_SYS_SEQ", insertable = false, updatable = false)
	private LegalEntityModel legalEntity;

	@Column(name = "PF_LMT_CODE", nullable = false, length = 16)
	private String portfolioCode;

	@Column(name = "PF_LMT_NAME", length = 100)
	private String portfolioName;

	@Column(name = "RUL_MOD_APP_SYS_SEQ", precision = 10)
	private Long rulModAppSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "RUL_MOD_APP_SYS_SEQ", referencedColumnName = "RUL_MOD_AF_SYSSEQ", insertable = false, updatable = false)
	private RuleModeAppForModel rulModeAppForModel;

	@Column(name = "STATUS")
	private int status;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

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
	
	
	public PortfolioLimitUVModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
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

	public CurrencyModel getCurrency() {
		return currency;
	}

	public void setCurrency(CurrencyModel currency) {
		this.currency = currency;
	}

	public CUModel getControllingUnit() {
		return controllingUnit;
	}

	public void setControllingUnit(CUModel controllingUnit) {
		this.controllingUnit = controllingUnit;
	}

	public int getIsProcessRequired() {
		return isProcessRequired;
	}

	public void setIsProcessRequired(int isProcessRequired) {
		this.isProcessRequired = isProcessRequired;
	}

	public LegalEntityModel getLegalEntity() {
		return legalEntity;
	}

	public void setLegalEntity(LegalEntityModel legalEntity) {
		this.legalEntity = legalEntity;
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

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public int getUseExposureOf() {
		return useExposureOf;
	}

	public void setUseExposureOf(int useExposureOf) {
		this.useExposureOf = useExposureOf;
	}

	public String getConditionSetOperator() {
		return ConditionSetOperator;
	}

	public void setConditionSetOperator(String conditionSetOperator) {
		ConditionSetOperator = conditionSetOperator;
	}

	public RuleModeAppForModel getRulModeAppForModel() {
		return rulModeAppForModel;
	}

	public void setRulModeAppForModel(RuleModeAppForModel rulModeAppForModel) {
		this.rulModeAppForModel = rulModeAppForModel;
	}
	
	

}