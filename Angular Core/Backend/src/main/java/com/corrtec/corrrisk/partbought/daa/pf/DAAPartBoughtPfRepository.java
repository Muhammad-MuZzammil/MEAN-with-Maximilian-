package com.corrtec.corrrisk.partbought.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAAPartBoughtPfRepository extends JpaRepository<DAAPartBoughtPfModel, Long> {

	List<DAAPartBoughtPfModel> findAllByDealSysSeq(long dealsysSeq);

	@Query("SELECT daa " + "FROM DAAPartBoughtPfModel As daa INNER JOIN FETCH daa.daaPartBoughtPfDetailModel daaDetail "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAAPartBoughtPfModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDealSysSeq(long dealSysSeq);

}
