package com.corrtec.corrrisk.transaction.daa.cust;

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
public interface DAATransCustRepository extends JpaRepository<DAATransCustModel, Long> {

	long deleteByDealSysSeqAndGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDealSysSeqAndGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDealSysSeq(long dealSysSeq);

	List<DAATransCustModel> findAllByDealSysSeq(long dealsysSeq);

	@Query("SELECT daa " + "FROM DAATransCustModel As daa " + "INNER JOIN FETCH daa.daaTransCustDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.cbLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.cbLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.cbLimitTypeInfoModel lmtTypeInfo " + "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransCustModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	/**
	 * This method fetches the Customer exposures (CUST, PCP, GUAR etc) from the
	 * transaction's exposure repository.
	 * 
	 * @param dealSysSeq Parent deal's system sequence number
	 * @return A Dto containing all Customer exposures.
	 */

	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAALimitExposureDto "
			+ " (daa.dealSysSeq, daa.sysSeq, atp.actorCode, atp.actorName, "
			+ " cb.cbcode, cb.cbname, ltp.lmtTypeCode, ltp.lmtTypeName, ltp.isGrossLmt, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExposureAmt END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExposureAmtCV END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExposureAmt END, " 
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExposureAmtCV END " 
			+ " ,atp.sortOrder, ltdisp.sortOrder)"
			+ " FROM DAATransCustModel daa "
			+ " JOIN daa.daaTransCustDetailModel daaDetail JOIN daa.daaTransCustExposureModel daaExposure "
			+ " JOIN daa.transModel dealInfo "
			+ " JOIN daa.dealActorModel atp " + " JOIN daa.cpModel cb JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.cbLimitDetailSysSeq = daaDetail.prntCBLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.cbLimitDetailSysSeq = daaExposure.cbLimitDetailSysSeq" // This is done to avoid a
																						// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);
	
}
