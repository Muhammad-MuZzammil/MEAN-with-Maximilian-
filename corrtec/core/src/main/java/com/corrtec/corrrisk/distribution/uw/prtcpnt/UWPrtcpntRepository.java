package com.corrtec.corrrisk.distribution.uw.prtcpnt;

import java.math.BigDecimal;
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
public interface UWPrtcpntRepository extends JpaRepository<UWPrtcpntModel, Long> {
//public interface UWPrtcpntRepository 	 extends PagingAndSortingRepository<DistributionModel, Long> {

	public UWPrtcpntModel findByTrxDistSysSeq(long trxDistSysSeq);
	
	public List<UWPrtcpntModel> findAllByTrxDistSysSeq(long trxDistSysSeq);
	
	public void deleteByTrxDistSysSeq(Long trxDistSysSeq);
	public UWPrtcpntModel existsByTrxDistSysSeq(long trxDistSysSeq);
	
	
	
	@Modifying
	@Query("UPDATE UWPrtcpntModel trx "
			+ "SET   "
			+ "trx.uwAmountCv = trx.uwAmount / :avgRate ,"
			//+ " trx.amountCv =  trx.amount / :avgRate ,"
			+ "trx.uwEftvAmount =  trx.uwEftvAmountCv/ :avgRate , "
			//+ "trx.prevBalAmountCv =  trx.prevBalAmount / :avgRate , "
			//+ "trx.bidDetchAmountCv =  trx.bidDetchAmount / :avgRate , "
			//+ "trx.bidInprocessAmountCv =  trx.bidInprocessAmount / :avgRate, "
			//+ "trx.cumCollateralAmtCv =  trx.cumCollateralAmt / :avgRate ,  "
			//+ " trx.cumGuarantorAmtCv =  trx.cumGuarantorAmt / :avgRate ,  "
			//+ "trx.tolAmountCv =  trx.tolAmount / :avgRate ,"
			//+ "trx.appDistEffectCv =  trx.appDistEffect / :avgRate ,  "
			//+ "trx.postedPaymentAmountCv =  trx.postedPaymentAmount / :avgRate ,  "
			+ " trx.uwCcyRate = :avgRate "
			//+ "trx.versionNo = trx.versionNo + 1 "
			+ "WHERE trx.trxDistSysSeq = :trxDistSysSeq")
	public void updatePrtcExposureByCcyReval(Long trxDistSysSeq,BigDecimal avgRate);
	
}

