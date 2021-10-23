/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralDetailDto;

import io.lettuce.core.dynamic.annotation.Param;

/**
 * @author asad
 *
 */
@Repository
public interface TransCollateralRepository extends PagingAndSortingRepository<TransCollateralModel, Long>{

	//There isn't any apparent need for Pageable Grid return type because all Trx collateral would be displayed in a single page 
	List<TransCollateralModel> findAllByprntTransactionSysSeq(Long prntTransactionSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
			+ "(cast(:paymentSysSeq as long), "
			+ "cast(null as long), "
			+ "cast(null as long), "
			+ "trx.trxCollSysSeq, "
			+ "cast(null as long), "
			+ "cast(null as long), "
			+ "trx.trxCollSysSeq, "
			+ "trx.collateral.colName, "
			+ "8L, "
			+ "cast(trx.effCltrlAmount as double), "
			+ "cast(trx.effCltrlAmountCv as double), "
			+ "(trx.effCltrlAmount * cast(:percentage as double)), "
			+ "trx.effCltrlAmountCv * cast(:percentage as double), "
			+ "trx.effCltrlAmount - (trx.effCltrlAmount * cast(:percentage as double)), "
			+ "trx.effCltrlAmountCv - (trx.effCltrlAmountCv * cast(:percentage as double)), "
			+ "trx.prntTransactionSysSeq, "
			+ "trx.effCltrlAmount - trx.effCltrlAmount, "
			+ "trx.effCltrlAmount - trx.effCltrlAmount, "
			+ "trx.effCltrlAmount - trx.effCltrlAmount, "
			+ "trx.effCltrlAmount - trx.effCltrlAmount, "
			+ "trx.effCltrlAmount - trx.effCltrlAmount, "
			+ "trx.effCltrlAmount - trx.effCltrlAmount, "
			+ " trx.ccySysSeq,cm.ccyCode ,trx.ccyRate ) "
			+ "FROM TransCollateralModel trx JOIN trx.collateral "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE trx.prntTransactionSysSeq = :prntTransactionSysSeq ")
	List<PaymentEffectDto> getPaymentEffectDtoFromColls(@Param("paymentSysSeq") long paymentSysSeq,@Param("prntTransactionSysSeq") Long prntTransactionSysSeq,@Param("percentage") double percentage);
	
	//This would delete all Collateral records based on a parent transaction ID
	Long deleteByPrntTransactionSysSeq(Long prntTransactionSysSeq);
	Long deleteAllByPrntTransactionSysSeq(Long prntTransactionSysSeq);
	
	@Modifying
	@Query("UPDATE TransCollateralModel trx "
			+ "SET trx.prevEffCltrlAmt = trx.effCltrlAmount , "
			+ "trx.prevEffCltrlAmtCv = trx.effCltrlAmountCv , "
			+ "trx.effCltrlAmount = trx.effCltrlAmount *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.effCltrlAmountCv = trx.effCltrlAmountCv * (1 - cast(:paymentPercentage as double)), "
			+ "trx.cltrlPaidAmount = cltrlPaidAmount + trx.effCltrlAmount *  (1 - cast(:paymentPercentage as double)) "
			+ "WHERE trx.prntTransactionSysSeq = :transId AND trx.isEffective = 1 ")
	public int updateCollateralEffects(@Param("transId") Long transId
			,@Param("paymentPercentage") double paymentPercentage);

	@Modifying
	@Query("UPDATE TransCollateralModel trx "
			+ "SET trx.prevEffCltrlAmt = trx.effCltrlAmount , "
			+ "trx.prevEffCltrlAmtCv = trx.effCltrlAmountCv , "
			+ "trx.effCltrlAmount = trx.effCltrlAmount - :reduceByAmt , "
			+ "trx.effCltrlAmountCv = trx.effCltrlAmountCv - :reduceByAmtCV , "
			+ "trx.cltrlPaidAmount = cltrlPaidAmount + :reduceByAmt, "
			+ "trx.cltrlPaidAmountCv = cltrlPaidAmountCv + :reduceByAmtCV "
			+ "WHERE trx.trxCollSysSeq = :sysSeq AND trx.prntTransactionSysSeq = :transId AND trx.isEffective = 1 ")
	void updateCollateralPaymentEffects(Long sysSeq, Long transId, BigDecimal reduceByAmt, BigDecimal reduceByAmtCV);
	
	@Modifying
	@Query("UPDATE TransCollateralModel trx "
			+ "SET "
			+ "trx.prevEffCltrlAmtCv = trx.prevEffCltrlAmt / :avgRate , "
			+ "trx.effCltrlAmountCv = trx.effCltrlAmount  / :avgRate, "
			+ "trx.cltrlPaidAmountCv = cltrlPaidAmount  / :avgRate,"
			+ "trx.ccyRate = :avgRate "
			+ "WHERE  trx.prntTransactionSysSeq = :transId")
	void updateCollateralByCcyReval(@Param("transId") Long transId
			,@Param("avgRate") BigDecimal avgRate);
	
	
	@Query("SELECT new com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralDetailDto( "
			+ "cast(:dealAmdSysSeq as long),"
			+ "cltrl.ccyRate,"
			+ "cltrl.ccySysSeq,"
			+ "cltrl.cltrlAmount,"
			+ "cltrl.cltrlAmountCv,"
			+ "cltrl.cltrlInformation,"
			+ "cltrl.cltrlPaidAmount,"
			+ "cltrl.cltrlPaidAmountCv,"
			+ "cltrl.cltrlPcnt,"
			+ "cltrl.cltrlSysSeq,"
			+ "cltrl.effCltrlAmount,"
			+ "cltrl.effCltrlAmountCv,"
			+ "cltrl.isEffective,"
			+ "cltrl.prevEffCltrlAmt,"
			+ "cltrl.prevEffCltrlAmtCv ) "
			+ "FROM TransCollateralModel cltrl JOIN cltrl.collateral "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = cltrl.ccySysSeq "
			+ "WHERE cltrl.prntTransactionSysSeq = :dealSysSeq ")
	List<TransactionAmendmentCollateralDetailDto> getAllCollateralAmendmentsFromCollaterals(Long dealSysSeq,@Param("dealAmdSysSeq") long dealAmdSysSeq);
	
	
}
