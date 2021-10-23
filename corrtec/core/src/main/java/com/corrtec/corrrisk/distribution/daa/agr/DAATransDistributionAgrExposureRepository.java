package com.corrtec.corrrisk.distribution.daa.agr;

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
public interface DAATransDistributionAgrExposureRepository extends JpaRepository<DAATransDistributionAgrExposureModel, Long> {

	long deleteByDaaTransDistributionAgrModelDealSysSeq(long dealSysSeq);

	@Query("Select daa from DAATransDistributionAgrExposureModel daa where daa.daaTransDistributionAgrModel.dealSysSeq= :pvlDealSysSeq")
	List<DAATransDistributionAgrExposureModel> findAllByDealSysSeq(Long pvlDealSysSeq);

}
