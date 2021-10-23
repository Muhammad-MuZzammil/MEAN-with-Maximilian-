package com.corrtec.corrrisk.distribution.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransDistributionCustDetailOptionalRepository
		extends JpaRepository<DAATransDistributionCustDetailOptionalModel, Long> {

	long deleteByDaaTransDistributionCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionCustDetailModel daa where daa.daaTransDistributionCustModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionCustDetailModel> findAllByDealSysSeq(Long pvlDealSysSeq);
}
