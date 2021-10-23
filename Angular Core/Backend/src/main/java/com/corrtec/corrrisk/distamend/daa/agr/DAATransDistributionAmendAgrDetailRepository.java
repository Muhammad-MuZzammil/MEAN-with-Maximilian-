package com.corrtec.corrrisk.distamend.daa.agr;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransDistributionAmendAgrDetailRepository
		extends JpaRepository<DAATransDistributionAmendAgrDetailModel, Long> {

	long deleteByDaaTransDistributionAmendAgrModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAmendAgrDetailModel daa where daa.daaTransDistributionAmendAgrModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAmendAgrDetailModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
	

}
