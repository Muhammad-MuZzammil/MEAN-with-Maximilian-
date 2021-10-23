package com.corrtec.corrrisk.transaction.daa.cust;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransCustDetailRepository extends JpaRepository<DAATransCustDetailModel, Long> {

	long deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransCustDetailModel daa where daa.daaTransCustModel.dealSysSeq= :transId")
	List<DAATransCustDetailModel> findAllByDealSysSeq(long transId);
	
	@Modifying
	@Query("update DAATransCustDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransCustModel daa "
			+ "Join daa.daaTransCustDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);

}
