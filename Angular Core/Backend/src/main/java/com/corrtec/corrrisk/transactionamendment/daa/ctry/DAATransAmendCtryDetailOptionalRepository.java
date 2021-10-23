package com.corrtec.corrrisk.transactionamendment.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendCtryDetailOptionalRepository extends JpaRepository<DAATransAmendCtryDetailOptionalModel, Long> {

	@Query("Select daa from DAATransAmendCtryDetailOptionalModel daa " + " INNER JOIN daa.daaTransAmendCtryModel  "
			+ " where daa.daaTransAmendCtryModel.dealSysSeq= :transAmendId")
	List<DAATransAmendCtryDetailOptionalModel> findAllCtryDetailOptByDealSysSeq(long transAmendId);
	
	
	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransAmendCtryModelDealSysSeq(long dealSysSeq);
}
