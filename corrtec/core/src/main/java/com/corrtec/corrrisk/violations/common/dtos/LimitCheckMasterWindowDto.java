package com.corrtec.corrrisk.violations.common.dtos;

import java.util.Date;

public interface LimitCheckMasterWindowDto {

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
