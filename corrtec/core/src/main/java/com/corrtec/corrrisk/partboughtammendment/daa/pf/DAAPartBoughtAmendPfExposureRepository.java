package com.corrtec.corrrisk.partboughtammendment.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAAPartBoughtAmendPfExposureRepository extends JpaRepository<DAAPartBoughtAmendPfExposureModel, Long> {

	@Query("Select daa from DAAPartBoughtAmendPfExposureModel daa where daa.daaPartBoughtAmendPfModel.dealSysSeq= :transId")
	List<DAAPartBoughtAmendPfExposureModel> findAllByDealSysSeq(long transId);

//	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
//			+ "daaExp.pfLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
//			+ "FROM DAAPartBoughtAmendPfExposureModel As daaExp INNER JOIN daaExp.daaPartBoughtAmendPfModel daa INNER JOIN daaExp.pfLimitDetailModel lmt INNER JOIN lmt.sysLimittypeModel lmttype "
//			+ "WHERE daa.dealSysSeq=:dealSysSeq")
//	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDaaPartBoughtAmendPfModelDealSysSeq(long dealSysSeq);
	
	
	
	@Query("Select NEW com.corrtec.corrrisk.partboughtammendment.daa.pf.DAAPartBoughtAmendPfExposureModel " + "(trx.sysSeq ,  "
			+ "trx.pfLimitDetailSysSeq ,  " + "trx.grossExposureAmt ,  " + "trx.grossExposureAmtCV ,  "
			+ "trx.cummulativeExposureAmt ,  " + "trx.cummulativeExposureAmtCV ,  " + "trx.netExposureAmt ,  " + "trx.netExposureAmtCV ,  "
			+ "trx.unapprovedDistEffectsAmtCV ,  " + "trx.approvedDistEffectsAmtCV ,  " + "trx.submittedAmtCV ,  "
			+ "trx.blockedAmtCV ,  " + "trx.utilizedAmtCV ,  " + "trx.mitigatedAmtCV ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.pfLimitDetailModel ,  "
			+ "trx.daaPartBoughtAmendPfModel  ) " + "from DAAPartBoughtAmendPfExposureModel trx "
			+ " INNER JOIN trx.daaPartBoughtAmendPfModel  " + " where trx.daaPartBoughtAmendPfModel.dealSysSeq =:dealSysSeq")
	List<DAAPartBoughtAmendPfExposureModel> getDAAPBAPfExposureModel(long dealSysSeq);
	

}
