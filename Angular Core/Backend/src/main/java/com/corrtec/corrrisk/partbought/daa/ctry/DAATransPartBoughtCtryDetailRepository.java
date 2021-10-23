package com.corrtec.corrrisk.partbought.daa.ctry;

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
public interface DAATransPartBoughtCtryDetailRepository extends JpaRepository<DAATransPartBoughtCtryDetailModel, Long> {

	long deleteByDaaTransPartBoughtCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT daa FROM DAATransPartBoughtCtryDetailModel daa WHERE daa.daaTransPartBoughtCtryModel.dealSysSeq = :transId")
	List<DAATransPartBoughtCtryDetailModel> findAllByDealSysSeq(Long transId);
	
	@Modifying
	@Query("update DAATransPartBoughtCtryDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransPartBoughtCtryModel daa "
			+ "Join daa.daaTransPartBoughtCtryDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);

}
