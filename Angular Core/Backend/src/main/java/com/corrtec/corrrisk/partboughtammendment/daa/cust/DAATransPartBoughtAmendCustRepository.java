package com.corrtec.corrrisk.partboughtammendment.daa.cust;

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
public interface DAATransPartBoughtAmendCustRepository extends JpaRepository<DAATransPartBoughtAmendCustModel, Long> {
	long deleteByDealSysSeq(long dealSysSeq);

	public List<DAATransPartBoughtAmendCustModel> findAllByDealSysSeq(long dealsysSeq);

	@Query("SELECT daa " + "FROM DAATransPartBoughtCustModel As daa "
			+ "INNER JOIN FETCH daa.daaTransPartBoughtCustDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.cbLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.cbLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.cbLimitTypeInfoModel lmtTypeInfo " + "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransPartBoughtAmendCustModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	/**
	 * This method fetches the Customer exposures (CUST, PCP, GUAR etc) from the
	 * pParticipation Bought's exposure repository.
	 * 
	 * @param dealSysSeq Parent deal's system sequence number
	 * @return A Dto containing all Customer exposures.
	 */

	// Reviewed
	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAALimitExposureDto "
			+ " (daa.dealSysSeq, daa.sysSeq, atp.actorCode, atp.actorName, "
			+ " cb.cbcode, cb.cbname, ltp.lmtTypeCode, ltp.lmtTypeName, ltp.isGrossLmt, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExposureAmt END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExposureAmtCV END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExposureAmt END, " 
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExposureAmtCV END "
			+ " ,atp.sortOrder, ltdisp.sortOrder)"
			+ " FROM DAATransPartBoughtAmendCustModel daa "
			+ " JOIN daa.daaTransPartBoughtAmendCustDetailModel daaDetail JOIN daa.daaTransPartBoughtAmendCustExposureModel daaExposure "
			+ " JOIN daa.PartBoughtAmmendmentModel dealInfo "
			+ " JOIN daa.dealActorModel atp " + " JOIN daa.cpModel cb JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.cbLimitDetailSysSeq = daaDetail.prntCBLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.cbLimitDetailSysSeq = daaExposure.cbLimitDetailSysSeq" // This is done to avoid a
																						// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);

}
