package com.corrtec.corrrisk.transaction.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransCtryExposureRepository extends JpaRepository<DAATransCtryExposureModel, Long> {

	long deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeq(long dealSysSeq, long guarSysSeq);

	long deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeqIsNull(long dealSysSeq);
	
	long deleteByDaaTransCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.ctryLimitDetailSysSeq, daaExp.grossExpAmtCV, daaExp.netExpAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransCtryExposureModel As daaExp INNER JOIN daaExp.daaTransCtryModel daa INNER JOIN daaExp.ctryLimitDetailModel lmt INNER JOIN lmt.ctryLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	@Query("Select daa from DAATransCtryExposureModel daa " + " INNER JOIN daa.daaTransCtryModel  "
			+ " where daa.daaTransCtryModel.dealSysSeq= :transId")
	List<DAATransCtryExposureModel> findAllByDealSysSeq(long transId);

	@Query("Select NEW com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel " + "(trx.sysSeq ,  "
			+ "trx.ctryLimitDetailSysSeq ,  " + "trx.grossExpAmt ,  " + "trx.grossExpAmtCV ,  "
			+ "trx.cumulativeExpAmt ,  " + "trx.cumulativeExpAmtCV ,  " + "trx.netExpAmt ,  " + "trx.netExpAmtCV ,  "
			+ "trx.unAppDistEffectAmtCV ,  " + "trx.appDistEffectAmtCV ,  " + "trx.submittedAmtCv ,  "
			+ "trx.blockedAmtCv ,  " + "trx.utilizedAmtCv ,  " + "trx.mitigationAmtCv ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.ctryLimitDetailModel ,  "
			+ "trx.daaTransCtryModel  ) " + "from DAATransCtryExposureModel trx "
			+ " INNER JOIN trx.daaTransCtryModel  " + " where trx.daaTransCtryModel.dealSysSeq= :transId")
	List<DAATransCtryExposureModel> getDAATransCtryExposureModel(long transId);

}
