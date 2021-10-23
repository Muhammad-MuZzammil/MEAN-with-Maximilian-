package com.corrtec.corrrisk.partboughtammendment.daa.cust;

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
public interface DAATransPartBoughtAmendCustExposureRepository
		extends JpaRepository<DAATransPartBoughtAmendCustExposureModel, Long> {

	long deleteByDaaTransPartBoughtAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.cbLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransPartBoughtAmendCustExposureModel As daaExp INNER JOIN daaExp.daaTransPartBoughtAmendCustModel daa INNER JOIN daaExp.cbLimitDetailModel lmt INNER JOIN lmt.cbLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtAmendCustExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtAmendCustModel  "
			+ " where daa.daaTransPartBoughtAmendCustModel.dealSysSeq= :pbAmendId")
	List<DAATransPartBoughtAmendCustExposureModel> findAllCustExpByDealSysSeq(long pbAmendId);
	
	

	@Query("Select daa from DAATransPartBoughtAmendCustExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtAmendCustModel  "
			+ " where daa.daaTransPartBoughtAmendCustModel.parentSysSeq= :prntDealSysSeq")
	List<DAATransPartBoughtAmendCustExposureModel> findAllCustExpByDealSysSeqPrntDealSysSeq(long prntDealSysSeq);
	
	
	@Query("Select New com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel" + "(trx.sysSeq, "
			+ "trx.cbLimitDetailSysSeq,  " + "trx.grossExposureAmt, " + "trx.grossExposureAmtCV,  "
			+ "trx.cummulativeExposureAmt,  " + "trx.cummulativeExposureAmtCV,  " + "trx.netExposureAmt,  "
			+ "trx.netExposureAmtCV,  " + "trx.unapprovedDistEffectsAmtCV,  " + "trx.approvedDistEffectsAmtCV,  "
			+ "trx.submittedAmtCV,  " + "trx.blockedAmtCV,  " + "trx.utilizedAmtCV,  " + "trx.mitigatedAmtCV,  "
			+ "trx.limitTypeSysSeq,  " + "trx.isGross,  " + "trx.unAppDistEffectAmt,  " + "trx.appDistEffectAmt,  "
			+ "trx.submittedAmt,  " + "trx.blockedAmt,  " + "trx.utilizedAmt,  " + "trx.mitigationAmt,  "
			+ "trx.cbLimitDetailModel,  " + "trx.daaTransPartBoughtAmendCustModel  )" + " from DAATransPartBoughtAmendCustExposureModel trx "
			+ "INNER JOIN trx.daaTransPartBoughtAmendCustModel " + " where trx.daaTransPartBoughtAmendCustModel.dealSysSeq =:dealSysSeq")
	List<DAATransPartBoughtAmendCustExposureModel> getDAAPBACustExposureModel(long dealSysSeq);
}
