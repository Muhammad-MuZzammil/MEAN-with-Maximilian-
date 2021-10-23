package com.corrtec.corrrisk.partbought.daa.cust;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtCustExposureRepository
		extends JpaRepository<DAATransPartBoughtCustExposureModel, Long> {

	long deleteByDaaTransPartBoughtCustModelDealSysSeq(long dealSysSeq);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.cbLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransPartBoughtCustExposureModel As daaExp INNER JOIN daaExp.daaTransPartBoughtCustModel daa INNER JOIN daaExp.cbLimitDetailModel lmt INNER JOIN lmt.cbLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtCustExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtCustModel  "
			+ " where daa.daaTransPartBoughtCustModel.dealSysSeq= :transId")
	List<DAATransPartBoughtCustExposureModel> findAllByDealSysSeq(long transId);
	
	@Query("Select New com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel" + "(trx.sysSeq, "
			+ "trx.cbLimitDetailSysSeq,  " + "trx.grossExposureAmt, " + "trx.grossExposureAmtCV,  "
			+ "trx.cummulativeExposureAmt,  " + "trx.cummulativeExposureAmtCV,  " + "trx.netExposureAmt,  "
			+ "trx.netExposureAmtCV,  " + "trx.unapprovedDistEffectsAmtCV,  " + "trx.approvedDistEffectsAmtCV,  "
			+ "trx.submittedAmtCV,  " + "trx.blockedAmtCV,  " + "trx.utilizedAmtCV,  " + "trx.mitigatedAmtCV,  "
			+ "trx.limitTypeSysSeq,  " + "trx.isGross,  " + "trx.unAppDistEffectAmt,  " + "trx.appDistEffectAmt,  "
			+ "trx.submittedAmt,  " + "trx.blockedAmt,  " + "trx.utilizedAmt,  " + "trx.mitigationAmt,  "
			+ "trx.cbLimitDetailModel,  " + "trx.daaTransPartBoughtCustModel  )" + " from DAATransPartBoughtCustExposureModel trx "
			+ "INNER JOIN trx.daaTransPartBoughtCustModel " + " where trx.daaTransPartBoughtCustModel.dealSysSeq =:dealSysSeq")
	List<DAATransPartBoughtCustExposureModel> getDAAPBCustExposureModel(long dealSysSeq);
}
