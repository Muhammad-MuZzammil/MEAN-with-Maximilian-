package com.corrtec.corrrisk.partboughtammendment.daa.cust;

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
public interface DAATransPartBoughtAmendCustDetailRepository extends JpaRepository<DAATransPartBoughtAmendCustDetailModel, Long> {

	long deleteByDaaTransPartBoughtAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtAmendCustDetailModel daa where daa.daaTransPartBoughtAmendCustModel.dealSysSeq= :transId")
	List<DAATransPartBoughtAmendCustDetailModel> findAllByDealSysSeq(long transId);
	
	@Modifying
	@Query("update DAATransPartBoughtAmendCustDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransPartBoughtAmendCustModel daa "
			+ "Join daa.daaTransPartBoughtAmendCustDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);
	
	@Modifying
	@Query(nativeQuery=true)
	void updateIsLimitChange(@Param("amendSysSeq") long amendSysSeq, @Param("parentSysSeq") long parentSysSeq);


}
