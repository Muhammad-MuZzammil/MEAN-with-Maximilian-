package com.corrtec.corrrisk.partbought.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtCtryExposureRepository
		extends JpaRepository<DAATransPartBoughtCtryExposureModel, Long> {

	long deleteByDaaTransPartBoughtCtryModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtCtryExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtCtryModel  "
			+ " where daa.daaTransPartBoughtCtryModel.dealSysSeq= :transId")
	List<DAATransPartBoughtCtryExposureModel> findAllByDealSysSeq(Long transId);

	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.ctryLimitDetailSysSeq, daaExp.grossExpAmtCV, daaExp.netExpAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransPartBoughtCtryExposureModel As daaExp INNER JOIN daaExp.daaTransPartBoughtCtryModel daa INNER JOIN daaExp.ctryLimitDetailModel lmt INNER JOIN lmt.ctryLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);
	
	@Query("Select NEW com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel " + "(trx.sysSeq ,  "
			+ "trx.ctryLimitDetailSysSeq ,  " + "trx.grossExpAmt ,  " + "trx.grossExpAmtCV ,  "
			+ "trx.cumulativeExpAmt ,  " + "trx.cumulativeExpAmtCV ,  " + "trx.netExpAmt ,  " + "trx.netExpAmtCV ,  "
			+ "trx.unAppDistEffectAmtCV ,  " + "trx.appDistEffectAmtCV ,  " + "trx.submittedAmtCv ,  "
			+ "trx.blockedAmtCv ,  " + "trx.utilizedAmtCv ,  " + "trx.mitigationAmtCv ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.ctryLimitDetailModel ,  "
			+ "trx.daaTransPartBoughtCtryModel  ) " + "from DAATransPartBoughtCtryExposureModel trx "
			+ " INNER JOIN trx.daaTransPartBoughtCtryModel  " + " where trx.daaTransPartBoughtCtryModel.dealSysSeq =:dealSysSeq")
	List<DAATransPartBoughtCtryExposureModel> getDAAPBCtryExposureModel(long dealSysSeq);
	
	
	
	@Query("Select daa from DAATransPartBoughtCtryExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtCtryModel  "
			+ " where daa.daaTransPartBoughtCtryModel.dealSysSeq= :pbSysSeq")
	List<DAATransPartBoughtCtryExposureModel> findAllByDealSysSeq(long pbSysSeq);

}
