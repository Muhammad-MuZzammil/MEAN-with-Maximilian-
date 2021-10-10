package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.util.Date;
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
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.distribution.DistributionDetailGridDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransValidationAndComputationDto;
import com.corrtec.corrrisk.transaction.TransactionDistributionDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.transaction.EffectCompareDto;

import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustModel;
import com.corrtec.corrrisk.transbackup.TransactionBackupModel;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.springbatch.DealProcessDto;

// extending from jpa repository for testing certain methods.
@Repository
public interface TransactionAmendmentRepository extends JpaRepository<TransactionAmendmentModel, Long> {

	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAADealInfoDto ( " + "trxAmd.trxType, " + "trxAmd.sysSeq, "
			+ "trxAmd.parentTrxSysSeq, " + "trxAmd.leSysSeq, " + "trxAmd.balAmount, " + "trxAmd.balAmountCv, "
			+ "trxAmd.maxTrxAmount, " + "trxAmd.maxTrxAmountCv, " + "trxAmd.cumGuarantorAmt, "
			+ "trxAmd.cumGuarantorAmtCv, " + "trxAmd.cumCollateralAmt, " + "trxAmd.cumCollateralAmtCv, "
			+ "trxAmd.postedPaymentAmt, " + "trxAmd.postedPaymentAmtCv," + " trxAmd.bidDetchAmount, "
			+ "trxAmd.bidDetchAmountCv ) " + "FROM TransactionAmendmentModel trxAmd "
			+ "WHERE trxAmd.sysSeq = :transAmendId ")
	public DAADealInfoDto getDaaDealInfoDtoFromTransAmend(@Param("transAmendId") Long transAmendId);

	@Query("SELECT trxAmd " + "FROM TransactionAmendmentModel trxAmd " + "WHERE trxAmd.sysSeq = :transId ")
	public Optional<TransactionAmendmentModel> getTransactionAmendmentDetail(@Param("transId") Long transId);

	@Query("select trxAmd.prodSysSeq from TransactionAmendmentModel trxAmd where trxAmd.sysSeq=:dealSysSeq ")
	public Long getTransAmendProduct(@Param("dealSysSeq") long dealSysSeq);

