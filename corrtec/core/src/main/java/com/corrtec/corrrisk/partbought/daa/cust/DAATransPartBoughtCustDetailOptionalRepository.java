package com.corrtec.corrrisk.partbought.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtCustDetailOptionalRepository
		extends JpaRepository<DAATransPartBoughtCustDetailOptionalModel, Long> {

	long deleteByDaaTransPartBoughtCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtCustDetailModel daa where daa.daaTransPartBoughtCustModel.dealSysSeq= :transId")
	List<DAATransPartBoughtCustDetailOptionalModel> findAllByDealSysSeq(long transId);
}
