package com.corrtec.corrrisk.distribution.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransDistributionCustRepository extends JpaRepository<DAATransDistributionCustModel, Long> {
	long deleteByDealSysSeq(long dealSysSeq);

	List<DAATransDistributionCustModel> findAllByDealSysSeq(Long pvlDealSysSeq);

	@Query("SELECT daa " + "FROM DAATransDistributionCustModel As daa "
			+ "INNER JOIN FETCH daa.daaTransDistributionCustDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.cbLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.cbLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.cbLimitTypeInfoModel lmtTypeInfo " + "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransDistributionCustModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	/**
	 * This method fetches the Customer exposures (CUST, PCP etc) from the
	 * Distribution's exposure repository. (For all dist types except contingent)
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
			+ " FROM DAATransDistributionCustModel daa "
			+ " JOIN daa.daaTransDistributionCustDetailModel daaDetail JOIN daa.daaTransDistributionCustExposureModel daaExposure "
			+ " JOIN daa.distModel dealInfo "
			+ " JOIN daa.dealActorModel atp JOIN daa.cpModel cb JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.cbLimitDetailSysSeq = daaDetail.prntCBLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.cbLimitDetailSysSeq = daaExposure.cbLimitDetailSysSeq" // This is done to avoid a
																						// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);
	
	/**
	 * This method fetches the Customer exposures (CUST, PCP etc) from the
	 * Distribution's exposure repository. (For contingent distributions) 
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
			+ " FROM DAATransDistributionCustModel daa "
			+ " JOIN daa.daaTransDistributionCustDetailModel daaDetail JOIN daa.daaTransDistributionCustExposureModel daaExposure "
			+ " JOIN daa.distModel dealInfo "
			+ " JOIN daa.dealActorModel atp JOIN daa.cpModel cb JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq and daa.uwSysSeq = :uwSysSeq"
			+ " AND daaDetail.cbLimitDetailSysSeq = daaDetail.prntCBLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.cbLimitDetailSysSeq = daaExposure.cbLimitDetailSysSeq" // This is done to avoid a
																						// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposuresContingent(@Param("dealSysSeq") long dealSysSeq,
			@Param("uwSysSeq") long uwSysSeq);
}
