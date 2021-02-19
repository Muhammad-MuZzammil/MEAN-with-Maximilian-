package com.corrtec.corrrisk.transactionamendment.daa.ctry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendCtryDetailOptionalRepository extends JpaRepository<DAATransAmendCtryDetailOptionalModel, Long> {

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(long dealSysSeq);
}
