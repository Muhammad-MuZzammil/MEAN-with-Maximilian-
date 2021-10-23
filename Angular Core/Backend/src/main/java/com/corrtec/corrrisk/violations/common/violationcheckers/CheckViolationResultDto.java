package com.corrtec.corrrisk.violations.common.violationcheckers;

import java.math.BigDecimal;
import java.util.Date;

import com.corrtec.core.common.GlobalConstants;

public class CheckViolationResultDto {

	private Byte isViolation;
	private Byte isActorStatusViolation;
	private Long actorLimitStatus;
	private Byte isActorLimitExpiryViolation;
	private Date actorLimitExpiry;
	private Byte isActorLimitRestrictionsViolations;
	private String actorLimitRestrictions;
	private Byte isActorLimitIsRestrictedViolation;
	private Byte isActorLimitIsUOLViolation; 
	private Byte isLimitAmountExcessViolation;
	private BigDecimal excesAmountCV;
	private Byte isLimitTenorExcessViolation;
	private Long tenorExcess;
	private Byte isThresholdExcessViolation;
	private BigDecimal thresholdExcessAmountCV;

	public CheckViolationResultDto() {
		super();
		this.isViolation=GlobalConstants.BYTE_FALSE;
		this.isActorStatusViolation=GlobalConstants.BYTE_FALSE;
		this.isActorLimitExpiryViolation=GlobalConstants.BYTE_FALSE;
		this.isActorLimitRestrictionsViolations=GlobalConstants.BYTE_FALSE;
		this.isActorLimitIsRestrictedViolation=GlobalConstants.BYTE_FALSE;
		this.isActorLimitIsUOLViolation=GlobalConstants.BYTE_FALSE;
		this.isLimitAmountExcessViolation=GlobalConstants.BYTE_FALSE;
		this.isLimitTenorExcessViolation=GlobalConstants.BYTE_FALSE;
		this.actorLimitStatus=0L;
		this.actorLimitRestrictions="";
		this.excesAmountCV=BigDecimal.ZERO;
		this.tenorExcess=0L;
		this.isThresholdExcessViolation=GlobalConstants.BYTE_FALSE;
		this.thresholdExcessAmountCV=BigDecimal.ZERO;
		// TODO Auto-generated constructor stub
	}

	public Byte getIsViolation() {
		return isViolation;
	}

	public void setIsViolation(Byte isViolation) {
		this.isViolation = isViolation;
	}

	public Byte getIsActorStatusViolation() {
		return isActorStatusViolation;
	}

	public void setIsActorStatusViolation(Byte isActorStatusViolation) {
		this.isActorStatusViolation = isActorStatusViolation;
	}

	public Long getActorLimitStatus() {
		return actorLimitStatus;
	}

	public void setActorLimitStatus(Long actorLimitStatus) {
		this.actorLimitStatus = actorLimitStatus;
	}

	public Byte getIsActorLimitExpiryViolation() {
		return isActorLimitExpiryViolation;
	}

	public void setIsActorLimitExpiryViolation(Byte isActorLimitExpiryViolation) {
		this.isActorLimitExpiryViolation = isActorLimitExpiryViolation;
	}

	public Date getActorLimitExpiry() {
		return actorLimitExpiry;
	}

	public void setActorLimitExpiry(Date actorLimitExpiry) {
		this.actorLimitExpiry = actorLimitExpiry;
	}

	public Byte getIsActorLimitRestrictionsViolations() {
		return isActorLimitRestrictionsViolations;
	}

	public void setIsActorLimitRestrictionsViolations(Byte isActorLimitRestrictionsViolations) {
		this.isActorLimitRestrictionsViolations = isActorLimitRestrictionsViolations;
	}

	public String getActorLimitRestrictions() {
		return actorLimitRestrictions;
	}

	public void setActorLimitRestrictions(String actorLimitRestrictions) {
		this.actorLimitRestrictions = actorLimitRestrictions;
	}

	public Byte getIsActorLimitIsRestrictedViolation() {
		return isActorLimitIsRestrictedViolation;
	}

	public void setIsActorLimitIsRestrictedViolation(Byte isActorLimitIsRestrictedViolation) {
		this.isActorLimitIsRestrictedViolation = isActorLimitIsRestrictedViolation;
	}

	public Byte getIsActorLimitIsUOLViolation() {
		return isActorLimitIsUOLViolation;
	}

	public void setIsActorLimitIsUOLViolation(Byte isActorLimitIsUOLViolation) {
		this.isActorLimitIsUOLViolation = isActorLimitIsUOLViolation;
	}

	public Byte getIsLimitAmountExcessViolation() {
		return isLimitAmountExcessViolation;
	}

	public void setIsLimitAmountExcessViolation(Byte isLimitAmountExcessViolation) {
		this.isLimitAmountExcessViolation = isLimitAmountExcessViolation;
	}

	public BigDecimal getExcesAmountCV() {
		return excesAmountCV;
	}

	public void setExcesAmountCV(BigDecimal excesAmountCV) {
		this.excesAmountCV = excesAmountCV;
	}

	public Byte getIsLimitTenorExcessViolation() {
		return isLimitTenorExcessViolation;
	}

	public void setIsLimitTenorExcessViolation(Byte isLimitTenorExcessViolation) {
		this.isLimitTenorExcessViolation = isLimitTenorExcessViolation;
	}

	public Long getTenorExcess() {
		return tenorExcess;
	}

	public void setTenorExcess(Long tenorExcess) {
		this.tenorExcess = tenorExcess;
	}

	public Byte getIsThresholdExcessViolation() {
		return isThresholdExcessViolation;
	}

	public void setIsThresholdExcessViolation(Byte isThresholdExcess) {
		this.isThresholdExcessViolation = isThresholdExcess;
	}

	public BigDecimal getThresholdExcessAmountCV() {
		return thresholdExcessAmountCV;
	}

	public void setThresholdExcessAmountCV(BigDecimal thresholdExcessAmountCV) {
		this.thresholdExcessAmountCV = thresholdExcessAmountCV;
	}


}
