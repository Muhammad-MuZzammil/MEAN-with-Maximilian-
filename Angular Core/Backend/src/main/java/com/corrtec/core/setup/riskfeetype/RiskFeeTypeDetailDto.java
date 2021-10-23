package com.corrtec.core.setup.riskfeetype;

import java.math.BigDecimal;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

/**
 * This is the Dto for the Detail Screen of the business entity 'Risk Fee Type'.
 * <br> It contains data attributes which are required on the UI Detail screen.
 * @author Afreen Ekram
 * @see com.corrtec.core.setup.riskfeetype.RiskFeeTypeModel
 */

public class RiskFeeTypeDetailDto {

	private long sysSeq;

	@Pattern(regexp = "^[A-Za-z0-9]*$", message = "{riskfeetype.riskFeeTypeCode.pattern}")
	@Size( max = 16, message = "{riskfeetype.riskFeeTypeCode.size}")
	@NotBlank(message = "{riskfeetype.riskFeeTypeCode.notBlank}")
	private String riskFeeTypeCode;

	@Pattern(regexp = "^[A-Za-z0-9]*$", message = "{riskfeetype.riskFeeTypeName.pattern}")
	@Size( max = 35, message = "{riskfeetype.riskFeeTypeName.size}")
	@NotBlank(message = "{riskfeetype.riskFeeTypeName.notBlank}")
	private String riskFeeTypeName;


	//@Pattern(regexp = "^[A-Za-z0-9]*$", message = "{riskfeetype.interfaceCode.pattern}")
	//@Size(max = 50, message = "{riskfeetype.interfaceCode.size}")
	//@NotBlank(message = "{riskfeetype.interfaceCode.notBlank}")
	private String interfaceCode;

	private Integer risktype;

	private long feeCode;

	
//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isAllInTypeFee.pattern}")	
//	@Range(max=1, message="{riskfeetype.isAllInTypeFee.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isAllInTypeFee.notNull}")
	private Integer isAllInTypeFee;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isInterestFee.pattern}")	
//	@Range(max=1, message="{riskfeetype.isInterestFee.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isInterestFee.notNull}")
	private Integer isInterestFee;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isApplyBPSSpread.pattern}")	
	//@Range(max=1, message="{riskfeetype.isApplyBPSSpread.zeroOrOne}")

//	@NotNull(message="{riskfeetype.isApplyBPSSpread.notNull}")
	private Integer isApplyBPSSpread;

//	@DecimalMax("10000")
//	@Digits(fraction=5, integer = 5, message ="{riskfeetype.minBps.digit}")
//	@PositiveOrZero(message = "{Entered value is negative}")

//	@Pattern(regexp="^\\d*\\.\\d{0,5}$", message="{riskfeetype.minBps.pattern}")	
//	@PositiveOrZero(message = "{riskfeetype.minBps.positiveorzero}")
	private BigDecimal minBps;

//	@DecimalMax("10000")
//	@Digits(fraction=5, integer = 5, message ="{riskfeetype.maxBps.digit}")
//	@Pattern(regexp="^\\d*\\.\\d{0,5}$", message="{riskfeetype.maxBps.pattern}")	
//	@PositiveOrZero(message = "{riskfeetype.maxBps.positiveorzero}")
	private BigDecimal maxBps;

	//@Digits(fraction = 5, integer = 0, message = "{riskfeetype.aimAchieveBps.digit}")
//	@PositiveOrZero(message = "{riskfeetype.aimAchieveBps.positiveorzero}")
	private BigDecimal aimAchieveBps;

	//@Digits(fraction=5, integer = 3, message ="{riskfeetype.maxFeeAmount.digit}")
	//@PositiveOrZero(message = "{riskfeetype.maxFeeAmount.positiveorzero}")
	private BigDecimal maxFeeAmount;

	//@Digits(fraction=5, integer = 3, message ="{riskfeetype.aimAchieveAmount.digit}")
	//@PositiveOrZero(message = "{riskfeetype.aimAchieveAmount.positiveorzero}")
	private BigDecimal minDolarAmount;

	private BigDecimal aimAchieveAmount;

	private long invoiceFeeUpon;

	private long incomeBookin;

	private long invoicingPeriod;

	private long applyFeeOf;

	private long feePayableBy;

	private long feeApplicableAt;

	private Integer isAllowSharing;

//	@Pattern(regexp="^\\d*$", message="{riskfeetype.isFeeStartB4DealDate.pattern}")	
	//@Range(max=1, message="{riskfeetype.isFeeStartB4DealDate.zeroOrOne}")
//	@NotNull(message="{riskfeetype.isFeeStartB4DealDate.notNull}")
	private Integer isFeeStartB4DealDate;

	private long ccySysSeq;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{riskfeetype.ccyName.pattern}")
