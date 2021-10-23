package com.corrtec.corrrisk.partboughtammendment.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtAmendCustDetailOptionalRepository
		extends JpaRepository<DAATransPartBoughtAmendCustDetailOptionalModel, Long> {

	long deleteByDaaTransPartBoughtAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtAmendCustDetailOptionalModel daa where daa.daaTransPartBoughtAmendCustModel.dealSysSeq= :transId")
	List<DAATransPartBoughtAmendCustDetailOptionalModel> findAllByDealSysSeq(long transId);
}
