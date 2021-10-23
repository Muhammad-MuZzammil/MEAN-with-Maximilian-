package com.corrtec.corrrisk.partbought.daa.pf;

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
public interface DAAPartBoughtPfExposureRepository extends JpaRepository<DAAPartBoughtPfExposureModel, Long> {

	@Query("Select daa from DAAPartBoughtPfExposureModel daa where daa.daaPartBoughtPfModel.dealSysSeq= :transId")
	List<DAAPartBoughtPfExposureModel> findAllByDealSysSeq(long transId);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.pfLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAAPartBoughtPfExposureModel As daaExp INNER JOIN daaExp.daaPartBoughtPfModel daa INNER JOIN daaExp.pfLimitDetailModel lmt INNER JOIN lmt.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDaaPartBoughtPfModelDealSysSeq(long dealSysSeq);
	
	
	
	@Query("Select NEW com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel " + "(trx.sysSeq ,  "
			+ "trx.pfLimitDetailSysSeq ,  " + "trx.grossExposureAmt ,  " + "trx.grossExposureAmtCV ,  "
			+ "trx.cummulativeExposureAmt ,  " + "trx.cummulativeExposureAmtCV ,  " + "trx.netExposureAmt ,  " + "trx.netExposureAmtCV ,  "
			+ "trx.unapprovedDistEffectsAmtCV ,  " + "trx.approvedDistEffectsAmtCV ,  " + "trx.submittedAmtCV ,  "
			+ "trx.blockedAmtCV ,  " + "trx.utilizedAmtCV ,  " + "trx.mitigatedAmtCV ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.pfLimitDetailModel ,  "
			+ "trx.daaPartBoughtPfModel  ) " + "from DAAPartBoughtPfExposureModel trx "
			+ " INNER JOIN trx.daaPartBoughtPfModel  " + " where trx.daaPartBoughtPfModel.dealSysSeq =:dealSysSeq")
	List<DAAPartBoughtPfExposureModel> getDAAPBPfExposureModel(long dealSysSeq);
	

}