//	@Size(max=16, message="{riskfeetype.ccyName.size}")
//	@NotBlank(message="{riskfeetype.ccyName.notBlank}")
	private String ccyCode;

	@NotNull(message = "{riskfeetype.status.notNull}")
	private long status;

	private String statusDescr;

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

	public Integer getIsInterestFee() {
		return isInterestFee;
	}

	public void setIsInterestFee(Integer isInterestFee) {
		this.isInterestFee = isInterestFee;
	}

	public Integer getIsApplyBPSSpread() {
		return isApplyBPSSpread;
	}

	public void setIsApplyBPSSpread(Integer isApplyBPSSpread) {
		this.isApplyBPSSpread = isApplyBPSSpread;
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

	public BigDecimal getAimAchieveBps() {
		return aimAchieveBps;
	}

	public void setAimAchieveBps(BigDecimal aimAchieveBps) {
		this.aimAchieveBps = aimAchieveBps;
	}

	public BigDecimal getMinDolarAmount() {
		return minDolarAmount;
	}

	public void setMinDolarAmount(BigDecimal minDolarAmount) {
		this.minDolarAmount = minDolarAmount;
	}

	public BigDecimal getMaxFeeAmount() {
		return maxFeeAmount;
	}

	public void setMaxFeeAmount(BigDecimal maxFeeAmount) {
		this.maxFeeAmount = maxFeeAmount;
	}

	public BigDecimal getAimAchieveAmount() {
		return aimAchieveAmount;
	}

	public void setAimAchieveAmount(BigDecimal aimAchieveAmount) {
		this.aimAchieveAmount = aimAchieveAmount;
	}

	public long getInvoiceFeeUpon() {
		return invoiceFeeUpon;
	}

	public void setInvoiceFeeUpon(long invoiceFeeUpon) {
		this.invoiceFeeUpon = invoiceFeeUpon;
	}

	public long getIncomeBookin() {
		return incomeBookin;
	}

	public void setIncomeBookin(long incomeBookin) {
		this.incomeBookin = incomeBookin;
	}

	public long getInvoicingPeriod() {
		return invoicingPeriod;
	}

	public void setInvoicingPeriod(long invoicingPeriod) {
		this.invoicingPeriod = invoicingPeriod;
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

	public long getFeeApplicableAt() {
		return feeApplicableAt;
	}

	public void setFeeApplicableAt(long feeApplicableAt) {
		this.feeApplicableAt = feeApplicableAt;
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

	public long getCcySysSeq() {
		return ccySysSeq;
	}

	public void setCcySysSeq(long ccySysSeq) {
		this.ccySysSeq = ccySysSeq;
	}

	
	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public RiskFeeTypeDetailDto() {

	}

	public RiskFeeTypeDetailDto(long sysSeq,
			String riskFeeTypeCode,
			String riskFeeTypeName,
			String interfaceCode, Integer risktype, long feeCode, Integer isAllInTypeFee, Integer isInterestFee,
			Integer isApplyBPSSpread, BigDecimal minBps, BigDecimal maxBps, BigDecimal aimAchieveBps,
			BigDecimal maxFeeAmount, BigDecimal minDolarAmount, BigDecimal aimAchieveAmount, long invoiceFeeUpon,
			long incomeBookin, long invoicingPeriod, long applyFeeOf, long feePayableBy, long feeApplicableAt,
			Integer isAllowSharing, Integer isFeeStartB4DealDate, long ccySysSeq, String ccyCode,
			long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.riskFeeTypeCode = riskFeeTypeCode;
		this.riskFeeTypeName = riskFeeTypeName;
		this.interfaceCode = interfaceCode;
		this.risktype = risktype;
		this.feeCode = feeCode;
		this.isAllInTypeFee = isAllInTypeFee;
		this.isInterestFee = isInterestFee;
		this.isApplyBPSSpread = isApplyBPSSpread;
		this.minBps = minBps;
		this.maxBps = maxBps;
		this.aimAchieveBps = aimAchieveBps;
		this.maxFeeAmount = maxFeeAmount;
		this.minDolarAmount = minDolarAmount;
		this.aimAchieveAmount = aimAchieveAmount;
		this.invoiceFeeUpon = invoiceFeeUpon;
		this.incomeBookin = incomeBookin;
		this.invoicingPeriod = invoicingPeriod;
		this.applyFeeOf = applyFeeOf;
		this.feePayableBy = feePayableBy;
		this.feeApplicableAt = feeApplicableAt;
		this.isAllowSharing = isAllowSharing;
		this.isFeeStartB4DealDate = isFeeStartB4DealDate;
		this.ccySysSeq = ccySysSeq;
		this.ccyCode = ccyCode;
		this.status = status;
		this.statusDescr = statusDescr;
	}



}
