package com.corrtec.corrrisk.distamend.uw.prtcpnt;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.dealdualoprrule.DealDualOprRuleModel;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustModel;

/**
 * @author Syed Maqsood Hafeez
 */


@Repository
public interface DistAmdUWPrtcpntRepository extends JpaRepository<DistAmdUWPrtcpntModel, Long> {
//public interface UWPrtcpntRepository 	 extends PagingAndSortingRepository<DistributionModel, Long> {

	public DistAmdUWPrtcpntModel findByTrxDistAmendSysSeq(long trxDistAmdSysSeq);
	
	public List<DistAmdUWPrtcpntModel> findAllByTrxDistAmendSysSeq(long trxDistAmdSysSeq);
	
	public void deleteByTrxDistAmendSysSeq(Long trxDistAmdSysSeq);
	public DistAmdUWPrtcpntModel existsByTrxDistAmendSysSeq(long trxDistAmdSysSeq);
	
	
	
	
	@Modifying
	@Query("UPDATE DistAmdUWPrtcpntModel trx "
			+ "SET  trx.uwAmountCv = trx.uwAmount / :avgRate ,"
			+ "trx.uwEftvAmount =  trx.uwEftvAmountCv/ :avgRate , "
			+ " trx.uwCcyRate = :avgRate "
			+ "WHERE trx.trxDistAmendSysSeq = :trxDistAmendSysSeq")
	public void updatePrtcExposureByCcyReval(Long trxDistAmendSysSeq);
	
}

