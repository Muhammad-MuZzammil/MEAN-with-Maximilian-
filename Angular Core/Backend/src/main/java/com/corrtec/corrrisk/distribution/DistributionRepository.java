
package com.corrtec.corrrisk.distribution;


import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.common.limitdrilldown.LimitDrillDownDto;
import com.corrtec.corrrisk.daa.common.DAAContingentAgreementLimitExposureDto;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.distribution.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto;
import com.corrtec.corrrisk.partbought.PartBoughtLookupDto;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionBidLookupDto;
import com.corrtec.corrrisk.transaction.TransactionLookupDto;
import com.corrtec.corrrisk.transaction.TransactionLookupValChecksDto;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transaction.TransactionStatusListDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.springbatch.DealProcessDto;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@Repository
public interface DistributionRepository extends PagingAndSortingRepository<DistributionModel, Long> {

	////////////////////// LAC WORK ///////////////////////////////////////////////////
	@Query(nativeQuery=true)
    List<TransLACDto> getDistLAC(@Param("firstName") long firstName, long uwSysSeq);
	////////////////////// LAC WORK ///////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(@Param("firstName") long firstName, @Param("leSysSeq") long leSysSeq);
	
	/////////////////////////////////////////////////////////////////////////	
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    List<DealLimitGlobalPositionDto> getLimitGlobalPosition(@Param("firstName") long firstName);
	
