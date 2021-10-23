package com.corrtec.corrrisk.transactionamendment.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendPfDetailRepository extends JpaRepository<DAATransAmendPfDetailModel, Long> {

	@Query("Select daa from DAATransAmendPfDetailModel daa where daa.daaTransAmendPfModel.dealSysSeq= :transId")
	List<DAATransAmendPfDetailModel> findAllByDealSysSeq(long transId);

	long deleteByDaaTransAmendPfModelDealSysSeq(long dealSysSeq);
	
	@Modifying
	@Query(nativeQuery=true)
	void updateIsLimitChange(@Param("amendSysSeq") long amendSysSeq, @Param("parentSysSeq") long parentSysSeq);

}
