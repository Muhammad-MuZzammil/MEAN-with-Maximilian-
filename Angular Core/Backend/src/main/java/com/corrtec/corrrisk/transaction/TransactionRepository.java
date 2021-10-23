
package com.corrtec.corrrisk.transaction;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.AppResrvDtoInterface;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.PaymentNotificationMsgDto;
import com.corrtec.corrrisk.common.ResrvSelectedDto;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.common.VoaNotificationMsgDto;
import com.corrtec.corrrisk.common.limitdrilldown.LimitDrillDownDto;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleMsgTknDto;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.springbatch.DealProcessDto;

/**
 * @author Asad Sheikh
 *
 */
@Repository
public interface TransactionRepository extends PagingAndSortingRepository<TransactionModel, Long> {

    ////////////////////////////////////////////////////////////////////
	/////////////////////START SLAC 01 WORK////////////////////////////////
	////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    public List<TransLACDto> getSLAC(@Param("custCode") long custCode, @Param("cpCode") long cpCode, @Param("pcpCode") Long pcpCode, @Param("dcrCode") long dcrCode, @Param("icrCode") Long icrCode, @Param("icr2Code") Long icr2Code, @Param("portfolioCode") Long portfolioCode, @Param("isShowOnlyAvailable") Long isShowOnlyAvailable, @Param("agreementSysSeq") long agreementSysSeq, @Param("uwSysSeq") String uwSysSeq, @Param("expectedMaturityDate") Date expectedMaturityDate,@Param("actorType") Integer actorType, @Param("isShowRelatedActors") Integer isShowRelatedActors, @Param("limitTypeList") String limitTypeList, @Param("amount") double amount  );
	//////////////////////END SLAC WORK/////////////////////////////////
	
