/**
 * 
 */
package com.corrtec.core.limits.portfoliolimitsetup.pflimit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * The Dto for the Portfolio Limit Master (PF_LIMIT database table). It is to be
 * used in the Upper section of the Portfolio Detail screen.
 * 
 * @author Asad Sheikh
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitUVModel;
 * @see com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
 *
 */
@SuppressWarnings("serial")
public class PortfolioLimitDto implements Serializable {

	private long sysSeq;

	private BigDecimal ccyRate;

	private Long ccySysSeq;

	private String ccyCode;

	private Long cuSysSeq;

	private String cuName;

	private int isProcessRequired;

	private Long leSysSeq;

	private String leName;

	private String portfolioCode;

	private String portfolioName;

	private Long rulModAppSysSeq;

	private String ruleModeAppName;

	private int status;

	private String statusDescr;

	private int useExposureOf;

	private int versionNo;

	private String whereClause;

	private String whereClauseDescr;

	private String ConditionSetOperator;

	public PortfolioLimitDto() {

	}

	public PortfolioLimitDto(long sysSeq, BigDecimal ccyRate, Long ccySysSeq, String ccyCode, Long cuSysSeq,
			String cuName, int isProcessRequired, Long leSysSeq, String leName, String portfolioCode,
			String portfolioName, Long rulModAppSysSeq, String ruleModeAppName, int status, String statusDescr,
			int useExposureOf, int versionNo, String whereClause, String whereClauseDescr,
			String conditionSetOperator) {
		super();
		this.sysSeq = sysSeq;
		this.ccyRate = ccyRate;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.cuSysSeq = cuSysSeq;
		this.cuName = cuName;
		this.isProcessRequired = isProcessRequired;
		this.leSysSeq = leSysSeq;
		this.leName = leName;
		this.portfolioCode = portfolioCode;
		this.portfolioName = portfolioName;
		this.rulModAppSysSeq = rulModAppSysSeq;
		this.ruleModeAppName = ruleModeAppName;
		this.status = status;
		this.statusDescr = statusDescr;
		this.useExposureOf = useExposureOf;
		this.versionNo = versionNo;
		this.whereClause = whereClause;
		this.whereClauseDescr = whereClauseDescr;
		ConditionSetOperator = conditionSetOperator;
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

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public Long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(Long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public String getCuName() {
		return cuName;
	}

	public void setCuName(String cuName) {
		this.cuName = cuName;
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

	public String getLeName() {
		return leName;
	}

	public void setLeName(String leName) {
		this.leName = leName;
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

	public String getRuleModeAppName() {
		return ruleModeAppName;
	}

	public void setRuleModeAppName(String ruleModeAppName) {
		this.ruleModeAppName = ruleModeAppName;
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

}
