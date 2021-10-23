package com.corrtec.corrrisk.transaction.daa.cust;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransCustDetailOptionalRepository extends JpaRepository<DAATransCustDetailOptionalModel, Long> {

	long deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransCustModelDealSysSeq(long dealSysSeq);
}
