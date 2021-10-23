package com.corrtec.corrrisk.distribution.daa.ctry;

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
public interface DAATransDistributionCtryExposureRepository extends JpaRepository<DAATransDistributionCtryExposureModel, Long> {

	long deleteByDaaTransDistributionCtryModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionCtryExposureModel daa where daa.daaTransDistributionCtryModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionCtryExposureModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.ctryLimitDetailSysSeq, daaExp.grossExpAmtCV, daaExp.netExpAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransDistributionCtryExposureModel As daaExp INNER JOIN daaExp.daaTransDistributionCtryModel daa INNER JOIN daaExp.ctryLimitDetailModel lmt INNER JOIN lmt.ctryLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	
}
