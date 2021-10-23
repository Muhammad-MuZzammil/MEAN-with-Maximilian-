package com.corrtec.corrrisk.transaction.daa.ctry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransCtryDetailOptionalRepository extends JpaRepository<DAATransCtryDetailOptionalModel, Long> {

	long deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransCtryModelDealSysSeq(long dealSysSeq);
}
