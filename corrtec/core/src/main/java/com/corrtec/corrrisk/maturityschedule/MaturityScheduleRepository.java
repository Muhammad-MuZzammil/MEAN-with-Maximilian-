package com.corrtec.corrrisk.maturityschedule;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.persistence.TemporalType;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.common.pendingnotification.PendingNotification;
import com.corrtec.corrrisk.payment.PaymentModel;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.springbatch.DealProcessDto;

import io.lettuce.core.dynamic.annotation.Param;



@Repository
public interface MaturityScheduleRepository extends BaseRepository<MaturityScheduleModel,Long>, CustomizedBaseRepository<MaturityScheduleModel,Long>  {

	List<MaturityScheduleModel> findAllByTrxSysSeqOrPartBoughtSysSeq(Long id,Long id2);

	List<MaturityScheduleModel> findAllByTrxSysSeqOrderBySysSeqDesc(Long trxSysSeq);
	
	
	List<MaturityScheduleModel> findAllByPartBoughtSysSeqOrderBySysSeqDesc(Long partBoughtSysSeq);

	
	@Query("SELECT NEW com.corrtec.corrrisk.common.pendingnotification.PendingNotification "
			+ "(pm.sysSeq, trx.cpSysSeq, trx.counterParty.cbcode, trx.counterParty.cbname, "
			+ "trx.branchSysSeq, trx.bookingBranch.siteCode, trx.bookingBranch.siteName, "
			+ "trx.contrRefNo, pm.riskAmt, trx.origStDate, pm.maturityDate, "
			+ "pm.status, pm.statusModel.statusDescr, cm.sysSeq, cm.ccyCode, trx.ccyRate, "
			+ "0L, pm.partBoughtSysSeq ) "
			+ "FROM PartBoughtModel trx INNER JOIN MaturityScheduleModel pm ON trx.sysSeq = pm.partBoughtSysSeq "
			+ " INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE pm.status not in :status ")
	List<PendingNotification> getDueOverDueFromPartBought(long[] status);

	@Query("SELECT NEW com.corrtec.corrrisk.common.pendingnotification.PendingNotification "
			+ "(pm.sysSeq, trx.cpSysSeq, trx.counterParty.cbcode, trx.counterParty.cbname, "
			+ "trx.branchSysSeq, trx.bookingBranch.siteCode, trx.bookingBranch.siteName, "
			+ "trx.contrRefNo, pm.riskAmt, trx.origStDate, pm.maturityDate, "
			+ "pm.status, "
			+ "pm.statusModel.statusDescr, "
			+ "cm.sysSeq, cm.ccyCode, trx.ccyRate, "
			+ "0L, pm.trxSysSeq) "
			+ "FROM TransactionModel trx INNER JOIN MaturityScheduleModel pm ON trx.sysSeq = pm.trxSysSeq "
			+ " INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "  
			+ "WHERE pm.status not in :status ")
	List<PendingNotification> getDueOverDueFromTransaction(long[] status);
	
	
	@Modifying
	@Query("UPDATE MaturityScheduleModel SET status = :status WHERE sysSeq = :pvlSysSeq")
	int updateMaturityScheduleStatus(long pvlSysSeq,long status);

	@Modifying
	@Query("DELETE FROM MaturityScheduleModel WHERE status = :mtrtyStatus")
	int deleteMat(long mtrtyStatus);
	
