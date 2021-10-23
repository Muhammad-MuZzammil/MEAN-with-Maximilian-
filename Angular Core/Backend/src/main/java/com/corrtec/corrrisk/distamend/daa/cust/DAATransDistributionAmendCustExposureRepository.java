package com.corrtec.corrrisk.distamend.daa.cust;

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
public interface DAATransDistributionAmendCustExposureRepository extends JpaRepository<DAATransDistributionAmendCustExposureModel, Long> {

	long deleteByDaaTransDistributionAmendCustModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAmendCustExposureModel daa where daa.daaTransDistributionAmendCustModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAmendCustExposureModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.cbLimitDetailSysSeq, daaExp.grossExposureAmtCV, daaExp.netExposureAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransDistributionAmendCustExposureModel As daaExp INNER JOIN daaExp.daaTransDistributionAmendCustModel daa INNER JOIN daaExp.cbLimitDetailModel lmt INNER JOIN lmt.cbLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

}
