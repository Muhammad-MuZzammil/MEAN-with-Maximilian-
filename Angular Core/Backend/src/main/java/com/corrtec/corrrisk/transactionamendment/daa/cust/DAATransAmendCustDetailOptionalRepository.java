package com.corrtec.corrrisk.transactionamendment.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendCustDetailOptionalRepository extends JpaRepository<DAATransAmendCustDetailOptionalModel, Long> {

	
	@Query("Select daa from DAATransAmendCustDetailOptionalModel daa " + " INNER JOIN daa.daaTransAmendCustModel  "
			+ " where daa.daaTransAmendCustModel.dealSysSeq= :transAmendId")
	List<DAATransAmendCustDetailOptionalModel> findAllCustDetailOptByDealSysSeq(long transAmendId);
	
	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransAmendCustModelDealSysSeq(long dealSysSeq);
}
