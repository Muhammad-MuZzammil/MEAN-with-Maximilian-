package com.corrtec.corrrisk.distribution.daa.agr;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransDistributionAgrDetailRepository
		extends JpaRepository<DAATransDistributionAgrDetailModel, Long> {

	long deleteByDaaTransDistributionAgrModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAgrDetailModel daa where daa.daaTransDistributionAgrModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAgrDetailModel> findAllByDealSysSeq(Long pvlDealSysSeq);
}
