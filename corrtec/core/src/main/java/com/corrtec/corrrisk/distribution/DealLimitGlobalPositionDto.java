package com.corrtec.corrrisk.distribution;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
public interface DealLimitGlobalPositionDto {

	String getGlobalLimitPosition();
	String getIsExpiryDateViolation();
	Date getExpiryDate();
	String getIsRestrictedViolation();
	String getIsReferrerRequired();
	String getRestrictions();
	String getIsStatusViolation();
	String getActorType();
	Integer getActorTypeSysSeq();
	Integer getSortOrder();
}
