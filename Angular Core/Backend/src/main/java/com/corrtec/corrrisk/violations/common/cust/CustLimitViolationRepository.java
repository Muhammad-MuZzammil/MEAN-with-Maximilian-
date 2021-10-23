package com.corrtec.corrrisk.violations.common.cust;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto;


@Repository
public interface CustLimitViolationRepository extends BaseRepository<CustLimitViolationModel, Long>, CustomizedBaseRepository<CustLimitViolationModel, Long> {

	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto "
			+ "(CV.committedLimitCcySysSeq, CV.committedLimitCcyRate, CV.committedLimitAmt, "
			+ "CV.committedLimitAmtCV, CV.committedLimitComments, "
			+ "AT.actorName || ' : ' || CP.cbcode || ' - ' || CP.cbname || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A'), CCY.ccyCode) "
			+ "FROM CustLimitViolationModel CV "
			+ "INNER JOIN CV.dealViolation V "
			+ "INNER JOIN CV.actorType AT "
			+ "INNER JOIN CV.counterParty CP "
			+ "INNER JOIN CP.ucrModel U "	
			+ "INNER JOIN CV.ccyModel CCY "
			+ "WHERE V.sysSeq=:violationSysSeq "
			+ "ORDER BY AT.sortOrder ASC")
	public List<CommittedLimitsDetailDto> getCommittedLimitsAll(@Param("violationSysSeq") Long violationSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.CommittedLimitsDetailDto "
			+ "(CV.committedLimitCcySysSeq, CV.committedLimitCcyRate, CV.committedLimitAmt, "
			+ "CV.committedLimitAmtCV, CV.committedLimitComments, "
			+ "AT.actorName || ' : ' || CP.cbcode || ' - ' || CP.cbname || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A'), CCY.ccyCode) "
			+ "FROM CustLimitViolationModel CV "
			+ "INNER JOIN CV.dealViolation V "
			+ "INNER JOIN CV.actorType AT "
			+ "INNER JOIN CV.counterParty CP "
			+ "INNER JOIN CP.ucrModel U "
			+ "INNER JOIN CV.ccyModel CCY "
			+ "WHERE V.sysSeq=:violationSysSeq AND CV.actorTypeSysSeq=:actorTypeSysSeq "
			+ "ORDER BY AT.sortOrder ASC")
	public List<CommittedLimitsDetailDto> getCommittedLimitsDetail(@Param("violationSysSeq") Long violationSysSeq, @Param("actorTypeSysSeq") Long actorTypeSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto "
			+ "(CV.lmtGenRestrc, CV.lmtStdRestrc, "
			+ "AT.actorName || ' : ' || CP.cbcode || ' - ' || CP.cbname || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A')) "
			+ "FROM CustLimitViolationModel CV "
			+ "INNER JOIN CV.dealViolation V "
			+ "INNER JOIN CV.actorType AT "
			+ "INNER JOIN CV.counterParty CP "
			+ "INNER JOIN CP.ucrModel U "		
			+ "WHERE V.sysSeq=:violationSysSeq "
			+ "ORDER BY AT.sortOrder ASC")
	public List<RestrictionsDetailDto> getRestrictionsAll(@Param("violationSysSeq") Long violationSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.violations.common.dtos.RestrictionsDetailDto "
			+ "(CV.lmtGenRestrc, CV.lmtStdRestrc, "
			+ "AT.actorName || ' : ' || CP.cbcode || ' - ' || CP.cbname || '; Risk Rating (IG): ' || COALESCE(U.ucrCode,'N/A')) "
			+ "FROM CustLimitViolationModel CV "
			+ "INNER JOIN CV.dealViolation V "
			+ "INNER JOIN CV.actorType AT "
			+ "INNER JOIN CV.counterParty CP "
			+ "INNER JOIN CP.ucrModel U "
			+ "WHERE V.sysSeq=:violationSysSeq AND CV.actorTypeSysSeq=:actorTypeSysSeq "
			+ "ORDER BY AT.sortOrder ASC")
	public List<RestrictionsDetailDto> getRestrictionsDetail(@Param("violationSysSeq") Long violationSysSeq, @Param("actorTypeSysSeq") Long actorTypeSysSeq);

	long deleteByDealViolationSysSeq(long sysSeq);
}

