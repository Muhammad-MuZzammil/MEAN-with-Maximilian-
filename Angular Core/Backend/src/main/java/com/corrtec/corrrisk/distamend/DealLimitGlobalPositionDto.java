package com.corrtec.corrrisk.distamend;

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
