package com.corrtec.corrrisk.transactionamendment.daa.cust;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendCustDetailRepository extends JpaRepository<DAATransAmendCustDetailModel, Long> {

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransAmendCustDetailModel daa where daa.daaTransAmendCustModel.dealSysSeq= :transId")
	List<DAATransAmendCustDetailModel> findAllByDealSysSeq(long transId);
	
	@Modifying
	@Query("update DAATransAmendCustDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransAmendCustModel daa "
			+ "Join daa.daaTransAmendCustDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);

	@Modifying
	@Query(nativeQuery=true)
	void updateIsLimitChange(@Param("amendSysSeq") long amendSysSeq, @Param("parentSysSeq") long parentSysSeq);

	
	@Query("SELECT daa FROM DAATransAmendCustDetailModel daa WHERE daa.daaTransAmendCustModel.sysSeq = :id")
	List<DAATransAmendCustDetailModel> getAllByDAATransAmendCustModelSysSeq(@Param("id")long id);


}
