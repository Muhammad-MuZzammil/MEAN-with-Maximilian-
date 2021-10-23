package com.corrtec.corrrisk.distribution.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;

/**
 * @author Syed Ghulam Dastagir
 */


@Repository
public interface DAATransDistributionCtryRepository extends JpaRepository<DAATransDistributionCtryModel, Long>{

	long deleteByDealSysSeq(long dealSysSeq);

	List<DAATransDistributionCtryModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
	@Query("SELECT daa "
			+ "FROM DAATransDistributionCtryModel As daa "
			+ "INNER JOIN FETCH daa.daaTransDistributionCtryDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.ctryLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.ctryLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.ctryLimitTypeInfoModel lmtTypeInfo "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransDistributionCtryModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	/**
	 * Method which fetches the Country exposures (DCR, ICR, etc) from a Distribution's
	 * exposure repository. (for all dist types except contingent distributions)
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
			+ " FROM DAATransDistributionCtryModel daa "
			+ " JOIN daa.daaTransDistributionCtryDetailModel daaDetail JOIN daa.daaTransDistributionCtryExposureModel daaExposure "
			+ " JOIN daa.distModel dealInfo "
			+ " JOIN daa.dealActorModel atp "
			+ " JOIN daa.ctryModel ctry JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaDetail.parentLimitDetailSysSeq" //Only LT rows
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaExposure.ctryLimitDetailSysSeq" //This is done to avoid a Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);
	
	/**
	 * Method which fetches the Country exposures (DCR, ICR, etc) from a Distribution's
	 * exposure repository. (for contingent distributions)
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
			+ " FROM DAATransDistributionCtryModel daa "
			+ " JOIN daa.daaTransDistributionCtryDetailModel daaDetail JOIN daa.daaTransDistributionCtryExposureModel daaExposure "
			+ " JOIN daa.distModel dealInfo "
			+ " JOIN daa.dealActorModel atp "
			+ " JOIN daa.ctryModel ctry JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq AND daa.uwSysSeq = :uwSysSeq "
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaDetail.parentLimitDetailSysSeq" //Only LT rows
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaExposure.ctryLimitDetailSysSeq" //This is done to avoid a Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposuresContingent(@Param("dealSysSeq") long dealSysSeq,
			@Param("uwSysSeq") long uwSysSeq);
}
