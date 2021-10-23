/**
 * 
 */
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGuarantorDetailDto;

import io.lettuce.core.dynamic.annotation.Param;

/**
 * Description Goes here...
 * @author Asad Sheikh
 *
 */
@Repository
public interface TransGuarantorRepository extends PagingAndSortingRepository<TransGuarantorModel, Long>{

	//This would fetch a single record, but theoretically, it is possible to have more than one Guaranteer per Transaction 
	Optional<TransGuarantorModel> findAllByprntTransactionSysSeq(Long prntTransactionSysSeq);
	
	//This would delete all guaranter records based on a parent transaction ID
	Long deleteByPrntTransactionSysSeq(Long prntTransactionSysSeq);
	Long deleteAllByPrntTransactionSysSeq(Long prntTransactionSysSeq);
	
	
	TransGuarantorModel findByPrntTransactionSysSeq(Long prntTransactionSysSeq);
	@Query("SELECT new com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGuarantorDetailDto( "
			+ "cast(:dealAmdSysSeq as long),"
			+ "trx.guarExpDate ,"
			+ "trx.guarAmount ,"
			+ "trx.guarAmountCv ,"
			+ "trx.guarPaidAmount ,"
			+ "trx.guarPaidAmountCv ,"
			+ "trx.guarInformation ,"
			+ "trx.ccyRate ,"
			+ "trx.guarPcnt ,"
			+ "trx.guarAmount ,"
			+ "trx.guarAmountCv ,"
			+ "trx.effGuarAmount ,"
			+ "trx.effGuarAmountCv ,"
			+ "trx.ccySysSeq ,"
			+ "trx.guarCpSysSeq ,"
			+ "trx.custSysSeq ,"
			+ "trx.dcrSysSeq ,"
			+ "trx.icrSysSeq ,"
			+ "trx.icr2SysSeq,"
			+ "trx.pcpSysSeq ,"
			+ "trx.cpCbtierSysSeq ,"
			+ "trx.custCbtierSysSeq ,"
			+ "trx.dcrCbtierSysSeq ,"
			+ "trx.icrCbtierSysSeq ,"
			+ "trx.icr2CbtierSysSeq,"
			+ "trx.pcpCbtierSysSeq ,"
			+ "trx.cpCustGrpSysSeq ,"
			+ "trx.cpIsLclRisk ,"
			+ "trx.custCustGrpSysSeq ,"
			+ "trx.custIsLclRisk ,"
			+ "trx.dcrCustGrpSysSeq ,"
			+ "trx.dcrIsLclRisk ,"
			+ "trx.icrCustGrpSysSeq ,"
			+ "trx.icrIsLclRisk ,"
			+ "trx.icr2CustGrpSysSeq,"
			+ "trx.icr2IsLclRisk,"
			+ "trx.pcpCustGrpSysSeq ,"
			+ "trx.pcpIsLclRisk "
			+ ") "
			+ "FROM TransGuarantorModel trx JOIN trx.guarCounterParty "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE trx.prntTransactionSysSeq = :dealSysSeq ")
	List<TransactionAmendmentGuarantorDetailDto> findGuarAmdsFromGuars(long dealSysSeq,long dealAmdSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
			+ "(cast(:paymentSysSeq as long),"
			+ " cast(null as long), "
			+ " cast(null as long), "
			+ " cast(null as long), "
			+ " trx.trxGuarSysSeq, "
			+ " cast(null as long), "
			+ "trx.trxGuarSysSeq, "
			+ "trx.guarCounterParty.cbname, "
			+ "9L, "
			+ "cast(trx.effGuarAmount as double), "
			+ "cast(trx.effGuarAmountCv as double), "
			+ "(trx.effGuarAmount * cast(:percentage as double)), "
			+ "trx.effGuarAmountCv * cast(:percentage as double), "
			+ "trx.effGuarAmount - (trx.effGuarAmount * cast(:percentage as double)), "
			+ "trx.effGuarAmountCv - (trx.effGuarAmountCv * cast(:percentage as double)), "
			+ "trx.prntTransactionSysSeq, "
			+ "trx.effGuarAmount - trx.effGuarAmount, "
			+ "trx.effGuarAmount - trx.effGuarAmount, "
			+ " trx.effGuarAmount - trx.effGuarAmount, "
			+ "trx.effGuarAmount - trx.effGuarAmount, "
			+ "trx.effGuarAmount - trx.effGuarAmount, "
			+ "trx.effGuarAmount - trx.effGuarAmount, "
			+ " trx.ccySysSeq,cm.ccyCode ,trx.ccyRate ) "
			+ "FROM TransGuarantorModel trx JOIN trx.guarCounterParty "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE trx.prntTransactionSysSeq = :prntTransactionSysSeq ")
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
//			+ "(cast(:paymentSysSeq as long), trx.prntTransactionSysSeq, trx.guarInformation, 9L, trx.effGuarAmount, trx.effGuarAmountCv, (trx.effGuarAmount / 100 * cast(:percentage as int)), trx.effGuarAmountCv / 100 * cast(:percentage as int), "
//			+ "trx.effGuarAmount - (trx.effGuarAmount / 100 * cast(:percentage as int)), trx.effGuarAmountCv - (trx.effGuarAmountCv / 100 * cast(:percentage as int))) "
//			+ "FROM TransGuarantorModel trx "
//			+ "WHERE trx.prntTransactionSysSeq = :prntTransactionSysSeq ")
//	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
//			+ "(cast(:paymentSysSeq as long), cast(:percentage as int)) "
////			+ "trx.effGuarAmount - (trx.effGuarAmount / 100 * cast(:percentage as int)), trx.effGuarAmountCv - (trx.effGuarAmountCv / 100 * cast(:percentage as int))) "
//			+ "FROM TransGuarantorModel trx "
//			+ "WHERE trx.prntTransactionSysSeq = :prntTransactionSysSeq ")
	List<PaymentEffectDto> getPaymentEffectDtoFromGuars(@Param("paymentSysSeq") long paymentSysSeq,@Param("prntTransactionSysSeq") Long prntTransactionSysSeq,@Param("percentage") double percentage);

	boolean existsByPrntTransactionSysSeq(long transID);
	
	@Modifying
	@Query("UPDATE TransGuarantorModel trx "
			+ "SET trx.prevEffGuarAmt = trx.effGuarAmount , "
			+ "trx.prevEffGuarAmtCv = trx.effGuarAmountCv , "
			+ "trx.effGuarAmount = trx.effGuarAmount *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.effGuarAmountCv = trx.effGuarAmountCv * (1 - cast(:paymentPercentage as double)), "
			+ "trx.guarPaidAmount = trx.guarPaidAmount *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.guarPaidAmountCv = trx.guarPaidAmountCv *  (1 - cast(:paymentPercentage as double)) "
			+ "WHERE trx.prntTransactionSysSeq = :transId  ")
	public int updateGuarPaymentEffects(@Param("transId") Long transId
			,@Param("paymentPercentage") double paymentPercentage);
	
	
	@Modifying
	@Query("UPDATE TransGuarantorModel trx "
			+ "SET "
			+ "trx.prevEffGuarAmtCv = trx.prevEffGuarAmt /  :avgRate, "
			+ "trx.effGuarAmountCv = trx.effGuarAmount / :avgRate, "
			+ "trx.guarPaidAmountCv = trx.guarPaidAmount /:avgRate,"
			+ "trx.ccyRate = :avgRate "
			+ "WHERE trx.prntTransactionSysSeq = :transId  ")
	public int updateGuarByCcyReval(@Param("transId") Long transId
			,@Param("avgRate") BigDecimal avgRate);
	
	
	
	@Modifying
	@Query("UPDATE TransGuarantorModel trx "
			+ "SET trx.prevEffGuarAmt = trx.effGuarAmount , "
			+ "trx.prevEffGuarAmtCv = trx.effGuarAmountCv , "
			+ "trx.effGuarAmount = trx.effGuarAmount - :reduceByAmount , "
			+ "trx.effGuarAmountCv = trx.effGuarAmountCv - :reduceByAmountCV, "
			+ "trx.guarPaidAmount = trx.guarPaidAmount + :reduceByAmount , "
			+ "trx.guarPaidAmountCv = trx.guarPaidAmountCv + :reduceByAmountCV "
			+ "WHERE trx.prntTransactionSysSeq = :transId  and trx.trxGuarSysSeq =:sysSeq ")
	public int updateGuarPaymentEffects(@Param("sysSeq") Long sysSeq
			, @Param("transId") Long transId
			,@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);

}
