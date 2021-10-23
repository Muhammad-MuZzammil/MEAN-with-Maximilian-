package com.corrtec.corrrisk.transactionamendment.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendCtryRepository extends JpaRepository<DAATransAmendCtryModel, Long> {

	long deleteByDealSysSeqAndGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDealSysSeqAndGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDealSysSeq(long dealSysSeq);

	@Query("SELECT daa " + "FROM DAATransAmendCtryModel As daa " + "INNER JOIN FETCH daa.daaTransAmendCtryDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.ctryLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.ctryLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.ctryLimitTypeInfoModel lmtTypeInfo " + "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransAmendCtryModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	List<DAATransAmendCtryModel> findAllByDealSysSeq(long dealSysSeq);

	/**
	 * Method which fetches the Country exposures (DCR, ICR, Guar DCR etc) from a
	 * transaction's exposure repository.
	 * 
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
			+ " FROM DAATransAmendCtryModel daa "
			+ " JOIN daa.daaTransAmendCtryDetailModel daaDetail JOIN daa.daaTransAmendCtryExposureModel daaExposure "
			+ " JOIN daa.transAmendModel dealInfo "
			+ " JOIN daa.dealActorModel atp " + " JOIN daa.ctryModel ctry JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaDetail.parentLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.ctryLimitDetailSysSeq = daaExposure.ctryLimitDetailSysSeq" // This is done to avoid a
																				// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);


	
	@Query("SELECT ctry "
			+ "FROM DAATransAmendCtryModel AS ctry "
			+ "JOIN ctry.daaTransAmendCtryDetailModel ctryDtl "
			+ "JOIN ctry.daaTransAmendCtryExposureModel ctryExp "
			+ "WHERE ctry.dealSysSeq = :transId")
	public List<DAATransAmendCtryModel> getDaaTransAmendCtryModel(@Param("transId") Long transId);


}
