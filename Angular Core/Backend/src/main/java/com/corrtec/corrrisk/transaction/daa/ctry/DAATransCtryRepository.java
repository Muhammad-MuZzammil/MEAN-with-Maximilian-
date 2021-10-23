package com.corrtec.corrrisk.transaction.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransCtryRepository extends JpaRepository<DAATransCtryModel, Long> {

	long deleteByDealSysSeqAndGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDealSysSeqAndGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDealSysSeq(long dealSysSeq);

	@Query("SELECT daa " + "FROM DAATransCtryModel As daa " + "INNER JOIN FETCH daa.daaTransCtryDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.ctryLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.ctryLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.ctryLimitTypeInfoModel lmtTypeInfo " + "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransCtryModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	
	@Query("Select daa from DAATransCtryModel daa " 
			+ " where daa.dealSysSeq= :dealSysSeq")
	List<DAATransCtryModel> findAllByDealSysSeq(Long dealSysSeq);

	/**
	 * Method which fetches the Country exposures (DCR, ICR, Guar DCR etc) from a
	 * transaction's exposure repository.
	 * 
	 * @param dealSysSeq Parent deal's system sequence number
	 * @return A Dto containing all Country exposures.
	 */

	
	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAALimitExposureDto "
			+ " (daa.dealSysSeq, daa.sysSeq, atp.actorCode, atp.actorName, "
			+ " ctry.ctryCode, ctry.ctryName, ltp.lmtTypeCode, ltp.lmtTypeName, ltp.isGrossLmt, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExpAmt END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExpAmtCV END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExpAmt END, " 
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExpAmtCV END "
			+ " ,atp.sortOrder, ltdisp.sortOrder)"
			+ " FROM DAATransCtryModel daa "
			+ " JOIN daa.daaTransCtryDetailModel daaDetail JOIN daa.daaTransCtryExposureModel daaExposure "
			+ " JOIN daa.transModel dealInfo "
			+ " JOIN daa.dealActorModel atp " + " JOIN daa.ctryModel ctry JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaDetail.parentLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaExposure.ctryLimitDetailSysSeq" // This is done to avoid a
																				// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);

}
