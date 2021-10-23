package com.corrtec.corrrisk.transaction.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPfRepository extends JpaRepository<DAATransPfModel, Long> {

	List<DAATransPfModel> findAllByDealSysSeq(long dealsysSeq);

	@Query("SELECT daa " + "FROM DAATransPfModel As daa INNER JOIN FETCH daa.daaTransPfDetailModel daaDetail "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransPfModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDealSysSeq(long dealSysSeq);

	//List<DAATransCtryModel> saveAll(List<DAATransCtryModel> daaTransCtryModel);

}
