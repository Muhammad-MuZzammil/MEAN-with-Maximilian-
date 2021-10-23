package com.corrtec.corrrisk.transaction.daa.cust;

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
public interface DAATransCustExposureRepository extends JpaRepository<DAATransCustExposureModel, Long> {

	long deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransCustExposureModel daa " + "INNER JOIN daa.daaTransCustModel "
			+ " where daa.daaTransCustModel.dealSysSeq= :transId")
	List<DAATransCustExposureModel> findAllByDealSysSeq(long transId);

	@Query("Select New com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel" + "(trx.sysSeq, "
			+ "trx.cbLimitDetailSysSeq,  " + "trx.grossExposureAmt, " + "trx.grossExposureAmtCV,  "
			+ "trx.cummulativeExposureAmt,  " + "trx.cummulativeExposureAmtCV,  " + "trx.netExposureAmt,  "
			+ "trx.netExposureAmtCV,  " + "trx.unapprovedDistEffectsAmtCV,  " + "trx.approvedDistEffectsAmtCV,  "
			+ "trx.submittedAmtCV,  " + "trx.blockedAmtCV,  " + "trx.utilizedAmtCV,  " + "trx.mitigatedAmtCV,  "
			+ "trx.limitTypeSysSeq,  " + "trx.isGross,  " + "trx.unAppDistEffectAmt,  " + "trx.appDistEffectAmt,  "
			+ "trx.submittedAmt,  " + "trx.blockedAmt,  " + "trx.utilizedAmt,  " + "trx.mitigationAmt,  "
			+ "trx.cbLimitDetailModel,  " + "trx.daaTransCustModel  )" + " from DAATransCustExposureModel trx "
			+ "INNER JOIN trx.daaTransCustModel " + " where trx.daaTransCustModel.dealSysSeq= :transId")
	List<DAATransCustExposureModel> getDAATransCustExposureModel(long transId);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.cbLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransCustExposureModel As daaExp INNER JOIN daaExp.daaTransCustModel daa INNER JOIN daaExp.cbLimitDetailModel lmt INNER JOIN lmt.cbLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

}