    ////////////////////////////////////////////////////////////////////
	/////////////////////START TRANS VALIDATION LOOKUP WORK////////////////////////////////
	////////////////////////////////////////////////////////////////////
	@Query(nativeQuery=true)
    public List<DistributionLookupValChecksDto> lookupvalidationchecks(@Param("leSysSeq") long leSysSeq, @Param("policyCode") long policyCode);
	//////////////////////END SLAC WORK/////////////////////////////////
	
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getDistDrillDownForCB(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getContingentDistDrillDownForCB(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getDistDrillDownForCtry(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<LimitDrillDownDto> getContingentDistDrillDownForCtry(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////
	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DAAContingentAgreementLimitExposureDto> getAgreementExposureData(@Param("dealSysSeq") long dealSysSeq);
	/////////////////////////////////////////////////////////////////////////

	
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	DetailScreenCountsDto getDetailScreenCountsTrxDist(@Param("dealSysSeq") long dealSysSeq);
	/////////////////////////////////////////////////////////////////////////
	
	@Query(nativeQuery=true)
    List<LimitCheckDetailWindowDto> getLimitCheckDetail(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query(nativeQuery=true)
    List<LimitCheckMasterWindowDto> getLimitCheckMaster(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxDistSysSeq =:sysSeq ")
	public boolean isLockExists(@Param("sysSeq") Long sysSeq);
	
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
			+ "(trx_dist.sysSeq,trx_dist.distType,trx_dist.prntDlType,"
			+ "trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq," 
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq,trx_dist.bidTrxDistSysSeq , trx_dist.versionNo, trx_dist.coverType ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.sysSeq =:sysSeq")
	public DistInfoDto findDistInfoDtoById(@Param("sysSeq") Long  Id);
	

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto  "
			+ "(trx_dist.sysSeq,trx_dist.distType,trx_dist.prntDlType,"
			+ "trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq," 
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq,trx_dist.bidTrxDistSysSeq ,trx_dist.versionNo,  trx_dist.coverType ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.trxSysSeq =:trxSysSeq ")
	public List<DistInfoDto> findAllDistInfoDtoByTrxSysSeq(@Param("trxSysSeq") long  trxSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto  "
			+ "(trx_dist.sysSeq,trx_dist.distType,trx_dist.prntDlType,"
			+ "trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq," 
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq,trx_dist.bidTrxDistSysSeq ,trx_dist.versionNo,  trx_dist.coverType ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.trxAmdSysSeq =:trxAmdSysSeq ")
	public List<DistInfoDto> findAllDistInfoDtoByTrxAmdSysSeq(@Param("trxAmdSysSeq") long  trxAmdSysSeq);
	
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto "
			+ "(trx_dist.sysSeq,trx_dist.distRefNo,trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq, "
			+ "trx_dist.distType,trx_dist.prntDlType, "
			+ "trx_dist.isReserveReq,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq, trx_dist.versionNo , trx_dist.bidTrxDistSysSeq , "
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.isResrvLmt,trx_dist.reqstSysSeq,"
			+ "trx_dist.origStDate,  trx_dist.stDate,  trx_dist.matDate,  trx_dist.ccySysSeq,  trx_dist.ccyRate,trx_dist.isBidDeal , trx_dist.isDetached"
			+ ",trx_dist.bidInprocessAmount,trx_dist.bidInprocessAmountCv,trx_dist.bidDetchAmount,trx_dist.bidDetchAmountCv ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.sysSeq =:sysSeq ")
	public DistributionOptimizedDetailDto getDistOptimizedDetailBySysSeq(@Param("sysSeq") long  sysSeq);
	
	

	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto "
			+ "(trx_dist.sysSeq,trx_dist.distRefNo,trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq, "
			+ "trx_dist.distType,trx_dist.prntDlType, "
			+ "trx_dist.isReserveReq,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq, trx_dist.versionNo , trx_dist.bidTrxDistSysSeq , "
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.isResrvLmt,"
			+ "trx_dist.origStDate,  trx_dist.stDate,  trx_dist.matDate,  trx_dist.ccySysSeq,  trx_dist.ccyRate,trx_dist.isBidDeal ,"
			+ " trx_dist.isDetached,trx_dist.bidInprocessAmount,trx_dist.bidInprocessAmountCv,trx_dist.bidDetchAmount,trx_dist.bidDetchAmountCv ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.trxSysSeq =:trxSysSeq and  trx_dist.status IN :statusList  ")
	public List<DistributionOptimizedDetailDto> getDistOptimizedDetailByTrxSysSeqAndFilterStatus(@Param("trxSysSeq") long  trxSysSeq, @Param("statusList") List<Integer> statusList);
	
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionOptimizedDetailDto "
			+ "(trx_dist.sysSeq,trx_dist.distRefNo,trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq, "
			+ "trx_dist.distType,trx_dist.prntDlType, "
			+ "trx_dist.isReserveReq,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq, trx_dist.versionNo , trx_dist.bidTrxDistSysSeq , "
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.isResrvLmt,"
			+ "trx_dist.origStDate,  trx_dist.stDate,  trx_dist.matDate,  trx_dist.ccySysSeq,  trx_dist.ccyRate,trx_dist.isBidDeal , trx_dist.isDetached ,"
			+ "trx_dist.bidInprocessAmount,trx_dist.bidInprocessAmountCv,trx_dist.bidDetchAmount,trx_dist.bidDetchAmountCv   ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.trxPbSysSeq =:trxPbSysSeq and  trx_dist.status IN :statusList  ")
	public List<DistributionOptimizedDetailDto> getDistOptimizedDetailByTrxPbSysSeqAndFilterStatus(@Param("trxPbSysSeq") long  trxSysSeq, @Param("statusList") List<Integer> statusList);
	
	
	

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
			+ "(trx_dist.sysSeq,trx_dist.distType,trx_dist.prntDlType,"
			+ "trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq," 
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq,trx_dist.bidTrxDistSysSeq , trx_dist.versionNo, trx_dist.coverType ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.trxPbSysSeq =:trxPbSysSeq")
	public List<DistInfoDto> findAllDistInfoDtoByTrxPbSysSeq(@Param("trxPbSysSeq") long  trxPbSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
			+ "(trx_dist.sysSeq,trx_dist.distType,trx_dist.prntDlType,"
			+ "trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq," 
			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus, "
			+ "trx_dist.leSysSeq,trx_dist.bidTrxDistSysSeq , trx_dist.versionNo, trx_dist.coverType ) "
			+ "FROM DistributionModel trx_dist WHERE trx_dist.trxPbAmdSysSeq =:trxPbAmdSysSeq")
	public List<DistInfoDto> findAllDistInfoDtoByTrxPbAmdSysSeq(@Param("trxPbAmdSysSeq") long  trxPbAmdSysSeq);
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionGridDto "
			+ "(trx_dist.sysSeq, trx_dist.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ "trx_dist.distRefNo, trx_dist.trxSysSeq, trx_dist.trxPbSysSeq, trx_dist.trxAmdSysSeq ,  trx_dist.trxPbAmdSysSeq, trx_dist.prntDlType,  trx_dist.origStDate, " 
			+ "trx_dist.stDate, trx_dist.matDate, trx_dist.cpSysSeq, cp.cbcode, cp.cbname, "
			+ "trx_dist.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " trx_dist.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (trx_dist.distType = 0) THEN 'I' WHEN (trx_dist.distType = 1) THEN 'P' WHEN (trx_dist.distType = 2) THEN 'IG' WHEN (trx_dist.distType = 4) THEN 'C'  ELSE 'O' END, " 
			+ " trx_dist.status, st.statusDescr, trx_dist.amount, trx_dist.amountCv, trx_dist.leSysSeq, le.leName, CASE WHEN trx_dist.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionModel trx_dist JOIN trx_dist.bookingBranch br " 
			+ " LEFT JOIN trx_dist.secondaryStatusModel secst LEFT JOIN trx_dist.counterParty cp " 
			+ " LEFT JOIN trx_dist.controllingUnit cu LEFT JOIN trx_dist.dcr dcr JOIN trx_dist.currency ccy "
			+ " JOIN trx_dist.statusModel st JOIN trx_dist.legalEntity le"
			+ " LEFT JOIN trx_dist.trx trxModel "
			+ " LEFT JOIN trx_dist.trxPb trxPbModel "
			+ " LEFT JOIN trx_dist.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ "LEFT JOIN DealLockModel dlm ON trx_dist.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE trx_dist.secStatus IN :statusList ")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic Criteria Queries) 
	public Page<DistributionGridDto> fetchDistributionGridByFolderID(@Param("statusList") List<Long> statusList,@Param("usrSysSeq") Long usrSysSeq,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionGridDto "
			+ "(trx_dist.sysSeq, trx_dist.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ " trx_dist.distRefNo, trx_dist.trxSysSeq, trx_dist.trxPbSysSeq, trx_dist.trxAmdSysSeq ,  trx_dist.trxPbAmdSysSeq, trx_dist.prntDlType,  trx_dist.origStDate, " 
			+ " trx_dist.stDate, trx_dist.matDate, trx_dist.cpSysSeq, cp.cbcode, cp.cbname, "
			+ " trx_dist.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " trx_dist.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (trx_dist.distType = 0) THEN 'I' WHEN (trx_dist.distType = 1) THEN 'P' WHEN (trx_dist.distType = 2) THEN 'IG' WHEN (trx_dist.distType = 4) THEN 'C'  ELSE 'O' END, " 
			+ " trx_dist.status, st.statusDescr, trx_dist.amount, trx_dist.amountCv, trx_dist.leSysSeq, le.leName, CASE WHEN trx_dist.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionModel trx_dist JOIN trx_dist.bookingBranch br " 
			+ " LEFT JOIN trx_dist.secondaryStatusModel secst LEFT JOIN trx_dist.counterParty cp " 
			+ " LEFT JOIN trx_dist.controllingUnit cu LEFT JOIN trx_dist.dcr dcr JOIN trx_dist.currency ccy "
			+ " JOIN trx_dist.statusModel st JOIN trx_dist.legalEntity le"
			+ " LEFT JOIN trx_dist.trx trxModel "
			+ " LEFT JOIN trx_dist.trxPb trxPbModel "
			+ " LEFT JOIN trx_dist.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ " LEFT JOIN DealLockModel dlm ON trx_dist.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE trx_dist.sysSeq = :pvlSysSeq AND trx_dist.isDetached = :isDetached ")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic Criteria Queries) 
	public Page<DistributionGridDto> fetchDistributionGridByBidSysSeq(@Param("pvlSysSeq") long pvlSysSeq,@Param("usrSysSeq") Long usrSysSeq,@Param("isDetached") int isDetached,
			Pageable pageable);


	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionDetailGridDto "
			+ "(trx_dist.sysSeq, cp.cbname, cust.cbname, trx_dist.distPcnt, trx_dist.amount, trx_dist.amountCv, "
			+ "  CASE WHEN (trx_dist.coverType = 1) THEN 'COMPREHENSIVE' WHEN (trx_dist.coverType = 2) THEN 'Country / Cross Border' WHEN (trx_dist.coverType = 3) THEN 'Customer / Commercial' ELSE 'None'  END , "
			+ "  CASE WHEN (trx_dist.distType = 0) THEN 'I' WHEN (trx_dist.distType = 1) THEN 'P' WHEN (trx_dist.distType = 2) THEN 'IG' WHEN (trx_dist.distType = 4) THEN 'C' ELSE 'O' END , "
			+ " CASE WHEN (trx_dist.isFunded = 0) THEN 'U' ELSE 'F' END ,  st.statusDescr, secst.statusDescr, "
			+ " trx_dist.distRefNo, trx_dist.trxSysSeq,  trx_dist.trxPbSysSeq,  trx_dist.trxAmdSysSeq ,  trx_dist.trxPbAmdSysSeq, trx_dist.prntDlType, trx_dist.distType, agrLmtModel.sysSeq, agrLmtModel.agreementName) "
			+ " FROM DistributionModel trx_dist LEFT JOIN trx_dist.counterParty cp  LEFT JOIN trx_dist.customer cust " 
			+ " JOIN trx_dist.statusModel st LEFT JOIN trx_dist.secondaryStatusModel secst " 
			+ " LEFT JOIN trx_dist.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ " WHERE trx_dist.trxSysSeq = :recordID or trx_dist.trxPbSysSeq = :recordID or trx_dist.trxAmdSysSeq = :recordID or trx_dist.trxPbAmdSysSeq = :recordID" )
	// TODO: folderID and userID needs to be translated used later (Through Dynamic Criteria Queries) 
	public List<DistributionDetailGridDto> fetchDistributionDetailGridByPrntSysSeq(@Param("recordID") long recordID);

	

	/**
	 * This method manually updates the version no of the Distribution (for
	 * concurrency control). It method should be invoked if any child record
	 * (Income, Maturity Schedule, Document / File) has been
	 * added / updated / deleted for a Distribution.
	 * 
	 * @param transId       Parent transaction's system sequence.
	 * @param prevVersionNo Previous / Current version being returned from
	 *                      {@link #fetchPrntDealVersionForConcurrencyCheck(Long)
	 *                      fetchPrntDealVersionForConcurrencyCheck} method.
	 * @return Number of rows affected by this update query.
	 */
	@Modifying
	@Query("UPDATE DistributionModel trx_dist SET trx_dist.versionNo =:currVersionNo + 1 "
			+ "WHERE trx_dist.sysSeq = :distId AND trx_dist.versionNo = :currVersionNo")
	public int updatePrntDealVersionForChildUpates(@Param("distId") Long prntDealSysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo);

	
	@Modifying
	@Query("UPDATE DistributionModel trx_dist "
			+ "SET trx_dist.isDetached = 1 "
			+ "WHERE trx_dist.sysSeq = :creditTrxSysSeq ")
	public int setCreditDetached(@Param("creditTrxSysSeq") Long creditTrxSysSeq);
	
	
	/**
	 * This method returns a specific purpose Dto containing the current /
	 * repository version number of a Distribution.
	 * 
	 * @param transId System sequence of the parent deal.
	 * @return A Dto containing parent deal's system sequence and repository version
	 *         number (i.e. the current DB version number)
	 * @see com.corrtec.corrrisk.common.VersionCheckingDto
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trx.sysSeq, trx.versionNo) "
			+ "FROM DistributionModel trx WHERE trx.sysSeq = :distId")
	public VersionCheckingDto fetchPrntDealVersionForConcurrencyCheck(@Param("distId") Long prntDealSysSeq);
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.status =:status,trx.secStatus =:secStatus,trx.lstActnStatus =:lstActnStatus "
			+ "WHERE trx.sysSeq = :transId")
	int updateAllStatuses(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status,@Param("secStatus") long secStatus,@Param("lstActnStatus") long lstActnStatus);
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	int updateStatus(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status);
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.secStatus =:secStatus "
			+ "WHERE trx.sysSeq = :transId")
	int updateSecStatus(@Param("transId") Long prntDealSysSeq,
			@Param("secStatus") long secStatus);
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.isResrvLmt =:isReserveLimit "
			+ "WHERE trx.sysSeq = :transId")
	int updateIsReserveLmt(@Param("transId") Long prntDealSysSeq,
			@Param("isReserveLimit") int isReserveLimit);
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.resrvLmtUpTo =:reserveTimeStamp "
			+ "WHERE trx.sysSeq = :transId")
	public void updateReserveDate(@Param("transId") Long prntDealSysSeq, @Param("reserveTimeStamp") Date reserveTimeStamp);
	
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.lstActnStatus =:lstActnStatus "
			+ "WHERE trx.sysSeq = :transId")
	int updateLstActnStatus(@Param("transId") Long prntDealSysSeq,
			@Param("lstActnStatus") long lstActnStatus);

	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionStatusListDto (mnu.stsList) "
			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
	public DistributionStatusListDto getStatusListByMenuSysSeq(@Param("menuSysSeq") Integer menuSysSeq );
	
	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
			+ "(cast(:paymentSysSeq as long), "
			+ "cast(null as long), "
			+ "cast(null as long), "
			+ "cast(null as long), "
			+ "cast(null as long), "
			+ "trx.sysSeq, "
			+ "trx.sysSeq, "
			+ "trx.distRefNo, "
			+ "5L, "
			+ "cast(trx.balAmount as double), "
			+ "cast(trx.balAmountCv as double) , "
			+ "(trx.balAmount * cast(:percentage as double)),"
			+ " trx.balAmountCv * cast(:percentage as double), "
			+ "trx.balAmount - (trx.balAmount * cast(:percentage as double)), "
			+ " trx.balAmountCv - (trx.balAmountCv * cast(:percentage as double)), "
			+ " CASE WHEN (trx.trxSysSeq is null) THEN trx.trxPbSysSeq ELSE trx.trxSysSeq END, "
			+ " trx.balAmount - trx.balAmount, trx.balAmount - trx.balAmount,"
			+ " trx.balAmount - trx.balAmount,"
			+ " trx.balAmount - trx.balAmount,"
			+ " trx.balAmount - trx.balAmount,"
			+ " trx.balAmount - trx.balAmount, "
			+ " trx.ccySysSeq,cm.ccyCode ,trx.ccyRate) "
			+ "FROM DistributionModel trx "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq "
			+ "WHERE (trx.trxSysSeq = :prntTransactionSysSeq OR trx.trxPbSysSeq = :prntTransactionSysSeq ) AND trx.status in (560,590)")
	List<PaymentEffectDto> getPaymentEffectDtoFromDists(@Param("paymentSysSeq") long paymentSysSeq,@Param("prntTransactionSysSeq") Long prntTransactionSysSeq,@Param("percentage") double percentage);
	
	@Modifying
	@Query("UPDATE DistributionModel trx "
			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV, "
			+ "trx.postedPaymentAmount = postedPaymentAmount + :reduceByAmount, "
			+ "trx.postedPaymentAmountCv = postedPaymentAmountCv + :reduceByAmountCV "
			+ "WHERE trx.sysSeq = :sysSeq  AND trx.lstActnStatus in (560,590) ")
	public int updateDealBalanceAndEffectsFromPayment(@Param("sysSeq") Long distSysSeq
			,@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
	
	
	@Modifying
	@Query("UPDATE DistributionModel trx "
			+ "SET trx.balAmount = 0.00 , "
			+ "trx.balAmountCv = 0.00 "
			+ "WHERE trx.sysSeq = :sysSeq  AND trx.lstActnStatus in (590) ")
	public int updateDealBalanceAndEffectsFromMature(@Param("sysSeq") Long distSysSeq);
	
	@Modifying
	@Query("UPDATE DistributionModel dist SET "
			+ "dist.bidInprocessAmount = :bidInprocessAmount, "
			+ "dist.bidInprocessAmountCv = :bidInprocessAmountCv "
			+ "WHERE dist.sysSeq = :bidTrxSysSeq AND dist.versionNo = :pviVersionNo ")
	public int updateBidInProcessAmount(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv, 
			@Param("pviVersionNo")int pviVersionNo);
	
	@Modifying
	@Query("UPDATE DistributionModel dist SET "
			+ " dist.bidInprocessAmount = (CASE WHEN dist.bidInprocessAmount IS NOT NULL THEN dist.bidInprocessAmount ELSE 0 END)  + :bidInprocessAmount,"
			+ " dist.bidInprocessAmountCv = (CASE WHEN dist.bidInprocessAmountCv IS NOT NULL THEN dist.bidInprocessAmountCv ELSE 0 END) + :bidInprocessAmountCv "
			+ "WHERE dist.sysSeq = :bidTrxSysSeq")
	public int addBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
	
	@Modifying
	@Query("UPDATE DistributionModel dist SET "
			+ " dist.bidInprocessAmount = (CASE WHEN dist.bidInprocessAmount IS NOT NULL THEN dist.bidInprocessAmount ELSE 0 END) - :bidInprocessAmount,"
			+ " dist.bidInprocessAmountCv = (CASE WHEN dist.bidInprocessAmountCv  IS NOT NULL THEN dist.bidInprocessAmountCv  ELSE 0 END) - :bidInprocessAmountCv "
			+ "WHERE dist.sysSeq = :bidTrxSysSeq")
	public int removeBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
	
	
	
	@Modifying
	@Query("UPDATE DistributionModel trx "
			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV,"
			+ "trx.bidDetchAmount = trx.bidDetchAmount + :reduceByAmount , "
			+ "trx.bidDetchAmountCv = trx.bidDetchAmountCv + :reduceByAmountCV , "
			+ "trx.bidInprocessAmount = (CASE WHEN trx.bidInprocessAmount IS NOT NULL THEN trx.bidInprocessAmount ELSE 0 END) - :reduceByAmount,"
			+ "trx.bidInprocessAmountCv = (CASE WHEN trx.bidInprocessAmountCv IS NOT NULL THEN trx.bidInprocessAmountCv ELSE 0 END) - :reduceByAmountCV, "
			+ "trx.versionNo =:currVersionNo + 1 WHERE trx.sysSeq = :sysSeq AND trx.versionNo = :currVersionNo ")
	public int updateBidDealBalanceAndDetachAmount(@Param("sysSeq") Long distSysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo
			,@Param("reduceByAmount") BigDecimal reduceByAmount,
			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);


	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (dist.sysSeq, dist.counterParty.cbcode, "
			+ "'D', dist.balAmount, dist.bookingBranch.siteCode, "
			+ "dist.distRefNo, "
//			+ "(CASE WHEN dist.trx.tfsRefNo IS NOT NULL THEN dist.trx.tfsRefNo WHEN dist.trxPb.tfsRefNo IS NOT NULL THEN dist.trxPb.tfsRefNo end), "
			+ "dist.counterParty.cbname, "
			+ "dist.dcr.ctryCode, dist.icr.ctryCode, dist.matDate, dist.secStatus, dist.currency.ccyCode, dist.secondaryStatusModel.statusDescr, "
			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
			+ "CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END"
			+ ") "
			+ "FROM DistributionModel dist LEFT JOIN dist.icr LEFT JOIN dist.trx LEFT JOIN dist.trxPb LEFT JOIN DealLockModel dlm ON dist.sysSeq = dlm.trxDistSysSeq " 
			+ "WHERE (CASE WHEN dist.distRefNo IS NULL THEN '%^' ELSE UPPER(dist.distRefNo)  END) LIKE "
			+ "(CASE WHEN :contrRefNo IS NOT NULL THEN (CASE WHEN :contrRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:contrRefNo ,'%')) "
			+ "WHEN :contrRefNoOptions = 'SW' THEN UPPER(CONCAT(:contrRefNo ,'%')) END) ELSE "
			+ "(CASE WHEN dist.distRefNo IS NULL THEN '%^' ELSE UPPER(dist.distRefNo)  END) END)"
			+ "AND ((CASE WHEN dist.trx.tfsRefNo IS NULL THEN '%^' ELSE UPPER(dist.trx.tfsRefNo)  END) LIKE "
			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) "
			+ "WHEN :tfsRefNoOptions = 'SW' THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN dist.trx.tfsRefNo IS NULL "
			+ "THEN '%^' ELSE UPPER(dist.trx.tfsRefNo)  END) END)"			
			+ "OR (CASE WHEN dist.trxPb.tfsRefNo IS NULL THEN '%^' ELSE UPPER(dist.trxPb.tfsRefNo)  END) LIKE "
			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) "
			+ "WHEN :tfsRefNoOptions = 'SW' THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN dist.trxPb.tfsRefNo IS NULL "
			+ "THEN '%^' ELSE UPPER(dist.trxPb.tfsRefNo)  END) END))"			
			+ "AND (CASE WHEN dist.trx.othRefNo IS NULL THEN '%^' ELSE UPPER(dist.trx.othRefNo)  END) LIKE "
			+ "(CASE WHEN :othRefNo IS NOT NULL THEN (CASE WHEN :othRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:othRefNo ,'%')) "
			+ "WHEN :othRefNoOptions = 'SW' THEN UPPER(CONCAT(:othRefNo ,'%')) END) ELSE (CASE WHEN dist.trx.othRefNo IS NULL "
			+ "THEN '%^' ELSE UPPER(dist.trx.othRefNo)  END) END)"			
			+ "AND (dist.balAmount LIKE (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'ET' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '%' END)"
			+ "OR dist.balAmount < (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'LT' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '9999999999999999999999.99' END)"
			+ "OR dist.balAmount > (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'GT' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END)"
			+ "OR (dist.balAmount BETWEEN (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END) "
			+ "AND (CASE WHEN :dealAmount2 IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
			+ "THEN CONCAT('',:dealAmount2 ,'') END) ELSE '9999999999999999999999.99' END))) "		
			+ "AND ((CASE WHEN dist.dcrSysSeq IS NULL THEN 1L ELSE dist.dcrSysSeq END) = "
			+ "(CASE WHEN :dcrV = 1 THEN dist.dcrSysSeq ELSE (CASE WHEN dist.dcrSysSeq IS NULL THEN 1L ELSE dist.dcrSysSeq END) END)) "
			+ "AND ((CASE WHEN dist.icrSysSeq IS NULL THEN 1L ELSE dist.icrSysSeq END) = "
			+ "(CASE WHEN :icrV = 1 THEN dist.icrSysSeq ELSE (CASE WHEN dist.icrSysSeq IS NULL THEN 1L ELSE dist.icrSysSeq END) END)) "			
			+ "AND (((CASE WHEN dist.matDate IS NULL THEN CURRENT_DATE ELSE dist.matDate END) = "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'ET' THEN :matDate ELSE "
			+ "(CASE WHEN dist.matDate IS NULL THEN CURRENT_DATE ELSE dist.matDate END) END)) "
			+ "AND ((CASE WHEN dist.matDate IS NULL THEN :allLesserDate ELSE dist.matDate END) < " 
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'LT' THEN :matDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN dist.matDate IS NULL THEN :allGreaterDate ELSE dist.matDate END) > "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'GT' THEN :matDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (dist.matDate BETWEEN (CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :matDate2 IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate2 ELSE :allGreaterDate  END) ) ) "
			+ "AND (((CASE WHEN dist.origStDate IS NULL THEN CURRENT_DATE ELSE dist.origStDate END) = "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'ET' THEN :originalOpeningDate ELSE "
			+ "(CASE WHEN dist.origStDate IS NULL THEN CURRENT_DATE ELSE dist.origStDate END) END)) "
			+ "AND ((CASE WHEN dist.origStDate IS NULL THEN :allLesserDate ELSE dist.origStDate END) < " 
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'LT' THEN :originalOpeningDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN dist.origStDate IS NULL THEN :allGreaterDate ELSE dist.origStDate END) > "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'GT' THEN :originalOpeningDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (dist.origStDate BETWEEN (CASE WHEN :originalOpeningDate IS NOT NULL "
			+ "AND :originalOpeningDateOptions = 'BW' THEN :originalOpeningDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :originalOpeningDate2 IS NOT NULL AND :originalOpeningDateOptions = 'BW' "
			+ "THEN :originalOpeningDate2 ELSE :allGreaterDate  END) ) ) "			
			+ "AND (((CASE WHEN dist.stDate IS NULL THEN CURRENT_DATE ELSE dist.stDate END) = "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'ET' THEN :openingDate ELSE "
			+ "(CASE WHEN dist.stDate IS NULL THEN CURRENT_DATE ELSE dist.stDate END) END)) "
			+ "AND ((CASE WHEN dist.stDate IS NULL THEN :allLesserDate ELSE dist.stDate END) < " 
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'LT' THEN :openingDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN dist.stDate IS NULL THEN :allGreaterDate ELSE dist.stDate END) > "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'GT' THEN :openingDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (dist.stDate BETWEEN (CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'BW' "
			+ "THEN :openingDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :openingDate2 IS NOT NULL AND :openingDateOptions = 'BW' THEN :openingDate2 ELSE :allGreaterDate  END) ) ) "				
			+ "AND ((CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) = "
			+ "(CASE WHEN :bid = 1 THEN 1 ELSE (CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) END)) "
			+ "AND ((CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) = "
			+ "(CASE WHEN :credit = 1 THEN 0 ELSE (CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) END)) "			
			+ "AND (CASE WHEN dist.currency.sysSeq IS NULL THEN 1L ELSE dist.currency.sysSeq END) = "
			+ "(CASE WHEN :ccySysSeq IS NOT NULL THEN :ccySysSeq ELSE (CASE WHEN dist.currency.sysSeq IS NULL THEN 1L ELSE dist.currency.sysSeq END) END) "			
			+ "AND ((CASE WHEN dist.trx.product.sysSeq IS NULL THEN 1L ELSE dist.trx.product.sysSeq END) = "
			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN dist.trx.product.sysSeq IS NULL THEN 1L ELSE dist.trx.product.sysSeq END) END) "            
			+ "OR (CASE WHEN dist.trxPb.product.sysSeq IS NULL THEN 1L ELSE dist.trxPb.product.sysSeq END) = "
			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN dist.trxPb.product.sysSeq IS NULL THEN 1L ELSE dist.trxPb.product.sysSeq END) END)) "            
			+ "AND (CASE WHEN dist.bookingBranch.sysSeq IS NULL THEN 1L ELSE dist.bookingBranch.sysSeq END) = "
			+ "(CASE WHEN :branchSysSeq IS NOT NULL THEN :branchSysSeq ELSE (CASE WHEN dist.bookingBranch.sysSeq IS NULL THEN 1L ELSE dist.bookingBranch.sysSeq END) END) "
			+ "AND (CASE WHEN dist.counterParty.sysSeq IS NULL THEN 1L ELSE dist.counterParty.sysSeq END) = "
			+ "(CASE WHEN :cpSysSeq IS NOT NULL THEN :cpSysSeq ELSE (CASE WHEN dist.counterParty.sysSeq IS NULL THEN 1L ELSE dist.counterParty.sysSeq END) END) "
			+ "AND (CASE WHEN dist.dcr.sysSeq IS NULL THEN 1L ELSE dist.dcr.sysSeq END) = "
			+ "(CASE WHEN :ctrySysSeq IS NOT NULL THEN :ctrySysSeq ELSE (CASE WHEN dist.dcr.sysSeq IS NULL THEN 1L ELSE dist.dcr.sysSeq END) END) "
			+ "AND ((CASE WHEN dist.trx.goods.sysSeq IS NULL THEN 1L ELSE dist.trx.goods.sysSeq END) = "
			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN dist.trx.goods.sysSeq IS NULL THEN 1L ELSE dist.trx.goods.sysSeq END) END) "
			+ "OR (CASE WHEN dist.trxPb.goods.sysSeq IS NULL THEN 1L ELSE dist.trxPb.goods.sysSeq END) = "
			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN dist.trxPb.goods.sysSeq IS NULL THEN 1L ELSE dist.trxPb.goods.sysSeq END) END)) "
			+ "AND ((CASE WHEN dist.trx.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trx.beneficiary.sysSeq END) = "
			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN dist.trx.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trx.beneficiary.sysSeq END) END) "			
			+ "OR (CASE WHEN dist.trxPb.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trxPb.beneficiary.sysSeq END) = "
			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN dist.trxPb.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trxPb.beneficiary.sysSeq END) END)) "			
			+ "AND :status LIKE CASE WHEN :status <> ',1,1,' THEN CONCAT('%,',dist.secStatus ,',%') ELSE :status END "			
			+ "")
	List<GlobalSearchGridDto> getGLobalSearchGridDistribution(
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
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionMsgTokenDto "
			+ "(dist.sysSeq, bb.siteCode, dist.ccyRate, dcr.ctryName, dist.distRefNo, dist.balAmount, dist.matDate, "
			+ "trx.balAmount, dist.status, dist.balAmountCv) "
			+ "FROM DistributionModel dist LEFT JOIN dist.bookingBranch bb LEFT JOIN dist.dcr dcr LEFT JOIN dist.trx trx "
			+ "WHERE dist.sysSeq = :distId ")
	public DistributionMsgTokenDto findDistFieldsForGenerateMsg(@Param("distId") Long distId);
	
	
	@Query("SELECT agrmtSysSeq FROM DistributionModel dist WHERE dist.sysSeq = :pvlDealSysSeq ")
	Long getAgreementSysSeq(Long pvlDealSysSeq);
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionLookupDto"
			+ "(trx_dist.sysSeq, trx_dist.distRefNo,  trx_dist.trxSysSeq,  trx_dist.trxPbSysSeq, trx_dist.prntDlType, "
			+ " trx_dist.cpSysSeq, cp.cbcode, cp.cbname, dcr.ctryCode ,  ccy.ccyCode, secst.statusDescr, trx_dist.amount )"
			+ " FROM DistributionModel trx_dist LEFT JOIN trx_dist.counterParty cp LEFT JOIN trx_dist.dcr dcr " 
			+ " JOIN trx_dist.statusModel st  JOIN trx_dist.secondaryStatusModel secst JOIN trx_dist.currency ccy " 
			+ " WHERE (trx_dist.trxSysSeq = :recordID or trx_dist.trxPbSysSeq = :recordID) AND trx_dist.status NOT IN :statusList ")
	// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
	public Page<DistributionLookupDto> fetchDistributionLookupByDeal(@Param("recordID") long recordID ,@Param("statusList") List<Integer> statusList, Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionLookupDto "
			+ "(trx_dist.sysSeq, trx_dist.distRefNo, trx_dist.trxSysSeq, trx_dist.trxPbSysSeq, trx_dist.prntDlType, "
			+ "trx_dist.cpSysSeq, cp.cbcode, cp.cbname, dcr.ctryCode, ccy.ccyCode, secst.statusDescr, trx_dist.amount ) "
			+ "FROM DistributionModel trx_dist LEFT JOIN trx_dist.counterParty cp LEFT JOIN trx_dist.dcr dcr JOIN trx_dist.statusModel st JOIN trx_dist.secondaryStatusModel secst JOIN trx_dist.currency ccy "
			+ "WHERE trx_dist.leSysSeq = :leSysSeq AND trx_dist.secStatus IN (:statusList) ")
	public Page<DistributionLookupDto> fillDistributionGridLookupDto(@Param("leSysSeq") Long leSysSeq,@Param("statusList") List<Long> statusList, Pageable pageable);

	
	@Query("SELECT distType FROM DistributionModel dist WHERE dist.sysSeq = :pvlDealSysSeq ")
	Integer getDistType(Long pvlDealSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionPaymentDto "
			+ "(SUM(payefft.reduceByAmt), SUM(payefft.reduceByAmtCV), COUNT(payefft) ) "
			+"FROM PaymentEffectModel payefft "
			+"WHERE payefft.distSysSeq = :sysSeq")
	public DistributionPaymentDto getDistPaymentData(@Param("sysSeq") Long trxDistSysSeq);

	@Query("SELECT (CASE WHEN dist.trxSysSeq IS NOT NULL THEN dist.trxSysSeq "
			+ "WHEN dist.trxPbSysSeq IS NOT NULL THEN dist.trxPbSysSeq "
			+ "ELSE NULL END ) "
			+ "FROM DistributionModel dist WHERE dist.sysSeq = :recordID ")
	public Long getDistParentSysSeq(@Param("recordID") Long recordID);

	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionGridDto "
			+ "(trx_dist.sysSeq, trx_dist.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ "trx_dist.distRefNo, trx_dist.trxSysSeq, trx_dist.trxPbSysSeq, trx_dist.trxAmdSysSeq ,  trx_dist.trxPbAmdSysSeq, trx_dist.prntDlType,  trx_dist.origStDate, " 
			+ "trx_dist.stDate, trx_dist.matDate, trx_dist.cpSysSeq, cp.cbcode, cp.cbname, "
			+ "trx_dist.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " trx_dist.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (trx_dist.distType = 0) THEN 'I' WHEN (trx_dist.distType = 1) THEN 'P' WHEN (trx_dist.distType = 2) THEN 'IG' WHEN (trx_dist.distType = 4) THEN 'C'  ELSE 'O' END, " 
			+ " trx_dist.status, st.statusDescr, trx_dist.amount, trx_dist.amountCv, trx_dist.leSysSeq, le.leName, CASE WHEN trx_dist.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionModel trx_dist JOIN trx_dist.bookingBranch br " 
			+ " LEFT JOIN trx_dist.secondaryStatusModel secst LEFT JOIN trx_dist.counterParty cp " 
			+ " LEFT JOIN trx_dist.controllingUnit cu LEFT JOIN trx_dist.dcr dcr JOIN trx_dist.currency ccy "
			+ " JOIN trx_dist.statusModel st JOIN trx_dist.legalEntity le"
			+ " LEFT JOIN trx_dist.trx trxModel "
			+ " LEFT JOIN trx_dist.trxPb trxPbModel "
			+ " LEFT JOIN trx_dist.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ "LEFT JOIN DealLockModel dlm ON trx_dist.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE (trx_dist.trxSysSeq =:dealSysSeq OR trx_dist.trxPbSysSeq =:dealSysSeq)  AND trx_dist.prntDlType =:dealTypeSysSeq ")
	Page<DistributionGridDto> getDistLookupForParent(Long dealSysSeq,long usrSysSeq, String dealTypeSysSeq, Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionGridDto "
			+ "(trx_dist.sysSeq, trx_dist.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ "trx_dist.distRefNo, trx_dist.trxSysSeq, trx_dist.trxPbSysSeq, trx_dist.trxAmdSysSeq ,  trx_dist.trxPbAmdSysSeq, trx_dist.prntDlType,  trx_dist.origStDate, " 
			+ "trx_dist.stDate, trx_dist.matDate, trx_dist.cpSysSeq, cp.cbcode, cp.cbname, "
			+ "trx_dist.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " trx_dist.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (trx_dist.distType = 0) THEN 'I' WHEN (trx_dist.distType = 1) THEN 'P' WHEN (trx_dist.distType = 2) THEN 'IG' WHEN (trx_dist.distType = 4) THEN 'C'  ELSE 'O' END, " 
			+ " trx_dist.status, st.statusDescr, trx_dist.amount, trx_dist.amountCv, trx_dist.leSysSeq, le.leName, CASE WHEN trx_dist.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionModel trx_dist JOIN trx_dist.bookingBranch br " 
			+ " LEFT JOIN trx_dist.secondaryStatusModel secst LEFT JOIN trx_dist.counterParty cp " 
			+ " LEFT JOIN trx_dist.controllingUnit cu LEFT JOIN trx_dist.dcr dcr JOIN trx_dist.currency ccy "
			+ " JOIN trx_dist.statusModel st JOIN trx_dist.legalEntity le"
			+ " LEFT JOIN trx_dist.trx trxModel "
			+ " LEFT JOIN trx_dist.trxPb trxPbModel "
			+ " LEFT JOIN trx_dist.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ " LEFT JOIN DealLockModel dlm ON trx_dist.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE (trx_dist.trxAmdSysSeq =:dealSysSeq OR trx_dist.trxPbAmdSysSeq =:dealSysSeq OR trx_dist.trxSysSeq =:prntSysSeq OR trx_dist.trxPbSysSeq =:prntSysSeq)  AND (trx_dist.prntDlType =:dealTypeSysSeq OR trx_dist.prntDlType = :prntDealType )")
	Page<DistributionGridDto> getDistLookupForParentAmd(Long dealSysSeq,Long prntSysSeq,long usrSysSeq, String dealTypeSysSeq, String prntDealType, Pageable pageable);

	
	List<DistributionModel> findByTrxSysSeq(Long trxSysSeq);
	List<DistributionModel> findByTrxPbSysSeq(Long trxPbSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.distribution.DistributionBidLookupDto "
			+ "(trx.sysSeq, trx.bidDetchAmount, trx.bidDetchAmountCv, trx.bidInprocessAmount, trx.bidInprocessAmountCv, trx.amount, trx.amountCv ) "
			+ "FROM DistributionModel trx WHERE trx.sysSeq =:sysSeq")
	public DistributionBidLookupDto getBidSummary(@Param("sysSeq") Long bidTrxSysSeq);
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trx_dist.sysSeq,"
			+ " 'D', "
			+ " trx_dist.trxSysSeq, "
			+ "trx_dist.versionNo, "
			+ "trx_dist.isBidDeal, "
			+ "trx_dist.isDetached, "
			+ "trx_dist.leSysSeq, "
			+ "trx_dist.status, "
			+ "trx_dist.secStatus, "
			+ "trx_dist.lstActnStatus, "
			+ " CURRENT_DATE ) "
			+ "FROM DistributionModel trx_dist "
			+ "WHERE trx_dist.trxSysSeq = :trxSysSeq  ")
	public List<DealProcessDto> fetchDistForProcessDtoByTrxSysSeq(Long trxSysSeq );
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(trx_dist.sysSeq,"
			+ " 'D', "
			+ " trx_dist.trxPbSysSeq, "
			+ "trx_dist.versionNo, "
			+ "trx_dist.isBidDeal, "
			+ "trx_dist.isDetached, "
			+ "trx_dist.leSysSeq, "
			+ "trx_dist.status, "
			+ "trx_dist.secStatus, "
			+ "trx_dist.lstActnStatus, "
			+ " CURRENT_DATE ) "
			+ "FROM DistributionModel trx_dist "
			+ "WHERE trx_dist.trxPbSysSeq = :trxPbSysSeq  ")
	public List<DealProcessDto> fetchDistForProcessDtoByPbSysSeq(Long trxPbSysSeq );
	
	
	@Modifying
	@Query("UPDATE DistributionModel trx "
			+ "SET   "
			+ "trx.balAmountCv = trx.balAmount / :avgRate ,"
			+ " trx.amountCv =  trx.amount / :avgRate ,"
			+ "trx.insPremAmtCntrval =  trx.insPremAmt/ :avgRate , "
			//+ "trx.prevBalAmountCv =  trx.prevBalAmount / :avgRate , "
			+ "trx.bidDetchAmountCv =  trx.bidDetchAmount / :avgRate , "
			+ "trx.bidInprocessAmountCv =  trx.bidInprocessAmount / :avgRate, "
			//+ "trx.cumCollateralAmtCv =  trx.cumCollateralAmt / :avgRate ,  "
			//+ " trx.cumGuarantorAmtCv =  trx.cumGuarantorAmt / :avgRate ,  "
			//+ "trx.tolAmountCv =  trx.tolAmount / :avgRate ,"
			//+ "trx.appDistEffectCv =  trx.appDistEffect / :avgRate ,  "
			+ "trx.postedPaymentAmountCv =  trx.postedPaymentAmount / :avgRate ,  "
			+ " trx.ccyRate = :avgRate, "
			+ "trx.versionNo = trx.versionNo + 1 "
			+ "WHERE trx.sysSeq = :distSysSeq")
	public void updateDistBalanceByCcyReval(Long distSysSeq,BigDecimal avgRate);
	
	
}