    ////////////////////////////////////////////////////////////////////
	/////////////////////START SLAC 02 WORK////////////////////////////////
	////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    public List<TransLACDto> getSLAC2(@Param("custCode") long custCode, @Param("cpCode") long cpCode, @Param("pcpCode") Long pcpCode, @Param("dcrCode") long dcrCode, @Param("icrCode") Long icrCode, @Param("icr2Code") Long icr2Code, @Param("portfolioCode") Long portfolioCode, @Param("isShowOnlyAvailable") Long isShowOnlyAvailable, @Param("agreementSysSeq") long agreementSysSeq, @Param("uwSysSeq") String uwSysSeq, @Param("expectedMaturityDate") Date expectedMaturityDate,@Param("actorType") Integer actorType, @Param("isShowRelatedActors") Integer isShowRelatedActors, @Param("limitTypeList") String limitTypeList, @Param("amount") double amount  );
	//////////////////////END SLAC WORK/////////////////////////////////

	
    ////////////////////////////////////////////////////////////////////
	/////////////////////START TRANS VALIDATION LOOKUP WORK////////////////////////////////
	////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    public List<TransactionLookupValChecksDto> lookupvalidationchecks(@Param("leSysSeq") long leSysSeq, @Param("policyCode") long policyCode);
	//////////////////////END SLAC WORK/////////////////////////////////
	
	
    ////////////////////////////////////////////////////////////////////
	/////////////////////START TRANS VALIDATION LOOKUP WORK////////////////////////////////
	////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    public List<TransactionBidLookupValChecksDto> bidlookupvalidationchecks(@Param("leSysSeq") long leSysSeq, @Param("policyCode") long policyCode);
	//////////////////////END SLAC WORK/////////////////////////////////
	
	
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DealAllCommentRestrictionDto> getSLACDealLimitCommentRestriction1(@Param("custCode") long custCode, @Param("cpCode") long cpCode, @Param("pcpCode") Long pcpCode, @Param("dcrCode") long dcrCode, @Param("actorType") Integer actorType, @Param("isShowRelatedActors") Integer isShowRelatedActors  );

	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DealAllCommentRestrictionDto> getSLACDealLimitCommentRestriction2(@Param("dcrCode") long dcrCode, @Param("icrCode") Long icrCode, @Param("icr2Code") Long icr2Code,  @Param("actorType") Integer actorType, @Param("isShowRelatedActors") Integer isShowRelatedActors  );

	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<TransLACDto> getTransLAC(@Param("firstName") long firstName);

	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	DetailScreenCountsDto getDetailScreenCountsTrx(@Param("dealSysSeq") long dealSysSeq);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getTrxDrillDownForCB(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getTrxDrillDownMitigatedForCB(@Param("limit_sys_seq") long limit_sys_seq);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getTrxDrillDownForCtry(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getTrxDrillDownMitigatedForCtry(@Param("limit_sys_seq") long limit_sys_seq);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getTrxDrillDownForPortfolio(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getTrxDrillDownMitigatedForPortfolio(@Param("limit_sys_seq") long limit_sys_seq);
	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(@Param("firstName") long firstName, @Param("leSysSeq") long leSysSeq);

	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DealLimitGlobalPositionDto> getLimitGlobalPosition(@Param("firstName") long firstName);

	/////////////////////////////////////////////////////////////////////////

	@Query(nativeQuery = true)
	List<LimitCheckDetailWindowDto> getLimitCheckDetail(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query(nativeQuery = true)
	List<LimitCheckMasterWindowDto> getLimitCheckMaster(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);
																																			
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv,trx.amount, trx.amountCv, trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
			+ "trx.isBidDeal, CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
			+"LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "WHERE trx.secStatus IN :statusList " // OR ea.excessFor =:excessFor
			+ "ORDER BY cp.cbname, trx.contrRefNo")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Page<TransactionGridDto> fetchTransactionGridByFolderID(@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv, trx.amount, trx.amountCv, trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
			+ "trx.isBidDeal, CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
			+"LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+"JOIN DlDistRequestModel dlDistReq ON trx.sysSeq = dlDistReq.trxSysSeq "
			//+ "WHERE trx.status IN :statusList " 
			+ "ORDER BY cp.cbname, trx.contrRefNo")
	//This will return pending Dist Request Queue Grid Data
	public Page<TransactionGridDto> fetchTransactionGridForPendingDistReq(@Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv, trx.amount, trx.amountCv,trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
			+ "trx.isBidDeal,CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
			+"LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "WHERE trx.secStatus IN :statusList AND trx.isBidDeal = 1  " // OR ea.excessFor =:excessFor
			+ "ORDER BY cp.cbname, trx.contrRefNo")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Page<TransactionGridDto> fetchTransactionGridByFolderIDForBid(@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv, trx.amount, trx.amountCv,trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
			+ "trx.isBidDeal,CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END , "
			+ "CASE WHEN (dist.status NOT IN :allowedDists OR dist.status IS NULL)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "LEFT JOIN DistributionModel dist ON dist.trxSysSeq = trx.sysSeq "
			+ "WHERE trx.secStatus IN :statusList AND trx.isBidDeal = 1  " // OR ea.excessFor =:excessFor
			+ "ORDER BY cp.cbname, trx.contrRefNo")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Page<TransactionGridDto> fetchTransactionGridByFolderIDForLinkedToBid(@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq,
			List<Integer> allowedDists ,Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv,trx.amount, trx.amountCv, trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
			+ "trx.isBidDeal, CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30) THEN 1 ELSE 0 END ) "
			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy "
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst JOIN ExcessApprovalRequestModel ea ON trx.sysSeq = ea.trxSysSeq "
			+ "LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "WHERE ea.status IN :statusList AND ea.excessFor =:excessFor " + "ORDER BY cp.cbname, trx.contrRefNo")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Page<TransactionGridDto> fetchTransactionGridByExcessFor(@Param("statusList") List<Integer> statusList, @Param("usrSysSeq") Long usrSysSeq,
			@Param("excessFor") int excessFor, Pageable pageable);

	/*
	 * TODO: Not needed anymore. To be removed later public Page<TransactionGridDto>
	 * findByStatus(Long status ,Pageable pageable);
	 */

	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransValidationAndComputationDto "
			+ "(trx.sysSeq, trx.amount, trx.amountCv, trx.balAmount, trx.balAmountCv, trx.prodSysSeq, trx.cpSysSeq, "
			+ "trx.stDate, trx.expDate, trx.origStDate, trx.matDate, trx.versionNo, trx.status) "
			+ "FROM TransactionModel trx WHERE trx.sysSeq = :transId ")
	public TransValidationAndComputationDto findByTransId(@Param("transId") Long transId);
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionMsgTokenDto "
			+ "(trx.sysSeq, appl.appName, bf.beneName, bb.siteCode, trx.ccyRate, cpt.ctCode, trx.contrRefNo, cp.cbname, dcr.ctryName, "
			+ "gds.gdsCode, trx.totalGrosMrgn, trx.matDate, trx.totalNetMrgn, prod.productName, trx.expDate, "
			+ "trx.lastShipDate, sfd.ctryName, sf.ctryName, st.ctryName, sv.ctryName, trx.tfsRefNo, trx.maxTrxAmount, "
			+ "trx.balAmount, trx.status, trx.balAmountCv, trx.appValDate) "
			+ "FROM TransactionModel trx LEFT JOIN trx.applicant appl LEFT JOIN trx.beneficiary bf "
			+ "LEFT JOIN trx.bookingBranch bb LEFT JOIN trx.counterPartyType cpt LEFT JOIN trx.counterParty cp LEFT JOIN trx.dcr dcr "
			+ "LEFT JOIN trx.goods gds LEFT JOIN trx.product prod LEFT JOIN trx.shipmentFinalDest sfd "
			+ "LEFT JOIN trx.shipmentFrom sf LEFT JOIN trx.shipmentTo st LEFT JOIN trx.shipmentVia sv "
			+ "WHERE trx.sysSeq = :transId ")
	public TransactionMsgTokenDto findTrxFieldsForGenerateMsg(@Param("transId") Long transId);
	/**
	 * This method manually updates the version no of the parent Transaction (for
	 * concurrency control). It method should be invoked if any child record
	 * (Guarantor, Collateral, Income, Maturity Schedule, Document / File) has been
	 * added / updated / deleted for a transaction.
	 * 
	 * @param transId       Parent transaction's system sequence.
	 * @param prevVersionNo Previous / Current version being returned from
	 *                      {@link #fetchPrntDealVersionForConcurrencyCheck(Long)
	 *                      fetchPrntDealVersionForConcurrencyCheck} method.
	 * @return Number of rows affected by this update query.
	 */
	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.versionNo =:currVersionNo + 1 "
			+ "WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo")
	public int updatePrntDealVersionForChildUpates(@Param("transId") Long prntDealSysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.cumCollateralAmt =:cumCollateralAmt "
			+ ", trx.cumCollateralAmtCv =:cumCollateralAmtCv WHERE trx.sysSeq = :transId")
	public int updatePrntCumColAmnt(@Param("transId") Long prntDealSysSeq,
			@Param("cumCollateralAmt") BigDecimal cumCollateralAmt,
			@Param("cumCollateralAmtCv") BigDecimal cumCollateralAmtCv);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.cumGuarantorAmt =:cumGuarantorAmt "
			+ ", trx.cumGuarantorAmtCv =:cumGuarantorAmtCv WHERE trx.sysSeq = :transId")
	public int updatePrntCumGuarAmnt(@Param("transId") Long prntDealSysSeq,
			@Param("cumGuarantorAmt") BigDecimal cumGuarantorAmt,
			@Param("cumGuarantorAmtCv") BigDecimal cumGuarantorAmtCv);
	
	/**
	 * This query is for updating validity of approval date
	 * 
	 * @param prntDealSysSeq
	 * @param appValDate
	 * @return
	 */
	
	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.appValDate =:apprDate "
			+ "WHERE trx.sysSeq = :transId")
	public int updateValidityOfApprovalDate(@Param("transId") Long prntDealSysSeq,
			@Param("apprDate") Date appValDate);

	
	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.valueDate =:valueDate "
			+ "WHERE trx.sysSeq = :transId")
	public int updateValueDate(@Param("transId") Long dealSysSeq,
			@Param("valueDate") Date valueDate);
	/**
	 * This method returns a specific purpose Dto containing the current /
	 * repository version number of a transaction.
	 * 
	 * @param transId System sequence of the parent deal.
	 * @return A Dto containing parent deal's system sequence and repository version
	 *         number (i.e. the current DB version number)
	 * @see com.corrtec.corrrisk.common.VersionCheckingDto
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trx.sysSeq, trx.versionNo) "
			+ "FROM TransactionModel trx WHERE trx.sysSeq = :transId")
	public VersionCheckingDto fetchPrntDealVersionForConcurrencyCheck(@Param("transId") Long prntDealSysSeq);

	/**
	 * This method fills the Dto for transaction lookup.
	 * 
	 * @param leSysSeq
	 * @param pageable
	 * @return
	 * @see com.corrtec.corrrisk.transaction.TransactionLookupDto
	 * @see com.corrtec.corrrisk.transaction.TransactionService
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionLookupDto "
			+ "(trx.sysSeq, trx.contrRefNo, trx.tfsRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.dcrSysSeq, dcr.ctryCode, "
			+ "trx.amount, secSt.statusDescr, trx.isReservationReq, trx.leSysSeq, ccy.ccyCode, trx.status, trx.isBidDeal, trx.bidInprocessAmount, trx.secStatus) "
			+ "FROM TransactionModel trx JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.statusModel st JOIN trx.secondaryStatusModel secSt  JOIN trx.currency ccy "
			+ "WHERE trx.leSysSeq = :leSysSeq AND trx.secStatus IN :statusList ")

	// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
	public Page<TransactionLookupDto> fetchTransactionLookupByDeal(@Param("leSysSeq") Long leSysSeq,@Param("statusList") List<Long> statusList, Pageable pageable);

	/**
	 * This method fills the Dto for Distribution basic info.
	 * 
	 * @param transId
	 * @return
	 * @see com.corrtec.corrrisk.transaction.TransactionDistributionDto
	 * @see com.corrtec.corrrisk.transaction.TransactionService
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionDistributionDto "
			+ "(trx.sysSeq, trx.contrRefNo, trx.tfsRefNo, secSt.statusDescr, trx.cpSysSeq, cp.cbname, "
			+ "trx.stDate, trx.matDate, trx.prodSysSeq, product.productName, trx.gdsSysSeq, goods.gdsName, "
			+ "trx.balAmount, trx.balAmountCv, trx.isFunded, trx.maxTrxAmount, trx.maxTrxAmountCv, "
			+ "trx.origStDate, trx.valueDate, ccy.ccyCode, ccy.avgRate, trx.branchSysSeq, "
			+ "trx.ccySysSeq, bkr.sysSeq, trx.status, trx.isBidDeal, trx.bidInprocessAmount, trx.bidInprocessAmountCv,trx.balAmount,trx.balAmountCv, trx.anulizeFeeBpa, trx.anulizeFee, trx.anulizeFeeCntrval, trx.incdntDlIndctr, trx.secStatus, trx.trxType  ) "
			+ "FROM TransactionModel trx JOIN trx.counterParty cp JOIN trx.product product "
			+ "JOIN trx.statusModel st JOIN trx.secondaryStatusModel secSt JOIN trx.currency ccy LEFT JOIN trx.goods goods JOIN trx.bookingBranch bkr "
			+ "WHERE trx.sysSeq = :transId ")
	public TransactionDistributionDto fetchTransactionDistributionDto(@Param("transId") Long transId);

//	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAADealInfoDto "
//			+ "()"
//			+ "FROM TransactionModel trx"
//			+ "WHERE trx.sysSeq = :transId ")
//	public DAADealInfoDto fetchDAADealInfoDto(@Param("transId") Long transId);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.status =:status WHERE trx.sysSeq = :transId")
	public int updateStatus(@Param("transId") Long prntDealSysSeq, @Param("status") int status);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.secStatus =:status WHERE trx.sysSeq = :transId")
	public int updateSecStatus(@Param("transId") Long prntDealSysSeq, @Param("status") long status);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.lstActnStatus =:status WHERE trx.sysSeq = :transId")
	public int updateLstActnStatus(@Param("transId") Long prntDealSysSeq, @Param("status") long status);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.status =:status,trx.secStatus =:secStatus,trx.lstActnStatus =:lstActnStatus "
			+ "WHERE trx.sysSeq = :transId")
	public int updateAllStatuses(@Param("transId") Long prntDealSysSeq, @Param("status") int status,
			@Param("secStatus") long secStatus, @Param("lstActnStatus") long lstActnStatus);
	
	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.resrvLmtUpto =:reserveTimeStamp "
			+ "WHERE trx.sysSeq = :transId")
	public void updateReserveDate(@Param("transId") Long prntDealSysSeq, @Param("reserveTimeStamp") Date reserveTimeStamp);
	
	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.resrvLmtUpto =:reserveTimeStamp, trx.isResrvLmt = :isReserved "
			+ "WHERE trx.sysSeq = :transId")
	public void updateReserveDateAndFlag(@Param("transId") Long prntDealSysSeq, @Param("reserveTimeStamp") Date reserveTimeStamp,@Param("isReserved")int isReserved);
	

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.isApprStp = 1, trx.appValDate = trx.matDate WHERE trx.sysSeq = :transId")
	public int updateAutoAppFlagAndValidityDate(@Param("transId") Long dealSysSeq);
	
	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.isResrvLmt = :value WHERE trx.sysSeq = :transId")
	public int updateIsReserveLimit(@Param("transId") Long dealSysSeq,int value);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionStatusListDto (mnu.stsList) "
			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
	public TransactionStatusListDto getStatusListByMenuSysSeq(@Param("menuSysSeq") Integer menuSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trx.sysSeq, trx.lstActnStatus) "
			+ "FROM TransactionModel trx WHERE trx.sysSeq = :transId")
	public VersionCheckingDto fetchPrntDealLstActnStatus(@Param("transId") Long prntDealSysSeq);

//	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
//			+ "(cast(:paymentSysSeq as long)) as paymentSysSeq, trx.sysSeq as trxSysSeq,cast(null as long)  as partBoughtSysSeq ,cast(null as long) as collSysSeq, cast(null as long) as guarSysSeq,cast(null as long) as distSysSeq, trx.sysSeq as dealSysSeq,"
//			+ " trx.contrRefNo as dealContractRefNo, 1L as dealTypeSysSeq,"
//			+"(trx.balAmount - trx.cumCollateralAmt - trx.cumGuarantorAmt) as beforePaymentExpAmt , (trx.balAmountCv - trx.cumCollateralAmtCv - trx.cumGuarantorAmtCv) as beforePaymentExpAmtCV, "
//			+"((trx.balAmount - trx.cumCollateralAmt - trx.cumGuarantorAmt ) * cast(:percentage as double)) as reduceByAmt, ((trx.balAmountCv - trx.cumCollateralAmtCv - trx.cumGuarantorAmtCv) * cast(:percentage as double)) as reduceByAmtCV, "
//			+"((trx.balAmount - trx.cumCollateralAmt - trx.cumGuarantorAmt ) * (1.0 -cast(:percentage as double))) as afterPaymentExpAmt, ((trx.balAmountCv - trx.cumCollateralAmtCv - trx.cumGuarantorAmtCv) * (1.0 -cast(:percentage as double))) as afterPaymentExpAmt,"
//			+ "trx.sysSeq as parentDealSysSeq, pm.dealBalanceAmt as dealBalanceAmt,pm.dealBalanceAmtCV as dealBalanceAmtCV,"
//			+ "pm.paymentAmt as paymentAmt,pm.paymentAmtCV as paymentAmtCV,(pm.dealBalanceAmt - pm.paymentAmt) as afterDealBalanceAmt,"
//			+ "(pm.dealBalanceAmtCV - pm.paymentAmtCV) as afterDealBalanceAmtCV"
//			+ "FROM TransactionModel trx INNER JOIN PaymentModel pm  "
//			+ "WHERE trx.sysSeq = :prntTransactionSysSeq And pm.sysSeq = :paymentSysSeq")
	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto (cast(:paymentSysSeq as long), "
			+ "trx.sysSeq, cast(null as long), cast(null as long), cast(null as long), "
			+ "cast(null as long), trx.sysSeq, trx.contrRefNo, 1L, "
			+ "(trx.balAmount - CASE WHEN (trx.cumCollateralAmt is Null) THEN 0.0 ELSE trx.cumCollateralAmt END - CASE WHEN (trx.cumGuarantorAmt is NULL) THEN 0.0 ELSE trx.cumGuarantorAmt END - CASE WHEN (trx.appDistEffect IS NULL ) THEN 0.0 ELSE trx.appDistEffect  END ), "
			+ "(trx.balAmountCv - CASE WHEN (trx.cumCollateralAmtCv is Null) THEN 0.0 ELSE trx.cumCollateralAmtCv END - CASE WHEN (trx.cumGuarantorAmtCv is NULL) THEN 0.0 ELSE trx.cumGuarantorAmtCv END - CASE WHEN (trx.appDistEffectCv IS NULL ) THEN 0.0 ELSE trx.appDistEffectCv  END ), "
			+ "((trx.balAmount - CASE WHEN (trx.cumCollateralAmt is Null) THEN 0.0 ELSE trx.cumCollateralAmt END - CASE WHEN (trx.cumGuarantorAmt is NULL) THEN 0.0 ELSE trx.cumGuarantorAmt END - CASE WHEN (trx.appDistEffect IS NULL ) THEN 0.0 ELSE trx.appDistEffect  END  ) * ( pm.paymentAmt / trx.balAmount) * cast(:percentage as double)), "
			+ " ((trx.balAmountCv - CASE WHEN (trx.cumCollateralAmtCv is Null) THEN 0.0 ELSE trx.cumCollateralAmtCv END - CASE WHEN (trx.cumGuarantorAmtCv is NULL) THEN 0.0 ELSE trx.cumGuarantorAmtCv END - CASE WHEN (trx.appDistEffectCv IS NULL ) THEN 0.0 ELSE trx.appDistEffectCv  END ) * ( pm.paymentAmt / trx.balAmount)* cast(:percentage as double)), "
			+ "((trx.balAmount - CASE WHEN (trx.cumCollateralAmt is Null) THEN 0.0 ELSE trx.cumCollateralAmt END - CASE WHEN (trx.cumGuarantorAmt is NULL) THEN 0.0 ELSE trx.cumGuarantorAmt END - CASE WHEN (trx.appDistEffect IS NULL ) THEN 0.0 ELSE trx.appDistEffect  END ) * (1.0 - ( pm.paymentAmt / trx.balAmount) * cast(:percentage as double))), "
			+ "((trx.balAmountCv - CASE WHEN (trx.cumCollateralAmtCv is Null) THEN 0.0 ELSE trx.cumCollateralAmtCv END - CASE WHEN (trx.cumGuarantorAmtCv is NULL) THEN 0.0 ELSE trx.cumGuarantorAmtCv END - CASE WHEN (trx.appDistEffectCv IS NULL ) THEN 0.0 ELSE trx.appDistEffectCv  END ) * (1.0 - ( pm.paymentAmt / trx.balAmount) * cast(:percentage as double))), "
			+ "trx.sysSeq, trx.balAmount, trx.balAmountCv, pm.paymentAmt, pm.paymentAmtCV, "
			+ "(trx.balAmount - pm.paymentAmt), (trx.balAmountCv - pm.paymentAmtCV),trx.ccySysSeq, "
			+ "cm.ccyCode,  trx.ccyRate) "
			+ "FROM TransactionModel trx JOIN PaymentModel pm ON trx.sysSeq = pm.trxSysSeq "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE trx.sysSeq = :prntTransactionSysSeq AND pm.sysSeq = :paymentSysSeq")
	List<PaymentEffectDto> getPaymentEffectDtoFromtrans(@Param("paymentSysSeq") Long paymentSysSeq,
			@Param("prntTransactionSysSeq") Long prntTransactionSysSeq, double percentage);

	@Modifying
	@Query("UPDATE TransactionModel trx "
			+ "SET trx.balAmount = trx.balAmount *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.balAmountCv = trx.balAmountCv *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.cumCollateralAmt = trx.cumCollateralAmt *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.cumCollateralAmtCv = trx.cumCollateralAmtCv * (1 - cast(:paymentPercentage as double)), "
			+ "trx.cumGuarantorAmt = trx.cumGuarantorAmt *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.cumGuarantorAmtCv = trx.cumGuarantorAmtCv *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.appDistEffect = trx.appDistEffect *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.appDistEffectCv = trx.appDistEffectCv *  (1 - cast(:paymentPercentage as double)), "
			+ "trx.versionNo =:currVersionNo + 1 WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo ")
	public int updateDealBalanceAndEffectsFromPayment(@Param("transId") Long SysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo, @Param("paymentPercentage") double paymentPercentage);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.appDistEffect = (CASE WHEN trx.appDistEffect IS NOT NULL THEN trx.appDistEffect ELSE 0.00  END) + :distBalAmt, "
			+ "trx.appDistEffectCv = (CASE WHEN trx.appDistEffectCv IS NOT NULL THEN trx.appDistEffectCv ELSE 0.00  END) + :distBalAmtCv " + "WHERE trx.sysSeq = :transId ")
	public int blockAppDistEffect(@Param("transId") Long prntDealSysSeq, @Param("distBalAmt") BigDecimal distBalAmt,
			@Param("distBalAmtCv") BigDecimal distBalAmtCv);

	@Modifying
	@Query("UPDATE TransactionModel trx SET trx.appDistEffect = (CASE WHEN trx.appDistEffect IS NOT NULL THEN  trx.appDistEffect ELSE 0.00  END) - :distBalAmt, "
			+ "trx.appDistEffectCv = (CASE WHEN trx.appDistEffectCv IS NOT NULL THEN trx.appDistEffectCv ELSE 0.00  END) - :distBalAmtCv " + "WHERE trx.sysSeq = :transId ")
	public int unBlockAppDistEffect(@Param("transId") Long trxSysSeq, @Param("distBalAmt") BigDecimal distBalAmt,
			@Param("distBalAmtCv") BigDecimal distBalAmtCv);

	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionBidLookupDto "
			+ "(trx.sysSeq, trx.bidDetchAmount, trx.bidDetchAmountCv, trx.bidInprocessAmount, trx.bidInprocessAmountCv, trx.maxTrxAmount, trx.maxTrxAmountCv ) "
			+ "FROM TransactionModel trx WHERE trx.sysSeq =:sysSeq")
	public TransactionBidLookupDto getBidSummary(@Param("sysSeq") Long bidTrxSysSeq);
	
//	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionBidLookupDto "
//			+ "(trx.sysSeq, trx.bidDetchAmount, trx.bidDetchAmountCv, trx.bidInprocessAmount, trx.bidInprocessAmountCv, trx.maxTrxAmount, trx.maxTrxAmountCv, "
//			+ "trx.postedPaymentAmt, trx.postedPaymentAmtCv, trx.balAmount, trx.balAmountCv ) "
//			+ "FROM TransactionModel trx WHERE trx.sysSeq =:sysSeq")
//	public TransactionBidLookupDto getBidSummaryDetail(@Param("sysSeq") Long bidTrxSysSeq);

//	@Modifying
//	@Query("UPDATE TransactionModel trx SET trx.bidDetchAmount =:bidDetchAmount, trx.bidDetchAmountCv =:bidDetchAmountCv, trx.bidInprocessAmount =:bidInprocessAmount, trx.bidInprocessAmountCv	=:bidInprocessAmountCv "
//			+ "WHERE trx.sysSeq = :bidTrxSysSeq")
//	public int updateBidTrxData(@Param("bidTrxSysSeq") Long bidTrxSysSeq, 
//			@Param("bidDetchAmount") BigDecimal bidDetchAmount, 
//			@Param("bidDetchAmountCv") BigDecimal bidDetchAmountCv, 
//			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount, 
//			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);

	@Modifying
	@Query("UPDATE TransactionModel trx SET "
			+ " trx.bidInprocessAmount = (CASE WHEN trx.bidInprocessAmount IS NOT NULL THEN trx.bidInprocessAmount ELSE 0 END)  + :bidInprocessAmount,"
			+ " trx.bidInprocessAmountCv = (CASE WHEN trx.bidInprocessAmountCv IS NOT NULL THEN trx.bidInprocessAmountCv ELSE 0 END) + :bidInprocessAmountCv "
			+ "WHERE trx.sysSeq = :bidTrxSysSeq")
	public int addBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);

	
	@Modifying
	@Query("UPDATE TransactionModel trx SET "
			+ "trx.bidInprocessAmount = :bidInprocessAmount, "
			+ "trx.bidInprocessAmountCv = :bidInprocessAmountCv "
			+ "WHERE trx.sysSeq = :bidTrxSysSeq AND trx.versionNo = :pviVersionNo ")
	public int updateBidInProcessAmount(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv, 
			@Param("pviVersionNo")int pviVersionNo);
	
	@Modifying
	@Query("UPDATE TransactionModel trx SET "  
			//Commented by shahid ali -- 
//			+ " trx.bidDetchAmount = (CASE WHEN trx.bidDetchAmount IS NOT NULL THEN trx.bidDetchAmount ELSE 0 END) + :bidInprocessAmount,"
//			+ " trx.bidDetchAmountCv = (CASE WHEN trx.bidDetchAmountCv IS NOT NULL THEN trx.bidDetchAmountCv ELSE 0 END) + :bidInprocessAmountCv," 
			+ " trx.bidInprocessAmount = (CASE WHEN trx.bidInprocessAmount IS NOT NULL THEN trx.bidInprocessAmount ELSE 0 END) - :bidInprocessAmount,"
			+ " trx.bidInprocessAmountCv = (CASE WHEN trx.bidInprocessAmountCv IS NOT NULL THEN trx.bidInprocessAmountCv ELSE 0 END) - :bidInprocessAmountCv, "
			+ " trx.isDetached = 1 "
			+ "WHERE trx.sysSeq = :bidTrxSysSeq")
	public int addBidDetach(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
	
	
	@Modifying
	@Query("UPDATE TransactionModel trx SET "  
			+ " trx.isDetached = 1 "
			+ "WHERE trx.sysSeq = :creditTrxSysSeq")
	public int setCreditDetached(@Param("creditTrxSysSeq") Long creditTrxSysSeq);
	

	@Modifying
	@Query("UPDATE TransactionModel trx SET "
			+ " trx.bidInprocessAmount = (CASE WHEN trx.bidInprocessAmount IS NOT NULL THEN trx.bidInprocessAmount ELSE 0 END) - :bidInprocessAmount,"
			+ " trx.bidInprocessAmountCv = (CASE WHEN trx.bidInprocessAmountCv  IS NOT NULL THEN trx.bidInprocessAmountCv  ELSE 0 END) - :bidInprocessAmountCv "
			+ "WHERE trx.sysSeq = :bidTrxSysSeq")
	public int removeBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);


	@Query("SELECT CASE  WHEN count(dist)> 0 THEN true ELSE false END FROM DistributionModel dist WHERE dist.trxSysSeq = :sysSeq")
	public boolean isDistExists(@Param("sysSeq") Long sysSeq);
	
	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxSysSeq = :sysSeq")
	public boolean isLockExists(@Param("sysSeq") Long sysSeq);
	
	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxSysSeq = :sysSeq")
	public boolean isDlDistReqExists(@Param("sysSeq") Long sysSeq);
	
	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxSysSeq = :sysSeq And dlDistModel.rqstType =  1 and ( CASE WHEN dlDistModel.isCmptd IS NULL Then 0 Else dlDistModel.isCmptd End) = 0 ")
	public boolean isRequiredDlDistReqInCompltExists(@Param("sysSeq") Long sysSeq);


	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (trx.sysSeq, trx.counterParty.cbcode, "
			+ "trx.trxType, trx.maxTrxAmount, trx.bookingBranch.siteCode, trx.contrRefNo, trx.counterParty.cbname, "
			+ "trx.dcr.ctryCode, trx.icr.ctryCode, trx.matDate, trx.secStatus, trx.currency.ccyCode, trx.secondaryStatusModel.statusDescr, "
			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
			+ "CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END"
			+ ") "
			+ "FROM TransactionModel trx LEFT JOIN trx.icr LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq " 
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
			+ "(:allLesserDate) END)) "
			+ "AND (trx.origStDate BETWEEN (CASE WHEN :originalOpeningDate IS NOT NULL "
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
	List<GlobalSearchGridDto> getGLobalSearchGridTransaction(
		     @Param("contrRefNo") String contrRefNo,
			 @Param("contrRefNoOptions") String contrRefNoOptions,
			 @Param("tfsRefNo") String tfsRefNo,
			 @Param("tfsRefNoOptions") String tfsRefNoOptions,
			 @Param("othRefNo") String othRefNo,
			 @Param("othRefNoOptions") String othRefNoOptions,
			 @Param("dealAmount") BigDecimal dealAmount,
			 @Param("dealAmount2") BigDecimal dealAmount2,
			 @Param("dealAmountOptions") String dealAmountOptions,
			 @Param("dcr") Boolean dcr,
			 @Param("dcrV") Integer dcrV,
			 @Param("icr") Boolean icr,
			 @Param("icrV") Integer icrV,
			 @Param("originalOpeningDate") Date originalOpeningDate,
			 @Param("originalOpeningDate2") Date originalOpeningDate2,
			 @Param("originalOpeningDateOptions") String originalOpeningDateOptions,
			 @Param("openingDate") Date openingDate,
			 @Param("openingDate2") Date openingDate2,
			 @Param("openingDateOptions") String openingDateOptions,
			 @Param("matDate") Date matDate,
			 @Param("matDate2") Date matDate2,
			 @Param("matDateOptions") String matDateOptions,
			 @Param("bid") Integer bid,
			 @Param("credit") Integer credit,
			 @Param("status") String status,
			 @Param("ccySysSeq") Long ccySysSeq,
			 @Param("branchSysSeq") Long branchSysSeq,
			 @Param("cpSysSeq") Long cpSysSeq,
			 @Param("ctrySysSeq") Long ctrySysSeq,
			 @Param("prodSysSeq") Long prodSysSeq,
			 @Param("gdsSysSeq") Long gdsSysSeq,
			 @Param("beneSysSeq") Long beneSysSeq,
			 @Param("allLesserDate") Date allLesserDate,
			 @Param("allGreaterDate") Date allGreaterDate,
			 @Param("usrSysSeq") Long usrSysSeq
			);
//	@Query("SELECT trx.balAmountCv FROM TransactionModel trx "
//			+ "WHERE trx.sysSeq = :trxSysSeq")
//	@Query("SELECT com.corrtec.corrrisk.common.TransAmountDto FROM TransactionModel trx "
//			+ "WHERE trx.sysSeq = :trxSysSeq")
//	TransAmountDto getTransAmountDtoFromTransaction(Long trxSysSeq);		
//	BigDecimal getTrxBalAmount(Long trxSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionDetailDto "
			+ "(trx.sysSeq, "
			+ "trx.balAmount, trx.balAmountCv, "
			+ "trx.versionNo, "
			+ "trx.leSysSeq ) "
			+ "FROM TransactionModel trx  "
			+ "WHERE trx.sysSeq = :transId ")
	public TransactionDetailDto getTransAmountFromTransaction(@Param("transId") Long transId);

	@Query("SELECT trx "
			+ "FROM TransactionModel trx "
			+ "WHERE trx.sysSeq = :transId ")
	public Optional<TransactionModel> getTransactionDetail(@Param("transId") Long transId);
	
//	com.corrtec.corrrisk.daa.common
	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAADealInfoDto ( "
			+ "trx.trxType, "
			+ "trx.sysSeq, "
			+ "trx.leSysSeq, "
			+ "trx.balAmount, "
			+ "trx.balAmountCv, "
			+ "trx.maxTrxAmount, "
			+ "trx.maxTrxAmountCv, "
			+ "trx.cumGuarantorAmt, "
			+ "trx.cumGuarantorAmtCv, "
			+ "trx.cumCollateralAmt, "
			+ "trx.cumCollateralAmtCv, "
			+ "trx.postedPaymentAmt, "
			+ "trx.postedPaymentAmtCv,"
			+ " trx.bidDetchAmount, "
			+ "trx.bidDetchAmountCv ) "
			+ "FROM TransactionModel trx "
			+ "WHERE trx.sysSeq = :transId ")
	public DAADealInfoDto getDaaDealInfoDtoFromTransaction(@Param("transId") Long transId);
	
	@Modifying
	@Query("UPDATE TransactionModel trx "
			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV ,"
//			+ "trx.cumCollateralAmt = trx.cumCollateralAmt - :reduceByAmount , "
//			+ "trx.cumCollateralAmtCv = trx.cumCollateralAmtCv - :reduceByAmountCV , "
//			+ "trx.cumGuarantorAmt = trx.cumGuarantorAmt - :reduceByAmount , "
//			+ "trx.cumGuarantorAmtCv = trx.cumGuarantorAmtCv - :reduceByAmountCV , "
			+ "trx.postedPaymentAmt = trx.postedPaymentAmt + :reduceByAmount , "
			+ "trx.postedPaymentAmtCv = trx.postedPaymentAmtCv + :reduceByAmountCV , "
			+ "trx.versionNo =:currVersionNo + 1 WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo ")
	public int updateDealBalanceAndEffectsFromPayment(@Param("transId") Long SysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo,@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
	
	@Modifying
	@Query("UPDATE TransactionModel trx "
			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV , "
			+ "trx.bidDetchAmount = trx.bidDetchAmount + :reduceByAmount , "
			+ "trx.bidDetchAmountCv = trx.bidDetchAmountCv + :reduceByAmountCV , "
			+ "trx.bidInprocessAmount = (CASE WHEN trx.bidInprocessAmount IS NOT NULL THEN trx.bidInprocessAmount ELSE 0 END) - :reduceByAmount,"
			+ "trx.bidInprocessAmountCv = (CASE WHEN trx.bidInprocessAmountCv IS NOT NULL THEN trx.bidInprocessAmountCv ELSE 0 END) - :reduceByAmountCV, "
			+ "trx.versionNo =:currVersionNo + 1 WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo ")
	public int updateBidDealBalanceAndDetachAmount(@Param("transId") Long SysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo,@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
	
	@Modifying
	@Query("UPDATE TransactionModel trx "
//			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
//			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV ,"
//			+ "trx.cumCollateralAmt = trx.cumCollateralAmt - :reduceByAmount , "
//			+ "trx.cumCollateralAmtCv = trx.cumCollateralAmtCv - :reduceByAmountCV , "
			+ "SET trx.cumGuarantorAmt = trx.cumGuarantorAmt - :reduceByAmount , "
			+ "trx.cumGuarantorAmtCv = trx.cumGuarantorAmtCv - :reduceByAmountCV "
//			+ "trx.appDistEffect = trx.appDistEffect - :reduceByAmount , "
//			+ "trx.appDistEffectCv = trx.appDistEffectCv - :reduceByAmountCV , "
			//+ "trx.versionNo =:currVersionNo + 1 " 
			+ "WHERE trx.sysSeq = :transId " )
			//AND trx.versionNo = :currVersionNo ")
	public int updateDealGuarBalanceAndEffectsFromPayment(@Param("transId") Long SysSeq,
			//@Param("currVersionNo") int prntDealCurVersionNo,
			@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
	
	@Modifying
	@Query("UPDATE TransactionModel trx "
//			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
//			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV ,"
			+ "SET trx.cumCollateralAmt = trx.cumCollateralAmt - :reduceByAmount , "
			+ "trx.cumCollateralAmtCv = trx.cumCollateralAmtCv - :reduceByAmountCV "
//			+ "SET trx.cumGuarantorAmt = trx.cumGuarantorAmt - :reduceByAmount , "
//			+ "trx.cumGuarantorAmtCv = trx.cumGuarantorAmtCv - :reduceByAmountCV "
//			+ "trx.appDistEffect = trx.appDistEffect - :reduceByAmount , "
//			+ "trx.appDistEffectCv = trx.appDistEffectCv - :reduceByAmountCV , "
			//+ "trx.versionNo =:currVersionNo + 1 " 
			+ "WHERE trx.sysSeq = :transId " )
			//AND trx.versionNo = :currVersionNo ")
	public int updateDealCollBalanceAndEffectsFromPayment(@Param("transId") Long SysSeq,
			//@Param("currVersionNo") int prntDealCurVersionNo,
			@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
	
	@Modifying
	@Query("UPDATE TransactionModel trx "
//			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
//			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV ,"
//			+ "trx.cumCollateralAmt = trx.cumCollateralAmt - :reduceByAmount , "
//			+ "trx.cumCollateralAmtCv = trx.cumCollateralAmtCv - :reduceByAmountCV , "
//			+ "SET trx.cumGuarantorAmt = trx.cumGuarantorAmt - :reduceByAmount , "
//			+ "trx.cumGuarantorAmtCv = trx.cumGuarantorAmtCv - :reduceByAmountCV , "
			+ "SET trx.appDistEffect = trx.appDistEffect - :reduceByAmount , "
			+ "trx.appDistEffectCv = trx.appDistEffectCv - :reduceByAmountCV "
//			+ "trx.versionNo =:currVersionNo + 1 "
			+ "WHERE trx.sysSeq = :transId ")
	public int updateDealDistEffectsFromPayment(@Param("transId") Long SysSeq,
			@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
	
	
	
// JPQL needed here.
//	public ApprovalDetailDto findBySysSeq(@Param("transId") Long sysSeq);

	@Query(nativeQuery = true)
	List<AppResrvDtoInterface> getApplicableReservations(@Param("dealSysSeq") long dealSysSeq, @Param("leSysSeq") long leSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.ResrvSelectedDto "
			+ "(DAAD.cbLimitDetailSysSeq, "
			+ "DAAD.reservationSysSeq, "
			+ "AT.sysSeq, DAAD.sysSeq) "
			+ "FROM DAATransCustModel DAA  "
			+ "JOIN DAA.daaTransCustDetailModel DAAD "
			+ "JOIN DAA.dealActorModel AT "
			+ "WHERE DAA.dealSysSeq=:dealSysSeq")			
	public List<ResrvSelectedDto> getExistingReservatoinsCB(@Param("dealSysSeq") Long dealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.ResrvSelectedDto "
			+ "(DAAD.ctryLimitDetailSysSeq, "
			+ "DAAD.reservationSysSeq, "
			+ "AT.sysSeq, DAAD.sysSeq) "
			+ "FROM DAATransCtryModel DAA  "
			+ "JOIN DAA.daaTransCtryDetailModel DAAD "
			+ "JOIN DAA.dealActorModel AT "
			+ "WHERE DAA.dealSysSeq=:dealSysSeq")			
	public List<ResrvSelectedDto> getExistingReservatoinsCtry(@Param("dealSysSeq") Long dealSysSeq);
	
	@Modifying
	@Query("update DAATransCustDetailModel DAAD set DAAD.reservationSysSeq =:reservationSysSeq where DAAD.sysSeq=:daadSysSeq ")
	int updateReservationsCB(@Param("daadSysSeq") Long daadSysSeq, @Param("reservationSysSeq") Long reservationSysSeq);
	
	@Modifying
	@Query("update DAATransCtryDetailModel DAAD set DAAD.reservationSysSeq =:reservationSysSeq where DAAD.sysSeq=:daadSysSeq ")
	int updateReservationsCtry(@Param("daadSysSeq") Long daadSysSeq, @Param("reservationSysSeq") Long reservationSysSeq);

	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto ( "
			+ " trx.sysSeq ,"
			+ " trx.contrRefNo, "
			+ " trx.trxType , " 
			+ " trx.bidTrxSysSeq , "
			+ " trx.cpSysSeq , " 
			+ " trx.custSysSeq , "
			+ " trx.pcpSysSeq , " 
			+ " trx.dcrSysSeq , " 
			+ " trx.icrSysSeq , " 
			+ " trx.icr2SysSeq , "
			+ " trx.prodSysSeq , "
			+ " trx.cuSysSeq , " 
			+ " trx.isBidDeal , " 
			+ " trx.isDetached , "
			+ " trx.ccySysSeq , " 
			+ " trx.ccyRate , "
			+ " trx.incdntDlIndctr , "
			+ " trx.isAutoLqdt , "
			+ " trx.autoLqdtDays , "
			+ " trx.isFunded , "
			+ " trx.isOpenEnd , "
			+ " trx.isResrvLmt , "
			+ " trx.isReservationReq , "
			+ " trx.leSysSeq , "
			+ " trx.origStDate , "
			+ " trx.expDate , "
			+ " trx.appValDate ,"
			+ " trx.stDate, "
			+ " trx.matDate,"
			+ " trx.extMatDate , "
			+ " trx.valueDate , " 
			+ " trx.extTnrDays , "
			+ " trx.maxTrxAmount , "
			+ " trx.maxTrxAmountCv , "
			+ " trx.negtvTlrnce , "
			+ " trx.postvTlrnce , "
			+ " trx.amount , "
			+ " trx.amountCv , " 
			+ " trx.balAmount , "
			+ " trx.balAmountCv , "
			+ " trx.prevBalAmount , "
			+ " trx.prevBalAmountCv , "
			+ " trx.bidInprocessAmount , "
			+ " trx.bidInprocessAmountCv , " 
			+ " trx.bidDetchAmount , "
			+ " trx.bidDetchAmountCv , "
			+ " trx.cumCollateralAmt , "
			+ " trx.cumCollateralAmtCv , "
			+ " trx.cumGuarantorAmt , "
			+ " trx.cumGuarantorAmtCv , "
			+ " trx.status , "
			+ " trx.secStatus , "
			+ " trx.lstActnStatus , "
			+ " trx.versionNo ) "
			+ " FROM TransactionModel trx"
			+ " WHERE trx.sysSeq = :transId ")
	public TransactionOptimizedDetailDto getTransOptimizedDetail(@Param("transId") Long transId);
	
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto ( "
			+ " trx.sysSeq ,"
			+ " trx.contrRefNo, "
			+ " trx.trxType , " 
			+ " trx.bidTrxSysSeq , "
			+ " trx.cpSysSeq , " 
			+ " trx.custSysSeq , "
			+ " trx.pcpSysSeq , " 
			+ " trx.dcrSysSeq , " 
			+ " trx.icrSysSeq , " 
			+ " trx.icr2SysSeq , "
			+ " trx.prodSysSeq , "
			+ " trx.cuSysSeq , " 
			+ " trx.isBidDeal , " 
			+ " trx.isDetached , "
			+ " trx.ccySysSeq , " 
			+ " trx.ccyRate , "
			+ " trx.incdntDlIndctr , "
			+ " trx.isAutoLqdt , "
			+ " trx.autoLqdtDays , "
			+ " trx.isFunded , "
			+ " trx.isOpenEnd , "
			+ " trx.isResrvLmt , "
			+ " trx.isReservationReq , "
			+ " trx.leSysSeq , "
			+ " trx.origStDate , "
			+ " trx.expDate , "
			+ " trx.appValDate ,"
			+ " trx.stDate, "
			+ " trx.matDate,"
			+ " trx.extMatDate , "
			+ " trx.valueDate , " 
			+ " trx.extTnrDays , "
			+ " trx.maxTrxAmount , "
			+ " trx.maxTrxAmountCv , "
			+ " trx.negtvTlrnce , "
			+ " trx.postvTlrnce , "
			+ " trx.amount , "
			+ " trx.amountCv , " 
			+ " trx.balAmount , "
			+ " trx.balAmountCv , "
			+ " trx.prevBalAmount , "
			+ " trx.prevBalAmountCv , "
			+ " trx.bidInprocessAmount , "
			+ " trx.bidInprocessAmountCv , " 
			+ " trx.bidDetchAmount , "
			+ " trx.bidDetchAmountCv , "
			+ " trx.cumCollateralAmt , "
			+ " trx.cumCollateralAmtCv , "
			+ " trx.cumGuarantorAmt , "
			+ " trx.cumGuarantorAmtCv , "
			+ " trx.status , "
			+ " trx.secStatus , "
			+ " trx.lstActnStatus , "
			+ " trx.versionNo ) "
			+ " FROM TransactionModel trx"
			+ " WHERE trx.sysSeq = :transId And trx.versionNo =:versionNo ")
	public Optional<TransactionOptimizedDetailDto> getTransOptimizedDetailOptional(@Param("transId") Long pvlTrxSysSeq,@Param("versionNo") int pviVersionNo);
	
	
	
	
	@Query("select t.prodSysSeq from TransactionModel t where t.sysSeq=:dealSysSeq ")
	public Long getTransProduct(@Param("dealSysSeq")long dealSysSeq);

	@Query("select t.lgdSysSeq from TransactionModel t where t.sysSeq=:dealSysSeq ")
	public Long getTransLgd(@Param("dealSysSeq")long dealSysSeq);
	
	/**
	 * This method temporarily updates the TransactionRepository so that the invocation of JPQL
	 * commits the upper / parent Database Transaction (and the data is written to the database).
	 * This is required because the Rule Engine DB procedure is executed after Trx save and 
	 * it finds the data in the database only after DB commit from Hibernate.
	 * @param trxSysSeq Deal system sequence number.
	 * @return Number of records
	 * @author Asad Sheikh
	 */
	@Modifying
	@Query("UPDATE TransactionModel trx SET "
			+ " trx.status = trx.status, trx.versionNo = trx.versionNo + 1 - 2 + 1"
			+ "WHERE trx.sysSeq = :trxSysSeq")
	public int updateTempDataInTransaction(@Param("trxSysSeq") Long trxSysSeq);

	
	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv,trx.amount, trx.amountCv, trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
			+ "trx.isBidDeal, CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "WHERE trx.bidTrxSysSeq = :pvlSysSeq AND trx.isBidDeal = 0 AND trx.isDetached = :isDetached " // OR ea.excessFor =:excessFor
			+ "ORDER BY cp.cbname, trx.contrRefNo")
	Page<TransactionGridDto> fetchTransactionGridByBidSysSeq(@Param("pvlSysSeq") long pvlSysSeq,@Param("usrSysSeq") Long usrSysSeq,@Param("isDetached") int isDetached,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trx.sysSeq, trx.trxType, trx.versionNo, trx.isBidDeal, trx.isDetached, "
			+ "trx.leSysSeq, trx.status, "
			+ "trx.secStatus, trx.lstActnStatus, trx.appValDate) "
			+ "FROM TransactionModel trx "
			+ "WHERE ( ( trx.isBidDeal = 0 AND  trx.status = 560) "
			+ "			OR ( trx.status in (560) And trx.isBidDeal = 1 And ( (trx.bidInprocessAmount is NULL or trx.bidInprocessAmount = 0 ) And (trx.bidDetchAmount is null or trx.bidDetchAmount = 0)  ) )"
			+ "		 ) "
			+ "  AND  (trx.appValDate IS NOT NULL And trx.appValDate  < CURRENT_DATE ) ")
			/*
			JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
			+ "LEFT JOIN DistributionModel dist ON dist.trxSysSeq = trx.sysSeq "
			+ "WHERE trx.secStatus IN :statusList AND trx.isBidDeal = 1  " // OR ea.excessFor =:excessFor
			+ "ORDER BY cp.cbname, trx.contrRefNo")*/
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Iterable<DealProcessDto> fetchAllTransactionProcessDto();
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trx.sysSeq,"
			+ " trx.trxType, "
			+ "trx.versionNo, "
			+ "trx.isBidDeal, "
			+ "trx.isDetached, "
			+ "trx.leSysSeq, "
			+ "trx.status, "
			+ "trx.secStatus, "
			+ "trx.lstActnStatus, "
			+ "trx.appValDate) "
			+ "FROM TransactionModel trx "
			+ "WHERE ( ( trx.status in (590) And trx.isBidDeal = 1 And ( (trx.bidInprocessAmount is NULL or trx.bidInprocessAmount = 0 ) ) ) ) "
			+ "  AND  (trx.appValDate IS NOT NULL And trx.appValDate  < CURRENT_DATE ) ")
	public Iterable<DealProcessDto> fetchBidDealMaturityListProcessDto();
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trx.sysSeq,"
			+ " trx.trxType, "
			+ "trx.versionNo, "
			+ "trx.isBidDeal, "
			+ "trx.isDetached, "
			+ "trx.leSysSeq, "
			+ "trx.status, "
			+ "trx.secStatus, "
			+ "trx.lstActnStatus, "
			+ "trx.appValDate) "
			+ "FROM TransactionModel trx "
			+ "WHERE trx.ccySysSeq = :ccySysSeq And  trx.ccyRate != :ccyRate ")
	public List<DealProcessDto> fetchTrxForCcyRevalProcessDto(Long ccySysSeq, BigDecimal ccyRate );
	
	
	public List<TransactionModel> findAllBySysSeq(Long sysSeq);

	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trx.sysSeq,"
			+ " trx.trxType, "
			+ "trx.versionNo, "
			+ "trx.isBidDeal, "
			+ "trx.isDetached, "
			+ "trx.leSysSeq, "
			+ "trx.status, "
			+ "trx.secStatus, "
			+ "trx.lstActnStatus, "
			+ "trx.appValDate) "
			+ "FROM TransactionModel trx "
			+ "WHERE trx.prodSysSeq = :prodSysSeq ")
	public List<DealProcessDto> fetchTransForLgdProcess(Long prodSysSeq);

	@Modifying
	@Query("UPDATE TransactionModel trx "
			+ "SET trx.balAmountCv = trx.balAmount / :avgRate ,"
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
			+ "WHERE trx.sysSeq = :trxSysSeq")
	public void updateTransBalanceByCcyReval(Long trxSysSeq,BigDecimal avgRate);

