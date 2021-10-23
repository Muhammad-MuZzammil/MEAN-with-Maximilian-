package com.corrtec.corrrisk.violations.common.pf;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;


@Repository
public interface PfLimitViolationRepository extends BaseRepository<PfLimitViolationModel, Long>, CustomizedBaseRepository<PfLimitViolationModel, Long> {
	

//	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto "
//			+ "(CV.committedLimitCcySysSeq, CV.committedLimitCcyRate, CV.committedLimitAmt, CV.committedLimitAmtCV, CV.committedLimitComments, "
//			+ "AT.actorName || ' : ' || C.ctryCode || ' - ' || C.ctryName || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A')) "
//			+ "FROM CtryLimitViolationModel CV "
//			+ "INNER JOIN CV.dealViolation V "
//			+ "INNER JOIN CV.actorType AT "
//			+ "INNER JOIN CV.country C "
//			+ "INNER JOIN C.ucrModel U "			
//			+ "WHERE V.sysSeq=:violationSysSeq "
//			+ "ORDER BY AT.sortOrder ASC")
//	public List<CommittedLimitsDetailDto> getCommittedLimitsAll(@Param("violationSysSeq") Long violationSysSeq);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto "
//			+ "(CV.committedLimitCcySysSeq, CV.committedLimitCcyRate, CV.committedLimitAmt, CV.committedLimitAmtCV, CV.committedLimitComments, "
//			+ "AT.actorName || ' : ' || C.ctryCode || ' - ' || C.ctryName || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A')) "
//			+ "FROM CtryLimitViolationModel CV "
//			+ "INNER JOIN CV.dealViolation V "
//			+ "INNER JOIN CV.actorType AT "
//			+ "INNER JOIN CV.country C "
//			+ "INNER JOIN C.ucrModel U "			
//			+ "WHERE V.sysSeq=:violationSysSeq AND CV.actorTypeSysSeq=:actorTypeSysSeq "
//			+ "ORDER BY AT.sortOrder ASC")
//	public CommittedLimitsDetailDto getCommittedLimitsDetail(@Param("violationSysSeq") Long violationSysSeq, @Param("actorTypeSysSeq") Long actorTypeSysSeq);
//
//	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto "
//			+ "(CV.lmtGenRestrc, CV.lmtStdRestrc, "
//			+ "AT.actorName || ' : ' || C.ctryCode || ' - ' || C.ctryName || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A')) "
//			+ "FROM CtryLimitViolationModel CV "
//			+ "INNER JOIN CV.dealViolation V "
//			+ "INNER JOIN CV.actorType AT "
//			+ "INNER JOIN CV.country C "
//			+ "INNER JOIN C.ucrModel U "			
//			+ "WHERE V.sysSeq=:violationSysSeq "
//			+ "ORDER BY AT.sortOrder ASC")
//	public List<RestrictionsDetailDto> getRestrictionsAll(@Param("violationSysSeq") Long violationSysSeq);
//
//	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto "
//			+ "(CV.lmtGenRestrc, CV.lmtStdRestrc, "
//			+ "AT.actorName || ' : ' || C.ctryCode || ' - ' || C.ctryName || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A')) "
//			+ "FROM CtryLimitViolationModel CV "
//			+ "INNER JOIN CV.dealViolation V "
//			+ "INNER JOIN CV.actorType AT "
//			+ "INNER JOIN CV.country C "
//			+ "INNER JOIN C.ucrModel U "			
//			+ "WHERE V.sysSeq=:violationSysSeq AND CV.actorTypeSysSeq=:actorTypeSysSeq "
//			+ "ORDER BY AT.sortOrder ASC")
//	public RestrictionsDetailDto getRestrictionsDetail(@Param("violationSysSeq") Long violationSysSeq, @Param("actorTypeSysSeq") Long actorTypeSysSeq);

	long deleteByDealViolationSysSeq(long sysSeq);
	
}

