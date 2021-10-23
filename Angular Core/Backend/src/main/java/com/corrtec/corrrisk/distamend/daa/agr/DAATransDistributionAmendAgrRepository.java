package com.corrtec.corrrisk.distamend.daa.agr;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;

/**
 * @author Syed Ghulam Dastagir
 */


@Repository
public interface DAATransDistributionAmendAgrRepository extends JpaRepository<DAATransDistributionAmendAgrModel, Long> {
	long deleteByDealSysSeq(long dealSysSeq);

	List<DAATransDistributionAmendAgrModel> findAllByDealSysSeq(Long pvlDealSysSeq);
	
}

