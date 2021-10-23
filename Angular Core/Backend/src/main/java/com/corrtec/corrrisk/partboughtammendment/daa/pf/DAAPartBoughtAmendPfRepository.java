package com.corrtec.corrrisk.partboughtammendment.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAAPartBoughtAmendPfRepository extends JpaRepository<DAAPartBoughtAmendPfModel, Long> {

	List<DAAPartBoughtAmendPfModel> findAllByDealSysSeq(long dealsysSeq);

	@Query("SELECT daa " + "FROM DAAPartBoughtAmendPfModel As daa INNER JOIN FETCH daa.daaPartBoughtAmendPfDetailModel daaDetail "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAAPartBoughtAmendPfModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDealSysSeq(long dealSysSeq);

}
