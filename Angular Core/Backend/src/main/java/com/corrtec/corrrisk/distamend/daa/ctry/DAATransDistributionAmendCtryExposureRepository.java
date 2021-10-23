package com.corrtec.corrrisk.distamend.daa.ctry;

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
public interface DAATransDistributionAmendCtryExposureRepository extends JpaRepository<DAATransDistributionAmendCtryExposureModel, Long> {

	long deleteByDaaTransDistributionAmendCtryModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAmendCtryExposureModel daa where daa.daaTransDistributionAmendCtryModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAmendCtryExposureModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
	@Query("SELECT New com.corrtec.corrrisk.violations.common.dtos.DAADealActorExposureDto( "
			+ "daaExp.ctryLimitDetailSysSeq, daaExp.grossExpAmtCV, daaExp.netExpAmtCV, daaExp.isGross, lmttype.availabilityCalcFormula, lmttype.sysSeq, daa.actorTypeSysSeq) "
			+ "FROM DAATransDistributionAmendCtryExposureModel As daaExp INNER JOIN daaExp.daaTransDistributionAmendCtryModel daa INNER JOIN daaExp.ctryLimitDetailModel lmt INNER JOIN lmt.ctryLimitTypeInfoModel info INNER JOIN info.sysLimittypeModel lmttype "
			+ "WHERE daa.dealSysSeq=:dealSysSeq")
	public List<DAADealActorExposureDto> getDAAExposureForLimitChecking(@Param("dealSysSeq") Long dealSysSeq);

	
}
