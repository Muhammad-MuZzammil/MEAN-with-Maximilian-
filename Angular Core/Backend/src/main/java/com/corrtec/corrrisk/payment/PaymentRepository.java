package com.corrtec.corrrisk.payment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.common.pendingnotification.PendingNotification;

@Repository
public interface PaymentRepository extends BaseRepository<PaymentModel,Long>, CustomizedBaseRepository<PaymentModel,Long>  {

	
	List<PaymentModel> findAllByTrxSysSeqOrPartBoughtSysSeq(Long id,Long id2);
	
	List<PaymentModel> findAllByTrxSysSeqOrPartBoughtSysSeqOrderBySysSeqDesc(Long id,Long id2);
	
	@Query("SELECT pm "
			+ " FROM PaymentModel pm "
			+ " WHERE pm.trxSysSeq =:trxSysSeq ")
	List<PaymentModel> findAllByTrxSysSeq(Long trxSysSeq);
	
	@Query("SELECT pm "
			+ " FROM PaymentModel pm "
			+ " WHERE pm.trxSysSeq =:partBoughtSysSeq ")
	List<PaymentModel> findAllByPartBoughtSysSeq(Long partBoughtSysSeq);
	
	@Query("SELECT pm "
			+ " FROM PaymentModel pm "
			+ " WHERE pm.maturitySysSeq =:maturitySysSeq ")
	PaymentModel getDetailByMatSysSeq(Long maturitySysSeq);
	
	
	List<PaymentModel> findAllByTrxSysSeqOrderBySysSeqDesc(Long trxSysSeq);
	
	
	List<PaymentModel> findAllByPartBoughtSysSeqOrderBySysSeqDesc(Long partBoughtSysSeq);
	
	
	@Modifying
	@Query("UPDATE PaymentModel pm SET pm.status =:status ,"
			+ "pm.dealBalanceAmt =:dealBalanceAmt, "
			+ "pm.dealBalanceAmtCV =:dealBalanceAmtCV, "
			+ "pm.maturitySysSeq = null "
			+ "WHERE pm.sysSeq = :sysSeq")
	int paymentPosted(@Param("sysSeq") Long sysSeq,	@Param("status") long status,
			@Param("dealBalanceAmt") BigDecimal dealBalanceAmt,@Param("dealBalanceAmtCV") BigDecimal dealBalanceAmtCV) ;
	
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.pendingnotification.PendingNotification "
			+ "(pm.sysSeq, trx.cpSysSeq, trx.counterParty.cbcode, trx.counterParty.cbname, "
			+ "trx.branchSysSeq, trx.bookingBranch.siteCode, trx.bookingBranch.siteName, "
			+ "trx.contrRefNo, pm.paymentAmt, trx.origStDate, pm.paymentDate, "
			+ "pm.status, pm.statusModel.statusDescr, cm.sysSeq, cm.ccyCode, trx.ccyRate,pm.partBoughtSysSeq) "
			+ "FROM PartBoughtModel trx INNER JOIN FETCH PaymentModel pm ON trx.sysSeq = pm.partBoughtSysSeq "
			+ " INNER JOIN  FETCH CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE pm.status in :status ")
	//			+ "WHERE trx.sysSeq =:prntTransactionSysSeq")
	List<PendingNotification> getPendingNotificationFromPartBought(long[] status);
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.pendingnotification.PendingNotification "
			+ "(pm.sysSeq, trx.cpSysSeq, trx.counterParty.cbcode, trx.counterParty.cbname, "
			+ "trx.branchSysSeq, trx.bookingBranch.siteCode, trx.bookingBranch.siteName, "
			+ "trx.contrRefNo, pm.paymentAmt, trx.origStDate, pm.paymentDate, "
			+ "pm.status, pm.statusModel.statusDescr, cm.sysSeq, cm.ccyCode, trx.ccyRate,pm.trxSysSeq) "
			+ "FROM TransactionModel trx INNER JOIN FETCH PaymentModel pm ON trx.sysSeq = pm.trxSysSeq "
			+ " INNER JOIN FETCH CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE pm.status in :status ")
	//			+ "WHERE trx.sysSeq =:prntTransactionSysSeq")
	List<PendingNotification> getPendingNotificationFromTransaction(long[] status);

