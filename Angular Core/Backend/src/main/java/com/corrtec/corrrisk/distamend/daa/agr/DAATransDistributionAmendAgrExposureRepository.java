package com.corrtec.corrrisk.distamend.daa.agr;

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
public interface DAATransDistributionAmendAgrExposureRepository extends JpaRepository<DAATransDistributionAmendAgrExposureModel, Long> {

	long deleteByDaaTransDistributionAmendAgrModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAmendAgrExposureModel daa where daa.daaTransDistributionAmendAgrModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAmendAgrExposureModel> findAllByDealSysSeq(Long pvlDealSysSeq);

}
