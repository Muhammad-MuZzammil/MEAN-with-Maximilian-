package com.corrtec.corrrisk.partbought.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAAPartBoughtPfDetailRepository extends JpaRepository<DAAPartBoughtPfDetailModel, Long> {

	@Query("Select daa from DAAPartBoughtPfDetailModel daa where daa.daaPartBoughtPfModel.dealSysSeq= :transId")
	List<DAAPartBoughtPfDetailModel> findAllByDealSysSeq(long transId);

	long deleteByDaaPartBoughtPfModelDealSysSeq(long dealSysSeq);
}
