package com.corrtec.corrrisk.partbought.daa.cust;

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
public interface DAATransPartBoughtCustDetailRepository extends JpaRepository<DAATransPartBoughtCustDetailModel, Long> {

	long deleteByDaaTransPartBoughtCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtCustDetailModel daa where daa.daaTransPartBoughtCustModel.dealSysSeq= :transId")
	List<DAATransPartBoughtCustDetailModel> findAllByDealSysSeq(long transId);
	
	@Modifying
	@Query("update DAATransPartBoughtCustDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransPartBoughtCustModel daa "
			+ "Join daa.daaTransPartBoughtCustDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);

}
