package com.corrtec.corrrisk.distamend.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * @author Syed Ghulam Dastagir
 */


@Repository
public interface DAATransDistributionAmendCtryDetailOptionalRepository extends JpaRepository<DAATransDistributionAmendCtryDetailOptionalModel, Long> {

	long deleteByDaaTransDistributionAmendCtryModelDealSysSeq(long dealSysSeq);

	@Query("SELECT daa FROM DAATransDistributionAmendCtryDetailModel daa WHERE daa.daaTransDistributionAmendCtryModel.dealSysSeq = :pvlDealSysSeq")
	List<DAATransDistributionAmendCtryDetailModel> findAllByDealSysSeq(Long pvlDealSysSeq);
}
