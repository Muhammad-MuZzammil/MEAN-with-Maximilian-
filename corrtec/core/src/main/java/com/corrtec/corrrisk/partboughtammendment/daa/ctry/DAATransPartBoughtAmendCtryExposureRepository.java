package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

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
public interface DAATransPartBoughtAmendCtryExposureRepository
		extends JpaRepository<DAATransPartBoughtAmendCtryExposureModel, Long> {

	long deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransPartBoughtAmendCtryExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtAmendCtryModel  "
			+ " where daa.daaTransPartBoughtAmendCtryModel.dealSysSeq= :pbId")
	List<DAATransPartBoughtAmendCtryExposureModel> findAllCtryExpByDealSysSeq(Long pbId);
	
	@Query("Select daa from DAATransPartBoughtAmendCtryExposureModel daa " + " INNER JOIN daa.daaTransPartBoughtAmendCtryModel  "
			+ " where daa.daaTransPartBoughtAmendCtryModel.parentSysSeq= :parentSysSeq")
	List<DAATransPartBoughtAmendCtryExposureModel> findAllByCtryExpPrntDealSysSeq(Long parentSysSeq);
	
	
	

//	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
//			+ "daaExp.ctryLimitDetailSysSeq, daaExp.grossExpAmtCV, daaExp.netExpAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
//			+ "FROM DAATransPartBoughtCtryExposureModel As daaExp INNER JOIN daaExp.daaTransPartBoughtCtryModel daa INNER JOIN daaExp.ctryLimitDetailModel lmt INNER JOIN lmt.ctryLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
//			+ "WHERE daa.dealSysSeq=:dealSysSeq")
//	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);
//	
	@Query("Select NEW com.corrtec.corrrisk.partboughtammendment.daa.ctry.DAATransPartBoughtAmendCtryExposureModel " + "(trx.sysSeq ,  "
			+ "trx.ctryLimitDetailSysSeq ,  " + "trx.grossExpAmt ,  " + "trx.grossExpAmtCV ,  "
			+ "trx.cumulativeExpAmt ,  " + "trx.cumulativeExpAmtCV ,  " + "trx.netExpAmt ,  " + "trx.netExpAmtCV ,  "
			+ "trx.unAppDistEffectAmtCV ,  " + "trx.appDistEffectAmtCV ,  " + "trx.submittedAmtCv ,  "
			+ "trx.blockedAmtCv ,  " + "trx.utilizedAmtCv ,  " + "trx.mitigationAmtCv ,  " + "trx.limitTypeSysSeq ,  "
			+ "trx.isGross ,  " + "trx.unAppDistEffectAmt ,  " + "trx.appDistEffectAmt ,  " + "trx.submittedAmt ,  "
			+ "trx.blockedAmt ,  " + "trx.utilizedAmt ,  " + "trx.mitigationAmt ,  " + "trx.ctryLimitDetailModel ,  "
			+ "trx.daaTransPartBoughtAmendCtryModel  ) " + "from DAATransPartBoughtAmendCtryExposureModel trx "
			+ " INNER JOIN trx.daaTransPartBoughtAmendCtryModel  " + " where trx.daaTransPartBoughtAmendCtryModel.dealSysSeq =:dealSysSeq")
	List<DAATransPartBoughtAmendCtryExposureModel> getDAAPBACtryExposureModel(long dealSysSeq);

}
