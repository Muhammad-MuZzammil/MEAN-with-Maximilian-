package com.corrtec.corrrisk.transactionamendment.daa.pf;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransAmendPfExposureRepository extends JpaRepository<DAATransAmendPfExposureModel, Long> {

	@Query("Select daa from DAATransAmendPfExposureModel daa where daa.daaTransAmendPfModel.dealSysSeq= :transId")
	List<DAATransAmendPfExposureModel> findAllByDealSysSeq(long transId);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.pfLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransAmendPfExposureModel As daaExp INNER JOIN daaExp.daaTransAmendPfModel daa  INNER JOIN daaExp.pfLimitDetailModel lmt INNER JOIN lmt.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	long deleteByDaaTransAmendPfModelDealSysSeq(long dealSysSeq);
	
	
	@Query("Select NEW com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel " + "(trx.sysSeq ,  "
			+ "trx.pfLimitDetailSysSeq ,  " + "trx.grossExposureAmt ,  " + "trx.grossExposureAmtCV ,  "
			+ "trx.cummulativeExposureAmt ,  " + "trx.cummulativeExposureAmtCV ,  " + "trx.netExposureAmt ,  " + "trx.netExposureAmtCV ,  "
			+ "trx.unapprovedDistEffectsAmtCV ,  " + "trx.approvedDistEffectsAmtCV ,  " + "trx.submittedAmtCV ,  "
			+ "trx.blockedAmtCV ,  " + "trx.utilizedAmtCV ,  " + "trx.mitigatedAmtCV ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.pfLimitDetailModel ,  "
			+ "trx.daaTransPfModel  ) " + "from DAATransPfExposureModel trx "
			+ " INNER JOIN trx.daaTransPfModel  " + " where trx.daaTransPfModel.dealSysSeq =:dealSysSeq")
	List<DAATransAmendPfExposureModel> getDAATransPfExposureModel(long dealSysSeq);
	
	

}
