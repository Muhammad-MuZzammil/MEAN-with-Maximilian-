package com.corrtec.corrrisk.transactionamendment.daa.cust;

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
public interface DAATransAmendCustRepository extends JpaRepository<DAATransAmendCustModel, Long> {

	long deleteByDealSysSeqAndGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDealSysSeqAndGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDealSysSeq(long dealSysSeq);
	
	

	List<DAATransAmendCustModel> findAllByDealSysSeq(Long dealsysSeq);

	@Query("SELECT daa " + "FROM DAATransAmendCustModel As daa " + "INNER JOIN FETCH daa.daaTransAmendCustDetailModel daaDetail "
			+ "INNER JOIN FETCH daaDetail.cbLimitDetailModel limitDetail "
			+ "INNER JOIN FETCH limitDetail.cbLimitModel lmtMaster "
			+ "INNER JOIN FETCH limitDetail.cbLimitTypeInfoModel lmtTypeInfo " + "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAATransAmendCustModel> getDAADetailForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	/**
	 * This method fetches the Customer exposures (CUST, PCP, GUAR etc) from the
	 * transaction's exposure repository.
	 * 
	 * @param dealSysSeq Parent deal's system sequence number
	 * @return A Dto containing all Customer exposures.
	 */

	//Reviewed
	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAALimitExposureDto "
			+ " (daa.dealSysSeq, daa.sysSeq, atp.actorCode, atp.actorName, "
			+ " cb.cbcode, cb.cbname, ltp.lmtTypeCode, ltp.lmtTypeName, ltp.isGrossLmt, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExposureAmt END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.netExposureAmtCV END, "
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExposureAmt END, " 
			+ " CASE WHEN dealInfo.status In (180,600,610) THEN 0.00 ELSE daaExposure.grossExposureAmtCV END "
			+ " ,atp.sortOrder, ltdisp.sortOrder)"
			+ " FROM DAATransAmendCustModel daa "
			+ " JOIN daa.daaTransAmendCustDetailModel daaDetail JOIN daa.daaTransAmendCustExposureModel daaExposure "
			+ " JOIN daa.transAmendModel dealInfo "
			+ " JOIN daa.dealActorModel atp " + " JOIN daa.cpModel cb JOIN daaDetail.limitTypeModel ltp "
			+ " JOIN ltp.limittypeDisplayModel ltdisp "
			+ " WHERE daa.dealSysSeq = :dealSysSeq "
			+ " AND daaDetail.cbLimitDetailSysSeq = daaDetail.prntCBLimitDetailSysSeq" // Only LT rows
			+ " AND daaDetail.cbLimitDetailSysSeq = daaExposure.cbLimitDetailSysSeq" // This is done to avoid a
																						// Cartesian join / product
			+ " ORDER BY daa.sysSeq, daaDetail.sysSeq")
	public List<DAALimitExposureDto> fetchDealExposures(@Param("dealSysSeq") long dealSysSeq);

	
	@Query("SELECT cust "
			+ "FROM DAATransAmendCustModel AS cust "
			+ "INNER JOIN FETCH cust.daaTransAmendCustDetailModel daaTransAmendCustDetailModel "
			+ "INNER JOIN FETCH  cust.daaTransAmendCustExposureModel daaTransAmendCustExposureModel "
			+ "INNER JOIN FETCH  cust.daaTransAmendCustDetailOptionalModel daaTransAmendCustDetailOptionalModel "
			+ "WHERE cust.dealSysSeq = :transId")
	public List<DAATransAmendCustModel> getDaaTransAmendCustModel(@Param("transId") Long transId);

	//List<DAATransCustModel> saveAll(List<DAATransCustModel> daaTransCustModel);

	
}
