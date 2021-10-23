package com.corrtec.corrrisk.violations.common.cust;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface CustLimitDetailViolationRepository extends BaseRepository<CustLimitDetailViolationModel, Long>,
		CustomizedBaseRepository<CustLimitDetailViolationModel, Long> {

	long deleteByDealViolationCustLimitModelDealViolationSysSeq(long sysSeq);
}
