package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.transaction.TransGuarantorModel;

import io.lettuce.core.dynamic.annotation.Param;

@Repository
public interface TransactionAmendmentGuarantorRepository
		extends JpaRepository<TransactionAmendmentGuarantorModel, Long> {

	// This would fetch a single record, but theoretically, it is possible to have
	// more than one Guaranteer per Transaction
	Optional<TransactionAmendmentGuarantorModel> findAllByPrntTransactionAmdSysSeq(Long prntTransactionAmendSysSeq);

	// This would delete all guaranter records based on a parent transaction ID
	Long deleteByPrntTransactionAmdSysSeq(Long prntTransactionAmendSysSeq);

	TransactionAmendmentGuarantorModel findByPrntTransactionAmdSysSeq(Long prntTransactionSysSeq);

	boolean existsByPrntTransactionAmdSysSeq(long prntTransactionAmendSysSeq);
	
	@Modifying
	@Query("UPDATE TransactionAmendmentGuarantorModel trx "
			+ "SET "
			+ "trx.prevEffGuarAmtCv = trx.prevEffGuarAmt /  :avgRate, "
			+ "trx.effGuarAmountCv = trx.effGuarAmount / :avgRate, "
			+ "trx.guarPaidAmountCv = trx.guarPaidAmount /:avgRate,"
			+ "trx.ccyRate = :avgRate "
			+ "WHERE trx.prntTransactionAmdSysSeq = :transAmendId  ")
	public int updateTAGuarByCcyReval(@Param("transAmendId") Long transAmendId
			,@Param("avgRate") BigDecimal avgRate);
	
}
