package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.AppResrvDtoInterface;
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.ResrvSelectedDto;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.distribution.DistributionDetailGridDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.EffectCompareDto;

import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.springbatch.DealProcessDto;




// extending from jpa repository for testing certain methods.
@Repository
public interface TransactionAmendmentRepository extends JpaRepository<TransactionAmendmentModel, Long> {
	

	
	
	
	@Query("SELECT trxAmd "
			+ "FROM TransactionAmendmentModel trxAmd "
			+ "WHERE trxAmd.sysSeq = :transId ")
	public Optional<TransactionAmendmentModel> getTransactionAmendmentDetail(@Param("transId") Long transId);

	
	/**
	 * These Queuries are for fetching grids with some filters
	 * 
	 * Grid JPQLS
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv,trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30) THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy "
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst JOIN ExcessApprovalRequestModel ea ON trxAmd.sysSeq = ea.trxSysSeq "
			+ "LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+ "WHERE ea.status IN :statusList AND ea.excessFor =:excessFor " + "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByExcessFor(@Param("statusList") List<Integer> statusList, @Param("usrSysSeq") Long usrSysSeq,
			@Param("excessFor") int excessFor, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv, trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy " 														
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+"LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+"JOIN DlDistRequestModel dlDistReq ON trxAmd.sysSeq = dlDistReq.trxSysSeq "
			+ "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridForPendingDistReq(@Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv,trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy " 														
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+"LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+ "WHERE trxAmd.secStatus IN :statusList " 
			+ "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByFolderID(@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv,trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy " 														
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+"LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+ "WHERE trxAmd.parentTrxSysSeq = :parentSysSeq " 
			+ "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByParentID(@Param("parentSysSeq") Long parentSysSeq, @Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv, trxAmd.amount, trxAmd.amountCv,trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal,CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END , "
			+ "CASE WHEN (dist.status IN (590,610) OR dist.status IS NULL)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy " 														
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+ "LEFT JOIN DistributionModel dist ON dist.trxSysSeq = trxAmd.sysSeq "
			+ "WHERE trxAmd.secStatus IN :statusList AND trxAmd.isBidDeal = 1  "
			+ "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByFolderIDForLinkedToBid(@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentStatusListDto (mnu.stsList) "
			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
	public TransactionAmendmentStatusListDto getStatusListByMenuSysSeq(@Param("menuSysSeq") Integer menuSysSeq);
	
	
	
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET "  
			+ " trxAmd.isDetached = 1 "
			+ "WHERE trxAmd.sysSeq = :creditTrxSysSeq")
	public int setCreditDetached(@Param("creditTrxSysSeq") Long creditTrxSysSeq);

	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxSysSeq = :sysSeq")
	public boolean isLockExists(@Param("sysSeq") Long sysSeq);

	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxSysSeq = :sysSeq")
	public boolean isDlDistReqExists(@Param("sysSeq") Long sysSeq);
	
	@Query("SELECT CASE  WHEN count(dist)> 0 THEN true ELSE false END FROM DistributionModel dist WHERE dist.trxSysSeq = :sysSeq")
	public boolean isDistExists(@Param("sysSeq") Long sysSeq);

	/**
	 * This method temporarily updates the TransactionRepository so that the
	 * invocation of JPQL commits the upper / parent Database Transaction (and the
	 * data is written to the database). This is required because the Rule Engine DB
	 * procedure is executed after Trx save and it finds the data in the database
	 * only after DB commit from Hibernate.
	 * 
	 * @param trxSysSeq Deal system sequence number.
	 * @return Number of records
	 * @author Asad Sheikh
	 */
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET "
			+ " trxAmd.status = trxAmd.status, trxAmd.versionNo = trxAmd.versionNo + 1 - 2 + 1"
			+ "WHERE trxAmd.sysSeq = :trxAmdSysSeq")
	public int updateTempDataInTransactionAmendment(@Param("trxAmdSysSeq") Long trxAmdSysSeq);
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.status =:status WHERE trxAmd.sysSeq = :transId")
	public int updateStatus(@Param("transId") Long prntDealSysSeq, @Param("status") int status);
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.status =:status, trxAmd.secStatus =:secStatus, trxAmd.lstActnStatus =:lstActnStatus "
			+ "WHERE trxAmd.sysSeq = :transId")
	public int updateAllStatuses(@Param("transId") Long prntDealSysSeq, @Param("status") int status,
			@Param("secStatus") long secStatus, @Param("lstActnStatus") long lstActnStatus);
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.secStatus =:status WHERE trxAmd.sysSeq = :transId")
	public int updateSecStatus(@Param("transId") Long prntDealSysSeq, @Param("status") long status);
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.isResrvLmt = :value WHERE trxAmd.sysSeq = :transId")
	public int updateIsReserveLimit(@Param("transId") Long dealSysSeq, int value);
	


	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto ( "
			+ " trxAmd.sysSeq ,"
			+ " trxAmd.parentTrxSysSeq, "
			+ " trxAmd.amendmentMode , " 
			+ " trxAmd.amendmentModeAmount , "
			+ " trxAmd.amendmentModeAmountCv , " 
			+ " trxAmd.trxIntInfoSysSeq , "
			+ " trxAmd.contrRefNo , " 
			+ " trxAmd.trxType , " 
			+ " trxAmd.bidTrxSysSeq , " 
			+ " trxAmd.cpSysSeq , "
			+ " trxAmd.custSysSeq , "
			+ " trxAmd.pcpSysSeq , " 
			+ " trxAmd.dcrSysSeq , " 
			+ " trxAmd.icrSysSeq , "
			+ " trxAmd.icr2SysSeq , " 
			+ " trxAmd.prodSysSeq , "
			+ " trxAmd.cuSysSeq , "
			+ " trxAmd.isBidDeal , "
			+ " trxAmd.isDetached , "
			+ " trxAmd.ccySysSeq , "
			+ " trxAmd.ccyRate , "
			+ " trxAmd.incdntDlIndctr , "
			+ " trxAmd.isAutoLqdt , "
			+ " trxAmd.autoLqdtDays , "
			+ " trxAmd.isFunded , "
			+ " trxAmd.isOpenEnd , "
			+ " trxAmd.isResrvLmt ,"
			+ " trxAmd.isReservationReq, "
			+ " trxAmd.leSysSeq,"
			+ " trxAmd.origStDate , "
			+ " trxAmd.expDate , " 
			+ " trxAmd.appValDate , "
			+ " trxAmd.stDate , "
			+ " trxAmd.matDate , "
			+ " trxAmd.extMatDate , "
			+ " trxAmd.valueDate , "
			+ " trxAmd.extTnrDays , "	
			+ " trxAmd.maxTrxAmount , " 
			+ " trxAmd.maxTrxAmountCv , " 
			+ " trxAmd.negtvTlrnce , " 
			+ " trxAmd.postvTlrnce , " 
			+ " trxAmd.amount , "
			+ " trxAmd.amountCv , "
			+ " trxAmd.balAmount , "
			+ " trxAmd.balAmountCv , "
			+ " trxAmd.prevBalAmount , "
			+ " trxAmd.prevBalAmountCv , " 
			+ " trxAmd.bidInprocessAmount , "
			+ " trxAmd.bidInprocessAmountCv , "
			+ " trxAmd.bidDetchAmount , "
			+ " trxAmd.bidDetchAmountCv , "
			+ " trxAmd.cumCollateralAmt , "
			+ " trxAmd.cumCollateralAmtCv , "
			+ " trxAmd.cumGuarantorAmt , "
			+ " trxAmd.cumGuarantorAmtCv , "
			+ " trxAmd.status , "
			+ " trxAmd.secStatus , "
			+ " trxAmd.lstActnStatus , "
			+ " trxAmd.versionNo ) "
			+ " FROM TransactionAmendmentModel trxAmd"
			+ " WHERE trxAmd.sysSeq = :transId ")
	public TransactionAmendmentOptimizedDetailDto getTransAmdOptimizedDetail(@Param("transId") Long transId);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto ( "
			+ " trxAmd.sysSeq ,"
			+ " trxAmd.parentTrxSysSeq, "
			+ " trxAmd.amendmentMode , " 
			+ " trxAmd.amendmentModeAmount , "
			+ " trxAmd.amendmentModeAmountCv , " 
			+ " trxAmd.trxIntInfoSysSeq , "
			+ " trxAmd.contrRefNo , " 
			+ " trxAmd.trxType , " 
			+ " trxAmd.bidTrxSysSeq , " 
			+ " trxAmd.cpSysSeq , "
			+ " trxAmd.custSysSeq , "
			+ " trxAmd.pcpSysSeq , " 
			+ " trxAmd.dcrSysSeq , " 
			+ " trxAmd.icrSysSeq , "
			+ " trxAmd.icr2SysSeq , " 
			+ " trxAmd.prodSysSeq , "
			+ " trxAmd.cuSysSeq , "
			+ " trxAmd.isBidDeal , "
			+ " trxAmd.isDetached , "
			+ " trxAmd.ccySysSeq , "
			+ " trxAmd.ccyRate , "
			+ " trxAmd.incdntDlIndctr , "
			+ " trxAmd.isAutoLqdt , "
			+ " trxAmd.autoLqdtDays , "
			+ " trxAmd.isFunded , "
			+ " trxAmd.isOpenEnd , "
			+ " trxAmd.isResrvLmt ,"
			+ " trxAmd.isReservationReq, "
			+ " trxAmd.leSysSeq,"
			+ " trxAmd.origStDate , "
			+ " trxAmd.expDate , " 
			+ " trxAmd.appValDate , "
			+ " trxAmd.stDate , "
			+ " trxAmd.matDate , "
			+ " trxAmd.extMatDate , "
			+ " trxAmd.valueDate , "
			+ " trxAmd.extTnrDays , "	
			+ " trxAmd.maxTrxAmount , " 
			+ " trxAmd.maxTrxAmountCv , " 
			+ " trxAmd.negtvTlrnce , " 
			+ " trxAmd.postvTlrnce , " 
			+ " trxAmd.amount , "
			+ " trxAmd.amountCv , "
			+ " trxAmd.balAmount , "
			+ " trxAmd.balAmountCv , "
			+ " trxAmd.prevBalAmount , "
			+ " trxAmd.prevBalAmountCv , " 
			+ " trxAmd.bidInprocessAmount , "
			+ " trxAmd.bidInprocessAmountCv , "
			+ " trxAmd.bidDetchAmount , "
			+ " trxAmd.bidDetchAmountCv , "
			+ " trxAmd.cumCollateralAmt , "
			+ " trxAmd.cumCollateralAmtCv , "
			+ " trxAmd.cumGuarantorAmt , "
			+ " trxAmd.cumGuarantorAmtCv , "
			+ " trxAmd.status , "
			+ " trxAmd.secStatus , "
			+ " trxAmd.lstActnStatus , "
			+ " trxAmd.versionNo ) "
			+ " FROM TransactionAmendmentModel trxAmd"
			+ " WHERE trxAmd.parentTrxSysSeq = :pvlTrxSysSeq AND trxAmd.status IN :unApprovedStatusList ")
	public List<TransactionAmendmentOptimizedDetailDto> getTransAmdOptimizedDetailByTrxSysSeqAndStatusList(Long pvlTrxSysSeq,
			List<Integer> unApprovedStatusList);
	
	////////////////AMEND EFFECT 
	@Query(nativeQuery = true)
	public List<TransactionAmendmentDetailGridDto> fetchTransAmendDetailGridByPrntSysSeq(@Param("recordID") long recordID);

	////////////////AMEND EFFECT COMPARE/////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<EffectCompareDto> getAmendCompare(@Param("recordID") long recordID);

	/////////////////////////////////////////////////////////////////////////
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trxAmd.sysSeq,"
			+ " trxAmd.trxType, "
			+ "trxAmd.versionNo, "
			+ "trxAmd.isBidDeal, "
			+ "trxAmd.isDetached, "
			+ "trxAmd.leSysSeq, "
			+ "trxAmd.status, "
			+ "trxAmd.secStatus, "
			+ "trxAmd.lstActnStatus, "
			+ "trxAmd.appValDate) "
			+ "FROM TransactionAmendmentModel trxAmd "
			+ "WHERE trxAmd.parentTrxSysSeq = :parentTrxSysSeq  ")
	public List<DealProcessDto> fetchTrxAmendForProcessDtoByTrxSysSeq(Long parentTrxSysSeq );


	public List<TransactionAmendmentModel> findAllBySysSeq(Long id);
	
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trx "
			+ "SET trx.amendmentModeAmountCv = amendmentModeAmount / :avgRate , "
			+ "trx.balAmountCv = trx.balAmount / :avgRate ,"
			+ " trx.amountCv =  trx.amount / :avgRate ,"
			+ "trx.maxTrxAmountCv =  trx.maxTrxAmount/ :avgRate , "
			+ "trx.prevBalAmountCv =  trx.prevBalAmount / :avgRate , "
			+ "trx.bidDetchAmountCv =  trx.bidDetchAmount / :avgRate , "
			+ "trx.bidInprocessAmountCv =  trx.bidInprocessAmount / :avgRate, "
			+ "trx.cumCollateralAmtCv =  trx.cumCollateralAmt / :avgRate ,  "
			+ " trx.cumGuarantorAmtCv =  trx.cumGuarantorAmt / :avgRate ,  "
			+ "trx.tolAmountCv =  trx.tolAmount / :avgRate ,"
			+ "trx.appDistEffectCv =  trx.appDistEffect / :avgRate ,  "
			+ "trx.postedPaymentAmtCv =  trx.postedPaymentAmt / :avgRate ,  "
			+ " trx.ccyRate = :avgRate, "
			+ "trx.versionNo = trx.versionNo + 1 "
			+ "WHERE trx.parentTrxSysSeq = :trxSysSeq")
	public void updateTransAmendBalanceByTransSysSeqCcyReval(Long trxSysSeq,BigDecimal avgRate);
	
	@Query(nativeQuery = true)
	Page<DealLookupGrid> getParentLookupGrid(@Param("recordID") Long amdSysSeq, @Param("parentRecordID") Long parentSysSeq, @Param("isDetached") Integer isDetached,Pageable pageable);

	@Query(nativeQuery = true)
	DetailScreenCountsDto getDetailScreenCountsTrxAmd(@Param("dealSysSeq") Long bidTrxSysSeq, @Param("parentTrxSysSeq") Long parentTrxSysSeq);

	 @Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto ( "
	 		+ " trxAmd.sysSeq ,"
	 		+ " trxAmd.parentTrxSysSeq, "
	 		+ " trxAmd.amendmentMode , " 
	 		+ " trxAmd.amendmentModeAmount , "
	 		+ " trxAmd.amendmentModeAmountCv , " 
	 		+ " trxAmd.trxIntInfoSysSeq , "
	 		+ " trxAmd.contrRefNo , " 
	 		+ " trxAmd.trxType , " 
	 		+ " trxAmd.bidTrxSysSeq , " 
	 		+ " trxAmd.cpSysSeq , "
	 		+ " trxAmd.custSysSeq , "
	 		+ " trxAmd.pcpSysSeq , " 
	 		+ " trxAmd.dcrSysSeq , " 
	 		+ " trxAmd.icrSysSeq , "
	 		+ " trxAmd.icr2SysSeq , " 
	 		+ " trxAmd.prodSysSeq , "
	 		+ " trxAmd.cuSysSeq , "
	 		+ " trxAmd.isBidDeal , "
	 		+ " trxAmd.isDetached , "
	 		+ " trxAmd.ccySysSeq , "
	 		+ " trxAmd.ccyRate , "
	 		+ " trxAmd.incdntDlIndctr , "
	 		+ " trxAmd.isAutoLqdt , "
	 		+ " trxAmd.autoLqdtDays , "
	 		+ " trxAmd.isFunded , "
	 		+ " trxAmd.isOpenEnd , "
	 		+ " trxAmd.isResrvLmt ,"
	 		+ " trxAmd.isReservationReq, "
	 		+ " trxAmd.leSysSeq,"
	 		+ " trxAmd.origStDate , "
	 		+ " trxAmd.expDate , " 
	 		+ " trxAmd.appValDate , "
	 		+ " trxAmd.stDate , "
	 		+ " trxAmd.matDate , "
	 		+ " trxAmd.extMatDate , "
	 		+ " trxAmd.valueDate , "
	 		+ " trxAmd.extTnrDays , "	
	 		+ " trxAmd.maxTrxAmount , " 
	 		+ " trxAmd.maxTrxAmountCv , " 
	 		+ " trxAmd.negtvTlrnce , " 
	 		+ " trxAmd.postvTlrnce , " 
	 		+ " trxAmd.amount , "
	 		+ " trxAmd.amountCv , "
	 		+ " trxAmd.balAmount , "
	 		+ " trxAmd.balAmountCv , "
	 		+ " trxAmd.prevBalAmount , "
	 		+ " trxAmd.prevBalAmountCv , " 
	 		+ " trxAmd.bidInprocessAmount , "
	 		+ " trxAmd.bidInprocessAmountCv , "
	 		+ " trxAmd.bidDetchAmount , "
	 		+ " trxAmd.bidDetchAmountCv , "
	 		+ " trxAmd.cumCollateralAmt , "
	 		+ " trxAmd.cumCollateralAmtCv , "
	 		+ " trxAmd.cumGuarantorAmt , "
	 		+ " trxAmd.cumGuarantorAmtCv , "
	 		+ " trxAmd.status , "
	 		+ " trxAmd.secStatus , "
	 		+ " trxAmd.lstActnStatus , "
	 		+ " trxAmd.versionNo ) "
	 		+ " FROM TransactionAmendmentModel trxAmd"
	 		+ " WHERE trxAmd.sysSeq = :dealAmdSysSeq ")
	 		TransactionAmendmentOptimizedDetailDto getTrxAmdOptimizedDetailByTrxAmdSysSeq(
	 				Long dealAmdSysSeq);
}
