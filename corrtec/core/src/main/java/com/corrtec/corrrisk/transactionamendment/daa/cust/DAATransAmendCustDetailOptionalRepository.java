package com.corrtec.corrrisk.transactionamendment.daa.cust;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendCustDetailOptionalRepository extends JpaRepository<DAATransAmendCustDetailOptionalModel, Long> {

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(long dealSysSeq);
}
