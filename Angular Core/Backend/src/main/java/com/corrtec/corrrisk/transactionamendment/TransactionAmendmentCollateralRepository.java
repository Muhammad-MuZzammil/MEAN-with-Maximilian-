package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;

import io.lettuce.core.dynamic.annotation.Param;

@Repository
public interface TransactionAmendmentCollateralRepository
		extends PagingAndSortingRepository<TransactionAmendmentCollateralModel, Long> {

	// There isn't any apparent need for Pageable Grid return type because all Trx
	// collateral would be displayed in a single page
	List<TransactionAmendmentCollateralModel> findAllByprntTransactionAmdSysSeq(Long prntTransactionAmdSysSeq);
	
	//This would delete all Collateral records based on a parent transaction ID
	Long deleteByPrntTransactionAmdSysSeq(Long prntTransactionSysSeq);
	

	TransactionAmendmentCollateralModel findByPrntTransactionAmdSysSeq(Long prntTransactionAmdSysSeq);
	
	@Modifying
	@Query("UPDATE TransCollateralModel trx "
			+ "SET "
			+ "trx.prevEffCltrlAmtCv = trx.prevEffCltrlAmt / :avgRate , "
			+ "trx.effCltrlAmountCv = trx.effCltrlAmount  / :avgRate, "
			+ "trx.cltrlPaidAmountCv = cltrlPaidAmount  / :avgRate,"
			+ "trx.ccyRate = :avgRate "
			+ "WHERE  trx.prntTransactionSysSeq = :transAmendId")
	void updateTACollateralByCcyReval(@Param("transAmendId") Long transAmendId
			,@Param("avgRate") BigDecimal avgRate);

}
