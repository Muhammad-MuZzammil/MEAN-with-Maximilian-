package com.corrtec.corrrisk.transactionamendment.daa.ctry;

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
public interface DAATransAmendCtryDetailRepository extends JpaRepository<DAATransAmendCtryDetailModel, Long> {

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransAmendCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT daa FROM DAATransAmendCtryDetailModel daa WHERE daa.daaTransAmendCtryModel.dealSysSeq = :transId")
	List<DAATransAmendCtryDetailModel> findAllByDealSysSeq(Long transId);

	@Modifying
	@Query("update DAATransAmendCtryDetailModel daad set daad.reservationSysSeq=null "
			+ "where daad.sysSeq IN (select daad.sysSeq "
			+ "from DAATransAmendCtryModel daa "
			+ "Join daa.daaTransAmendCtryDetailModel daad "
			+ "where daa.dealSysSeq=:dealSysSeq)")
	public int removeReservations(@Param("dealSysSeq") long dealSysSeq);

	@Modifying
	@Query(nativeQuery=true)
	void updateIsLimitChange(@Param("amendSysSeq") long amendSysSeq, @Param("parentSysSeq") long parentSysSeq);

}
