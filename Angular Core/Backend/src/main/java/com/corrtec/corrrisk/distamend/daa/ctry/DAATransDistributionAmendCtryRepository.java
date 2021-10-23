package com.corrtec.corrrisk.distamend.daa.ctry;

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
public interface DAATransDistributionAmendCtryRepository extends JpaRepository<DAATransDistributionAmendCtryModel, Long>{

	long deleteByDealSysSeq(long dealSysSeq);

	List<DAATransDistributionAmendCtryModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
	@Query("SELECT daa "
			+ "FROM DAATransDistributionAmendCtryModel As daa "
			+ "INNER JOIN FETCH daa.daaTransDistributionAmendCtryDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.ctryLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.ctryLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.ctryLimitTypeInfoModel lmtTypeInfo "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransDistributionAmendCtryModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	/**
	 * Method which fetches the Country exposures (DCR, ICR, etc) from a Distribution's
	 * exposure repository. (for all dist types except contingent distributions)
	 * @param dealSysSeq Parent deal's system sequence number
	 * @return A Dto containing all Country exposures.
	 */
	
	//Reviewed
	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAALimitExposureDto "
			+ " (daa.dealSysSeq, daa.sysSeq, atp.actorCode, atp.actorName, "
			+ " ctry.ctryCode, ctry.ctryName, ltp.lmtTypeCode, ltp.lmtTypeName, ltp.isGrossLmt, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExpAmt END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExpAmtCV END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExpAmt END, " 
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExpAmtCV END "
			+ " ,atp.sortOrder, ltdisp.sortOrder)"
			+ " FROM DAATransDistributionAmendCtryModel daa "
			+ " JOIN daa.daaTransDistributionAmendCtryDetailModel daaDetail JOIN daa.daaTransDistributionAmendCtryExposureModel daaExposure "
			+ " JOIN daa.distAmendModel dealInfo "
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
	
	//Reviewed
	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAALimitExposureDto "
			+ " (daa.dealSysSeq, daa.sysSeq, atp.actorCode, atp.actorName, "
			+ " ctry.ctryCode, ctry.ctryName, ltp.lmtTypeCode, ltp.lmtTypeName, ltp.isGrossLmt, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExpAmt END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExpAmtCV END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExpAmt END, " 
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExpAmtCV END "
			+ " ,atp.sortOrder, ltdisp.sortOrder)"
			+ " FROM DAATransDistributionAmendCtryModel daa "
			+ " JOIN daa.daaTransDistributionAmendCtryDetailModel daaDetail JOIN daa.daaTransDistributionAmendCtryExposureModel daaExposure "
			+ " JOIN daa.distAmendModel dealInfo "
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
