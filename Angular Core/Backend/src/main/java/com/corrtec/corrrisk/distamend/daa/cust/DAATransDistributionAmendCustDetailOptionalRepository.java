package com.corrtec.corrrisk.distamend.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransDistributionAmendCustDetailOptionalRepository
		extends JpaRepository<DAATransDistributionAmendCustDetailOptionalModel, Long> {

	long deleteByDaaTransDistributionAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAmendCustDetailModel daa where daa.daaTransDistributionAmendCustModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAmendCustDetailModel> findAllByDealSysSeq(Long pvlDealSysSeq);
}
