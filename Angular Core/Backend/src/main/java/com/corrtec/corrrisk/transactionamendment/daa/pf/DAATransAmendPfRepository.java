package com.corrtec.corrrisk.transactionamendment.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendPfRepository extends JpaRepository<DAATransAmendPfModel, Long> {

	List<DAATransAmendPfModel> findAllByDealSysSeq(long dealsysSeq);

	@Query("SELECT daa " + "FROM DAATransAmendPfModel As daa INNER JOIN FETCH daa.daaTransAmendPfDetailModel daaDetail "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransAmendPfModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDealSysSeq(long dealSysSeq);

}
