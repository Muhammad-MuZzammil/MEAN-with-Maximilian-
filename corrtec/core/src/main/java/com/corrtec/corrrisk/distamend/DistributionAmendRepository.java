
package com.corrtec.corrrisk.distamend;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.DistInfoDto;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.daa.common.DAAContingentAgreementLimitExposureDto;
import com.corrtec.corrrisk.distribution.EffectCompareDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.springbatch.DealProcessDto;

/**
 * @author Syed Maqsood Hafeez
 *
 */
@Repository
public interface DistributionAmendRepository extends PagingAndSortingRepository<DistributionAmendModel, Long> {

	////////////////////// LAC WORK
	////////////////////// ///////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//    List<TransLACDto> getDistLAC(@Param("firstName") long firstName, long uwSysSeq);
	////////////////////// LAC WORK
	////////////////////// ///////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//  List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(@Param("firstName") long firstName, @Param("leSysSeq") long leSysSeq);

	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//    List<DealLimitGlobalPositionDto> getLimitGlobalPosition(@Param("firstName") long firstName);

	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getDistDrillDownForCB(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getContingentDistDrillDownForCB(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getDistDrillDownForCtry(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
//	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getContingentDistDrillDownForCtry(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<DAAContingentAgreementLimitExposureDto> getAgreementExposureData(@Param("dealSysSeq") long dealSysSeq);
	/////////////////////////////////////////////////////////////////////////

	/////////////////////////////////////////////////////////////////////////

//	@Query(nativeQuery=true)
//   List<LimitCheckDetailWindowDto> getLimitCheckDetail(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);

//	@Query(nativeQuery=true)
//    List<LimitCheckMasterWindowDto> getLimitCheckMaster(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxDistSysSeq =:sysSeq ")
	public boolean isLockExists(@Param("sysSeq") Long sysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
			+ "(distAmend.sysSeq,distAmend.distType,distAmend.prntDlType,"
			+ "distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq,"
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq,distAmend.bidTrxDistSysSeq , distAmend.versionNo,  distAmend.coverType ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.sysSeq =:sysSeq")
	public DistInfoDto findDistAmendInfoDtoById(@Param("sysSeq") Long Id);

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto  "
			+ "(distAmend.sysSeq,distAmend.distType,distAmend.prntDlType,"
			+ "distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq,"
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq,distAmend.bidTrxDistSysSeq ,distAmend.versionNo, distAmend.coverType) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.trxSysSeq =:trxSysSeq ")
	public List<DistInfoDto> findAllDistAmendInfoDtoByTrxSysSeq(@Param("trxSysSeq") long trxSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto  "
			+ "(distAmend.sysSeq,distAmend.distType,distAmend.prntDlType,"
			+ "distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq,"
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq,distAmend.bidTrxDistSysSeq ,distAmend.versionNo, distAmend.coverType) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.trxAmdSysSeq =:trxAmdSysSeq ")
	public List<DistInfoDto> findAllDistAmendInfoDtoByTrxAmdSysSeq(@Param("trxAmdSysSeq") long trxAmdSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendOptimizedDetailDto "
			+ "(distAmend.sysSeq,distAmend.distAmendRefNo, distAmend.trxDistSysSeq, distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq, "
			+ "distAmend.distType,distAmend.prntDlType, "
			+ "distAmend.isReserveReq,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq, distAmend.versionNo , distAmend.bidTrxDistSysSeq , "
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.isResrvLmt,"
			+ "distAmend.origStDate,  distAmend.stDate,  distAmend.matDate,  distAmend.ccySysSeq,  distAmend.ccyRate,distAmend.isBidDeal , distAmend.isDetached"
			+ ",distAmend.bidInprocessAmount,distAmend.bidInprocessAmountCv,distAmend.bidDetchAmount,distAmend.bidDetchAmountCv ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.sysSeq =:sysSeq ")
	public DistributionAmendOptimizedDetailDto getDistAmendOptimizedDetailBySysSeq(@Param("sysSeq") long sysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendOptimizedDetailDto "
			+ "(distAmend.sysSeq,distAmend.distAmendRefNo,distAmend.trxDistSysSeq,distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq, "
			+ "distAmend.distType,distAmend.prntDlType, "
			+ "distAmend.isReserveReq,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq, distAmend.versionNo , distAmend.bidTrxDistSysSeq , "
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.isResrvLmt,"
			+ "distAmend.origStDate,  distAmend.stDate,  distAmend.matDate,  distAmend.ccySysSeq,  distAmend.ccyRate,distAmend.isBidDeal ,"
			+ " distAmend.isDetached,distAmend.bidInprocessAmount,distAmend.bidInprocessAmountCv,distAmend.bidDetchAmount,distAmend.bidDetchAmountCv ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.trxSysSeq =:trxSysSeq and  distAmend.status IN :statusList  ")
	public List<DistributionAmendOptimizedDetailDto> getDistAmendOptimizedDetailByTrxSysSeqAndFilterStatus(
			@Param("trxSysSeq") long trxSysSeq, @Param("statusList") List<Integer> statusList);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendOptimizedDetailDto "
			+ "(distAmend.sysSeq,distAmend.distAmendRefNo,distAmend.trxDistSysSeq,distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq, "
			+ "distAmend.distType,distAmend.prntDlType, "
			+ "distAmend.isReserveReq,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq, distAmend.versionNo , distAmend.bidTrxDistSysSeq , "
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.isResrvLmt,"
			+ "distAmend.origStDate,  distAmend.stDate,  distAmend.matDate,  distAmend.ccySysSeq,  distAmend.ccyRate,distAmend.isBidDeal , distAmend.isDetached ,"
			+ "distAmend.bidInprocessAmount,distAmend.bidInprocessAmountCv,distAmend.bidDetchAmount,distAmend.bidDetchAmountCv   ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.trxPbSysSeq =:trxPbSysSeq and  distAmend.status IN :statusList  ")
	public List<DistributionAmendOptimizedDetailDto> getDistAmendOptimizedDetailByTrxPbSysSeqAndFilterStatus(
			@Param("trxPbSysSeq") long trxSysSeq, @Param("statusList") List<Integer> statusList);

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
			+ "(distAmend.sysSeq,distAmend.distType,distAmend.prntDlType,"
			+ "distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq,"
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq,distAmend.bidTrxDistSysSeq , distAmend.versionNo,distAmend.coverType ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.trxPbSysSeq =:trxPbSysSeq")
	public List<DistInfoDto> findAllDistAmendInfoDtoByTrxPbSysSeq(@Param("trxPbSysSeq") long trxPbSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
			+ "(distAmend.sysSeq,distAmend.distType,distAmend.prntDlType,"
			+ "distAmend.trxSysSeq,distAmend.trxPbSysSeq,distAmend.trxAmdSysSeq,distAmend.trxPbAmdSysSeq,"
			+ "distAmend.amount,distAmend.amountCv,distAmend.balAmount,distAmend.balAmountCv,distAmend.status,distAmend.secStatus,distAmend.lstActnStatus, "
			+ "distAmend.leSysSeq,distAmend.bidTrxDistSysSeq , distAmend.versionNo,distAmend.coverType ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.trxPbAmdSysSeq =:trxPbAmdSysSeq")
	public List<DistInfoDto> findAllDistAmendInfoDtoByTrxPbAmdSysSeq(@Param("trxPbAmdSysSeq") long trxPbAmdSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendGridDto "
			+ "(distAmend.sysSeq, distAmend.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ "distAmend.distAmendRefNo, distAmend.trxDistSysSeq, distAmend.trxSysSeq, distAmend.trxPbSysSeq, distAmend.trxAmdSysSeq ,  distAmend.trxPbAmdSysSeq, distAmend.prntDlType,  distAmend.origStDate, "
			+ "distAmend.stDate, distAmend.matDate, distAmend.cpSysSeq, cp.cbcode, cp.cbname, "
			+ "distAmend.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " distAmend.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (distAmend.distType = 0) THEN 'I' WHEN (distAmend.distType = 1) THEN 'P' WHEN (distAmend.distType = 2) THEN 'IG' WHEN (distAmend.distType = 4) THEN 'C'  ELSE 'O' END, "
			+ " distAmend.status, st.statusDescr, distAmend.amount, distAmend.amountCv, distAmend.leSysSeq, le.leName, CASE WHEN distAmend.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionAmendModel distAmend JOIN distAmend.bookingBranch br "
			+ " LEFT JOIN distAmend.secondaryStatusModel secst LEFT JOIN distAmend.counterParty cp "
			+ " LEFT JOIN distAmend.controllingUnit cu LEFT JOIN distAmend.dcr dcr JOIN distAmend.currency ccy "
			+ " JOIN distAmend.statusModel st JOIN distAmend.legalEntity le" + " LEFT JOIN distAmend.trx trxModel "
			+ " LEFT JOIN distAmend.trxPb trxPbModel " + " LEFT JOIN distAmend.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ "LEFT JOIN DealLockModel dlm ON distAmend.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE distAmend.secStatus IN :statusList ")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Page<DistributionAmendGridDto> fetchDistributionAmendGridByFolderID(
			@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq, Pageable pageable);
	
	
	
	////////////////AMEND EFFECT 
	@Query(nativeQuery = true)
	public List<DistributionAmendmentDetailGridDto> fetchDistAmendDetailGridByPrntSysSeq(@Param("recordID") long recordID);

	
	////////////////AMEND EFFECT COMPARE/////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<EffectCompareDto> getAmendCompare(@Param("recordID") long recordID);

	/////////////////////////////////////////////////////////////////////////
//
	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendGridDto "
			+ "(distAmend.sysSeq, distAmend.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ "distAmend.distAmendRefNo, distAmend.trxDistSysSeq, distAmend.trxSysSeq, distAmend.trxPbSysSeq, distAmend.trxAmdSysSeq ,  distAmend.trxPbAmdSysSeq, distAmend.prntDlType,  distAmend.origStDate, "
			+ "distAmend.stDate, distAmend.matDate, distAmend.cpSysSeq, cp.cbcode, cp.cbname, "
			+ "distAmend.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " distAmend.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (distAmend.distType = 0) THEN 'I' WHEN (distAmend.distType = 1) THEN 'P' WHEN (distAmend.distType = 2) THEN 'IG' WHEN (distAmend.distType = 4) THEN 'C'  ELSE 'O' END, "
			+ " distAmend.status, st.statusDescr, distAmend.amount, distAmend.amountCv, distAmend.leSysSeq, le.leName, CASE WHEN distAmend.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionAmendModel distAmend JOIN distAmend.bookingBranch br "
			+ " LEFT JOIN distAmend.secondaryStatusModel secst LEFT JOIN distAmend.counterParty cp "
			+ " LEFT JOIN distAmend.controllingUnit cu LEFT JOIN distAmend.dcr dcr JOIN distAmend.currency ccy "
			+ " JOIN distAmend.statusModel st JOIN distAmend.legalEntity le" + " LEFT JOIN distAmend.trx trxModel "
			+ " LEFT JOIN distAmend.trxPb trxPbModel " + " LEFT JOIN distAmend.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ "LEFT JOIN DealLockModel dlm ON distAmend.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE distAmend.trxDistSysSeq = :pvlSysSeq ")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public Page<DistributionAmendGridDto> fetchDistributionAmendGridByDistId(
			@Param("pvlSysSeq") Long pvlSysSeq, @Param("usrSysSeq") Long usrSysSeq, Pageable pageable);
//	

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendDetailGridDto "
			+ "(distAmend.sysSeq, cp.cbname, cust.cbname, distAmend.distPcnt, distAmend.amount, distAmend.amountCv, "
			+ "  CASE WHEN (distAmend.coverType = 1) THEN 'COMPREHENSIVE' WHEN (distAmend.coverType = 2) THEN 'Country / Cross Border' WHEN (distAmend.coverType = 3) THEN 'Customer / Commercial' ELSE 'None'  END , "
			+ "  CASE WHEN (distAmend.distType = 0) THEN 'I' WHEN (distAmend.distType = 1) THEN 'P' WHEN (distAmend.distType = 2) THEN 'IG' WHEN (distAmend.distType = 4) THEN 'C' ELSE 'O' END , "
			+ " CASE WHEN (distAmend.isFunded = 0) THEN 'U' ELSE 'F' END ,  st.statusDescr, secst.statusDescr, "
			+ " distAmend.distAmendRefNo, distAmend.trxDistSysSeq, distAmend.trxSysSeq,  distAmend.trxPbSysSeq,  distAmend.trxAmdSysSeq ,  distAmend.trxPbAmdSysSeq, distAmend.prntDlType, distAmend.distType, agrLmtModel.sysSeq, agrLmtModel.agreementName) "
			+ " FROM DistributionAmendModel distAmend LEFT JOIN distAmend.counterParty cp  LEFT JOIN distAmend.customer cust "
			+ " JOIN distAmend.statusModel st LEFT JOIN distAmend.secondaryStatusModel secst "
			+ " LEFT JOIN distAmend.uwPrtcpnt uwPrtcpntModel " + " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ " WHERE distAmend.trxSysSeq = :recordID or distAmend.trxPbSysSeq = :recordID or distAmend.trxAmdSysSeq = :recordID or distAmend.trxPbAmdSysSeq = :recordID")
	// TODO: folderID and userID needs to be translated used later (Through Dynamic
	// Criteria Queries)
	public List<DistributionAmendDetailGridDto> fetchDistributionAmendDetailGridByPrntSysSeq(
			@Param("recordID") long recordID);

	/**
	 * This method manually updates the version no of the Distribution (for
	 * concurrency control). It method should be invoked if any child record
	 * (Income, Maturity Schedule, Document / File) has been added / updated /
	 * deleted for a Distribution.
	 * 
	 * @param transId       Parent transaction's system sequence.
	 * @param prevVersionNo Previous / Current version being returned from
	 *                      {@link #fetchPrntDealVersionForConcurrencyCheck(Long)
	 *                      fetchPrntDealVersionForConcurrencyCheck} method.
	 * @return Number of rows affected by this update query.
	 */
	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.versionNo =:currVersionNo + 1 "
			+ "WHERE distAmend.sysSeq = :distId AND distAmend.versionNo = :currVersionNo")
	public int updatePrntDealVersionForChildUpates(@Param("distId") Long prntDealSysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend " + "SET distAmend.isDetached = 1 "
			+ "WHERE distAmend.sysSeq = :creditTrxSysSeq ")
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
	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (distAmend.sysSeq, distAmend.versionNo) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.sysSeq = :distId")
	public VersionCheckingDto fetchPrntDealVersionForConcurrencyCheck(@Param("distId") Long prntDealSysSeq);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.status =:status,distAmend.secStatus =:secStatus,distAmend.lstActnStatus =:lstActnStatus "
			+ "WHERE distAmend.sysSeq = :transId")
	int updateAllStatuses(@Param("transId") Long prntDealSysSeq, @Param("status") int status,
			@Param("secStatus") long secStatus, @Param("lstActnStatus") long lstActnStatus);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.status =:status "
			+ "WHERE distAmend.sysSeq = :transId")
	int updateStatus(@Param("transId") Long prntDealSysSeq, @Param("status") int status);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.secStatus =:secStatus "
			+ "WHERE distAmend.sysSeq = :transId")
	int updateSecStatus(@Param("transId") Long prntDealSysSeq, @Param("secStatus") long secStatus);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.isResrvLmt =:isReserveLimit "
			+ "WHERE distAmend.sysSeq = :transId")
	int updateIsReserveLmt(@Param("transId") Long prntDealSysSeq, @Param("isReserveLimit") int isReserveLimit);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.resrvLmtUpTo =:reserveTimeStamp "
			+ "WHERE distAmend.sysSeq = :transId")
	public void updateReserveDate(@Param("transId") Long prntDealSysSeq,
			@Param("reserveTimeStamp") Date reserveTimeStamp);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET distAmend.lstActnStatus =:lstActnStatus "
			+ "WHERE distAmend.sysSeq = :transId")
	int updateLstActnStatus(@Param("transId") Long prntDealSysSeq, @Param("lstActnStatus") long lstActnStatus);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendStatusListDto (mnu.stsList) "
			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
	public DistributionAmendStatusListDto getStatusListByMenuSysSeq(@Param("menuSysSeq") Integer menuSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto " + "(cast(:paymentSysSeq as long), "
			+ "cast(null as long), " + "cast(null as long), " + "cast(null as long), " + "cast(null as long), "
			+ "distAmend.sysSeq, " + "distAmend.sysSeq, " + "distAmend.distAmendRefNo, " + "5L, "
			+ "cast(distAmend.balAmount as double), " + "cast(distAmend.balAmountCv as double) , "
			+ "(distAmend.balAmount * cast(:percentage as double)),"
			+ " distAmend.balAmountCv * cast(:percentage as double), "
			+ " distAmend.balAmount - (distAmend.balAmount * cast(:percentage as double)), "
			+ " distAmend.balAmountCv - (distAmend.balAmountCv * cast(:percentage as double)), "
			+ " CASE WHEN (distAmend.trxSysSeq is null) THEN distAmend.trxPbSysSeq ELSE distAmend.trxSysSeq END, "
			+ " distAmend.balAmount - distAmend.balAmount, distAmend.balAmount - distAmend.balAmount,"
			+ " distAmend.balAmount - distAmend.balAmount," + " distAmend.balAmount - distAmend.balAmount,"
			+ " distAmend.balAmount - distAmend.balAmount," + " distAmend.balAmount - distAmend.balAmount, "
			+ " distAmend.ccySysSeq,cm.ccyCode ,distAmend.ccyRate) " + "FROM DistributionAmendModel distAmend "
			+ "INNER JOIN  CurrencyModel cm ON cm.sysSeq = distAmend.ccySysSeq "
			+ "WHERE (distAmend.trxSysSeq = :prntTransactionSysSeq OR distAmend.trxPbSysSeq = :prntTransactionSysSeq ) AND distAmend.status in (560,590)")
	List<PaymentEffectDto> getPaymentEffectDtoFromDistAmends(@Param("paymentSysSeq") long paymentSysSeq,
			@Param("prntTransactionSysSeq") Long prntTransactionSysSeq, @Param("percentage") double percentage);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend "
			+ "SET distAmend.balAmount = distAmend.balAmount - :reduceByAmount , "
			+ "distAmend.balAmountCv = distAmend.balAmountCv - :reduceByAmountCV, "
			+ "distAmend.postedPaymentAmount = distAmend.postedPaymentAmount + :reduceByAmount, "
			+ "distAmend.postedPaymentAmountCv = distAmend.postedPaymentAmountCv + :reduceByAmountCV "
			+ "WHERE distAmend.sysSeq = :sysSeq  AND distAmend.lstActnStatus in (560,590) ")
	public int updateDealBalanceAndEffectsFromPayment(@Param("sysSeq") Long distSysSeq,
			@Param("reduceByAmount") BigDecimal reduceByAmount, @Param("reduceByAmountCV") BigDecimal reduceByAmountCV);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend " + "SET distAmend.balAmount = 0.00 , "
			+ "distAmend.balAmountCv = 0.00 "
			+ "WHERE distAmend.sysSeq = :sysSeq  AND distAmend.lstActnStatus in (590) ")
	public int updateDealBalanceAndEffectsFromMature(@Param("sysSeq") Long distSysSeq);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET " + "distAmend.bidInprocessAmount = :bidInprocessAmount, "
			+ "distAmend.bidInprocessAmountCv = :bidInprocessAmountCv "
			+ "WHERE distAmend.sysSeq = :bidTrxSysSeq AND distAmend.versionNo = :pviVersionNo ")
	public int updateBidInProcessAmount(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv, @Param("pviVersionNo") int pviVersionNo);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET "
			+ " distAmend.bidInprocessAmount = (CASE WHEN distAmend.bidInprocessAmount IS NOT NULL THEN distAmend.bidInprocessAmount ELSE 0 END)  + :bidInprocessAmount,"
			+ " distAmend.bidInprocessAmountCv = (CASE WHEN distAmend.bidInprocessAmountCv IS NOT NULL THEN distAmend.bidInprocessAmountCv ELSE 0 END) + :bidInprocessAmountCv "
			+ "WHERE distAmend.sysSeq = :bidTrxSysSeq")
	public int addBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend SET "
			+ " distAmend.bidInprocessAmount = (CASE WHEN distAmend.bidInprocessAmount IS NOT NULL THEN distAmend.bidInprocessAmount ELSE 0 END) - :bidInprocessAmount,"
			+ " distAmend.bidInprocessAmountCv = (CASE WHEN distAmend.bidInprocessAmountCv  IS NOT NULL THEN distAmend.bidInprocessAmountCv  ELSE 0 END) - :bidInprocessAmountCv "
			+ "WHERE distAmend.sysSeq = :bidTrxSysSeq")
	public int removeBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);

	@Modifying
	@Query("UPDATE DistributionAmendModel distAmend "
			+ "SET distAmend.balAmount = distAmend.balAmount - :reduceByAmount , "
			+ "distAmend.balAmountCv = distAmend.balAmountCv - :reduceByAmountCV,"
			+ "distAmend.bidDetchAmount = distAmend.bidDetchAmount + :reduceByAmount , "
			+ "distAmend.bidDetchAmountCv = distAmend.bidDetchAmountCv + :reduceByAmountCV  "
			+ "WHERE distAmend.sysSeq = :sysSeq   ")
	public int updateBidDealBalanceAndDetachAmount(@Param("sysSeq") Long distSysSeq,
			@Param("reduceByAmount") BigDecimal reduceByAmount, @Param("reduceByAmountCV") BigDecimal reduceByAmountCV);

