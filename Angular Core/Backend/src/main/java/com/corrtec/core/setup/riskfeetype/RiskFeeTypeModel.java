package com.corrtec.core.setup.riskfeetype;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.currency.CurrencyModel;

/**
 * This is the POJO / model class for the business entity 'Risk Fee Type'. 
 * <br> It stores data for all type of Risk Fees (Acceptance Fees, Documentation Fees,
 * Negotiation Fees etc).  
 * @author Afreen Ekraam
 */

@Entity
@Table(name = "riskfeetype", schema = "crsetupadmin")
public class RiskFeeTypeModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RSKFEE_TYPE_SYSSEQ")
	private long sysSeq;

	@Column(name = "RSKFEE_TYPE_CODE", columnDefinition = "char(16)", unique=true)
	private String riskFeeTypeCode;

	@Column(name = " RSKFEE_TYPE_NAME", length = 35, nullable = false)
	private String riskFeeTypeName;

	@Column(name = "INTERFACECODE", length = 100, nullable = true)
	private String interfaceCode;

	@Column(name = "RSKFEE_TYPE", length = 2, nullable = false)
	private Integer risktype;

	@Column(name = "IS_ALLOW_SHARING", nullable = true)
	private Integer isAllowSharing;

	@Column(name = "IS_FEESTRT_B4DEALDATE", nullable = true)
	private Integer isFeeStartB4DealDate;

	@Column(name = " APLY_BPSSPREAD", nullable = true)
	private Integer isApplyBPSSpread;

	@Column(name = " MINDOLAR_AMT", precision = 28, scale = 5, nullable = true)
	private BigDecimal minDolarAmount;

	@Column(name = " FEE_CODE", length = 10, nullable = true)
	private long feeCode;

	@Column(name = "IS_ALLIN_TYPEFEE", nullable = true)
	private Integer isAllInTypeFee;

	@Column(name = " INVCE_FEEUPON", length = 10, nullable = true)
	private long invoiceFeeUpon;

	@Column(name = " INVCNG_PERIOD", length = 10, nullable = true)
	private long invoicingPeriod;

	@Column(name = "IS_INTRSTFEE", nullable = true)
	private Integer isInterestFee;

	@Column(name = " INCM_BOOKDIN", length = 10, nullable = true)
	private long incomeBookin;

	@Column(name = "IS_CALC", nullable = true)
	private Integer isCalculate;

	@Column(name = "TRANS_RECALC_FEE", nullable = true)
	private Integer transactionRecalculateFee;

	@Column(name = "TRANSAMEND_RECALC_FEE", nullable = true)
	private Integer transactionAmendRecalculateFee;

	@Column(name = "PARTBOGHT_RECALC_FEE", nullable = true)
	private Integer participationBoghtRecalculateFee;

	@Column(name = " PARTBOGHTAMEND_RECALC_FEE", nullable = true)
	private Integer participationBoghtAmendRecalculateFee;

	@Column(name = "DIST_RECALC_FEE", nullable = true)
	private Integer distRecalculateFee;

	@Column(name = "DISTAMEND_RECALC_FEE", nullable = true)
	private Integer distAmendRecalculateFee;

	@Column(name = "INCRES_TENOR", nullable = true)
	private Integer increaseTenor;

	@Column(name = "INCRES_AMT", nullable = true)
	private Integer increaseAmount;

	@Column(name = " DECRES_TENOR", nullable = true)
	private Integer decreaseTenor;

	@Column(name = "DECRES_AMT", nullable = true)
	private Integer decreaseAmount;

	@Column(name = " DEAL_BAL_AMT", nullable = true)
	private Integer DealBalanceAmount;

	@Column(name = " FEE_APPLCBL_AT", length = 10, nullable = true)
	private long feeApplicableAt;

	@Column(name = " MIN_BPS", precision = 18, scale = 9, nullable = true)
	private BigDecimal minBps;

	@Column(name = "  MIX_BPS", precision = 18, scale = 9, nullable = true)
	private BigDecimal maxBps;

	@Column(name = " MAX_FEE_AMT", precision = 18, scale = 9, nullable = true)
	private BigDecimal maxFeeAmount;

	@Column(name = "  CCY_SYS_SEQ", length = 10, nullable = true)
	private long ccySysSeq;

	@Column(name = " AIM_ACHVE_BPS", precision = 18, scale = 9, nullable = true)
	private BigDecimal aimAchieveBps;

	@Column(name = " AIM_ACHVE_AMT ", precision = 28, scale = 5, nullable = true)
	private BigDecimal aimAchieveAmount;

	@Column(name = "APLY_FEE_OF", length = 10, nullable = true)
	private long applyFeeOf;

	@Column(name = "  FEE_PYBL_BY", length = 10, nullable = true)
	private long feePayableBy;

	@Column(name = "STATUS", length = 10, nullable = false)
	private int status;

	@Version
	@Column(name = "VERSION_NO", length = 10, nullable = false)
	private int versionNo;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getRiskFeeTypeCode() {
		return riskFeeTypeCode;
	}

	public void setRiskFeeTypeCode(String riskFeeTypeCode) {
		this.riskFeeTypeCode = riskFeeTypeCode;
	}

	public String getRiskFeeTypeName() {
		return riskFeeTypeName;
	}

	public void setRiskFeeTypeName(String riskFeeTypeName) {
		this.riskFeeTypeName = riskFeeTypeName;
	}

	public String getInterfaceCode() {
		return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
		this.interfaceCode = interfaceCode;
	}


	public Integer getRisktype() {
		return risktype;
	}

	public void setRisktype(Integer risktype) {
		this.risktype = risktype;
	}

	public Integer getIsAllowSharing() {
		return isAllowSharing;
	}

	public void setIsAllowSharing(Integer isAllowSharing) {
		this.isAllowSharing = isAllowSharing;
	}

	public Integer getIsFeeStartB4DealDate() {
		return isFeeStartB4DealDate;
	}

	public void setIsFeeStartB4DealDate(Integer isFeeStartB4DealDate) {
		this.isFeeStartB4DealDate = isFeeStartB4DealDate;
	}

	public Integer getIsApplyBPSSpread() {
		return isApplyBPSSpread;
	}

	public void setIsApplyBPSSpread(Integer isApplyBPSSpread) {
		this.isApplyBPSSpread = isApplyBPSSpread;
	}

	public BigDecimal getMinDolarAmount() {
		return minDolarAmount;
	}

	public void setMinDolarAmount(BigDecimal minDolarAmount) {
		this.minDolarAmount = minDolarAmount;
	}

	public long getFeeCode() {
		return feeCode;
	}

	public void setFeeCode(long feeCode) {
		this.feeCode = feeCode;
	}

	public Integer getIsAllInTypeFee() {
		return isAllInTypeFee;
	}

	public void setIsAllInTypeFee(Integer isAllInTypeFee) {
		this.isAllInTypeFee = isAllInTypeFee;
	}

	public long getInvoiceFeeUpon() {
		return invoiceFeeUpon;
	}

	public void setInvoiceFeeUpon(long invoiceFeeUpon) {
		this.invoiceFeeUpon = invoiceFeeUpon;
	}

	public long getInvoicingPeriod() {
		return invoicingPeriod;
	}

	public void setInvoicingPeriod(long invoicingPeriod) {
		this.invoicingPeriod = invoicingPeriod;
	}

	public Integer getIsInterestFee() {
		return isInterestFee;
	}

	public void setIsInterestFee(Integer isInterestFee) {
		this.isInterestFee = isInterestFee;
	}

	public long getIncomeBookin() {
		return incomeBookin;
	}

	public void setIncomeBookin(long incomeBookin) {
		this.incomeBookin = incomeBookin;
	}

	public Integer getIsCalculate() {
		return isCalculate;
	}

	public void setIsCalculate(Integer isCalculate) {
		this.isCalculate = isCalculate;
	}

	public Integer getTransactionRecalculateFee() {
		return transactionRecalculateFee;
	}

	public void setTransactionRecalculateFee(Integer transactionRecalculateFee) {
		this.transactionRecalculateFee = transactionRecalculateFee;
	}

	public Integer getTransactionAmendRecalculateFee() {
		return transactionAmendRecalculateFee;
	}

	public void setTransactionAmendRecalculateFee(Integer transactionAmendRecalculateFee) {
		this.transactionAmendRecalculateFee = transactionAmendRecalculateFee;
	}

	public Integer getParticipationBoghtRecalculateFee() {
		return participationBoghtRecalculateFee;
	}

	public void setParticipationBoghtRecalculateFee(Integer participationBoghtRecalculateFee) {
		this.participationBoghtRecalculateFee = participationBoghtRecalculateFee;
	}

	public Integer getParticipationBoghtAmendRecalculateFee() {
		return participationBoghtAmendRecalculateFee;
	}

	public void setParticipationBoghtAmendRecalculateFee(Integer participationBoghtAmendRecalculateFee) {
		this.participationBoghtAmendRecalculateFee = participationBoghtAmendRecalculateFee;
	}

	public Integer getDistRecalculateFee() {
		return distRecalculateFee;
	}

	public void setDistRecalculateFee(Integer distRecalculateFee) {
		this.distRecalculateFee = distRecalculateFee;
	}

	public Integer getDistAmendRecalculateFee() {
		return distAmendRecalculateFee;
	}

	public void setDistAmendRecalculateFee(Integer distAmendRecalculateFee) {
		this.distAmendRecalculateFee = distAmendRecalculateFee;
	}

	public Integer getIncreaseTenor() {
		return increaseTenor;
	}

	public void setIncreaseTenor(Integer increaseTenor) {
		this.increaseTenor = increaseTenor;
	}

	public Integer getIncreaseAmount() {
		return increaseAmount;
	}

	public void setIncreaseAmount(Integer increaseAmount) {
		this.increaseAmount = increaseAmount;
	}

	public Integer getDecreaseTenor() {
		return decreaseTenor;
	}

	public void setDecreaseTenor(Integer decreaseTenor) {
		this.decreaseTenor = decreaseTenor;
	}

	public Integer getDecreaseAmount() {
		return decreaseAmount;
	}

	public void setDecreaseAmount(Integer decreaseAmount) {
		this.decreaseAmount = decreaseAmount;
	}

	public Integer getDealBalanceAmount() {
		return DealBalanceAmount;
	}

	public void setDealBalanceAmount(Integer dealBalanceAmount) {
		DealBalanceAmount = dealBalanceAmount;
	}

	public long getFeeApplicableAt() {
		return feeApplicableAt;
	}

	public void setFeeApplicableAt(long feeApplicableAt) {
		this.feeApplicableAt = feeApplicableAt;
	}

	public BigDecimal getMinBps() {
		return minBps;
	}

	public void setMinBps(BigDecimal minBps) {
		this.minBps = minBps;
	}

	public BigDecimal getMaxBps() {
		return maxBps;
	}

	public void setMaxBps(BigDecimal maxBps) {
		this.maxBps = maxBps;
	}

	public BigDecimal getMaxFeeAmount() {
		return maxFeeAmount;
	}

	public void setMaxFeeAmount(BigDecimal maxFeeAmount) {
		this.maxFeeAmount = maxFeeAmount;
	}

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	public BigDecimal getAimAchieveBps() {
		return aimAchieveBps;
	}

	public void setAimAchieveBps(BigDecimal aimAchieveBps) {
		this.aimAchieveBps = aimAchieveBps;
	}

	public BigDecimal getAimAchieveAmount() {
		return aimAchieveAmount;
	}

	public void setAimAchieveAmount(BigDecimal aimAchieveAmount) {
		this.aimAchieveAmount = aimAchieveAmount;
	}

	public long getApplyFeeOf() {
		return applyFeeOf;
	}

	public void setApplyFeeOf(long applyFeeOf) {
		this.applyFeeOf = applyFeeOf;
	}

	public long getFeePayableBy() {
		return feePayableBy;
	}

	public void setFeePayableBy(long feePayableBy) {
		this.feePayableBy = feePayableBy;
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

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "CCY_SYS_SEQ", referencedColumnName = "CCY_SYS_SEQ", insertable = false, updatable = false)
	private CurrencyModel currencyModel;

	public CurrencyModel getCurrencyModel() {
		return currencyModel;
	}

	public void setCurrencyModel(CurrencyModel currencyModel) {
		this.currencyModel = currencyModel;
	}

	public RiskFeeTypeModel() {
		super();
	}

	public RiskFeeTypeModel(long sysSeq, String riskFeeTypeCode, String riskFeeTypeName, String interfaceCode,
			Integer risktype, Integer isAllowSharing, Integer isFeeStartB4DealDate, Integer isApplyBPSSpread,
			BigDecimal minDolarAmount, long feeCode, Integer isAllInTypeFee, long invoiceFeeUpon, long invoicingPeriod,
			Integer isInterestFee, long incomeBookin, Integer isCalculate, Integer transactionRecalculateFee,
			Integer transactionAmendRecalculateFee, Integer participationBoghtRecalculateFee,
			Integer participationBoghtAmendRecalculateFee, Integer distRecalculateFee, Integer distAmendRecalculateFee,
			Integer increaseTenor, Integer increaseAmount, Integer decreaseTenor, Integer decreaseAmount,
			Integer dealBalanceAmount, long feeApplicableAt, BigDecimal minBps, BigDecimal maxBps,
			BigDecimal maxFeeAmount, long ccySysSeq, BigDecimal aimAchieveBps, BigDecimal aimAchieveAmount,
			long applyFeeOf, long feePayableBy, int status, int versionNo, StatusModel statusModel,
			CurrencyModel currencyModel) {
		super();
		this.sysSeq = sysSeq;
		this.riskFeeTypeCode = riskFeeTypeCode;
		this.riskFeeTypeName = riskFeeTypeName;
		this.interfaceCode = interfaceCode;
		this.risktype = risktype;
		this.isAllowSharing = isAllowSharing;
		this.isFeeStartB4DealDate = isFeeStartB4DealDate;
		this.isApplyBPSSpread = isApplyBPSSpread;
		this.minDolarAmount = minDolarAmount;
		this.feeCode = feeCode;
		this.isAllInTypeFee = isAllInTypeFee;
		this.invoiceFeeUpon = invoiceFeeUpon;
		this.invoicingPeriod = invoicingPeriod;
		this.isInterestFee = isInterestFee;
		this.incomeBookin = incomeBookin;
		this.isCalculate = isCalculate;
		this.transactionRecalculateFee = transactionRecalculateFee;
		this.transactionAmendRecalculateFee = transactionAmendRecalculateFee;
		this.participationBoghtRecalculateFee = participationBoghtRecalculateFee;
		this.participationBoghtAmendRecalculateFee = participationBoghtAmendRecalculateFee;
		this.distRecalculateFee = distRecalculateFee;
		this.distAmendRecalculateFee = distAmendRecalculateFee;
		this.increaseTenor = increaseTenor;
		this.increaseAmount = increaseAmount;
		this.decreaseTenor = decreaseTenor;
		this.decreaseAmount = decreaseAmount;
		DealBalanceAmount = dealBalanceAmount;
		this.feeApplicableAt = feeApplicableAt;
		this.minBps = minBps;
		this.maxBps = maxBps;
		this.maxFeeAmount = maxFeeAmount;
		this.ccySysSeq = ccySysSeq;
		this.aimAchieveBps = aimAchieveBps;
		this.aimAchieveAmount = aimAchieveAmount;
		this.applyFeeOf = applyFeeOf;
		this.feePayableBy = feePayableBy;
		this.status = status;
		this.versionNo = versionNo;
		this.statusModel = statusModel;
		this.currencyModel = currencyModel;
	}
	
	



}
