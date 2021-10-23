package com.corrtec.corrrisk.partbought.daa.ctry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtCtryDetailOptionalRepository
		extends JpaRepository<DAATransPartBoughtCtryDetailOptionalModel, Long> {

	long deleteByDaaTransPartBoughtCtryModelDealSysSeq(long dealSysSeq);

}
