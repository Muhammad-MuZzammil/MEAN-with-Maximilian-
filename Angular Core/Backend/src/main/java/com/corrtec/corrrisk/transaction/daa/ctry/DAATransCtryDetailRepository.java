package com.corrtec.corrrisk.transaction.daa.ctry;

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
public interface DAATransCtryDetailRepository extends JpaRepository<DAATransCtryDetailModel, Long> {

	long deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT daa FROM DAATransCtryDetailModel daa WHERE daa.daaTransCtryModel.dealSysSeq = :transId")
	List<DAATransCtryDetailModel> findAllByDealSysSeq(Long transId);

	@Modifying
	@Query("update DAATransCtryDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransCtryModel daa "
			+ "Join daa.daaTransCtryDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);
	

}