//	@Query("")
//	PaymentModel getPaymentFromMaturity(Long sysSeq, Long dealSysSeq);

	
	@Query("SELECT NEW com.corrtec.corrrisk.payment.PaymentDto( "
			+ "mt.maturityRefNo, mt.trxSysSeq, cast(null as long), mt.dealTypeSysSeq, "
			+ "trx.trxType, mt.riskAmt, mt.riskAmtCV, mt.ccySysSeq, mt.ccyRate, mt.valueDate, mt.sysSeq, "
			+ "trx.balAmount, trx.balAmountCv, 1, mt.status, mt.statusModel.statusDescr, "
			+ "mt.versionNo)"
			+ "FROM TransactionModel trx "
			+ "INNER JOIN FETCH MaturityScheduleModel mt ON mt.trxSysSeq = trx.sysSeq "
			+ "WHERE mt.sysSeq =:sysSeq ")
	PaymentDto getPaymentFromTrxMaturity(Long sysSeq);
	@Query("SELECT NEW com.corrtec.corrrisk.payment.PaymentDto( "
			+ "mt.maturityRefNo, cast(null as long), mt.partBoughtSysSeq, mt.dealTypeSysSeq, "
			+ "trx.trxType, mt.riskAmt, mt.riskAmtCV, mt.ccySysSeq, mt.ccyRate, mt.valueDate, mt.sysSeq, "
			+ "trx.balAmount, trx.balAmountCv, 1, mt.status, mt.statusModel.statusDescr, "
			+ "mt.versionNo)"
			+ "FROM PartBoughtModel trx "
			+ "INNER JOIN FETCH MaturityScheduleModel mt ON mt.partBoughtSysSeq = trx.sysSeq "
			+ "WHERE mt.sysSeq =:sysSeq ")
	PaymentDto getPaymentFromPBMaturity(Long sysSeq);
	
	
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.payment.PaymentModel( "
//			+ "trx.sysSeq, "
//			+ "trx.paymentRefNo,"
//			+ "trx.trxSysSeq, "
//			+ "trx.partBoughtSysSeq,"
//			+ "trx.dealTypeSysSeq,"
//			+ "trx.paymentAmt,"
//			+ "trx.paymentAmtCV,"
//			+ "trx.ccySysSeq,"
//			+ "trx.ccyRate,"
//			+ "trx.paymentDate,"
//			+ "trx.maturitySysSeq,"
//			+ "case when (trx.status == 10 || trx.status == 20)  trx.dealBalanceAmt, "
//			+ "trx.dealBalanceAmtCV, "
//			+ "trx.isEffectsModified,"
//			+ "trx.status,"
//			+ "trx.versionNo) "
//			+ "FROM PaymentModel trx"
//			+ "WHERE trx.sysSeq =:sysSeq ")
//	PaymentModel getCustomizedDetail(Long sysSeq);
	
	@Query("SELECT pm "
			+ " FROM PaymentModel pm "
			+ " WHERE pm.sysSeq =:sysSeq ")
	public PaymentModel getDetailById(Long sysSeq);
	
	
	@Modifying
	@Query( "UPDATE com.corrtec.corrrisk.payment.PaymentModel pm "
			+ " SET pm.ccyRate = :avgRate , "
			+ " pm.dealBalanceAmtCV = pm.dealBalanceAmt / :avgRate , "
			+ "  pm.paymentAmtCV =  pm.paymentAmt / :avgRate "
			+ " Where pm.trxSysSeq = :trxSysSeq ")
	public int updatePaymentAmtByTrxSysSeqCcyRevalProcess(Long trxSysSeq , BigDecimal avgRate);
	
	@Modifying
	@Query( "UPDATE com.corrtec.corrrisk.payment.PaymentModel pm "
			+ " SET pm.ccyRate = :avgRate , "
			+ " pm.dealBalanceAmtCV = pm.dealBalanceAmt / :avgRate , "
			+ "  pm.paymentAmtCV =  pm.paymentAmt / :avgRate "
			+ " Where pm.partBoughtSysSeq = :partBoughtSysSeq ")
	public int updatePaymentAmtByPbSysSeqCcyRevalProcess(Long partBoughtSysSeq , BigDecimal avgRate);
	
	
	
}
