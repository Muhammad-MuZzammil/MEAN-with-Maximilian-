package com.corrtec.corrrisk.violations.common.pf;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface PfLimitDetailViolationRepository extends BaseRepository<PfLimitDetailViolationModel, Long>, CustomizedBaseRepository<PfLimitDetailViolationModel, Long> {

	long deleteByDealViolationPfLimitModelDealViolationSysSeq(long sysSeq);
	
}