//	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (dist.sysSeq, dist.counterParty.cbcode, "
//			+ "'D', dist.balAmount, dist.bookingBranch.siteCode, "
//			+ "(CASE WHEN dist.trx.tfsRefNo IS NOT NULL THEN dist.trx.tfsRefNo WHEN dist.trxPb.tfsRefNo IS NOT NULL THEN dist.trxPb.tfsRefNo end), "
//			+ "dist.counterParty.cbname, "
//			+ "dist.dcr.ctryCode, dist.icr.ctryCode, dist.matDate, dist.secStatus, dist.currency.ccyCode, dist.secondaryStatusModel.statusDescr, "
//			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
//			+ "CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END" + ") "
//			+ "FROM DistributionAmendModel dist LEFT JOIN dist.icr LEFT JOIN dist.trx LEFT JOIN dist.trxPb LEFT JOIN DealLockModel dlm ON dist.sysSeq = dlm.trxDistSysSeq "
//			+ "WHERE (CASE WHEN dist.distAmendRefNo IS NULL THEN '%^' ELSE UPPER(dist.distAmendRefNo)  END) LIKE "
//			+ "(CASE WHEN :contrRefNo IS NOT NULL THEN (CASE WHEN :contrRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:contrRefNo ,'%')) "
//			+ "WHEN :contrRefNoOptions = 'SW' THEN UPPER(CONCAT(:contrRefNo ,'%')) END) ELSE "
//			+ "(CASE WHEN dist.distAmendRefNo IS NULL THEN '%^' ELSE UPPER(dist.distAmendRefNo)  END) END)"
//			+ "AND ((CASE WHEN dist.trx.tfsRefNo IS NULL THEN '%^' ELSE UPPER(dist.trx.tfsRefNo)  END) LIKE "
//			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) "
//			+ "WHEN :tfsRefNoOptions = 'SW' THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN dist.trx.tfsRefNo IS NULL "
//			+ "THEN '%^' ELSE UPPER(dist.trx.tfsRefNo)  END) END)"
//			+ "OR (CASE WHEN dist.trxPb.tfsRefNo IS NULL THEN '%^' ELSE UPPER(dist.trxPb.tfsRefNo)  END) LIKE "
//			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) "
//			+ "WHEN :tfsRefNoOptions = 'SW' THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN dist.trxPb.tfsRefNo IS NULL "
//			+ "THEN '%^' ELSE UPPER(dist.trxPb.tfsRefNo)  END) END))"
//			+ "AND (CASE WHEN dist.trx.othRefNo IS NULL THEN '%^' ELSE UPPER(dist.trx.othRefNo)  END) LIKE "
//			+ "(CASE WHEN :othRefNo IS NOT NULL THEN (CASE WHEN :othRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:othRefNo ,'%')) "
//			+ "WHEN :othRefNoOptions = 'SW' THEN UPPER(CONCAT(:othRefNo ,'%')) END) ELSE (CASE WHEN dist.trx.othRefNo IS NULL "
//			+ "THEN '%^' ELSE UPPER(dist.trx.othRefNo)  END) END)"
//			+ "AND (dist.balAmount LIKE (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'ET' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '%' END)"
//			+ "OR dist.balAmount < (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'LT' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '9999999999999999999999.99' END)"
//			+ "OR dist.balAmount > (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'GT' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END)"
//			+ "OR (dist.balAmount BETWEEN (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END) "
//			+ "AND (CASE WHEN :dealAmount2 IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
//			+ "THEN CONCAT('',:dealAmount2 ,'') END) ELSE '9999999999999999999999.99' END))) "
//			+ "AND ((CASE WHEN dist.dcrSysSeq IS NULL THEN 1L ELSE dist.dcrSysSeq END) = "
//			+ "(CASE WHEN :dcrV = 1 THEN dist.dcrSysSeq ELSE (CASE WHEN dist.dcrSysSeq IS NULL THEN 1L ELSE dist.dcrSysSeq END) END)) "
//			+ "AND ((CASE WHEN dist.icrSysSeq IS NULL THEN 1L ELSE dist.icrSysSeq END) = "
//			+ "(CASE WHEN :icrV = 1 THEN dist.icrSysSeq ELSE (CASE WHEN dist.icrSysSeq IS NULL THEN 1L ELSE dist.icrSysSeq END) END)) "
//			+ "AND (((CASE WHEN dist.matDate IS NULL THEN CURRENT_DATE ELSE dist.matDate END) = "
//			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'ET' THEN :matDate ELSE "
//			+ "(CASE WHEN dist.matDate IS NULL THEN CURRENT_DATE ELSE dist.matDate END) END)) "
//			+ "AND ((CASE WHEN dist.matDate IS NULL THEN :allLesserDate ELSE dist.matDate END) < "
//			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'LT' THEN :matDate ELSE "
//			+ "(:allGreaterDate) END)) "
//			+ "AND ((CASE WHEN dist.matDate IS NULL THEN :allGreaterDate ELSE dist.matDate END) > "
//			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'GT' THEN :matDate ELSE "
//			+ "(:allLesserDate) END)) "
//			+ "AND (dist.matDate BETWEEN (CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate ELSE :allLesserDate  END) AND "
//			+ "(CASE WHEN :matDate2 IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate2 ELSE :allGreaterDate  END) ) ) "
//			+ "AND (((CASE WHEN dist.origStDate IS NULL THEN CURRENT_DATE ELSE dist.origStDate END) = "
//			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'ET' THEN :originalOpeningDate ELSE "
//			+ "(CASE WHEN dist.origStDate IS NULL THEN CURRENT_DATE ELSE dist.origStDate END) END)) "
//			+ "AND ((CASE WHEN dist.origStDate IS NULL THEN :allLesserDate ELSE dist.origStDate END) < "
//			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'LT' THEN :originalOpeningDate ELSE "
//			+ "(:allGreaterDate) END)) "
//			+ "AND ((CASE WHEN dist.origStDate IS NULL THEN :allGreaterDate ELSE dist.origStDate END) > "
//			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'GT' THEN :originalOpeningDate ELSE "
//			+ "(:allLesserDate) END)) " + "AND (dist.origStDate BETWEEN (CASE WHEN :originalOpeningDate IS NOT NULL "
//			+ "AND :originalOpeningDateOptions = 'BW' THEN :originalOpeningDate ELSE :allLesserDate  END) AND "
//			+ "(CASE WHEN :originalOpeningDate2 IS NOT NULL AND :originalOpeningDateOptions = 'BW' "
//			+ "THEN :originalOpeningDate2 ELSE :allGreaterDate  END) ) ) "
//			+ "AND (((CASE WHEN dist.stDate IS NULL THEN CURRENT_DATE ELSE dist.stDate END) = "
//			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'ET' THEN :openingDate ELSE "
//			+ "(CASE WHEN dist.stDate IS NULL THEN CURRENT_DATE ELSE dist.stDate END) END)) "
//			+ "AND ((CASE WHEN dist.stDate IS NULL THEN :allLesserDate ELSE dist.stDate END) < "
//			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'LT' THEN :openingDate ELSE "
//			+ "(:allGreaterDate) END)) "
//			+ "AND ((CASE WHEN dist.stDate IS NULL THEN :allGreaterDate ELSE dist.stDate END) > "
//			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'GT' THEN :openingDate ELSE "
//			+ "(:allLesserDate) END)) "
//			+ "AND (dist.stDate BETWEEN (CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'BW' "
//			+ "THEN :openingDate ELSE :allLesserDate  END) AND "
//			+ "(CASE WHEN :openingDate2 IS NOT NULL AND :openingDateOptions = 'BW' THEN :openingDate2 ELSE :allGreaterDate  END) ) ) "
//			+ "AND ((CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) = "
//			+ "(CASE WHEN :bid = 1 THEN 1 ELSE (CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) END)) "
//			+ "AND ((CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) = "
//			+ "(CASE WHEN :credit = 1 THEN 0 ELSE (CASE WHEN dist.trx.isBidDeal IS NULL THEN -1 ELSE dist.trx.isBidDeal END) END)) "
//			+ "AND (CASE WHEN dist.currency.sysSeq IS NULL THEN 1L ELSE dist.currency.sysSeq END) = "
//			+ "(CASE WHEN :ccySysSeq IS NOT NULL THEN :ccySysSeq ELSE (CASE WHEN dist.currency.sysSeq IS NULL THEN 1L ELSE dist.currency.sysSeq END) END) "
//			+ "AND ((CASE WHEN dist.trx.product.sysSeq IS NULL THEN 1L ELSE dist.trx.product.sysSeq END) = "
//			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN dist.trx.product.sysSeq IS NULL THEN 1L ELSE dist.trx.product.sysSeq END) END) "
//			+ "OR (CASE WHEN dist.trxPb.product.sysSeq IS NULL THEN 1L ELSE dist.trxPb.product.sysSeq END) = "
//			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN dist.trxPb.product.sysSeq IS NULL THEN 1L ELSE dist.trxPb.product.sysSeq END) END)) "
//			+ "AND (CASE WHEN dist.bookingBranch.sysSeq IS NULL THEN 1L ELSE dist.bookingBranch.sysSeq END) = "
//			+ "(CASE WHEN :branchSysSeq IS NOT NULL THEN :branchSysSeq ELSE (CASE WHEN dist.bookingBranch.sysSeq IS NULL THEN 1L ELSE dist.bookingBranch.sysSeq END) END) "
//			+ "AND (CASE WHEN dist.counterParty.sysSeq IS NULL THEN 1L ELSE dist.counterParty.sysSeq END) = "
//			+ "(CASE WHEN :cpSysSeq IS NOT NULL THEN :cpSysSeq ELSE (CASE WHEN dist.counterParty.sysSeq IS NULL THEN 1L ELSE dist.counterParty.sysSeq END) END) "
//			+ "AND (CASE WHEN dist.dcr.sysSeq IS NULL THEN 1L ELSE dist.dcr.sysSeq END) = "
//			+ "(CASE WHEN :ctrySysSeq IS NOT NULL THEN :ctrySysSeq ELSE (CASE WHEN dist.dcr.sysSeq IS NULL THEN 1L ELSE dist.dcr.sysSeq END) END) "
//			+ "AND ((CASE WHEN dist.trx.goods.sysSeq IS NULL THEN 1L ELSE dist.trx.goods.sysSeq END) = "
//			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN dist.trx.goods.sysSeq IS NULL THEN 1L ELSE dist.trx.goods.sysSeq END) END) "
//			+ "OR (CASE WHEN dist.trxPb.goods.sysSeq IS NULL THEN 1L ELSE dist.trxPb.goods.sysSeq END) = "
//			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN dist.trxPb.goods.sysSeq IS NULL THEN 1L ELSE dist.trxPb.goods.sysSeq END) END)) "
//			+ "AND ((CASE WHEN dist.trx.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trx.beneficiary.sysSeq END) = "
//			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN dist.trx.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trx.beneficiary.sysSeq END) END) "
//			+ "OR (CASE WHEN dist.trxPb.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trxPb.beneficiary.sysSeq END) = "
//			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN dist.trxPb.beneficiary.sysSeq IS NULL THEN 1L ELSE dist.trxPb.beneficiary.sysSeq END) END)) "
//			+ "AND :status LIKE CASE WHEN :status <> ',1,1,' THEN CONCAT('%,',dist.secStatus ,',%') ELSE :status END "
//			+ "")
//	List<GlobalSearchGridDto> getGLobalSearchGridDistribution(@Param("contrRefNo") String contrRefNo,
//			@Param("contrRefNoOptions") String contrRefNoOptions, @Param("tfsRefNo") String tfsRefNo,
//			@Param("tfsRefNoOptions") String tfsRefNoOptions, @Param("othRefNo") String othRefNo,
//			@Param("othRefNoOptions") String othRefNoOptions, @Param("dealAmount") BigDecimal dealAmount,
//			@Param("dealAmount2") BigDecimal dealAmount2, @Param("dealAmountOptions") String dealAmountOptions,
//			@Param("dcr") Boolean dcr, @Param("dcrV") Integer dcrV, @Param("icr") Boolean icr,
//			@Param("icrV") Integer icrV, @Param("originalOpeningDate") Date originalOpeningDate,
//			@Param("originalOpeningDate2") Date originalOpeningDate2,
//			@Param("originalOpeningDateOptions") String originalOpeningDateOptions,
//			@Param("openingDate") Date openingDate, @Param("openingDate2") Date openingDate2,
//			@Param("openingDateOptions") String openingDateOptions, @Param("matDate") Date matDate,
//			@Param("matDate2") Date matDate2, @Param("matDateOptions") String matDateOptions, @Param("bid") Integer bid,
//			@Param("credit") Integer credit, @Param("status") String status, @Param("ccySysSeq") Long ccySysSeq,
//			@Param("branchSysSeq") Long branchSysSeq, @Param("cpSysSeq") Long cpSysSeq,
//			@Param("ctrySysSeq") Long ctrySysSeq, @Param("prodSysSeq") Long prodSysSeq,
//			@Param("gdsSysSeq") Long gdsSysSeq, @Param("beneSysSeq") Long beneSysSeq,
//			@Param("allLesserDate") Date allLesserDate, @Param("allGreaterDate") Date allGreaterDate,
//			@Param("usrSysSeq") Long usrSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendMsgTokenDto "
			+ "(distAmend.sysSeq, bb.siteCode, distAmend.ccyRate, dcr.ctryName, distAmend.distAmendRefNo, distAmend.balAmount, distAmend.matDate, "
			+ "trx.balAmount, distAmend.status, distAmend.balAmountCv) "
			+ "FROM DistributionAmendModel distAmend LEFT JOIN distAmend.bookingBranch bb LEFT JOIN distAmend.dcr dcr LEFT JOIN distAmend.trx trx "
			+ "WHERE distAmend.sysSeq = :distId ")
	public DistributionAmendMsgTokenDto findDistFieldsForGenerateMsg(@Param("distId") Long distId);

	@Query("SELECT agrmtSysSeq FROM DistributionAmendModel distAmend WHERE distAmend.sysSeq = :pvlDealSysSeq ")
	Long getAgreementSysSeq(Long pvlDealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendLookupDto"
			+ "(distAmend.sysSeq, distAmend.distAmendRefNo, distAmend.trxDistSysSeq,  distAmend.trxSysSeq,  distAmend.trxPbSysSeq,  distAmend.prntDlType, "
			+ " distAmend.cpSysSeq, cp.cbcode, cp.cbname, dcr.ctryCode ,  ccy.ccyCode, secst.statusDescr, distAmend.amount )"
			+ " FROM DistributionAmendModel distAmend LEFT JOIN distAmend.counterParty cp LEFT JOIN distAmend.dcr dcr "
			+ " JOIN distAmend.statusModel st  JOIN distAmend.secondaryStatusModel secst JOIN distAmend.currency ccy "
			+ " WHERE (distAmend.trxSysSeq = :recordID or distAmend.trxPbSysSeq = :recordID) AND distAmend.status NOT IN :statusList ")
	// Declined 180, Cancelled 600, Entered 10, Rebounded 400, and Pulled Back
	public Page<DistributionAmendLookupDto> fetchDistributionAmendLookupByDeal(@Param("recordID") long recordID,
			@Param("statusList") List<Integer> statusList, Pageable pageable);

	@Query("SELECT distType FROM DistributionAmendModel distAmend WHERE distAmend.sysSeq = :pvlDealSysSeq ")
	Integer getDistType(Long pvlDealSysSeq);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendPaymentDto "
			+ "(SUM(payefft.reduceByAmt), SUM(payefft.reduceByAmtCV), COUNT(payefft) ) "
			+ "FROM PaymentEffectModel payefft " + "WHERE payefft.distSysSeq = :sysSeq")
	public DistributionAmendPaymentDto getDistAmendPaymentData(@Param("sysSeq") Long trxDistSysSeq);

	@Query("SELECT (CASE WHEN distAmend.trxSysSeq IS NOT NULL THEN distAmend.trxSysSeq "
			+ "WHEN distAmend.trxPbSysSeq IS NOT NULL THEN distAmend.trxPbSysSeq " + "ELSE NULL END ) "
			+ "FROM DistributionAmendModel distAmend WHERE distAmend.sysSeq = :recordID ")
	public Long getDistParentSysSeq(@Param("recordID") Long recordID);

	@Query("SELECT NEW com.corrtec.corrrisk.distamend.DistributionAmendGridDto "
			+ "(distAmend.sysSeq, distAmend.brSysSeq, br.siteCode ,br.siteName , secst.sysSeq, secst.statusDescr, "
			+ "distAmend.distAmendRefNo, distAmend.trxDistSysSeq, distAmend.trxSysSeq, distAmend.trxPbSysSeq, distAmend.trxAmdSysSeq ,  distAmend.trxPbAmdSysSeq, distAmend.prntDlType,  distAmend.origStDate, "
			+ "distAmend.stDate, distAmend.matDate, distAmend.cpSysSeq, cp.cbcode, cp.cbname, "
			+ "distAmend.cuSysSeq, cu.cuCode, cu.cuName, dcr.sysSeq, dcr.ctryCode, dcr.ctryName, "
			+ " distAmend.ccySysSeq,  ccy.ccyCode, ccy.ccyName, "
			+ " CASE WHEN (distAmend.distType = 0) THEN 'I' WHEN (distAmend.distType = 1) THEN 'P' WHEN (distAmend.distType = 2) THEN 'IG' WHEN (distAmend.distType = 4) THEN 'C'  ELSE 'O' END, "
			+ " distAmend.status, st.statusDescr, distAmend.amount, distAmend.amountCv, distAmend.leSysSeq, le.leName, CASE WHEN distAmend.trxPbSysSeq IS NULL THEN trxModel.contrRefNo ELSE trxPbModel.contrRefNo END , agrLmtModel.agreementName, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END,CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END ) "
			+ " FROM DistributionAmendModel distAmend JOIN distAmend.bookingBranch br "
			+ " INNER JOIN distAmend.distModel"
			+ " LEFT JOIN distAmend.secondaryStatusModel secst LEFT JOIN distAmend.counterParty cp "
			+ " LEFT JOIN distAmend.controllingUnit cu LEFT JOIN distAmend.dcr dcr JOIN distAmend.currency ccy "
			+ " JOIN distAmend.statusModel st JOIN distAmend.legalEntity le" + " LEFT JOIN distAmend.trx trxModel "
			+ " LEFT JOIN distAmend.trxPb trxPbModel " + " LEFT JOIN distAmend.uwPrtcpnt uwPrtcpntModel "
			+ " LEFT JOIN uwPrtcpntModel.extLmtModel uwextLmtModel "
			+ " LEFT JOIN uwextLmtModel.agreementLimit agrLmtModel  "
			+ "LEFT JOIN DealLockModel dlm ON distAmend.sysSeq = dlm.trxDistSysSeq "
			+ " WHERE (distAmend.trxSysSeq =:dealSysSeq OR distAmend.trxPbSysSeq =:dealSysSeq)  AND distAmend.prntDlType =:dealTypeSysSeq ")
	Page<DistributionAmendGridDto> getDistAmendLookupForParent(Long dealSysSeq, long usrSysSeq, String dealTypeSysSeq,
			Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(distAmend.sysSeq,"
			+ " 'DA', "
			+ " distAmend.trxDistSysSeq  , "
			+ "distAmend.versionNo, "
			+ "distAmend.isBidDeal, "
			+ "distAmend.isDetached, "
			+ "distAmend.leSysSeq, "
			+ "distAmend.status, "
			+ "distAmend.secStatus, "
			+ "distAmend.lstActnStatus, "
			+ " CURRENT_DATE ) "
			+ "FROM DistributionAmendModel distAmend "
			+ "WHERE distAmend.trxPbSysSeq = :trxPbSysSeq  ")
	public List<DealProcessDto> fetchDistAmendForProcessDtoByPbSysSeq(Long trxPbSysSeq );
	
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(distAmend.sysSeq,"
			+ " 'DA', "
			+ " distAmend.trxDistSysSeq  , "
			+ "distAmend.versionNo, "
			+ "distAmend.isBidDeal, "
			+ "distAmend.isDetached, "
			+ "distAmend.leSysSeq, "
			+ "distAmend.status, "
			+ "distAmend.secStatus, "
			+ "distAmend.lstActnStatus, "
			+ " CURRENT_DATE ) "
			+ "FROM DistributionAmendModel distAmend "
			+ "WHERE distAmend.trxSysSeq = :trxSysSeq  ")
	public List<DealProcessDto> fetchDistAmendForProcessDtoByTrxSysSeq(Long trxSysSeq );
	
	
	@Modifying
	@Query("UPDATE DistributionAmendModel trx "
			+ "SET  trx.amdModeAmountCv = trx.amdModeAmount / :avgRate , "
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
			+ "WHERE trx.sysSeq = :distAmendSysSeq")
	public void updateDistAmendBalanceByCcyReval(Long distAmendSysSeq,BigDecimal avgRate);
	
	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (dist.sysSeq, dist.counterParty.cbcode, "
			+ "'DA', dist.balAmount, dist.bookingBranch.siteCode, "
			+ "dist.distAmendRefNo, "
//			+ "(CASE WHEN dist.trx.tfsRefNo IS NOT NULL THEN dist.trx.tfsRefNo WHEN dist.trxPb.tfsRefNo IS NOT NULL THEN dist.trxPb.tfsRefNo end), "
			+ "dist.counterParty.cbname, "
			+ "dist.dcr.ctryCode, dist.icr.ctryCode, dist.matDate, dist.secStatus, dist.currency.ccyCode, dist.secondaryStatusModel.statusDescr, "
			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
			+ "CASE WHEN ((dlm.trxDistSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END"
			+ ") "
			+ "FROM DistributionAmendModel dist LEFT JOIN dist.icr LEFT JOIN dist.trx LEFT JOIN dist.trxPb LEFT JOIN DealLockModel dlm ON dist.sysSeq = dlm.trxDistSysSeq " 
			+ "WHERE (CASE WHEN dist.distAmendRefNo IS NULL THEN '%^' ELSE UPPER(dist.distAmendRefNo)  END) LIKE "
			+ "(CASE WHEN :contrRefNo IS NOT NULL THEN (CASE WHEN :contrRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:contrRefNo ,'%')) "
			+ "WHEN :contrRefNoOptions = 'SW' THEN UPPER(CONCAT(:contrRefNo ,'%')) END) ELSE "
			+ "(CASE WHEN dist.distAmendRefNo IS NULL THEN '%^' ELSE UPPER(dist.distAmendRefNo)  END) END)"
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
	List<GlobalSearchGridDto> getGLobalSearchGridDistributionAmendment(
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
	
}