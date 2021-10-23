package com.corrtec.corrrisk.violations.common.ctry;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface CtryLimitDetailViolationRepository extends BaseRepository<CtryLimitDetailViolationModel, Long>,
		CustomizedBaseRepository<CtryLimitDetailViolationModel, Long> {

	long deleteByDealViolationCtryLimitModelDealViolationSysSeq(long sysSeq);

}
