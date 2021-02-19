package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtAmendCtryDetailOptionalRepository
		extends JpaRepository<DAATransPartBoughtAmendCtryDetailOptionalModel, Long> {

	long deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(long dealSysSeq);

}