	@Query("select trxAmd.lgdSysSeq from TransactionAmendmentModel trxAmd where trxAmd.sysSeq=:dealSysSeq ")
	public Long getTransAmendLgd(@Param("dealSysSeq") long dealSysSeq);

	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.versionNo =:currVersionNo + 1 "
			+ "WHERE trxAmd.sysSeq = :transId AND trxAmd.versionNo = :currVersionNo")
	public int updatePrntDealVersionForChildUpates(@Param("transId") Long prntDealSysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo);
	
	
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.isMerged = 1 "
			+ "WHERE trxAmd.sysSeq = :sysSeq ")
	public int updateTransAmendIsMerged(@Param("sysSeq") Long sysSeq);
	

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
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByExcessFor(
			@Param("statusList") List<Integer> statusList, @Param("usrSysSeq") Long usrSysSeq,
			@Param("excessFor") int excessFor, Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv, trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy "
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+ "JOIN DlDistRequestModel dlDistReq ON trxAmd.sysSeq = dlDistReq.trxSysSeq "
			+ "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridForPendingDistReq(
			@Param("usrSysSeq") Long usrSysSeq, Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv,trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy "
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq " + "WHERE trxAmd.secStatus IN :statusList "
			+ "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByFolderID(
			@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq, Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentGridDto "
			+ "(trxAmd.sysSeq, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv,trxAmd.amount, trxAmd.amountCv, trxAmd.branchSysSeq, br.siteName, trxAmd.ccySysSeq, ccy.ccyCode,"
			+ "trxAmd.contrRefNo, trxAmd.cpSysSeq, cp.cbcode, cp.cbname, trxAmd.cuSysSeq, cu.cuName, trxAmd.dcrSysSeq, dcr.ctryName,"
			+ "trxAmd.leSysSeq, le.leName, trxAmd.matDate, trxAmd.origStDate, trxAmd.tfsRefNo, trxAmd.trxType, trxAmd.status, st.statusDescr,"
			+ "trxAmd.isBidDeal, CASE WHEN (trxAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trxAmd.isDetached, trxAmd.isInterfaceDeal, trxAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.bookingBranch br JOIN trxAmd.currency ccy "
			+ "JOIN trxAmd.counterParty cp JOIN trxAmd.dcr dcr JOIN trxAmd.controllingUnit cu "
			+ "JOIN trxAmd.legalEntity le JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trxAmd.sysSeq = dlm.trxSysSeq "
			+ "WHERE trxAmd.parentTrxSysSeq = :parentSysSeq " + "ORDER BY cp.cbname, trxAmd.contrRefNo")
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByParentID(@Param("parentSysSeq") Long parentSysSeq,
			@Param("usrSysSeq") Long usrSysSeq, Pageable pageable);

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
	public Page<TransactionAmendmentGridDto> fetchTransactionAmdGridByFolderIDForLinkedToBid(
			@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq, Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentStatusListDto (mnu.stsList) "
			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
	public TransactionAmendmentStatusListDto getStatusListByMenuSysSeq(@Param("menuSysSeq") Integer menuSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trxAmd.sysSeq, trxAmd.lstActnStatus) "
			+ "FROM TransactionAmendmentModel trxAmd WHERE trxAmd.sysSeq = :transAmendId")
	public VersionCheckingDto fetchDealLstActnStatus(@Param("transAmendId") Long transAmendId);

	@Query("SELECT trxAmd.sysSeq " + "FROM TransactionAmendmentModel trxAmd WHERE trxAmd.parentTrxSysSeq = :transId and trxAmd.isMerged = 0 ")
	public List<Long> getUnMergedAmendlistByPrntSysSeq(@Param("transId") Long transId);

	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET " + " trxAmd.isDetached = 1 "
			+ "WHERE trxAmd.sysSeq = :creditTrxSysSeq")
	public int setCreditDetached(@Param("creditTrxSysSeq") Long creditTrxSysSeq);

	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxSysSeq = :sysSeq")
	public boolean isLockExists(@Param("sysSeq") Long sysSeq);

	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxAmdSysSeq = :sysSeq")
	public boolean isDlDistReqExists(@Param("sysSeq") Long sysSeq);

	@Query("SELECT CASE  WHEN count(dist)> 0 THEN true ELSE false END FROM DistributionModel dist WHERE dist.trxSysSeq = :sysSeq")
	public boolean isDistExists(@Param("sysSeq") Long sysSeq);

	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxAmdSysSeq = :sysSeq And dlDistModel.rqstType =  1 and ( CASE WHEN dlDistModel.isCmptd IS NULL Then 0 Else dlDistModel.isCmptd End) = 0 ")
	public boolean isRequiredDlDistReqInCompltExists(@Param("sysSeq") Long sysSeq);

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

	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.appValDate =:apprDate "
			+ "WHERE trxAmd.sysSeq = :transId")
	public int updateValidityOfApprovalDate(@Param("transId") Long prntDealSysSeq, @Param("apprDate") Date appValDate);

	/**
	 * This method returns a specific purpose Dto containing the current /
	 * repository version number of a transaction.
	 * 
	 * @param transId System sequence of the parent deal.
	 * @return A Dto containing parent deal's system sequence and repository version
	 *         number (i.e. the current DB version number)
	 * @see com.corrtec.corrrisk.common.VersionCheckingDto
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trxAmd.sysSeq, trxAmd.versionNo) "
			+ "FROM TransactionAmendmentModel trxAmd WHERE trxAmd.sysSeq = :transId")
	public VersionCheckingDto fetchPrntDealVersionForConcurrencyCheck(@Param("transId") Long prntDealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto ( "
			+ " trxAmd.sysSeq ," + " trxAmd.parentTrxSysSeq, " + " trxAmd.amendmentMode , "
			+ " trxAmd.amendmentModeAmount , " + " trxAmd.amendmentModeAmountCv , " + " trxAmd.trxIntInfoSysSeq , "
			+ " trxAmd.contrRefNo , " + " trxAmd.trxType , " + " trxAmd.bidTrxSysSeq , " + " trxAmd.cpSysSeq , "
			+ " trxAmd.custSysSeq , " + " trxAmd.pcpSysSeq , " + " trxAmd.dcrSysSeq , " + " trxAmd.icrSysSeq , "
			+ " trxAmd.icr2SysSeq , " + " trxAmd.prodSysSeq , " + " trxAmd.cuSysSeq , " + " trxAmd.isBidDeal , "
			+ " trxAmd.isDetached , " + " trxAmd.ccySysSeq , " + " trxAmd.ccyRate , " + " trxAmd.incdntDlIndctr , "
			+ " trxAmd.isAutoLqdt , " + " trxAmd.autoLqdtDays , " + " trxAmd.isFunded , " + " trxAmd.isOpenEnd , "
			+ " trxAmd.isResrvLmt ," + " trxAmd.isReservationReq, " + " trxAmd.leSysSeq," + " trxAmd.origStDate , "
			+ " trxAmd.expDate , " + " trxAmd.appValDate , " + " trxAmd.stDate , " + " trxAmd.matDate , "
			+ " trxAmd.extMatDate , " + " trxAmd.valueDate , " + " trxAmd.extTnrDays , " + " trxAmd.maxTrxAmount , "
			+ " trxAmd.maxTrxAmountCv , " + " trxAmd.negtvTlrnce , " + " trxAmd.postvTlrnce , " + " trxAmd.amount , "
			+ " trxAmd.amountCv , " + " trxAmd.balAmount , " + " trxAmd.balAmountCv , " + " trxAmd.prevBalAmount , "
			+ " trxAmd.prevBalAmountCv , " + " trxAmd.bidInprocessAmount , " + " trxAmd.bidInprocessAmountCv , "
			+ " trxAmd.bidDetchAmount , " + " trxAmd.bidDetchAmountCv , " + " trxAmd.cumCollateralAmt , "
			+ " trxAmd.cumCollateralAmtCv , " + " trxAmd.cumGuarantorAmt , " + " trxAmd.cumGuarantorAmtCv , "
			+ " trxAmd.status , " + " trxAmd.secStatus , " + " trxAmd.lstActnStatus , " + " trxAmd.versionNo ) "
			+ " FROM TransactionAmendmentModel trxAmd" + " WHERE trxAmd.sysSeq = :transId ")
	public TransactionAmendmentOptimizedDetailDto getTransAmdOptimizedDetail(@Param("transId") Long transId);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto ( "
			+ " trxAmd.sysSeq ," + " trxAmd.parentTrxSysSeq, " + " trxAmd.amendmentMode , "
			+ " trxAmd.amendmentModeAmount , " + " trxAmd.amendmentModeAmountCv , " + " trxAmd.trxIntInfoSysSeq , "
			+ " trxAmd.contrRefNo , " + " trxAmd.trxType , " + " trxAmd.bidTrxSysSeq , " + " trxAmd.cpSysSeq , "
			+ " trxAmd.custSysSeq , " + " trxAmd.pcpSysSeq , " + " trxAmd.dcrSysSeq , " + " trxAmd.icrSysSeq , "
			+ " trxAmd.icr2SysSeq , " + " trxAmd.prodSysSeq , " + " trxAmd.cuSysSeq , " + " trxAmd.isBidDeal , "
			+ " trxAmd.isDetached , " + " trxAmd.ccySysSeq , " + " trxAmd.ccyRate , " + " trxAmd.incdntDlIndctr , "
			+ " trxAmd.isAutoLqdt , " + " trxAmd.autoLqdtDays , " + " trxAmd.isFunded , " + " trxAmd.isOpenEnd , "
			+ " trxAmd.isResrvLmt ," + " trxAmd.isReservationReq, " + " trxAmd.leSysSeq," + " trxAmd.origStDate , "
			+ " trxAmd.expDate , " + " trxAmd.appValDate , " + " trxAmd.stDate , " + " trxAmd.matDate , "
			+ " trxAmd.extMatDate , " + " trxAmd.valueDate , " + " trxAmd.extTnrDays , " + " trxAmd.maxTrxAmount , "
			+ " trxAmd.maxTrxAmountCv , " + " trxAmd.negtvTlrnce , " + " trxAmd.postvTlrnce , " + " trxAmd.amount , "
			+ " trxAmd.amountCv , " + " trxAmd.balAmount , " + " trxAmd.balAmountCv , " + " trxAmd.prevBalAmount , "
			+ " trxAmd.prevBalAmountCv , " + " trxAmd.bidInprocessAmount , " + " trxAmd.bidInprocessAmountCv , "
			+ " trxAmd.bidDetchAmount , " + " trxAmd.bidDetchAmountCv , " + " trxAmd.cumCollateralAmt , "
			+ " trxAmd.cumCollateralAmtCv , " + " trxAmd.cumGuarantorAmt , " + " trxAmd.cumGuarantorAmtCv , "
			+ " trxAmd.status , " + " trxAmd.secStatus , " + " trxAmd.lstActnStatus , " + " trxAmd.versionNo ) "
			+ " FROM TransactionAmendmentModel trxAmd"
			+ " WHERE trxAmd.parentTrxSysSeq = :pvlTrxSysSeq AND trxAmd.status IN :unApprovedStatusList ")
	public List<TransactionAmendmentOptimizedDetailDto> getTransAmdOptimizedDetailByTrxSysSeqAndStatusList(
			Long pvlTrxSysSeq, List<Integer> unApprovedStatusList);

////////LAC/////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<TransLACDto> getTransAmendLAC(@Param("firstName") long firstName);

/////////////////////////////////////////////////////////////////////////

/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(@Param("firstName") long firstName);

/////////////////////////////////////////////////////////////////////////

	//////////////// AMEND EFFECT
	@Query(nativeQuery = true)
	public List<TransactionAmendmentDetailGridDto> fetchTransAmendDetailGridByPrntSysSeq(
			@Param("recordID") long recordID);

	//////////////// AMEND EFFECT
	//////////////// COMPARE/////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<EffectCompareDto> getAmendCompare(@Param("recordID") long recordID);

	/////////////////////////////////////////////////////////////////////////

	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto " + "(trxAmd.sysSeq," + " trxAmd.trxType, "
			+ "trxAmd.versionNo, " + "trxAmd.isBidDeal, " + "trxAmd.isDetached, " + "trxAmd.leSysSeq, "
			+ "trxAmd.status, " + "trxAmd.secStatus, " + "trxAmd.lstActnStatus, " + "trxAmd.appValDate) "
			+ "FROM TransactionAmendmentModel trxAmd " + "WHERE trxAmd.parentTrxSysSeq = :parentTrxSysSeq  ")
	public List<DealProcessDto> fetchTrxAmendForProcessDtoByTrxSysSeq(Long parentTrxSysSeq);

	public List<TransactionAmendmentModel> findAllBySysSeq(Long id);

	@Modifying
	@Query("UPDATE TransactionAmendmentModel trx " + "SET trx.amendmentModeAmountCv = amendmentModeAmount / :avgRate , "
			+ "trx.balAmountCv = trx.balAmount / :avgRate ," + " trx.amountCv =  trx.amount / :avgRate ,"
			+ "trx.maxTrxAmountCv =  trx.maxTrxAmount/ :avgRate , "
			+ "trx.prevBalAmountCv =  trx.prevBalAmount / :avgRate , "
			+ "trx.bidDetchAmountCv =  trx.bidDetchAmount / :avgRate , "
			+ "trx.bidInprocessAmountCv =  trx.bidInprocessAmount / :avgRate, "
			+ "trx.cumCollateralAmtCv =  trx.cumCollateralAmt / :avgRate ,  "
			+ " trx.cumGuarantorAmtCv =  trx.cumGuarantorAmt / :avgRate ,  "
			+ "trx.tolAmountCv =  trx.tolAmount / :avgRate ,"
			+ "trx.appDistEffectCv =  trx.appDistEffect / :avgRate ,  "
			+ "trx.postedPaymentAmtCv =  trx.postedPaymentAmt / :avgRate ,  " + " trx.ccyRate = :avgRate, "
			+ "trx.versionNo = trx.versionNo + 1 " + "WHERE trx.parentTrxSysSeq = :trxSysSeq")
	public void updateTransAmendBalanceByTransSysSeqCcyReval(Long trxSysSeq, BigDecimal avgRate);

	@Query(nativeQuery = true)
	Page<DealLookupGrid> getParentLookupGrid(@Param("recordID") Long amdSysSeq,
			@Param("parentRecordID") Long parentSysSeq, @Param("isDetached") Integer isDetached, Pageable pageable);


	@Query(nativeQuery = true)
	TransactionAmendValChecksDto getTAValidationChecks(@Param("dealSysSeq") Long dealSysSeq);

	//// DETAIL COUNT.
	@Query(nativeQuery = true)
	DetailScreenCountsDto getDetailScreenCountsTrxAmd(@Param("dealSysSeq") Long bidTrxSysSeq,
			@Param("parentTrxSysSeq") Long parentTrxSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto ( "
			+ " trxAmd.sysSeq ," + " trxAmd.parentTrxSysSeq, " + " trxAmd.amendmentMode , "
			+ " trxAmd.amendmentModeAmount , " + " trxAmd.amendmentModeAmountCv , " + " trxAmd.trxIntInfoSysSeq , "
			+ " trxAmd.contrRefNo , " + " trxAmd.trxType , " + " trxAmd.bidTrxSysSeq , " + " trxAmd.cpSysSeq , "
			+ " trxAmd.custSysSeq , " + " trxAmd.pcpSysSeq , " + " trxAmd.dcrSysSeq , " + " trxAmd.icrSysSeq , "
			+ " trxAmd.icr2SysSeq , " + " trxAmd.prodSysSeq , " + " trxAmd.cuSysSeq , " + " trxAmd.isBidDeal , "
			+ " trxAmd.isDetached , " + " trxAmd.ccySysSeq , " + " trxAmd.ccyRate , " + " trxAmd.incdntDlIndctr , "
			+ " trxAmd.isAutoLqdt , " + " trxAmd.autoLqdtDays , " + " trxAmd.isFunded , " + " trxAmd.isOpenEnd , "
			+ " trxAmd.isResrvLmt ," + " trxAmd.isReservationReq, " + " trxAmd.leSysSeq," + " trxAmd.origStDate , "
			+ " trxAmd.expDate , " + " trxAmd.appValDate , " + " trxAmd.stDate , " + " trxAmd.matDate , "
			+ " trxAmd.extMatDate , " + " trxAmd.valueDate , " + " trxAmd.extTnrDays , " + " trxAmd.maxTrxAmount , "
			+ " trxAmd.maxTrxAmountCv , " + " trxAmd.negtvTlrnce , " + " trxAmd.postvTlrnce , " + " trxAmd.amount , "
			+ " trxAmd.amountCv , " + " trxAmd.balAmount , " + " trxAmd.balAmountCv , " + " trxAmd.prevBalAmount , "
			+ " trxAmd.prevBalAmountCv , " + " trxAmd.bidInprocessAmount , " + " trxAmd.bidInprocessAmountCv , "
			+ " trxAmd.bidDetchAmount , " + " trxAmd.bidDetchAmountCv , " + " trxAmd.cumCollateralAmt , "
			+ " trxAmd.cumCollateralAmtCv , " + " trxAmd.cumGuarantorAmt , " + " trxAmd.cumGuarantorAmtCv , "
			+ " trxAmd.status , " + " trxAmd.secStatus , " + " trxAmd.lstActnStatus , " + " trxAmd.versionNo ) "
			+ " FROM TransactionAmendmentModel trxAmd" + " WHERE trxAmd.sysSeq = :dealAmdSysSeq ")
	TransactionAmendmentOptimizedDetailDto getTrxAmdOptimizedDetailByTrxAmdSysSeq(Long dealAmdSysSeq);

	// Transaction Amendment Distribution lookup
	/**
	 * This method fills the Dto for Distribution basic info.
	 * 
	 * @param transId
	 * @return
	 * @see com.corrtec.corrrisk.transactionamendment.TransactionAmendDistributionDto
	 * @see com.corrtec.corrrisk.transactionamendment.TransactionService
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendDistributionDto "
			+ "(trxAmd.sysSeq, trxAmd.contrRefNo, trxAmd.tfsRefNo, secSt.statusDescr, trxAmd.cpSysSeq, cp.cbname, "
			+ "trxAmd.stDate, trxAmd.matDate, trxAmd.prodSysSeq, product.productName, trxAmd.gdsSysSeq, goods.gdsName, "
			+ "trxAmd.balAmount, trxAmd.balAmountCv, trxAmd.isFunded, trxAmd.maxTrxAmount, trxAmd.maxTrxAmountCv, "
			+ "trxAmd.origStDate, trxAmd.valueDate, ccy.ccyCode, ccy.avgRate, trxAmd.branchSysSeq, "
			+ "trxAmd.ccySysSeq, bkr.sysSeq, trxAmd.status, trxAmd.isBidDeal, trxAmd.bidInprocessAmount, trxAmd.bidInprocessAmountCv,trxAmd.balAmount,trxAmd.balAmountCv, trxAmd.anulizeFeeBpa, trxAmd.anulizeFee, trxAmd.anulizeFeeCntrval, trxAmd.incdntDlIndctr, trxAmd.secStatus, trxAmd.trxType  ) "
			+ "FROM TransactionAmendmentModel trxAmd JOIN trxAmd.counterParty cp JOIN trxAmd.product product "
			+ "JOIN trxAmd.statusModel st JOIN trxAmd.secondaryStatusModel secSt JOIN trxAmd.currency ccy LEFT JOIN trxAmd.goods goods JOIN trxAmd.bookingBranch bkr "
			+ "WHERE trxAmd.sysSeq = :transId ")
	public TransactionAmendDistributionDto fetchTransactionAmendDistributionDto(@Param("transId") Long transId);

	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (trx.sysSeq, trx.counterParty.cbcode, "
			+ "trx.trxType, trx.maxTrxAmount, trx.bookingBranch.siteCode, trx.contrRefNo, trx.counterParty.cbname, "
			+ "trx.dcr.ctryCode, trx.icr.ctryCode, trx.matDate, trx.secStatus, trx.currency.ccyCode, trx.secondaryStatusModel.statusDescr, "
			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
			+ "CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END" + ") "
			+ "FROM TransactionAmendmentModel trx LEFT JOIN trx.icr LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "WHERE (CASE WHEN trx.contrRefNo IS NULL THEN '%^' ELSE UPPER(trx.contrRefNo)  END) LIKE "
			+ "(CASE WHEN :contrRefNo IS NOT NULL THEN (CASE WHEN :contrRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:contrRefNo ,'%')) "
			+ "WHEN :contrRefNoOptions = 'SW' THEN UPPER(CONCAT(:contrRefNo ,'%')) END) ELSE (CASE WHEN trx.contrRefNo IS NULL THEN '%^' ELSE UPPER(trx.contrRefNo)  END) END)"
			+ "AND (CASE WHEN trx.tfsRefNo IS NULL THEN '%^' ELSE UPPER(trx.tfsRefNo)  END) LIKE "
			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) WHEN :tfsRefNoOptions = 'SW' "
			+ "THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN trx.tfsRefNo IS NULL THEN '%^' ELSE UPPER(trx.tfsRefNo)  END) END)"
			+ "AND (CASE WHEN trx.othRefNo IS NULL THEN '%^' ELSE UPPER(trx.othRefNo)  END) LIKE "
			+ "(CASE WHEN :othRefNo IS NOT NULL THEN (CASE WHEN :othRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:othRefNo ,'%')) "
			+ "WHEN :othRefNoOptions = 'SW' THEN UPPER(CONCAT(:othRefNo ,'%')) END) ELSE (CASE WHEN trx.othRefNo IS NULL THEN '%^' ELSE UPPER(trx.othRefNo)  END) END)"
			+ "AND (trx.maxTrxAmount LIKE (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'ET' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '%' END)"
			+ "OR trx.maxTrxAmount < (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'LT' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '9999999999999999999999.99' END)"
			+ "OR trx.maxTrxAmount > (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'GT' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END)"
			+ "OR (trx.maxTrxAmount BETWEEN (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END) "
			+ "AND (CASE WHEN :dealAmount2 IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
			+ "THEN CONCAT('',:dealAmount2 ,'') END) ELSE '9999999999999999999999.99' END))) "
			+ "AND ((CASE WHEN trx.dcrSysSeq IS NULL THEN 1L ELSE trx.dcrSysSeq END) = "
			+ "(CASE WHEN :dcrV = 1 THEN trx.dcrSysSeq ELSE (CASE WHEN trx.dcrSysSeq IS NULL THEN 1L ELSE trx.dcrSysSeq END) END)) "
			+ "AND ((CASE WHEN trx.icrSysSeq IS NULL THEN 1L ELSE trx.icrSysSeq END) = "
			+ "(CASE WHEN :icrV = 1 THEN trx.icrSysSeq ELSE (CASE WHEN trx.icrSysSeq IS NULL THEN 1L ELSE trx.icrSysSeq END) END)) "
			+ "AND (((CASE WHEN trx.matDate IS NULL THEN CURRENT_DATE ELSE trx.matDate END) = "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'ET' THEN :matDate ELSE "
			+ "(CASE WHEN trx.matDate IS NULL THEN CURRENT_DATE ELSE trx.matDate END) END)) "
			+ "AND ((CASE WHEN trx.matDate IS NULL THEN :allLesserDate ELSE trx.matDate END) < "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'LT' THEN :matDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN trx.matDate IS NULL THEN :allGreaterDate ELSE trx.matDate END) > "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'GT' THEN :matDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (trx.matDate BETWEEN (CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :matDate2 IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate2 ELSE :allGreaterDate  END) ) ) "
			+ "AND (((CASE WHEN trx.origStDate IS NULL THEN CURRENT_DATE ELSE trx.origStDate END) = "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'ET' THEN :originalOpeningDate ELSE "
			+ "(CASE WHEN trx.origStDate IS NULL THEN CURRENT_DATE ELSE trx.origStDate END) END)) "
			+ "AND ((CASE WHEN trx.origStDate IS NULL THEN :allLesserDate ELSE trx.origStDate END) < "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'LT' THEN :originalOpeningDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN trx.origStDate IS NULL THEN :allGreaterDate ELSE trx.origStDate END) > "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'GT' THEN :originalOpeningDate ELSE "
			+ "(:allLesserDate) END)) " + "AND (trx.origStDate BETWEEN (CASE WHEN :originalOpeningDate IS NOT NULL "
			+ "AND :originalOpeningDateOptions = 'BW' THEN :originalOpeningDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :originalOpeningDate2 IS NOT NULL AND :originalOpeningDateOptions = 'BW' "
			+ "THEN :originalOpeningDate2 ELSE :allGreaterDate  END) ) ) "
			+ "AND (((CASE WHEN trx.stDate IS NULL THEN CURRENT_DATE ELSE trx.stDate END) = "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'ET' THEN :openingDate ELSE "
			+ "(CASE WHEN trx.stDate IS NULL THEN CURRENT_DATE ELSE trx.stDate END) END)) "
			+ "AND ((CASE WHEN trx.stDate IS NULL THEN :allLesserDate ELSE trx.stDate END) < "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'LT' THEN :openingDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN trx.stDate IS NULL THEN :allGreaterDate ELSE trx.stDate END) > "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'GT' THEN :openingDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (trx.stDate BETWEEN (CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'BW' "
			+ "THEN :openingDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :openingDate2 IS NOT NULL AND :openingDateOptions = 'BW' THEN :openingDate2 ELSE :allGreaterDate  END) ) ) "
			+ "AND ((CASE WHEN trx.isBidDeal IS NULL THEN -1 ELSE trx.isBidDeal END) = "
			+ "(CASE WHEN :bid = 1 THEN 1 ELSE (CASE WHEN trx.isBidDeal IS NULL THEN -1 ELSE trx.isBidDeal END) END)) "
			+ "AND ((CASE WHEN trx.isBidDeal IS NULL THEN -1 ELSE trx.isBidDeal END) = "
			+ "(CASE WHEN :credit = 1 THEN 0 ELSE (CASE WHEN trx.isBidDeal IS NULL THEN -1 ELSE trx.isBidDeal END) END)) "
			+ "AND (CASE WHEN trx.currency.sysSeq IS NULL THEN 1L ELSE trx.currency.sysSeq END) = "
			+ "(CASE WHEN :ccySysSeq IS NOT NULL THEN :ccySysSeq ELSE (CASE WHEN trx.currency.sysSeq IS NULL THEN 1L ELSE trx.currency.sysSeq END) END) "
			+ "AND (CASE WHEN trx.product.sysSeq IS NULL THEN 1L ELSE trx.product.sysSeq END) = "
			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN trx.product.sysSeq IS NULL THEN 1L ELSE trx.product.sysSeq END) END) "
			+ "AND (CASE WHEN trx.bookingBranch.sysSeq IS NULL THEN 1L ELSE trx.bookingBranch.sysSeq END) = "
			+ "(CASE WHEN :branchSysSeq IS NOT NULL THEN :branchSysSeq ELSE (CASE WHEN trx.bookingBranch.sysSeq IS NULL THEN 1L ELSE trx.bookingBranch.sysSeq END) END) "
			+ "AND (CASE WHEN trx.counterParty.sysSeq IS NULL THEN 1L ELSE trx.counterParty.sysSeq END) = "
			+ "(CASE WHEN :cpSysSeq IS NOT NULL THEN :cpSysSeq ELSE (CASE WHEN trx.counterParty.sysSeq IS NULL THEN 1L ELSE trx.counterParty.sysSeq END) END) "
			+ "AND (CASE WHEN trx.dcr.sysSeq IS NULL THEN 1L ELSE trx.dcr.sysSeq END) = "
			+ "(CASE WHEN :ctrySysSeq IS NOT NULL THEN :ctrySysSeq ELSE (CASE WHEN trx.dcr.sysSeq IS NULL THEN 1L ELSE trx.dcr.sysSeq END) END) "
			+ "AND (CASE WHEN trx.goods.sysSeq IS NULL THEN 1L ELSE trx.goods.sysSeq END) = "
			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN trx.goods.sysSeq IS NULL THEN 1L ELSE trx.goods.sysSeq END) END) "
			+ "AND (CASE WHEN trx.beneficiary.sysSeq IS NULL THEN 1L ELSE trx.beneficiary.sysSeq END) = "
			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN trx.beneficiary.sysSeq IS NULL THEN 1L ELSE trx.beneficiary.sysSeq END) END) "
			+ "AND :status LIKE CASE WHEN :status <> ',1,1,' THEN CONCAT('%,',trx.secStatus ,',%') ELSE :status END "
			+ " ")
	List<GlobalSearchGridDto> getGLobalSearchGridTransactionAmendment(@Param("contrRefNo") String contrRefNo,
			@Param("contrRefNoOptions") String contrRefNoOptions, @Param("tfsRefNo") String tfsRefNo,
			@Param("tfsRefNoOptions") String tfsRefNoOptions, @Param("othRefNo") String othRefNo,
			@Param("othRefNoOptions") String othRefNoOptions, @Param("dealAmount") BigDecimal dealAmount,
			@Param("dealAmount2") BigDecimal dealAmount2, @Param("dealAmountOptions") String dealAmountOptions,
			@Param("dcr") Boolean dcr, @Param("dcrV") Integer dcrV, @Param("icr") Boolean icr,
			@Param("icrV") Integer icrV, @Param("originalOpeningDate") Date originalOpeningDate,
			@Param("originalOpeningDate2") Date originalOpeningDate2,
			@Param("originalOpeningDateOptions") String originalOpeningDateOptions,
			@Param("openingDate") Date openingDate, @Param("openingDate2") Date openingDate2,
			@Param("openingDateOptions") String openingDateOptions, @Param("matDate") Date matDate,
			@Param("matDate2") Date matDate2, @Param("matDateOptions") String matDateOptions, @Param("bid") Integer bid,
			@Param("credit") Integer credit, @Param("status") String status, @Param("ccySysSeq") Long ccySysSeq,
			@Param("branchSysSeq") Long branchSysSeq, @Param("cpSysSeq") Long cpSysSeq,
			@Param("ctrySysSeq") Long ctrySysSeq, @Param("prodSysSeq") Long prodSysSeq,
			@Param("gdsSysSeq") Long gdsSysSeq, @Param("beneSysSeq") Long beneSysSeq,
			@Param("allLesserDate") Date allLesserDate, @Param("allGreaterDate") Date allGreaterDate,
			@Param("usrSysSeq") Long usrSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.transactionamendment.TransactionAmendmentMsgTokenDto "
			+ "(trxA.sysSeq, appl.appName, bf.beneName, bb.siteCode, trxA.ccyRate, cpt.ctCode, trxA.contrRefNo, cp.cbname, dcr.ctryName, "
			+ "gds.gdsCode, trxA.totalGrosMrgn, trxA.matDate, trxA.totalNetMrgn, prod.productName, trxA.expDate, "
			+ "trxA.lastShipDate, sfd.ctryName, sf.ctryName, st.ctryName, sv.ctryName, trxA.tfsRefNo, trxA.maxTrxAmount, "
			+ "trxA.balAmount, trxA.status, trxA.balAmountCv, trxA.appValDate) "
			+ "FROM TransactionAmendmentModel trxA LEFT JOIN trxA.applicant appl LEFT JOIN trxA.beneficiary bf "
			+ "LEFT JOIN trxA.bookingBranch bb LEFT JOIN trxA.counterPartyType cpt LEFT JOIN trxA.counterParty cp LEFT JOIN trxA.dcr dcr "
			+ "LEFT JOIN trxA.goods gds LEFT JOIN trxA.product prod LEFT JOIN trxA.shipmentFinalDest sfd "
			+ "LEFT JOIN trxA.shipmentFrom sf LEFT JOIN trxA.shipmentTo st LEFT JOIN trxA.shipmentVia sv "
			+ "WHERE trxA.sysSeq = :transAmendId ")
	public TransactionAmendmentMsgTokenDto findTrxAmendFieldsForGenerateMsg(@Param("transAmendId") Long transAmendId);

	@Query(nativeQuery = true)
	List<LimitCheckDetailWindowDto> getLimitCheckDetail(@Param("dealSysSeq") long dealSysSeq,
			@Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query(nativeQuery = true)
	List<LimitCheckMasterWindowDto> getLimitCheckMaster(@Param("dealSysSeq") long dealSysSeq,
			@Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransValidationAndComputationDto "
			+ "(trx.sysSeq, trx.amount, trx.amountCv, trx.balAmount, trx.balAmountCv, trx.prodSysSeq, trx.cpSysSeq, "
			+ "trx.stDate, trx.expDate, trx.origStDate, trx.matDate, trx.versionNo, trx.status) "
			+ "FROM TransactionAmendmentModel trx WHERE trx.sysSeq = :transId ")
	public TransValidationAndComputationDto findByTransId(@Param("transId") Long transId);

	@Modifying
	@Query("UPDATE TransactionAmendmentModel trxAmd SET trxAmd.resrvLmtUpto =:reserveTimeStamp, trxAmd.isResrvLmt = :isReserved "
			+ "WHERE trxAmd.sysSeq = :transAmendId")
	public void updateReserveDateAndFlag(@Param("transAmendId") Long trxAmendSysSeq,
			@Param("reserveTimeStamp") Date reserveTimeStamp, @Param("isReserved") int isReserved);

	@Modifying
	@Query(nativeQuery = true)
	void moveInTransBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInTransGuarBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInTransCltrlBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInTransCommentBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInTransFileDocBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInTransLogBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransCbBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransCtryBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransDtlCbBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransDtlCbOptlBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransDtlCtryBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransDtlCtryOptlBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransPfBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransDtlPfBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransExpCbBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaTransExpCtryBackup(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Modifying
	@Query(nativeQuery=true)
	void moveInDaaTransExpPfBackup(@Param("trxAmdSysSeq")Long trxAmdSysSeq, @Param("trxSysSeq")Long trxSysSeq);		
	
	
	@Modifying
	@Query(nativeQuery=true)
	void mergeTransAmdWithTrans(@Param("trxAmdSysSeq")Long trxAmdSysSeq, @Param("trxSysSeq")Long trxSysSeq);	
	

	@Query(nativeQuery = true)
	List<AppResrvDtoInterface> getApplicableReservations(@Param("dealSysSeq") long dealSysSeq,
			@Param("leSysSeq") long leSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.ResrvSelectedDto " + "(DAAD.cbLimitDetailSysSeq, "
			+ "DAAD.reservationSysSeq, " + "AT.sysSeq, DAAD.sysSeq) " + "FROM DAATransAmendCustModel DAA  "
			+ "JOIN DAA.daaTransAmendCustDetailModel DAAD " + "JOIN DAA.dealActorModel AT "
			+ "WHERE DAA.dealSysSeq=:dealSysSeq")
	public List<ResrvSelectedDto> getExistingReservatoinsCB(@Param("dealSysSeq") Long dealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.ResrvSelectedDto " + "(DAAD.ctryLimitDetailSysSeq, "
			+ "DAAD.reservationSysSeq, " + "AT.sysSeq, DAAD.sysSeq) " + "FROM DAATransAmendCtryModel DAA  "
			+ "JOIN DAA.daaTransAmendCtryDetailModel DAAD " + "JOIN DAA.dealActorModel AT "
			+ "WHERE DAA.dealSysSeq=:dealSysSeq")
	public List<ResrvSelectedDto> getExistingReservatoinsCtry(@Param("dealSysSeq") Long dealSysSeq);

	@Modifying
	@Query("update DAATransAmendCustDetailModel DAAD set DAAD.reservationSysSeq =:reservationSysSeq where DAAD.sysSeq=:daadSysSeq ")
	int updateReservationsCB(@Param("daadSysSeq") Long daadSysSeq, @Param("reservationSysSeq") Long reservationSysSeq);

	@Modifying
	@Query("update DAATransAmendCtryDetailModel DAAD set DAAD.reservationSysSeq =:reservationSysSeq where DAAD.sysSeq=:daadSysSeq ")
	int updateReservationsCtry(@Param("daadSysSeq") Long daadSysSeq,
			@Param("reservationSysSeq") Long reservationSysSeq);

}
