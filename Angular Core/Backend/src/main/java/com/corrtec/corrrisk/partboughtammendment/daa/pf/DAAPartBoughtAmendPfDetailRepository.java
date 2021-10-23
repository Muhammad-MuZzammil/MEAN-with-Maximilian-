package com.corrtec.corrrisk.partboughtammendment.daa.pf;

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
public interface DAAPartBoughtAmendPfDetailRepository extends JpaRepository<DAAPartBoughtAmendPfDetailModel, Long> {

	@Query("Select daa from DAAPartBoughtAmendPfDetailModel daa where daa.daaPartBoughtAmendPfModel.dealSysSeq= :transId")
	List<DAAPartBoughtAmendPfDetailModel> findAllByDealSysSeq(long transId);

	long deleteByDaaPartBoughtAmendPfModelDealSysSeq(long dealSysSeq);
	
	@Modifying
	@Query(nativeQuery=true)
	void updateIsLimitChange(@Param("amendSysSeq") long amendSysSeq, @Param("parentSysSeq") long parentSysSeq);

}
