package com.corrtec.corrrisk.distribution.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */


@Repository
public interface DAATransDistributionCtryDetailOptionalRepository extends JpaRepository<DAATransDistributionCtryDetailOptionalModel, Long> {

	long deleteByDaaTransDistributionCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT daa FROM DAATransDistributionCtryDetailModel daa WHERE daa.daaTransDistributionCtryModel.dealSysSeq = :pvlDealSysSeq")
	List<DAATransDistributionCtryDetailModel> findAllByDealSysSeq(Long pvlDealSysSeq);
}
