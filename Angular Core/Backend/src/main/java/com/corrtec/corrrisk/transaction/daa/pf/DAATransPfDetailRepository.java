package com.corrtec.corrrisk.transaction.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPfDetailRepository extends JpaRepository<DAATransPfDetailModel, Long> {

	@Query("Select daa from DAATransPfDetailModel daa where daa.daaTransPfModel.dealSysSeq= :transId")
	List<DAATransPfDetailModel> findAllByDealSysSeq(long transId);

	long deleteByDaaTransPfModelDealSysSeq(long dealSysSeq);
}
