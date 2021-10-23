package com.corrtec.corrrisk.transactionamendment.daa.ctry;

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
public interface DAATransAmendCtryExposureRepository extends JpaRepository<DAATransAmendCtryExposureModel, Long> {

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransAmendCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.ctryLimitDetailSysSeq, daaExp.grossExpAmtCV, daaExp.netExpAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransAmendCtryExposureModel As daaExp INNER JOIN daaExp.daaTransAmendCtryModel daa INNER JOIN daaExp.ctryLimitDetailModel lmt INNER JOIN lmt.ctryLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	@Query("Select daa from DAATransAmendCtryExposureModel daa " + " INNER JOIN daa.daaTransAmendCtryModel  "
			+ " where daa.daaTransAmendCtryModel.dealSysSeq= :transAmendId")
	List<DAATransAmendCtryExposureModel> findAllCtryExpByDealSysSeq(long transAmendId);
	
	@Query("Select daa from DAATransAmendCtryExposureModel daa " + " INNER JOIN daa.daaTransAmendCtryModel  "
			+ " where daa.daaTransAmendCtryModel.parentDealSysSeq= :parentDealSysSeq")
	List<DAATransAmendCtryExposureModel> findAllByCtryExpPrntDealSysSeq(long parentDealSysSeq);
	

	@Query("Select NEW com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel " + "(trx.sysSeq ,  "
			+ "trx.ctryLimitDetailSysSeq ,  " + "trx.grossExpAmt ,  " + "trx.grossExpAmtCV ,  "
			+ "trx.cumulativeExpAmt ,  " + "trx.cumulativeExpAmtCV ,  " + "trx.netExpAmt ,  " + "trx.netExpAmtCV ,  "
			+ "trx.unAppDistEffectAmtCV ,  " + "trx.appDistEffectAmtCV ,  " + "trx.submittedAmtCv ,  "
			+ "trx.blockedAmtCv ,  " + "trx.utilizedAmtCv ,  " + "trx.mitigationAmtCv ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.ctryLimitDetailModel ,  "
			+ "trx.daaTransAmendCtryModel  ) " + "from DAATransAmendCtryExposureModel trx "
			+ " INNER JOIN trx.daaTransAmendCtryModel  " + " where trx.daaTransAmendCtryModel.dealSysSeq= :transId")
	List<DAATransAmendCtryExposureModel> getDAATransAmendCtryExposureModel(long transId);

}