	@Modifying
	@Query("UPDATE MaturityScheduleModel SET status = :status WHERE sysSeq = :maturitySysSeq")
	void updateStatusForDelete(long maturitySysSeq,long status);
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trxPb.sysSeq, "
			+ "trxPb.trxType, "
			+ "trxPb.versionNo, "
			+ "trxPb.isBidDeal, "
			+ "trxPb.isDetached, "
			+ "trxPb.leSysSeq, "
			+ "trxPb.status, "
			+ "trxPb.secStatus, "
			+ "trxPb.lstActnStatus, "
			+ "trxPb.appValDate ) "
			+ "FROM PartBoughtModel trxPb "
			+ " Inner Join fetch MaturityScheduleModel ms ON ms.partBoughtSysSeq = trxPb.sysSeq "
			+ " WHERE trxPb.status = 590 AND ms.dealTypeSysSeq = 3 AND ms.status Not in (260,200,960) "
			+ "  AND  ( ms.expPaymentDate - CURRENT_DATE )  <= 0 ")
	public List<DealProcessDto> fetchPBForPaymentRecvProcessDto();
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ " ( ms.trxSysSeq,"
			+ " trx.trxType, "
			+ "trx.versionNo, "
			+ "trx.isBidDeal, "
			+ "trx.isDetached, "
			+ "trx.leSysSeq, "
			+ "trx.status, "
			+ "trx.secStatus, "
			+ "trx.lstActnStatus, "
			+ "trx.appValDate) "
			+ "FROM TransactionModel trx  "
			+ " Inner Join fetch MaturityScheduleModel ms ON ms.trxSysSeq = trx.sysSeq "
			+ "WHERE trx.status = 590 AND ms.dealTypeSysSeq = 1 AND ms.status Not in (260,200,960) "
			+ "  AND  ( ms.expPaymentDate - CURRENT_DATE )  <= 0 ")
	public List<DealProcessDto> fetchTransForPaymentRecvProcessDto();
	
	
	@Query("SELECT ms "
			+ "FROM MaturityScheduleModel ms "
			+ "WHERE ms.trxSysSeq = :trxSysSeq "
			+ " And ms.status Not in (260,200,960) "
			+ " AND  ( ms.expPaymentDate - CURRENT_DATE )  <= 0 ")
	public List<MaturityScheduleModel> getMSListForPaymentReceiveByTrxSysSeq(@Param("trxSysSeq") Long trxSysSeq);
	
	
	
	@Query("SELECT ms "
			+ "FROM MaturityScheduleModel ms "
			+ "WHERE ms.partBoughtSysSeq = :partBoughtSysSeq "
			+ " And ms.status Not in (260,200,960) "
			+ " AND  ( ms.expPaymentDate - CURRENT_DATE )  <= 0 ")
	public List<MaturityScheduleModel> getMSListForPaymentReceiveByprSysSeq(@Param("partBoughtSysSeq") Long partBoughtSysSeq);
	
	
	
	@Modifying
	@Query( "UPDATE MaturityScheduleModel ms "
			+ " SET ms.ccyRate = :avgRate , "
			+ " ms.riskAmtCV = ms.riskAmt / :avgRate  "
			+ " Where ms.trxSysSeq = :trxSysSeq ")
	public int updateMaturityScheduleByTrxSysSeqCcyRevalProcess(Long trxSysSeq , BigDecimal avgRate);
	
	@Modifying
	@Query( "UPDATE MaturityScheduleModel ms "
			+ " SET ms.ccyRate = :avgRate , "
			+ " ms.riskAmtCV = ms.riskAmt / :avgRate  "
			+ " Where ms.partBoughtSysSeq = :partBoughtSysSeq ")
	public int updateMaturityScheduleByPbSysSeqCcyRevalProcess(Long partBoughtSysSeq , BigDecimal avgRate);
	
	@Query("SELECT NEW com.corrtec.corrrisk.maturityschedule.MaturityScheduleMsgTknDto "
			+ "(MS.sysSeq, MS.trxSysSeq, MS.partBoughtSysSeq, MS.maturityRefNo, MS.expPaymentDate, "
			+ "CASE WHEN MS.partBoughtSysSeq is Null THEN TM.contrRefNo ELSE PBM.contrRefNo END, "
			+ "CASE WHEN MS.partBoughtSysSeq is Null THEN CP.cbname ELSE CB.cbname END) "
			+ "FROM MaturityScheduleModel MS LEFT JOIN MS.transactionModel TM LEFT JOIN MS.partBoughtModel PBM LEFT JOIN TM.counterParty CP "
			+ "LEFT JOIN PBM.customer CB "
			+ "WHERE MS.sysSeq = :mtrySchSysSeq ")
	public MaturityScheduleMsgTknDto findMSFieldsForGenerateMsg(@Param("mtrySchSysSeq") Long mtrySchSysSeq);
	
	
	
	
//	@Query("SELECT NEW com.corrtec.corrrisk.common.pendingnotification.PendingNotification "
//			+ "(pm.sysSeq, trx.cpSysSeq, trx.counterParty.cbcode, trx.counterParty.cbname, "
//			+ "trx.branchSysSeq, trx.bookingBranch.siteCode, trx.bookingBranch.siteName, "
//			+ "trx.contrRefNo, pm.riskAmt, trx.origStDate, pm.maturityDate, "
//			+ "pm.status, "
//			+ "  Case When pm.statusModel.statusDescr > :today then 'shahid' else 'hadi' end  as statusDescr, "
//			+ "cm.sysSeq, cm.ccyCode, trx.ccyRate, "
//			+ "0L, pm.trxSysSeq) "
//			+ "FROM TransactionModel trx INNER JOIN MaturityScheduleModel pm ON trx.sysSeq = pm.trxSysSeq "
//			+ " INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "  
//			+ "WHERE pm.status in :status ")
//	List<PendingNotification> getDueOverDueFromTransaction1(long[] status,@Param("today") Date today);
//	
	
	
	
	
	
}
