package com.corrtec.corrrisk.transactionamendment.daa.cust;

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
public interface DAATransAmendCustExposureRepository extends JpaRepository<DAATransAmendCustExposureModel, Long> {

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransAmendCustExposureModel daa " + "INNER JOIN daa.daaTransAmendCustModel "
			+ " where daa.daaTransAmendCustModel.dealSysSeq= :transAmendId")
	List<DAATransAmendCustExposureModel> findAllCustExpByDealSysSeq(long transAmendId);

	@Query("Select daa from DAATransAmendCustExposureModel daa " + "INNER JOIN daa.daaTransAmendCustModel "
			+ " where daa.daaTransAmendCustModel.parentDealSysSeq= :PrntDealSysSeq")
	List<DAATransAmendCustExposureModel> findAllCustExpByDealSysSeqPrntDealSysSeq(long PrntDealSysSeq);
	
	
	
	@Query("Select New com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel" + "(trx.sysSeq, "
			+ "trx.cbLimitDetailSysSeq,  " + "trx.grossExposureAmt, " + "trx.grossExposureAmtCV,  "
			+ "trx.cummulativeExposureAmt,  " + "trx.cummulativeExposureAmtCV,  " + "trx.netExposureAmt,  "
			+ "trx.netExposureAmtCV,  " + "trx.unapprovedDistEffectsAmtCV,  " + "trx.approvedDistEffectsAmtCV,  "
			+ "trx.submittedAmtCV,  " + "trx.blockedAmtCV,  " + "trx.utilizedAmtCV,  " + "trx.mitigatedAmtCV,  "
			+ "trx.limitTypeSysSeq,  " + "trx.isGross,  " + "trx.unAppDistEffectAmt,  " + "trx.appDistEffectAmt,  "
			+ "trx.submittedAmt,  " + "trx.blockedAmt,  " + "trx.utilizedAmt,  " + "trx.mitigationAmt,  "
			+ "trx.cbLimitDetailModel,  " + "trx.daaTransAmendCustModel  )" + " from DAATransAmendCustExposureModel trx "
			+ "INNER JOIN trx.daaTransAmendCustModel " + " where trx.daaTransAmendCustModel.dealSysSeq= :transId")
	List<DAATransAmendCustExposureModel> getDAATransAmendCustExposureModel(long transId);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.cbLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransAmendCustExposureModel As daaExp INNER JOIN daaExp.daaTransAmendCustModel daa INNER JOIN daaExp.cbLimitDetailModel lmt INNER JOIN lmt.cbLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

}