//	@Query("SELECT NEW com.corrtec.corrrisk.transaction.PaymentNotificationMsgDto(mat.trxSysSeq, mat.dealTypeSysSeq, trans.status) "
//			+ "FROM MaturityScheduleModel mat JOIN mat.transactionModel trans "
//			+ "WHERE trans.status not in (610, 180, 600) "
//			+ "AND mat.status != 260 "
//			+ "AND (mat.expPaymentDate - CURRENT_DATE) <= :days "
//			+ "AND NOT EXISTS (SELECT p FROM PaymentModel p Where p.maturitySysSeq=mat.sysSeq)")
//	public List<PaymentNotificationMsgDto> getMaturitySchedulesForNotificationProcess(@Param("days") Long days);
	
	@Query(nativeQuery=true)
	public List<PaymentNotificationMsgDto> getApplicableMaturitySchedulesForNotificationProcess(@Param("days") Long days);

	@Query(nativeQuery=true)
	public List<VoaNotificationMsgDto> getApplicableVoaRecordsForNotificationProcess(@Param("days") Long days);

	@Query(nativeQuery=true)
	public GuarantorDto getGuarCb(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);

	@Query(nativeQuery=true)
	public GuarantorDto getGuarCtry(@Param("trxAmdSysSeq") Long trxAmdSysSeq, @Param("trxSysSeq") Long trxSysSeq);
}
