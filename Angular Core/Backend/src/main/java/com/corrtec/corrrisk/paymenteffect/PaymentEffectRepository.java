package com.corrtec.corrrisk.paymenteffect;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface PaymentEffectRepository extends BaseRepository<PaymentEffectModel,Long>, CustomizedBaseRepository<PaymentEffectModel,Long>  {

	
	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
			+ "(trx.sysSeq,"
			+ "trx.paymentSysSeq ,"
			+ " trx.trxSysSeq, "
			+ "trx.partBoughtSysSeq, "
			+ "trx.collSysSeq, "
			+ "trx.guarSysSeq, "
			+ "trx.distSysSeq, "
			+ "trx.dealSysSeq,"
			+ " trx.dealContractRefNo, "
			+ "trx.dealTypeSysSeq, "
			+"trx.beforePaymentExpAmt , "
			+ "trx.beforePaymentExpAmtCV, "
			+"trx.reduceByAmt, "
			+ "trx.reduceByAmtCV, "
			+"trx.afterPaymentExpAmt, "
			+ "trx.afterPaymentExpAmtCV, "
			+ "trx.parentDealSysSeq, "
			+ "pm.dealBalanceAmt,"
			+ "pm.dealBalanceAmtCV,"
			+ "pm.paymentAmt , "
			+ "pm.paymentAmtCV , "
			+ "pm.dealBalanceAmt - pm.paymentAmt, "
			+ "pm.dealBalanceAmtCV- pm.paymentAmtCV, "
			+ "pm.ccySysSeq, cm.ccyCode ,pm.ccyRate ) "
			+ " FROM PaymentEffectModel trx "
			+ "INNER JOIN FETCH  PaymentModel pm ON trx.paymentSysSeq = pm.sysSeq "
			+ " INNER JOIN  FETCH CurrencyModel cm ON cm.sysSeq = pm.ccySysSeq  "
			+ " WHERE trx.paymentSysSeq = :paymentSysSeq")
	List<PaymentEffectDto> getSavedPaymentEffect(Long paymentSysSeq);
	
	@Modifying
	@Query("Update PaymentEffectModel pe "
			+ "Set pe.beforePaymentExpAmtCV = pe.beforePaymentExpAmt / :avgRate, "
			+ " pe.reduceByAmtCV = pe.reduceByAmt /  :avgRate, "
			+ " pe.afterPaymentExpAmtCV = pe.afterPaymentExpAmt / :avgRate "
			+ " where pe.trxSysSeq = :trxSysSeq ")
	public int updatePaymentEffectByTrxSysSeqCcyRevalProcess(Long trxSysSeq , BigDecimal avgRate);
	
	@Modifying
	@Query("Update PaymentEffectModel pe "
			+ "Set pe.beforePaymentExpAmtCV = pe.beforePaymentExpAmt / :avgRate, "
			+ " pe.reduceByAmtCV = pe.reduceByAmt /  :avgRate, "
			+ " pe.afterPaymentExpAmtCV = pe.afterPaymentExpAmt / :avgRate "
			+ " where pe.partBoughtSysSeq = :partBoughtSysSeq ")
	public int updatePaymentEffectByPbSysSeqCcyRevalProcess(Long partBoughtSysSeq , BigDecimal avgRate);
	
}
