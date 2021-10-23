package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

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
public interface DAATransPartBoughtAmendCtryDetailRepository extends JpaRepository<DAATransPartBoughtAmendCtryDetailModel, Long> {

	long deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT daa FROM DAATransPartBoughtAmendCtryDetailModel daa WHERE daa.daaTransPartBoughtAmendCtryModel.dealSysSeq = :transId")
	List<DAATransPartBoughtAmendCtryDetailModel> findAllByDealSysSeq(Long transId);
	
	@Modifying
	@Query("update DAATransPartBoughtAmendCtryDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransPartBoughtAmendCtryModel daa "
			+ "Join daa.daaTransPartBoughtAmendCtryDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);

	@Modifying
	@Query(nativeQuery=true)
	void updateIsLimitChange(@Param("amendSysSeq") long amendSysSeq, @Param("parentSysSeq") long parentSysSeq);

}
