package com.corrtec.corrrisk.partboughtammendment;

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
import com.corrtec.corrrisk.common.DealLookupGrid;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.ResrvSelectedDto;
import com.corrtec.corrrisk.common.VersionCheckingDto;
import com.corrtec.corrrisk.common.limitdrilldown.LimitDrillDownDto;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.distribution.DistributionStatusListDto;
import com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.partbought.EffectCompareDto;
import com.corrtec.corrrisk.partbought.DealLimitGlobalPositionDto;
import com.corrtec.corrrisk.partbought.PartBoghtGridDto;
import com.corrtec.corrrisk.partbought.PartBoughtDistributionDto;
import com.corrtec.corrrisk.paymenteffect.PaymentEffectDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransValidationAndComputationDto;
import com.corrtec.corrrisk.transaction.TransactionBidLookupDto;
import com.corrtec.corrrisk.transaction.TransactionDetailDto;
import com.corrtec.corrrisk.transaction.TransactionGridDto;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
import com.corrtec.corrrisk.transaction.TransactionOptimizedDetailDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendValChecksDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentDetailGridDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentOptimizedDetailDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckDetailWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.LimitCheckMasterWindowDto;
import com.corrtec.springbatch.DealProcessDto;

/**
 * @author abdul hadi
 *
 */
@Repository
public interface PartBoughtAmmendmentRepository extends PagingAndSortingRepository<PartBoughtAmmendmentModel, Long>{

	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoghtAmmendmentGridDto "
			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv, pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :userSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END) "
			+ "FROM PartBoughtAmmendmentModel pbAmd JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
			+ "WHERE pbAmd.secStatus IN :statusByID "
			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
	Page<PartBoghtAmmendmentGridDto> fetchPartBoughtAmmendmentGridByFolderID(List<Long> statusByID, Long userSysSeq,
			Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoghtAmmendmentGridDto "
			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv, pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :userSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END) "
			+ "FROM PartBoughtAmmendmentModel pbAmd JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
			+ "WHERE pbAmd.parentPbSysSeq = :parentSysSeq "
			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
	Page<PartBoghtAmmendmentGridDto> fetchPartBoughtAmmendmentGridByParentID(Long parentSysSeq, Long userSysSeq,
			Pageable pageable);
	
	
	@Query(nativeQuery = true)
	PartBoughtAmendValChecksDto getPBAValidationChecks(@Param("dealSysSeq") Long dealSysSeq);
	
	////////////////AMEND EFFECT 
	@Query(nativeQuery = true)
	public List<TransactionAmendmentDetailGridDto> fetchPartBoughtAmendDetailGridByPrntSysSeq(@Param("recordID") long recordID);
	
	////////////////AMEND EFFECT COMPARE/////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	List<EffectCompareDto> getAmendCompare(@Param("recordID") long recordID);

	/////////////////////////////////////////////////////////////////////////
	
	@Query("select pbAmd.prodSysSeq from PartBoughtAmmendmentModel pbAmd where pbAmd.sysSeq=:dealSysSeq ")
	public Long getPartBoughtAmendProduct(@Param("dealSysSeq") long dealSysSeq);
	
	
	@Query("select pbAmd.lgdSysSeq from PartBoughtAmmendmentModel pbAmd where pbAmd.sysSeq=:dealSysSeq ")
	public Long getPartBoughtAmendLgd(@Param("dealSysSeq") long dealSysSeq);
	
	
	
	/**
	 * This method fills the Dto for Distribution basic info for Enter new distribution for PB.
	 * @param transPBId
	 * @return
	 * @see com.corrtec.corrrisk.partbought.PartBoughtDistributionDto
	 */

	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoughtAmendmentDistributionDto "
			+ "(pbAmd.sysSeq, pbAmd.contrRefNo,  secst.statusDescr, pbAmd.cpSysSeq, cp.cbname, pbAmd.prodSysSeq, "
			+ " product.productName, CASE WHEN (product.productCategory =1) THEN 'UnFunded' ELSE 'Funded' END , "
			+ "pbAmd.gdsSysSeq, goods.gdsName, pbAmd.maxTrxAmount, pbAmd.maxTrxAmountCv,  pbAmd.sellerRefNo, "
			+ " pbAmd.tfsRefNo, pbAmd.sellerCpSysSeq, sCP.cbcode, sCP.cbname, pbAmd.origPurchaseDate, pbAmd.purchaseDate, "
			+ " pbAmd.purchaseMatDate, pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.balAmount, pbAmd.balAmountCv, "
			+ " pbAmd.ccySysSeq, ccy.ccyCode, ccy.avgRate, br.sysSeq, pbAmd.branchSysSeq, pbAmd.status, pbAmd.incdntDlIndctr, pbAmd.secStatus, pbAmd.isBidDeal, pbAmd.trxType) "
			+ "FROM PartBoughtAmmendmentModel pbAmd JOIN pbAmd.statusModel st  JOIN pbAmd.secondaryStatusModel secst JOIN pbAmd.counterParty cp JOIN pbAmd.product product "
			+ "JOIN pbAmd.sellerCounterParty sCP JOIN pbAmd.currency ccy LEFT JOIN pbAmd.goods goods JOIN pbAmd.bookingBranch br "
			+ "WHERE pbAmd.sysSeq = :transPBId ")
	public PartBoughtAmendmentDistributionDto fetchPartBoughtAmendmentDistributionDto(@Param("transPBId") Long transPBId);
	
	@Query(nativeQuery = true)
	Page<DealLookupGrid> getParentLookupGrid(@Param("recordID") Long amdSysSeq, @Param("parentRecordID") Long parentSysSeq, @Param("isDetached") Integer isDetached,Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
			+ "(pbAmd.sysSeq,"
			+ " pbAmd.trxType, "
			+ "pbAmd.versionNo, "
			+ "pbAmd.isBidDeal, "
			+ "pbAmd.isDetached, "
			+ "pbAmd.leSysSeq, "
			+ "pbAmd.status, "
			+ "pbAmd.secStatus, "
			+ "pbAmd.lstActnStatus, "
			+ "pbAmd.appValDate) "
			+ "FROM PartBoughtAmmendmentModel pbAmd "
			+ "WHERE pbAmd.parentPbSysSeq = :parentPbSysSeq  ")
	public List<DealProcessDto> fetchPbAmendForProcessDtoByPbSysSeq(Long parentPbSysSeq );
	
	
//
//	/**
//	 * This method fills the Dto for partbought lookup.
//	 * @param leSysSeq
//	 * @param pageable
//	 * @return
//	 * @see com.corrtec.corrrisk.partbought.PartBoughtLookupDto
//	 * @see com.corrtec.corrrisk.partbought.PartBoughtService
//	 */
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoughtLookupDto "
//			+ "(pbAmd.sysSeq, pbAmd.contrRefNo, pbAmd.tfsRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.dcrSysSeq, dcr.ctryCode, "
//			+ "pbAmd.amount, secst.statusDescr, pbAmd.isReservationReq, pbAmd.leSysSeq , ccy.ccyCode, pbAmd.isBidDeal) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.statusModel st  JOIN pbAmd.secondaryStatusModel secst JOIN pbAmd.currency ccy "
//			+ "WHERE pbAmd.leSysSeq = :leSysSeq AND pbAmd.secStatus IN :statusList ")
//	public Page<PartBoughtLookupDto> fetchPartBoughtLookupByDeal(@Param("leSysSeq") Long leSysSeq,@Param("statusList") List<Long> statusList, Pageable pageable);
//
	@Query(nativeQuery=true)
    List<LimitCheckDetailWindowDto> getLimitCheckDetail(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);

	@Query(nativeQuery=true)
    List<LimitCheckMasterWindowDto> getLimitCheckMaster(@Param("dealSysSeq") long dealSysSeq, @Param("dealViolationSysSeq") long dealViolationSysSeq);
//	
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	DetailScreenCountsDto getDetailScreenCountsTrxPb(@Param("dealSysSeq") long dealSysSeq);
//	/////////////////////////////////////////////////////////////////////////
//	
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getTrxPbDrillDownForCB(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
//	/////////////////////////////////////////////////////////////////////////
//
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getTrxPbDrillDownMitigatedForCB(@Param("limit_sys_seq") long limit_sys_seq);
//	/////////////////////////////////////////////////////////////////////////
//
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getTrxPbDrillDownForCtry(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
//	/////////////////////////////////////////////////////////////////////////
//	
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getTrxPbDrillDownMitigatedForCtry(@Param("limit_sys_seq") long limit_sys_seq);
//	/////////////////////////////////////////////////////////////////////////
//	
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getTrxPbDrillDownForPortfolio(@Param("limit_sys_seq") long limit_sys_seq, @Param("drill_town_type") int drill_town_type);
//	/////////////////////////////////////////////////////////////////////////
//
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery = true)
//	List<LimitDrillDownDto> getTrxPbDrillDownMitigatedForPortfolio(@Param("limit_sys_seq") long limit_sys_seq);
//	/////////////////////////////////////////////////////////////////////////
//
//	//  "WHERE pbAmd.status IN (10,20) " +
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoghtGridDto "
//			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv, pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
//			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
//			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
//			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
//			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
//			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
//			+ "WHERE pbAmd.secStatus IN :statusList "
//			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
//	
//	public Page<PartBoghtGridDto> fetchPartBoughtGridByFolderID(@Param("statusList") List<Long> statusList,@Param("usrSysSeq") Long usrSysSeq,
//			Pageable pageable);
//	
//	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxPbSysSeq = :sysSeq And dlDistModel.rqstType =  1 and ( CASE WHEN dlDistModel.isCmptd IS NULL Then 0 Else dlDistModel.isCmptd End) = 0 ")
//	public boolean isRequiredDlDistReqInCompltExists(@Param("sysSeq") Long sysSeq);
//
//	
	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxPbAmdSysSeq = :sysSeq")
	public boolean isDlDistReqExists(@Param("sysSeq") Long sysSeq);
//	
	
	@Query("SELECT CASE  WHEN count(dlDistModel)> 0 THEN true ELSE false END FROM DlDistRequestModel dlDistModel WHERE dlDistModel.trxPbAmdSysSeq = :sysSeq And dlDistModel.rqstType =  1 and ( CASE WHEN dlDistModel.isCmptd IS NULL Then 0 Else dlDistModel.isCmptd End) = 0 ")
	public boolean isRequiredDlDistReqInCompltExists(@Param("sysSeq") Long sysSeq);
	
	
	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoghtGridDto "
//			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv,pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
//			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
//			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
//			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
//			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
//			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
//			+"JOIN DlDistRequestModel dlDistReq ON pbAmd.sysSeq = dlDistReq.trxPbSysSeq "
//			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
//	
//	public Page<PartBoghtGridDto> fetchPartBoughtGridForPendingDistReq(@Param("usrSysSeq") Long usrSysSeq,
//			Pageable pageable);
//	
//	
//	
//	 
////  "WHERE pbAmd.status IN (10,20) " +
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoghtGridDto "
//			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv,pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
//			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
//			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
//			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
//			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
//			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
//			+ "WHERE pbAmd.secStatus IN :statusList AND pbAmd.isBidDeal = 1 "
//			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
//	
//	public Page<PartBoghtGridDto> fetchPartBoughtGridByFolderIDForBid(@Param("statusList") List<Long> statusList,@Param("usrSysSeq") Long usrSysSeq,
//			Pageable pageable);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoghtGridDto "
//			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv,pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
//			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
//			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
//			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
//			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
//			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
//			+ "WHERE pbAmd.bidTrxSysSeq = :pvlSysSeq AND pbAmd.isBidDeal = 0 AND pbAmd.isDetached = :isDetached "
//			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
//	
//	public Page<PartBoghtGridDto> fetchPartBoughtGridByBidSysSeq(@Param("pvlSysSeq") long pvlSysSeq,@Param("usrSysSeq") Long usrSysSeq,@Param("isDetached") int isDetached,
//			Pageable pageable);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoghtGridDto "
//			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv,pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
//			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
//			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
//			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END , "
//			+ "CASE WHEN (dist.status NOT IN :allowedDists OR dist.status IS NULL)  THEN 1 ELSE 0 END ) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
//			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
//			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq "
//			+ "LEFT JOIN DistributionModel dist ON dist.trxPbSysSeq = pbAmd.sysSeq "
//			+ "WHERE pbAmd.secStatus IN :statusList AND pbAmd.isBidDeal = 1 "
//			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
//	
//	public Page<PartBoghtGridDto> fetchPartBoughtGridByFolderIDForLinkedToBid(@Param("statusList") List<Long> statusList,@Param("usrSysSeq") Long usrSysSeq,
//			List<Integer> allowedDists, Pageable pageable);
//
//	@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransactionGridDto "
//			+ "(trx.sysSeq, trx.maxTrxAmount, trx.maxTrxAmountCv, trx.amount, trx.amountCv,trx.branchSysSeq, br.siteName, trx.ccySysSeq, ccy.ccyCode,"
//			+ "trx.contrRefNo, trx.cpSysSeq, cp.cbcode, cp.cbname, trx.cuSysSeq, cu.cuName, trx.dcrSysSeq, dcr.ctryName,"
//			+ "trx.leSysSeq, le.leName, trx.matDate, trx.origStDate, trx.tfsRefNo, trx.trxType, trx.status, st.statusDescr,"
//			+ "trx.isBidDeal,CASE WHEN (trx.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, trx.isDetached, trx.isInterfaceDeal, trx.secStatus, secst.statusDescr, CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, CASE WHEN ((dlm.trxSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END , "
//			+ "CASE WHEN (dist.status IN (590,610) OR dist.status IS NULL)  THEN 1 ELSE 0 END ) "
//			+ "FROM TransactionModel trx JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
//			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
//			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
//			+ "LEFT JOIN DistributionModel dist ON dist.trxSysSeq = trx.sysSeq "
//			+ "WHERE trx.secStatus IN :statusList AND trx.isBidDeal = 1  " // OR ea.excessFor =:excessFor
//			+ "ORDER BY cp.cbname, trx.contrRefNo")
//	// TODO: folderID and userID needs to be translated used later (Through Dynamic
//	// Criteria Queries)
//	public Page<TransactionGridDto> fetchTransactionGridByFolderIDForLinkedToBid(@Param("statusList") List<Long> statusList, @Param("usrSysSeq") Long usrSysSeq,
//			Pageable pageable);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoghtGridDto "
//			+ "(pbAmd.sysSeq, pbAmd.balAmount, pbAmd.balAmountCv,pbAmd.purchaseAmount, pbAmd.purchaseAmountCv, pbAmd.branchSysSeq, br.siteName, pbAmd.ccySysSeq, ccy.ccyCode,"
//			+ "pbAmd.contrRefNo, pbAmd.cpSysSeq, cp.cbcode, cp.cbname, pbAmd.cuSysSeq, cu.cuName, pbAmd.dcrSysSeq, dcr.ctryName,"
//			+ "pbAmd.leSysSeq, le.leName, pbAmd.matDate, pbAmd.origPurchaseDate, pbAmd.tfsRefNo, pbAmd.trxType, pbAmd.status, st.statusDescr,"
//			+ "pbAmd.isBidDeal,  CASE WHEN (pbAmd.isBidDeal = 1) THEN 'Bid' ELSE 'Credit' END, pbAmd.isDetached, pbAmd.isInterfaceDeal, pbAmd.secStatus, secst.statusDescr) "
//			+ "FROM PartBoughtAmmendmentModel pb JOIN pbAmd.bookingBranch br JOIN pbAmd.currency ccy "
//			+ "JOIN pbAmd.counterParty cp JOIN pbAmd.dcr dcr JOIN pbAmd.controllingUnit cu "
//			+ "JOIN pbAmd.legalEntity le JOIN pbAmd.statusModel st JOIN pbAmd.secondaryStatusModel secst JOIN ExcessApprovalRequestModel ea ON pbAmd.sysSeq = ea.trxPbSysSeq "
//			+ "WHERE ea.status IN :statusList AND ea.excessFor =:excessFor "
//			+ "ORDER BY cp.cbname, pbAmd.contrRefNo ")
//			
//	public Page<PartBoghtGridDto> fetchPartBoughtGridByExcessFor(@Param("statusList") List<Integer> statusList,@Param("excessFor") int excessFor,Pageable pageable);
//	
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoughtValidationAndComputationDto "
//			+ "(trx.sysSeq, trx.amount, trx.amountCv, trx.purchaseAmount, trx.purchaseAmountCv, trx.prodSysSeq, trx.cpSysSeq, "
//			+ "trx.stDate, trx.expDate, trx.purchaseDate, trx.matDate, trx.versionNo, trx.status) FROM PartBoughtAmmendmentModel trx "
//			+ "WHERE trx.sysSeq = :partBoughtId ")
//	public PartBoughtValidationAndComputationDto findByPartBoughtId(@Param("partBoughtId") Long transId);
//	
//	/**
//	 * This method fills the Dto for Distribution basic info for Enter new distribution for PB.
//	 * @param transPBId
//	 * @return
//	 * @see com.corrtec.corrrisk.partbought.PartBoughtDistributionDto
//	 */
//
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoughtDistributionDto "
//			+ "(trx_PB.sysSeq, trx_PB.contrRefNo,  secst.statusDescr, trx_PB.cpSysSeq, cp.cbname, trx_PB.prodSysSeq, "
//			+ " product.productName, CASE WHEN (product.productCategory =1) THEN 'UnFunded' ELSE 'Funded' END , "
//			+ "trx_PB.gdsSysSeq, goods.gdsName, trx_PB.maxTrxAmount, trx_PB.maxTrxAmountCv,  trx_PB.sellerRefNo, "
//			+ " trx_PB.tfsRefNo, trx_PB.sellerCpSysSeq, sCP.cbcode, sCP.cbname, trx_PB.origPurchaseDate, trx_PB.purchaseDate, "
//			+ " trx_PB.purchaseMatDate, trx_PB.purchaseAmount, trx_PB.purchaseAmountCv, trx_PB.balAmount, trx_PB.balAmountCv, "
//			+ " trx_PB.ccySysSeq, ccy.ccyCode, ccy.avgRate, br.sysSeq, trx_PB.branchSysSeq, trx_PB.status, trx_PB.incdntDlIndctr, trx_PB.secStatus, trx_PB.isBidDeal, trx_PB.trxType) "
//			+ "FROM PartBoughtAmmendmentModel trx_PB JOIN trx_PB.statusModel st  JOIN trx_PB.secondaryStatusModel secst JOIN trx_PB.counterParty cp JOIN trx_PB.product product "
//			+ "JOIN trx_PB.sellerCounterParty sCP JOIN trx_PB.currency ccy LEFT JOIN trx_PB.goods goods JOIN trx_PB.bookingBranch br "
//			+ "WHERE trx_PB.sysSeq = :transPBId ")
//	public PartBoughtDistributionDto fetchPartBoughtDistributionDto(@Param("transPBId") Long transPBId);
//	
	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trx.sysSeq, trx.versionNo) "
			+ "FROM PartBoughtAmmendmentModel trx WHERE trx.sysSeq = :partBoughtAmdId")
	public VersionCheckingDto fetchPrntDealVersionForConcurrencyCheck(@Param("partBoughtAmdId") Long prntDealSysSeq);
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.versionNo =:currVersionNo + 1 "
			+ "WHERE trx.sysSeq = :partBoughtAmdId AND trx.versionNo = :currVersionNo")
	public int updatePrntDealVersionForChildUpates(@Param("partBoughtAmdId") Long prntDealSysSeq,
			@Param("currVersionNo") int prntDealCurVersionNo);
//	
//	/////////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//    List<TransLACDto> getPartBoughtLAC(@Param("firstName") long firstName);
//	//////////////////////////////////////////////////////////////////////////////
//	
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//    List<DealAllCommentRestrictionDto> getDealLimitCommentRestriction(@Param("firstName") long firstName,@Param("leSysSeq") long leSysSeq);
//	
//	/////////////////////////////////////////////////////////////////////////
//
//	/////////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//    List<DealLimitGlobalPositionDto> getLimitGlobalPosition(@Param("firstName") long firstName);
//	
//	/////////////////////////////////////////////////////////////////////////		
//	
//	PartBoughtAmmendmentModel findBySysSeq(Long sysSeq);
//	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatus(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status);
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel pba SET pba.isMerged = 1 WHERE pba.sysSeq = :pbaSysSeq")
	public int updatePartBoughtAmendIsMerged(@Param("pbaSysSeq") Long pbaSysSeq);
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatus(@Param("transId") Long prntDealSysSeq,
			@Param("status") long status);
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.lstActnStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateLstActnStatus(@Param("transId") Long prntDealSysSeq,
			@Param("status") long status);
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.status =:status,trx.secStatus =:secStatus,trx.lstActnStatus =:lstActnStatus "
			+ "WHERE trx.sysSeq = :transId")
	public int updateAllStatuses(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status,@Param("secStatus") long secStatus,@Param("lstActnStatus") long lstActnStatus);
	
	
	@Query("SELECT trxPbAmd.sysSeq "
			+ "FROM PartBoughtAmmendmentModel trxPbAmd WHERE trxPbAmd.parentPbSysSeq = :parentPbId and trxPbAmd.isMerged = 0 ")
	public List<Long> getUnMergedAmendlistByPrntSysSeq(@Param("parentPbId") Long parentPbId);
	
	
//
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trxPb SET trxPb.isApprStp = 1, trxPb.appValDate = trxPb.purchaseMatDate WHERE trxPb.sysSeq = :transId")
//	public int updateAutoAppFlagAndValidityDate(@Param("transId") Long dealSysSeq);
//	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trxPb SET trxPb.isResrvLmt = :value WHERE trxPb.sysSeq = :transId")
	public int updateIsReserveLimit(@Param("transId") Long dealSysSeq,int value);
	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoughtStatusListDto (mnu.stsList) "
//			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
//	public PartBoughtStatusListDto getStatusListByMenuSysSeq(@Param("menuSysSeq") Integer menuSysSeq );
//	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (trx.sysSeq, trx.lstActnStatus) "
//			+ "FROM PartBoughtAmmendmentModel trx WHERE trx.sysSeq = :transId")
//	public VersionCheckingDto fetchPrntDealLstActnStatus(@Param("transId") Long prntDealSysSeq);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.paymenteffect.PaymentEffectDto "
//			+ "(cast(:paymentSysSeq as long) as paymentSysSeq,"
//			+ " cast(null as long)  as trxSysSeq, "
//			+ "trx.sysSeq  as partBoughtSysSeq , "
//			+ "cast(null as long) as collSysSeq, "
//			+ " cast(null as long) as guarSysSeq,"
//			+ "cast(null as long) as distSysSeq, "
//			+ " trx.sysSeq as dealSysSeq, "
//			+ " trx.contrRefNo as dealContractRefNo, "
//			+ " 3L as dealTypeSysSeq, "
//			+"(trx.balAmount - CASE WHEN (trx.appDistEffect IS NULL) THEN 0.0 ELSE trx.appDistEffect END ) as beforePaymentExpAmt , "
//			+ "(trx.balAmountCv - CASE WHEN (trx.appDistEffectCv IS NULL) THEN 0.0 ELSE trx.appDistEffectCv END ) as beforePaymentExpAmtCV, "
//			+"((trx.balAmount - CASE WHEN (trx.appDistEffect IS NULL) THEN 0.0 ELSE trx.appDistEffect END ) * ( pm.paymentAmt / trx.balAmount) * cast(:percentage as double)) as reduceByAmt,"
//			+ " ((trx.balAmountCv- CASE WHEN (trx.appDistEffectCv IS NULL) THEN 0.0 ELSE trx.appDistEffectCv END  ) * ( pm.paymentAmt / trx.balAmount) * cast(:percentage as double)) as reduceByAmtCV, "
//			+"((trx.balAmount - CASE WHEN (trx.appDistEffect IS NULL) THEN 0.0 ELSE trx.appDistEffect END ) * (1.0 - ( pm.paymentAmt / trx.balAmount)) * cast(:percentage as double)) as afterPaymentExpAmt,"
//			+ " ((trx.balAmountCv - CASE WHEN (trx.appDistEffect IS NULL) THEN 0.0 ELSE trx.appDistEffect END  ) * (1.0 - ( pm.paymentAmt / trx.balAmount))* cast(:percentage as double)) as afterPaymentExpAmtCV, "
//			+ "trx.sysSeq as parentDealSysSeq,"
//			+ " trx.balAmount as dealBalanceAmt, "
//			+ "trx.balAmountCv as dealBalanceAmtCV, "
//			+ "pm.paymentAmt as paymentAmt,pm.paymentAmtCV as paymentAmtCV, "
//			+ "(trx.balAmount - pm.paymentAmt) as afterDealBalanceAmt, "
//			+ "(trx.balAmountCv - pm.paymentAmtCV) as afterDealBalanceAmtCV, "
//			+ "trx.ccySysSeq as ccySysSeq, "
//			+ "cm.ccyCode as ccyCode , "
//			+ "trx.ccyRate as ccyRate) "
//			+ " FROM PartBoughtAmmendmentModel trx INNER JOIN PaymentModel pm ON trx.sysSeq = pm.partBoughtSysSeq "
//			+ " INNER JOIN  CurrencyModel cm ON cm.sysSeq = trx.ccySysSeq  "
//			+ " WHERE trx.sysSeq = :prntTransactionSysSeq And pm.sysSeq = :paymentSysSeq")
//	List<PaymentEffectDto> getPaymentEffectDtoFromPartBought(long paymentSysSeq,@Param("prntTransactionSysSeq") Long prntTransactionSysSeq,double percentage);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoughtDetailDto "
//			+ "(trx.sysSeq, "
//			+ "trx.balAmount, trx.balAmountCv, "
//			+ "trx.versionNo, "
//			+ "trx.leSysSeq ) "
//			+ "FROM PartBoughtAmmendmentModel trx  "
//			+ "WHERE trx.sysSeq = :pbId ")
//	public PartBoughtDetailDto getPBAmountFromPartBought(@Param("pbId") Long pbId);
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trx "
//			+ "SET trx.appDistEffect = CASE WHEN trx.appDistEffect is NULL THEN  cast(0.0 as double) ELSE trx.appDistEffect END + cast(:distBalAmt as double), "
//			+ "trx.appDistEffectCv =  CASE WHEN trx.appDistEffectCv is NULL THEN  cast(0.0 as double) ELSE trx.appDistEffectCv END + cast(:distBalAmtCv as double) "
//			+ "WHERE trx.sysSeq = :transId ")
//	public int blockAppDistEffect(@Param("transId") Long prntDealSysSeq,@Param("distBalAmt") BigDecimal distBalAmt,@Param("distBalAmtCv") BigDecimal distBalAmtCv);
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.appDistEffect = CASE WHEN trx.appDistEffect is NULL THEN  cast(0.0 as double) ELSE trx.appDistEffect END - cast(:distBalAmt as double), "
//			+ "trx.appDistEffectCv = CASE WHEN trx.appDistEffectCv is NULL THEN  cast(0.0 as double) ELSE trx.appDistEffectCv END - cast(:distBalAmtCv as double)"
//			+ "WHERE trx.sysSeq = :transId ")
//	public int unBlockAppDistEffect(@Param("transId") Long trxSysSeq,@Param("distBalAmt") BigDecimal distBalAmt,@Param("distBalAmtCv") BigDecimal distBalAmtCv);
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.balAmount = trx.balAmount *  (1 - cast(:paymentPercentage as double)), "
//			+ "trx.balAmountCv = trx.balAmountCv *  (1 - cast(:paymentPercentage as double)), "
//			+ "trx.appDistEffect = trx.appDistEffect *  (1 - cast(:paymentPercentage as double)), "
//			+ "trx.appDistEffectCv = trx.appDistEffectCv *  (1 - cast(:paymentPercentage as double)), "
//			+ "trx.versionNo =:currVersionNo + 1 "
//			+ "WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo ")
//	public int updateDealBalanceAndEffectsFromPayment(@Param("transId") Long SysSeq,
//			@Param("currVersionNo") int prntDealCurVersionNo,@Param("paymentPercentage") double paymentPercentage);
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.balAmount = trx.balAmount - :reduceByAmount, "
//			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV, "
//			+ "trx.postedPaymentAmt = trx.postedPaymentAmt + :reduceByAmount , "
//			+ "trx.postedPaymentAmtCv = trx.postedPaymentAmtCv + :reduceByAmountCV , "
////			+ "trx.appDistEffect = trx.appDistEffect - :reduceByAmount, "
////			+ "trx.appDistEffectCv = trx.appDistEffectCv - :reduceByAmountCV, "
//			+ "trx.versionNo =:currVersionNo + 1 "
//			+ "WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo ")
//	public int updateDealBalanceAndEffectsFromPayment(@Param("transId") Long SysSeq,
//			@Param("currVersionNo") int prntDealCurVersionNo,@Param("reduceByAmount") BigDecimal reduceByAmount,
//			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trx "
//			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount, "
//			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV, "
//			+ "trx.bidDetchAmount = trx.bidDetchAmount + :reduceByAmount , "
//			+ "trx.bidDetchAmountCv = trx.bidDetchAmountCv + :reduceByAmountCV , "
//			+ "trx.bidInprocessAmount = (CASE WHEN trx.bidInprocessAmount IS NOT NULL THEN trx.bidInprocessAmount ELSE 0 END) - :reduceByAmount,"
//			+ "trx.bidInprocessAmountCv = (CASE WHEN trx.bidInprocessAmountCv IS NOT NULL THEN trx.bidInprocessAmountCv ELSE 0 END) - :reduceByAmountCV, "
//			+ "trx.versionNo =:currVersionNo + 1 "
//			+ "WHERE trx.sysSeq = :transId AND trx.versionNo = :currVersionNo ")
//	public int updateBidDealBalanceAndDetachAmount(@Param("transId") Long SysSeq,
//			@Param("currVersionNo") int prntDealCurVersionNo,@Param("reduceByAmount") BigDecimal reduceByAmount,
//			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel pb SET "
//			+ "pbAmd.bidInprocessAmount = :bidInprocessAmount, "
//			+ "pbAmd.bidInprocessAmountCv = :bidInprocessAmountCv "
//			+ "WHERE pbAmd.sysSeq = :bidTrxSysSeq AND pbAmd.versionNo = :pviVersionNo ")
//	public int updateBidInProcessAmount(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
//			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
//			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv, 
//			@Param("pviVersionNo")int pviVersionNo);
//	
//	
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.partbought.PartBoughtBidLookupDto "
//			+ "(pbAmd.sysSeq, pbAmd.bidDetchAmount, pbAmd.bidDetchAmountCv, pbAmd.bidInprocessAmount, pbAmd.bidInprocessAmountCv, pbAmd.purchaseAmount, pbAmd.purchaseAmountCv ) "
//			+ "FROM PartBoughtAmmendmentModel pb "
//			+"WHERE pbAmd.sysSeq =:sysSeq")
//	public PartBoughtBidLookupDto getBidSummary(@Param("sysSeq") Long bidTrxSysSeq);
//	
////	@Modifying
////	@Query("UPDATE PartBoughtAmmendmentModel pb SET pbAmd.bidDetchAmount =:bidDetchAmount, pbAmd.bidDetchAmountCv =:bidDetchAmountCv, pbAmd.bidInprocessAmount =:bidInprocessAmount, pbAmd.bidInprocessAmountCv	=:bidInprocessAmountCv "
////			+ "WHERE pbAmd.sysSeq = :bidTrxSysSeq")
////	public int updateBidTrxData(@Param("bidTrxSysSeq") Long bidTrxSysSeq, 
////			@Param("bidDetchAmount") BigDecimal bidDetchAmount, 
////			@Param("bidDetchAmountCv") BigDecimal bidDetchAmountCv, 
////			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount, 
////			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
//	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel pbAmd SET "
			+ " pbAmd.bidInprocessAmount = pbAmd.bidInprocessAmount + :bidInprocessAmount,"
			+ " pbAmd.bidInprocessAmountCv = pbAmd.bidInprocessAmountCv + :bidInprocessAmountCv "
			+ "WHERE pbAmd.sysSeq = :bidTrxSysSeq")
	public int addBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq, 
			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount, 
			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel pb "
//			+ "SET "
//			//+ "pbAmd.bidDetchAmount = pbAmd.bidDetchAmount + :bidInprocessAmount,"
//			//+ " pbAmd.bidDetchAmountCv = pbAmd.bidDetchAmountCv + :bidInprocessAmountCv,"
//			+ " pbAmd.bidInprocessAmount = pbAmd.bidInprocessAmount - :bidInprocessAmount,"
//			+ " pbAmd.bidInprocessAmountCv = pbAmd.bidInprocessAmountCv - :bidInprocessAmountCv,"
//			+ " pbAmd.isDetached = 1 "
//			+ "WHERE pbAmd.sysSeq = :bidTrxSysSeq")
//	public int addBidDetach(@Param("bidTrxSysSeq") Long bidTrxSysSeq, 
//			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount, 
//			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
//	
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel pb SET "
//			+ " pbAmd.isDetached = 1 "
//			+ "WHERE pbAmd.sysSeq = :creditTrxSysSeq")
//	public int setCreditDetached(@Param("creditTrxSysSeq") Long creditTrxSysSeq);
//	
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel pb SET "
//			+ " pbAmd.bidInprocessAmount = (CASE WHEN pbAmd.bidInprocessAmount IS NOT NULL THEN pbAmd.bidInprocessAmount ELSE 0 END) - :bidInprocessAmount,"
//			+ " pbAmd.bidInprocessAmountCv = (CASE WHEN pbAmd.bidInprocessAmountCv  IS NOT NULL THEN pbAmd.bidInprocessAmountCv  ELSE 0 END) - :bidInprocessAmountCv "
//			+ "WHERE pbAmd.sysSeq = :bidTrxSysSeq")
//	public int removeBidInProcess(@Param("bidTrxSysSeq") Long bidTrxSysSeq,
//			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount,
//			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
//	
//
	@Query("SELECT CASE  WHEN count(dist)> 0 THEN true ELSE false END FROM DistributionModel dist WHERE dist.trxPbSysSeq = :sysSeq")
	public boolean isDistExists(@Param("sysSeq") Long sysSeq);
////	@Modifying
////	@Query("UPDATE PartBoughtAmmendmentModel pb SET pbAmd.bidDetchAmount =:bidDetchAmount, pbAmd.bidDetchAmountCv =:bidDetchAmountCv, pbAmd.bidInprocessAmount =:bidInprocessAmount, pbAmd.bidInprocessAmountCv	=:bidInprocessAmountCv "
////			+ "WHERE pbAmd.sysSeq = :bidTrxSysSeq")
////	public int updateBidPbData(@Param("bidTrxSysSeq") Long bidTrxSysSeq, 
////			@Param("bidDetchAmount") BigDecimal bidDetchAmount, 
////			@Param("bidDetchAmountCv") BigDecimal bidDetchAmountCv, 
////			@Param("bidInprocessAmount") BigDecimal bidInprocessAmount, 
////			@Param("bidInprocessAmountCv") BigDecimal bidInprocessAmountCv);
//	
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (pbAmd.sysSeq, pbAmd.counterParty.cbcode, "
//			+ "pbAmd.trxType, pbAmd.maxTrxAmount, pbAmd.bookingBranch.siteCode, pbAmd.contrRefNo, pbAmd.counterParty.cbname, "
//			+ "pbAmd.dcr.ctryCode, pbAmd.icr.ctryCode, pbAmd.matDate, pbAmd.secStatus, pbAmd.currency.ccyCode, pbAmd.secondaryStatusModel.statusDescr, "
//			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
//			+ "CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END"
//			+ ") "
//			+ "FROM PartBoughtAmmendmentModel pb LEFT JOIN pbAmd.icr LEFT JOIN DealLockModel dlm ON pbAmd.sysSeq = dlm.trxPbSysSeq " 
//			+ "WHERE (CASE WHEN pbAmd.contrRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.contrRefNo)  END) LIKE "
//			+ "(CASE WHEN :contrRefNo IS NOT NULL THEN (CASE WHEN :contrRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:contrRefNo ,'%')) "
//			+ "WHEN :contrRefNoOptions = 'SW' THEN UPPER(CONCAT(:contrRefNo ,'%')) END) ELSE "
//			+ "(CASE WHEN pbAmd.contrRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.contrRefNo)  END) END)"
//			+ "AND (CASE WHEN pbAmd.sellerRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.sellerRefNo)  END) LIKE "
//			+ "(CASE WHEN :sellerRefNo IS NOT NULL THEN (CASE WHEN :sellerRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:sellerRefNo ,'%')) "
//			+ "WHEN :sellerRefNoOptions = 'SW' THEN UPPER(CONCAT(:sellerRefNo ,'%')) END) ELSE (CASE WHEN pbAmd.sellerRefNo IS NULL "
//			+ "THEN '%^' ELSE UPPER(pbAmd.sellerRefNo)  END) END)"
//			+ "AND (CASE WHEN pbAmd.tfsRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.tfsRefNo)  END) LIKE "
//			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) "
//			+ "WHEN :tfsRefNoOptions = 'SW' THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN pbAmd.tfsRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.tfsRefNo)  END) END)"			
//			+ "AND (CASE WHEN pbAmd.othRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.othRefNo)  END) LIKE "
//			+ "(CASE WHEN :othRefNo IS NOT NULL THEN (CASE WHEN :othRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:othRefNo ,'%')) "
//			+ "WHEN :othRefNoOptions = 'SW' THEN UPPER(CONCAT(:othRefNo ,'%')) END) ELSE (CASE WHEN pbAmd.othRefNo IS NULL THEN '%^' ELSE UPPER(pbAmd.othRefNo)  END) END)"			
//			+ "AND (pbAmd.maxTrxAmount LIKE (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'ET' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '%' END)"
//			+ "OR pbAmd.maxTrxAmount < (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'LT' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '9999999999999999999999.99' END)"
//			+ "OR pbAmd.maxTrxAmount > (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'GT' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END)"
//			+ "OR (pbAmd.maxTrxAmount BETWEEN (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
//			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END) "
//			+ "AND (CASE WHEN :dealAmount2 IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
//			+ "THEN CONCAT('',:dealAmount2 ,'') END) ELSE '9999999999999999999999.99' END))) "		
//			+ "AND ((CASE WHEN pbAmd.dcrSysSeq IS NULL THEN 1L ELSE pbAmd.dcrSysSeq END) = "
//			+ "(CASE WHEN :dcrV = 1 THEN pbAmd.dcrSysSeq ELSE (CASE WHEN pbAmd.dcrSysSeq IS NULL THEN 1L ELSE pbAmd.dcrSysSeq END) END)) "
//			+ "AND ((CASE WHEN pbAmd.icrSysSeq IS NULL THEN 1L ELSE pbAmd.icrSysSeq END) = "
//			+ "(CASE WHEN :icrV = 1 THEN pbAmd.icrSysSeq ELSE (CASE WHEN pbAmd.icrSysSeq IS NULL THEN 1L ELSE pbAmd.icrSysSeq END) END)) "			
//			+ "AND (((CASE WHEN pbAmd.matDate IS NULL THEN CURRENT_DATE ELSE pbAmd.matDate END) = "
//			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'ET' THEN :matDate ELSE "
//			+ "(CASE WHEN pbAmd.matDate IS NULL THEN CURRENT_DATE ELSE pbAmd.matDate END) END)) "
//			+ "AND ((CASE WHEN pbAmd.matDate IS NULL THEN :allLesserDate ELSE pbAmd.matDate END) < " 
//			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'LT' THEN :matDate ELSE "
//			+ "(:allGreaterDate) END)) "
//			+ "AND ((CASE WHEN pbAmd.matDate IS NULL THEN :allGreaterDate ELSE pbAmd.matDate END) > "
//			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'GT' THEN :matDate ELSE "
//			+ "(:allLesserDate) END)) "
//			+ "AND (pbAmd.matDate BETWEEN (CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate ELSE :allLesserDate  END) AND "
//			+ "(CASE WHEN :matDate2 IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate2 ELSE :allGreaterDate  END) ) ) "
//			+ "AND (((CASE WHEN pbAmd.origStDate IS NULL THEN CURRENT_DATE ELSE pbAmd.origStDate END) = "
//			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'ET' THEN :originalOpeningDate ELSE "
//			+ "(CASE WHEN pbAmd.origStDate IS NULL THEN CURRENT_DATE ELSE pbAmd.origStDate END) END)) "
//			+ "AND ((CASE WHEN pbAmd.origStDate IS NULL THEN :allLesserDate ELSE pbAmd.origStDate END) < " 
//			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'LT' THEN :originalOpeningDate ELSE "
//			+ "(:allGreaterDate) END)) "
//			+ "AND ((CASE WHEN pbAmd.origStDate IS NULL THEN :allGreaterDate ELSE pbAmd.origStDate END) > "
//			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'GT' THEN :originalOpeningDate ELSE "
//			+ "(:allLesserDate) END)) "
//			+ "AND (pbAmd.origStDate BETWEEN (CASE WHEN :originalOpeningDate IS NOT NULL "
//			+ "AND :originalOpeningDateOptions = 'BW' THEN :originalOpeningDate ELSE :allLesserDate  END) AND "
//			+ "(CASE WHEN :originalOpeningDate2 IS NOT NULL AND :originalOpeningDateOptions = 'BW' "
//			+ "THEN :originalOpeningDate2 ELSE :allGreaterDate  END) ) ) "			
//			+ "AND (((CASE WHEN pbAmd.stDate IS NULL THEN CURRENT_DATE ELSE pbAmd.stDate END) = "
//			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'ET' THEN :openingDate ELSE "
//			+ "(CASE WHEN pbAmd.stDate IS NULL THEN CURRENT_DATE ELSE pbAmd.stDate END) END)) "
//			+ "AND ((CASE WHEN pbAmd.stDate IS NULL THEN :allLesserDate ELSE pbAmd.stDate END) < " 
//			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'LT' THEN :openingDate ELSE "
//			+ "(:allGreaterDate) END)) "
//			+ "AND ((CASE WHEN pbAmd.stDate IS NULL THEN :allGreaterDate ELSE pbAmd.stDate END) > "
//			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'GT' THEN :openingDate ELSE "
//			+ "(:allLesserDate) END)) "
//			+ "AND (pbAmd.stDate BETWEEN (CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'BW' "
//			+ "THEN :openingDate ELSE :allLesserDate  END) AND "
//			+ "(CASE WHEN :openingDate2 IS NOT NULL AND :openingDateOptions = 'BW' THEN :openingDate2 ELSE :allGreaterDate  END) ) ) "				
//			+ "AND ((CASE WHEN pbAmd.isBidDeal IS NULL THEN -1 ELSE pbAmd.isBidDeal END) = "
//			+ "(CASE WHEN :bid = 1 THEN 1 ELSE (CASE WHEN pbAmd.isBidDeal IS NULL THEN -1 ELSE pbAmd.isBidDeal END) END)) "
//			+ "AND ((CASE WHEN pbAmd.isBidDeal IS NULL THEN -1 ELSE pbAmd.isBidDeal END) = "
//			+ "(CASE WHEN :credit = 1 THEN 0 ELSE (CASE WHEN pbAmd.isBidDeal IS NULL THEN -1 ELSE pbAmd.isBidDeal END) END)) "			
//            + "AND (CASE WHEN pbAmd.currency.sysSeq IS NULL THEN 1L ELSE pbAmd.currency.sysSeq END) = "
//			+ "(CASE WHEN :ccySysSeq IS NOT NULL THEN :ccySysSeq ELSE (CASE WHEN pbAmd.currency.sysSeq IS NULL THEN 1L ELSE pbAmd.currency.sysSeq END) END) "
//			+ "AND (CASE WHEN pbAmd.product.sysSeq IS NULL THEN 1L ELSE pbAmd.product.sysSeq END) = "
//			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN pbAmd.product.sysSeq IS NULL THEN 1L ELSE pbAmd.product.sysSeq END) END) "            
//			+ "AND (CASE WHEN pbAmd.bookingBranch.sysSeq IS NULL THEN 1L ELSE pbAmd.bookingBranch.sysSeq END) = "
//			+ "(CASE WHEN :branchSysSeq IS NOT NULL THEN :branchSysSeq ELSE (CASE WHEN pbAmd.bookingBranch.sysSeq IS NULL THEN 1L ELSE pbAmd.bookingBranch.sysSeq END) END) "
//			+ "AND (CASE WHEN pbAmd.counterParty.sysSeq IS NULL THEN 1L ELSE pbAmd.counterParty.sysSeq END) = "
//			+ "(CASE WHEN :cpSysSeq IS NOT NULL THEN :cpSysSeq ELSE (CASE WHEN pbAmd.counterParty.sysSeq IS NULL THEN 1L ELSE pbAmd.counterParty.sysSeq END) END) "
//			+ "AND (CASE WHEN pbAmd.dcr.sysSeq IS NULL THEN 1L ELSE pbAmd.dcr.sysSeq END) = "
//			+ "(CASE WHEN :ctrySysSeq IS NOT NULL THEN :ctrySysSeq ELSE (CASE WHEN pbAmd.dcr.sysSeq IS NULL THEN 1L ELSE pbAmd.dcr.sysSeq END) END) "
//			+ "AND (CASE WHEN pbAmd.goods.sysSeq IS NULL THEN 1L ELSE pbAmd.goods.sysSeq END) = "
//			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN pbAmd.goods.sysSeq IS NULL THEN 1L ELSE pbAmd.goods.sysSeq END) END) "
//			+ "AND (CASE WHEN pbAmd.beneficiary.sysSeq IS NULL THEN 1L ELSE pbAmd.beneficiary.sysSeq END) = "
//			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN pbAmd.beneficiary.sysSeq IS NULL THEN 1L ELSE pbAmd.beneficiary.sysSeq END) END) "
//			+ "AND :status LIKE CASE WHEN :status <> ',1,1,' THEN CONCAT('%,',pbAmd.secStatus ,',%') ELSE :status END "			
//			+ "")
//	List<GlobalSearchGridDto> getGLobalSearchGridPartBought(
//		     @Param("contrRefNo") String contrRefNo,
//			 @Param("contrRefNoOptions") String contrRefNoOptions,
//			 @Param("sellerRefNo") String sellerRefNo,
//			 @Param("sellerRefNoOptions") String sellerRefNoOptions,
//			 @Param("tfsRefNo") String tfsRefNo,
//			 @Param("tfsRefNoOptions") String tfsRefNoOptions,
//			 @Param("othRefNo") String othRefNo,
//			 @Param("othRefNoOptions") String othRefNoOptions,
//			 @Param("dealAmount") BigDecimal dealAmount,
//			 @Param("dealAmount2") BigDecimal dealAmount2,
//			 @Param("dealAmountOptions") String dealAmountOptions,
//			 @Param("dcr") Boolean dcr,
//			 @Param("dcrV") Integer dcrV,
//			 @Param("icr") Boolean icr,
//			 @Param("icrV") Integer icrV,
//			 @Param("originalOpeningDate") Date originalOpeningDate,
//			 @Param("originalOpeningDate2") Date originalOpeningDate2,
//			 @Param("originalOpeningDateOptions") String originalOpeningDateOptions,
//			 @Param("openingDate") Date openingDate,
//			 @Param("openingDate2") Date openingDate2,
//			 @Param("openingDateOptions") String openingDateOptions,
//			 @Param("matDate") Date matDate,
//			 @Param("matDate2") Date matDate2,
//			 @Param("matDateOptions") String matDateOptions,
//			 @Param("bid") Integer bid,
//			 @Param("credit") Integer credit,
//			 @Param("status") String status,
//			 @Param("ccySysSeq") Long ccySysSeq,
//			 @Param("branchSysSeq") Long branchSysSeq,
//			 @Param("cpSysSeq") Long cpSysSeq,
//			 @Param("ctrySysSeq") Long ctrySysSeq,
//			 @Param("prodSysSeq") Long prodSysSeq,
//			 @Param("gdsSysSeq") Long gdsSysSeq,
//			 @Param("beneSysSeq") Long beneSysSeq,
//			 @Param("allLesserDate") Date allLesserDate,
//			 @Param("allGreaterDate") Date allGreaterDate,
//			 @Param("usrSysSeq") Long usrSysSeq
//			);
//
//	@Query("SELECT NEW com.corrtec.corrrisk.daa.common.DAADealInfoDto ( "
//			+ "trx.trxType, "
//			+ "trx.sysSeq, "
//			+ "trx.leSysSeq, "
//			+ "trx.balAmount, "
//			+ "trx.balAmountCv, "
//			+ "trx.purchaseAmount, "
//			+ "trx.purchaseAmountCv, "
////			+ "trx.maxTrxAmount, "
////			+ "trx.maxTrxAmountCv, "
//			// + "0.00, "
//			// + "0.00, "
//			// + "0.00, "
//			// + "0.00, "
//			+ "trx.postedPaymentAmt, "
//			+ "trx.postedPaymentAmtCv,"
//			+ "trx.bidDetchAmount, "
//			+ "trx.bidDetchAmountCv  ) "
//			+ "FROM PartBoughtAmmendmentModel trx "
//			+ "WHERE trx.sysSeq = :sysSeq ")
//	public DAADealInfoDto getDaaDealInfoDtoFromPB(Long sysSeq);
//	
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel trx "
////			+ "SET trx.balAmount = trx.balAmount - :reduceByAmount , "
////			+ "trx.balAmountCv = trx.balAmountCv - :reduceByAmountCV ,"
////			+ "trx.cumCollateralAmt = trx.cumCollateralAmt - :reduceByAmount , "
////			+ "trx.cumCollateralAmtCv = trx.cumCollateralAmtCv - :reduceByAmountCV , "
////			+ "SET trx.cumGuarantorAmt = trx.cumGuarantorAmt - :reduceByAmount , "
////			+ "trx.cumGuarantorAmtCv = trx.cumGuarantorAmtCv - :reduceByAmountCV , "
//			+ "SET trx.appDistEffect = trx.appDistEffect - :reduceByAmount , "
//			+ "trx.appDistEffectCv = trx.appDistEffectCv - :reduceByAmountCV "
////			+ "trx.versionNo =:currVersionNo + 1 "
//			+ "WHERE trx.sysSeq = :transId ")
//	public int updateDealDistEffectsFromPayment(@Param("transId") Long SysSeq,
//			@Param("reduceByAmount") BigDecimal reduceByAmount,
//			@Param("reduceByAmountCV") BigDecimal reduceByAmountCV);
//
//
//	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxPbSysSeq = :sysSeq")
//	public boolean isLockExists(@Param("sysSeq") Long sysSeq);
//	
	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentMsgTokenDto "
			+ "(pbAmd.sysSeq, appl.appName, bf.beneName, bb.siteCode, pbAmd.ccyRate, cpt.ctCode, pbAmd.contrRefNo, cp.cbname, "
			+ "dcr.ctryName, gds.gdsCode, pbAmd.totalGrosMrgn, pbAmd.expDate, pbAmd.lastShipDate, pbAmd.matDate, pbAmd.totalNetMrgn, "
			+ "pbAmd.purchaseAmount, pbAmd.balAmount, prod.productName, pbAmd.purchaseDate, scp.cbname, pbAmd.sellerRefNo, "
			+ "pbAmd.tfsRefNo, pbAmd.maxTrxAmount, pbAmd.status, pbAmd.balAmountCv, pbAmd.appValDate) "
			+ "FROM PartBoughtAmmendmentModel pbAmd LEFT JOIN pbAmd.applicant appl LEFT JOIN pbAmd.beneficiary bf "
			+ "LEFT JOIN pbAmd.bookingBranch bb LEFT JOIN pbAmd.counterPartyType cpt LEFT JOIN pbAmd.counterParty cp LEFT JOIN pbAmd.dcr dcr "
			+ "LEFT JOIN pbAmd.goods gds LEFT JOIN pbAmd.product prod LEFT JOIN pbAmd.sellerCounterParty scp LEFT JOIN pbAmd.shipmentFinalDest sfd "
			+ "LEFT JOIN pbAmd.shipmentFrom sf LEFT JOIN pbAmd.shipmentTo st LEFT JOIN pbAmd.shipmentVia sv "
			+ "WHERE pbAmd.sysSeq = :pbId ")
	public PartBoughtAmmendmentMsgTokenDto findPbFieldsForGenerateMsg(@Param("pbId") Long pbId);
//	
//	@Query(nativeQuery = true)
//	List<AppResrvDtoInterface> getApplicableReservations(@Param("dealSysSeq") long dealSysSeq, @Param("leSysSeq") long leSysSeq);
//	
//	@Query("SELECT NEW com.corrtec.corrrisk.common.ResrvSelectedDto "
//			+ "(DAAD.cbLimitDetailSysSeq, "
//			+ "DAAD.reservationSysSeq, "
//			+ "AT.sysSeq, DAAD.sysSeq) "
//			+ "FROM DAATransPartBoughtCustModel DAA  "
//			+ "JOIN DAA.daaTransPartBoughtCustDetailModel DAAD "
//			+ "JOIN DAA.dealActorModel AT "
//			+ "WHERE DAA.dealSysSeq=:dealSysSeq")			
//	public List<ResrvSelectedDto> getExistingReservatoinsCB(@Param("dealSysSeq") Long dealSysSeq);
//
//	@Query("SELECT NEW com.corrtec.corrrisk.common.ResrvSelectedDto "
//			+ "(DAAD.ctryLimitDetailSysSeq, "
//			+ "DAAD.reservationSysSeq, "
//			+ "AT.sysSeq, DAAD.sysSeq) "
//			+ "FROM DAATransPartBoughtCtryModel DAA  "
//			+ "JOIN DAA.daaTransPartBoughtCtryDetailModel DAAD "
//			+ "JOIN DAA.dealActorModel AT "
//			+ "WHERE DAA.dealSysSeq=:dealSysSeq")			
//	public List<ResrvSelectedDto> getExistingReservatoinsCtry(@Param("dealSysSeq") Long dealSysSeq);
//	
//	@Modifying
//	@Query("update DAATransPartBoughtCustDetailModel DAAD set DAAD.reservationSysSeq =:reservationSysSeq where DAAD.sysSeq=:daadSysSeq ")
//	int updateReservationsCB(@Param("daadSysSeq") Long daadSysSeq, @Param("reservationSysSeq") Long reservationSysSeq);
//	
//	@Modifying
//	@Query("update DAATransPartBoughtCtryDetailModel DAAD set DAAD.reservationSysSeq =:reservationSysSeq where DAAD.sysSeq=:daadSysSeq ")
//	int updateReservationsCtry(@Param("daadSysSeq") Long daadSysSeq, @Param("reservationSysSeq") Long reservationSysSeq);
//
//	@Query("select t.prodSysSeq from PartBoughtAmmendmentModel t where t.sysSeq=:dealSysSeq ")
//	public Long getTransProduct(@Param("dealSysSeq")long dealSysSeq);
//
//	@Query("select t.lgdSysSeq from PartBoughtAmmendmentModel t where t.sysSeq=:dealSysSeq ")
//	public Long getPartBoughtLgd(@Param("dealSysSeq")long dealSysSeq);
//	
//	/**
//	 * This query is for updating validity of approval date
//	 * 
//	 * @param prntDealSysSeq
//	 * @param appValDate
//	 * @return
//	 */
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel pb SET pbAmd.appValDate =:apprDate "
//			+ "WHERE pbAmd.sysSeq = :transId")
//	public int updateValidityOfApprovalDate(@Param("transId") Long prntDealSysSeq,
//			@Param("apprDate") Date appValDate);
//	
//	
//	@Modifying
//	@Query("UPDATE PartBoughtAmmendmentModel pb SET pbAmd.valueDate =:valueDate "
//			+ "WHERE pbAmd.sysSeq = :pbId")
//	public int updateValueDate(@Param("pbId") Long dealSysSeq,
//			@Param("valueDate") Date valueDate);
//	
	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentOptimizedDetailDto ( "
			+ " trx.sysSeq , "
			+ " trx.contrRefNo , "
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
			+ " trx.appValDate , "
			+ " trx.extMatDate , "
			+ " trx.valueDate , " 
			+ " trx.extTnrDays , "
			+ " trx.origPurchaseDate, "
			+ " trx.purchaseDate, "
			+ " trx.purchaseMatDate, "
			+ " trx.stDate, "
			+ " trx.matDate, "
			+ " trx.maxTrxAmount , "
			+ " trx.maxTrxAmountCv , "
			+ " trx.negtvTlrnce , "
			+ " trx.postvTlrnce , "
			+ " trx.amount , "
			+ " trx.amountCv , " 
			+ " trx.balAmount , "
			+ " trx.balAmountCv , "
			+ " trx.purchasePcntBought, "
			+ " trx.tolAmount, "
			+ " trx.tolAmountCv, "
			+ " trx.purchaseAmount, "
			+ " trx.purchaseAmountCv, "
			+ " trx.prevBalAmount , "
			+ " trx.prevBalAmountCv , "
			+ " trx.bidInprocessAmount , "
			+ " trx.bidInprocessAmountCv , " 
			+ " trx.bidDetchAmount , "
			+ " trx.bidDetchAmountCv , "
			+ " trx.status , "
			+ " trx.secStatus , "
			+ " trx.lstActnStatus , "
			+ " trx.versionNo ) "
			+ " FROM PartBoughtAmmendmentModel trx"
			+ " WHERE trx.sysSeq = :sysSeq ")
	public PartBoughtAmmendmentOptimizedDetailDto getPartBoughtAmmendmentOptimizedDetail(@Param("sysSeq") Long sysSeq);
//
//	/**
//	 * This method temporarily updates the PartBoughtRepository so that the invocation of JPQL
//	 * commits the upper / parent Database Transaction (and the data is written to the database).
//	 * This is required because the Rule Engine DB procedure is executed after Trx save and 
//	 * it finds the data in the database only after DB commit from Hibernate.
//	 * @param trxSysSeq Deal system sequence number.
//	 * @return Number of records
//	 * @author Asad Sheikh
//	 */
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET "
			+ " trx.status = trx.status, trx.versionNo = trx.versionNo + 1 - 2 + 1"
			+ "WHERE trx.sysSeq = :trxSysSeq")
	public int updateTempDataInPartBought(@Param("trxSysSeq") Long trxSysSeq);
	
	
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.VersionCheckingDto (pbAmd.sysSeq, pbAmd.lstActnStatus) "
			+ "FROM PartBoughtAmmendmentModel pbAmd WHERE pbAmd.sysSeq = :pbSysSeq")
	public VersionCheckingDto fetchDealLstActnStatus(@Param("pbSysSeq") Long pbSysSeq);
	
	
	
	
//	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
//			+ "(trxPb.sysSeq, trxPb.trxType, trxPb.versionNo, trxPb.isBidDeal, trxPb.isDetached, "
//			+ "trxPb.leSysSeq, trxPb.status, "
//			+ "trxPb.secStatus, trxPb.lstActnStatus, trxPb.appValDate) "
//			+ "FROM PartBoughtAmmendmentModel trxPb "
//			+ "WHERE ( ( trxPb.isBidDeal = 0 AND  trxPb.status = 560) "
//			+ "			OR ( trxPb.status in (560,590) And trxPb.isBidDeal = 1 And ( (trxPb.bidInprocessAmount is NULL or trxPb.bidInprocessAmount = 0 ) And (trxPb.bidDetchAmount is null or trxPb.bidDetchAmount = 0)  ) )"
//			+ "		 ) "
//			+ "  AND  (trxPb.appValDate IS NOT NULL And trxPb.appValDate  < CURRENT_DATE ) ")
//			/*
//			JOIN trx.bookingBranch br JOIN trx.currency ccy " 														
//			+ "JOIN trx.counterParty cp JOIN trx.dcr dcr JOIN trx.controllingUnit cu "
//			+ "JOIN trx.legalEntity le JOIN trx.statusModel st JOIN trx.secondaryStatusModel secst "
//			+ "LEFT JOIN DealLockModel dlm ON trx.sysSeq = dlm.trxSysSeq "
//			+ "LEFT JOIN DistributionModel dist ON dist.trxSysSeq = trx.sysSeq "
//			+ "WHERE trx.secStatus IN :statusList AND trx.isBidDeal = 1  " // OR ea.excessFor =:excessFor
//			+ "ORDER BY cp.cbname, trx.contrRefNo")*/
//	// TODO: folderID and userID needs to be translated used later (Through Dynamic
//	// Criteria Queries)
//	public Iterable<DealProcessDto> fetchAllPartBoughtsProcessDto();
//	
//	
//	@Query("SELECT NEW com.corrtec.springbatch.DealProcessDto "
//			+ "(trxPb.sysSeq, "
//			+ "trxPb.trxType, "
//			+ "trxPb.versionNo, "
//			+ "trxPb.isBidDeal, "
//			+ "trxPb.isDetached, "
//			+ "trxPb.leSysSeq, "
//			+ "trxPb.status, "
//			+ "trxPb.secStatus, "
//			+ "trxPb.lstActnStatus, "
//			+ "trxPb.appValDate ) "
//			+ "FROM PartBoughtAmmendmentModel trxPb "
//			+ "WHERE ( ( trxPb.status in (590) And trxPb.isBidDeal = 1 And "
//			+ "	( (trxPb.bidInprocessAmount is NULL or trxPb.bidInprocessAmount = 0 ) And (trxPb.bidDetchAmount > 0.0)  ) )) "
//			+ "  AND  (trxPb.appValDate IS NOT NULL And trxPb.appValDate  < CURRENT_DATE ) ")
//	public Iterable<DealProcessDto> fetchBidDealMaturityListProcessDto();
	@Query(nativeQuery = true)
	DetailScreenCountsDto getDetailScreenCountsTrxPbAmd(@Param("dealSysSeq") Long bidTrxSysSeq,@Param("parentPbSysSeq") Long parentPbSysSeq);
//	PartBoughtAmmendmentOptimizedDetailDto getPartBoughtAmmendmentOptimizedDetailDto(Long bidTrxSysSeq);
//	int updateBidInProcessAmount(Long bidTrxSysSeq, BigDecimal updatedBidInProcessAmount,
//			BigDecimal updatedBidInProcessAmountCv, int versionNo);
//	void removeBidInProcess(Long bidTrxSysSeq, BigDecimal balAmount, BigDecimal balAmountCv);


	List<PartBoughtAmmendmentModel> findAllBySysSeq(Long id);

	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentOptimizedDetailDto ( "
	+ " trx.sysSeq , "
	+ " trx.contrRefNo , "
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
	+ " trx.appValDate , "
	+ " trx.extMatDate , "
	+ " trx.valueDate , " 
	+ " trx.extTnrDays , "
	+ " trx.origPurchaseDate, "
	+ " trx.purchaseDate, "
	+ " trx.purchaseMatDate, "
	+ " trx.stDate, "
	+ " trx.matDate, "
	+ " trx.maxTrxAmount , "
	+ " trx.maxTrxAmountCv , "
	+ " trx.negtvTlrnce , "
	+ " trx.postvTlrnce , "
	+ " trx.amount , "
	+ " trx.amountCv , " 
	+ " trx.balAmount , "
	+ " trx.balAmountCv , "
	+ " trx.purchasePcntBought, "
	+ " trx.tolAmount, "
	+ " trx.tolAmountCv, "
	+ " trx.purchaseAmount, "
	+ " trx.purchaseAmountCv, "
	+ " trx.prevBalAmount , "
	+ " trx.prevBalAmountCv , "
	+ " trx.bidInprocessAmount , "
	+ " trx.bidInprocessAmountCv , " 
	+ " trx.bidDetchAmount , "
	+ " trx.bidDetchAmountCv , "
	+ " trx.status , "
	+ " trx.secStatus , "
	+ " trx.lstActnStatus , "
	+ " trx.versionNo ) "
	+ " FROM PartBoughtAmmendmentModel trx"
	+ " WHERE trx.parentPbSysSeq = :partBoughtSysSeq AND trx.status IN :unApprovedStatusList ")
	List<PartBoughtAmmendmentOptimizedDetailDto> getPartBoughtAmdOptimizedDetailByPbSysSeqAndStatusList(
			Long partBoughtSysSeq, List<Integer> unApprovedStatusList);
	
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx "
			+ "SET trx.amendmentModeAmountCv = trx.amendmentModeAmount / :avgRate,  "
			+ "trx.balAmountCv = trx.balAmount / :avgRate ,"
			+ " trx.amountCv =  trx.amount / :avgRate ,"
			+ "trx.maxTrxAmountCv =  trx.maxTrxAmount/ :avgRate , "
			+ "trx.prevBalAmountCv =  trx.prevBalAmount / :avgRate , "
			+ "trx.bidDetchAmountCv =  trx.bidDetchAmount / :avgRate , "
			+ "trx.bidInprocessAmountCv =  trx.bidInprocessAmount / :avgRate,"
			+ "trx.purchaseAmountCv = trx.purchaseAmount / :avgRate ,"
			+ "trx.tolAmountCv =  trx.tolAmount / :avgRate ,"
			+ "trx.appDistEffectCv =  trx.appDistEffect / :avgRate ,  "
			+ "trx.postedPaymentAmtCv =  trx.postedPaymentAmt / :avgRate ,  "
			+ " trx.ccyRate = :avgRate, "
			+ "trx.versionNo = trx.versionNo + 1 "
			+ "WHERE trx.parentPbSysSeq = :pbSysSeq")
	public void updatePBAmendBalanceByPBSysSeqCcyReval(Long pbSysSeq,BigDecimal avgRate);
	
	@Query("SELECT NEW com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentOptimizedDetailDto ( "
			+ " trx.sysSeq , "
			+ " trx.parentPbSysSeq , "
			+ " trx.contrRefNo , "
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
			+ " trx.appValDate , "
			+ " trx.extMatDate , "
			+ " trx.valueDate , " 
			+ " trx.extTnrDays , "
			+ " trx.origPurchaseDate, "
			+ " trx.purchaseDate, "
			+ " trx.purchaseMatDate, "
			+ " trx.stDate, "
			+ " trx.matDate, "
			+ " trx.maxTrxAmount , "
			+ " trx.maxTrxAmountCv , "
			+ " trx.negtvTlrnce , "
			+ " trx.postvTlrnce , "
			+ " trx.amount , "
			+ " trx.amountCv , " 
			+ " trx.balAmount , "
			+ " trx.balAmountCv , "
			+ " trx.purchasePcntBought, "
			+ " trx.tolAmount, "
			+ " trx.tolAmountCv, "
			+ " trx.purchaseAmount, "
			+ " trx.purchaseAmountCv, "
			+ " trx.prevBalAmount , "
			+ " trx.prevBalAmountCv , "
			+ " trx.bidInprocessAmount , "
			+ " trx.bidInprocessAmountCv , " 
			+ " trx.bidDetchAmount , "
			+ " trx.bidDetchAmountCv , "
			+ " trx.status , "
			+ " trx.secStatus , "
			+ " trx.lstActnStatus , "
			+ " trx.versionNo ) "
			+ " FROM PartBoughtAmmendmentModel trx"
			+ " WHERE trx.sysSeq = :dealAmdSysSeq ")
			PartBoughtAmmendmentOptimizedDetailDto getPartBoughtAmdOptimizedDetailByPbAmdSysSeq(
					Long dealAmdSysSeq);
	
	@Query("SELECT NEW com.corrtec.corrrisk.globalsearch.GlobalSearchGridDto (pb.sysSeq, pb.counterParty.cbcode, "
			+ "pb.trxType, pb.maxTrxAmount, pb.bookingBranch.siteCode, pb.contrRefNo, pb.counterParty.cbname, "
			+ "pb.dcr.ctryCode, pb.icr.ctryCode, pb.matDate, pb.secStatus, pb.currency.ccyCode, pb.secondaryStatusModel.statusDescr, "
			+ "CASE WHEN (dlm.sysSeq is not null AND dlm.lockBySysSeq != :usrSysSeq) THEN 1 ELSE 0 END, "
			+ "CASE WHEN ((dlm.trxPbSysSeq is not null) and dlm.lockId=30)  THEN 1 ELSE 0 END"
			+ ") "
			+ "FROM PartBoughtAmmendmentModel pb LEFT JOIN pb.icr LEFT JOIN DealLockModel dlm ON pb.sysSeq = dlm.trxPbSysSeq " 
			+ "WHERE (CASE WHEN pb.contrRefNo IS NULL THEN '%^' ELSE UPPER(pb.contrRefNo)  END) LIKE "
			+ "(CASE WHEN :contrRefNo IS NOT NULL THEN (CASE WHEN :contrRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:contrRefNo ,'%')) "
			+ "WHEN :contrRefNoOptions = 'SW' THEN UPPER(CONCAT(:contrRefNo ,'%')) END) ELSE "
			+ "(CASE WHEN pb.contrRefNo IS NULL THEN '%^' ELSE UPPER(pb.contrRefNo)  END) END)"
			+ "AND (CASE WHEN pb.sellerRefNo IS NULL THEN '%^' ELSE UPPER(pb.sellerRefNo)  END) LIKE "
			+ "(CASE WHEN :sellerRefNo IS NOT NULL THEN (CASE WHEN :sellerRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:sellerRefNo ,'%')) "
			+ "WHEN :sellerRefNoOptions = 'SW' THEN UPPER(CONCAT(:sellerRefNo ,'%')) END) ELSE (CASE WHEN pb.sellerRefNo IS NULL "
			+ "THEN '%^' ELSE UPPER(pb.sellerRefNo)  END) END)"
			+ "AND (CASE WHEN pb.tfsRefNo IS NULL THEN '%^' ELSE UPPER(pb.tfsRefNo)  END) LIKE "
			+ "(CASE WHEN :tfsRefNo IS NOT NULL THEN (CASE WHEN :tfsRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:tfsRefNo ,'%')) "
			+ "WHEN :tfsRefNoOptions = 'SW' THEN UPPER(CONCAT(:tfsRefNo ,'%')) END) ELSE (CASE WHEN pb.tfsRefNo IS NULL THEN '%^' ELSE UPPER(pb.tfsRefNo)  END) END)"			
			+ "AND (CASE WHEN pb.othRefNo IS NULL THEN '%^' ELSE UPPER(pb.othRefNo)  END) LIKE "
			+ "(CASE WHEN :othRefNo IS NOT NULL THEN (CASE WHEN :othRefNoOptions = 'CT' THEN UPPER(CONCAT('%',:othRefNo ,'%')) "
			+ "WHEN :othRefNoOptions = 'SW' THEN UPPER(CONCAT(:othRefNo ,'%')) END) ELSE (CASE WHEN pb.othRefNo IS NULL THEN '%^' ELSE UPPER(pb.othRefNo)  END) END)"			
			+ "AND (pb.maxTrxAmount LIKE (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'ET' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '%' END)"
			+ "OR pb.maxTrxAmount < (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'LT' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '9999999999999999999999.99' END)"
			+ "OR pb.maxTrxAmount > (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'GT' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END)"
			+ "OR (pb.maxTrxAmount BETWEEN (CASE WHEN :dealAmount IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
			+ "THEN CONCAT('',:dealAmount ,'') END) ELSE '0' END) "
			+ "AND (CASE WHEN :dealAmount2 IS NOT NULL THEN(CASE WHEN :dealAmountOptions = 'BW' "
			+ "THEN CONCAT('',:dealAmount2 ,'') END) ELSE '9999999999999999999999.99' END))) "		
			+ "AND ((CASE WHEN pb.dcrSysSeq IS NULL THEN 1L ELSE pb.dcrSysSeq END) = "
			+ "(CASE WHEN :dcrV = 1 THEN pb.dcrSysSeq ELSE (CASE WHEN pb.dcrSysSeq IS NULL THEN 1L ELSE pb.dcrSysSeq END) END)) "
			+ "AND ((CASE WHEN pb.icrSysSeq IS NULL THEN 1L ELSE pb.icrSysSeq END) = "
			+ "(CASE WHEN :icrV = 1 THEN pb.icrSysSeq ELSE (CASE WHEN pb.icrSysSeq IS NULL THEN 1L ELSE pb.icrSysSeq END) END)) "			
			+ "AND (((CASE WHEN pb.matDate IS NULL THEN CURRENT_DATE ELSE pb.matDate END) = "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'ET' THEN :matDate ELSE "
			+ "(CASE WHEN pb.matDate IS NULL THEN CURRENT_DATE ELSE pb.matDate END) END)) "
			+ "AND ((CASE WHEN pb.matDate IS NULL THEN :allLesserDate ELSE pb.matDate END) < " 
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'LT' THEN :matDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN pb.matDate IS NULL THEN :allGreaterDate ELSE pb.matDate END) > "
			+ "(CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'GT' THEN :matDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (pb.matDate BETWEEN (CASE WHEN :matDate IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :matDate2 IS NOT NULL AND :matDateOptions = 'BW' THEN :matDate2 ELSE :allGreaterDate  END) ) ) "
			+ "AND (((CASE WHEN pb.origStDate IS NULL THEN CURRENT_DATE ELSE pb.origStDate END) = "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'ET' THEN :originalOpeningDate ELSE "
			+ "(CASE WHEN pb.origStDate IS NULL THEN CURRENT_DATE ELSE pb.origStDate END) END)) "
			+ "AND ((CASE WHEN pb.origStDate IS NULL THEN :allLesserDate ELSE pb.origStDate END) < " 
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'LT' THEN :originalOpeningDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN pb.origStDate IS NULL THEN :allGreaterDate ELSE pb.origStDate END) > "
			+ "(CASE WHEN :originalOpeningDate IS NOT NULL AND :originalOpeningDateOptions = 'GT' THEN :originalOpeningDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (pb.origStDate BETWEEN (CASE WHEN :originalOpeningDate IS NOT NULL "
			+ "AND :originalOpeningDateOptions = 'BW' THEN :originalOpeningDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :originalOpeningDate2 IS NOT NULL AND :originalOpeningDateOptions = 'BW' "
			+ "THEN :originalOpeningDate2 ELSE :allGreaterDate  END) ) ) "			
			+ "AND (((CASE WHEN pb.stDate IS NULL THEN CURRENT_DATE ELSE pb.stDate END) = "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'ET' THEN :openingDate ELSE "
			+ "(CASE WHEN pb.stDate IS NULL THEN CURRENT_DATE ELSE pb.stDate END) END)) "
			+ "AND ((CASE WHEN pb.stDate IS NULL THEN :allLesserDate ELSE pb.stDate END) < " 
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'LT' THEN :openingDate ELSE "
			+ "(:allGreaterDate) END)) "
			+ "AND ((CASE WHEN pb.stDate IS NULL THEN :allGreaterDate ELSE pb.stDate END) > "
			+ "(CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'GT' THEN :openingDate ELSE "
			+ "(:allLesserDate) END)) "
			+ "AND (pb.stDate BETWEEN (CASE WHEN :openingDate IS NOT NULL AND :openingDateOptions = 'BW' "
			+ "THEN :openingDate ELSE :allLesserDate  END) AND "
			+ "(CASE WHEN :openingDate2 IS NOT NULL AND :openingDateOptions = 'BW' THEN :openingDate2 ELSE :allGreaterDate  END) ) ) "				
			+ "AND ((CASE WHEN pb.isBidDeal IS NULL THEN -1 ELSE pb.isBidDeal END) = "
			+ "(CASE WHEN :bid = 1 THEN 1 ELSE (CASE WHEN pb.isBidDeal IS NULL THEN -1 ELSE pb.isBidDeal END) END)) "
			+ "AND ((CASE WHEN pb.isBidDeal IS NULL THEN -1 ELSE pb.isBidDeal END) = "
			+ "(CASE WHEN :credit = 1 THEN 0 ELSE (CASE WHEN pb.isBidDeal IS NULL THEN -1 ELSE pb.isBidDeal END) END)) "			
            + "AND (CASE WHEN pb.currency.sysSeq IS NULL THEN 1L ELSE pb.currency.sysSeq END) = "
			+ "(CASE WHEN :ccySysSeq IS NOT NULL THEN :ccySysSeq ELSE (CASE WHEN pb.currency.sysSeq IS NULL THEN 1L ELSE pb.currency.sysSeq END) END) "
			+ "AND (CASE WHEN pb.product.sysSeq IS NULL THEN 1L ELSE pb.product.sysSeq END) = "
			+ "(CASE WHEN :prodSysSeq IS NOT NULL THEN :prodSysSeq ELSE (CASE WHEN pb.product.sysSeq IS NULL THEN 1L ELSE pb.product.sysSeq END) END) "            
			+ "AND (CASE WHEN pb.bookingBranch.sysSeq IS NULL THEN 1L ELSE pb.bookingBranch.sysSeq END) = "
			+ "(CASE WHEN :branchSysSeq IS NOT NULL THEN :branchSysSeq ELSE (CASE WHEN pb.bookingBranch.sysSeq IS NULL THEN 1L ELSE pb.bookingBranch.sysSeq END) END) "
			+ "AND (CASE WHEN pb.counterParty.sysSeq IS NULL THEN 1L ELSE pb.counterParty.sysSeq END) = "
			+ "(CASE WHEN :cpSysSeq IS NOT NULL THEN :cpSysSeq ELSE (CASE WHEN pb.counterParty.sysSeq IS NULL THEN 1L ELSE pb.counterParty.sysSeq END) END) "
			+ "AND (CASE WHEN pb.dcr.sysSeq IS NULL THEN 1L ELSE pb.dcr.sysSeq END) = "
			+ "(CASE WHEN :ctrySysSeq IS NOT NULL THEN :ctrySysSeq ELSE (CASE WHEN pb.dcr.sysSeq IS NULL THEN 1L ELSE pb.dcr.sysSeq END) END) "
			+ "AND (CASE WHEN pb.goods.sysSeq IS NULL THEN 1L ELSE pb.goods.sysSeq END) = "
			+ "(CASE WHEN :gdsSysSeq IS NOT NULL THEN :gdsSysSeq ELSE (CASE WHEN pb.goods.sysSeq IS NULL THEN 1L ELSE pb.goods.sysSeq END) END) "
			+ "AND (CASE WHEN pb.beneficiary.sysSeq IS NULL THEN 1L ELSE pb.beneficiary.sysSeq END) = "
			+ "(CASE WHEN :beneSysSeq IS NOT NULL THEN :beneSysSeq ELSE (CASE WHEN pb.beneficiary.sysSeq IS NULL THEN 1L ELSE pb.beneficiary.sysSeq END) END) "
			+ "AND :status LIKE CASE WHEN :status <> ',1,1,' THEN CONCAT('%,',pb.secStatus ,',%') ELSE :status END "			
			+ "")
	List<GlobalSearchGridDto> getGLobalSearchGridPartBoughtAmendment(
		     @Param("contrRefNo") String contrRefNo,
			 @Param("contrRefNoOptions") String contrRefNoOptions,
			 @Param("sellerRefNo") String sellerRefNo,
			 @Param("sellerRefNoOptions") String sellerRefNoOptions,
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
	
	
////////LAC/////////////////////////////////////////////////////////////////
@Query(nativeQuery = true)
List<TransLACDto> getPartBoughtAmendLAC(@Param("firstName") long firstName);

/////////////////////////////////////////////////////////////////////////

/////////////////////////////////////////////////////////////////////////
@Query(nativeQuery = true)
List<DealLimitGlobalPositionDto> getLimitGlobalPosition(@Param("firstName") long firstName);

/////////////////////////////////////////////////////////////////////////


	@Modifying
	@Query(nativeQuery = true)
	void moveInPbBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);
	
	@Modifying
	@Query(nativeQuery = true)
	void moveInPbCommentBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInPbFileDocBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInPbLogBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbCbBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbCtryBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbDtlCbBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbDtlCbOptlBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbDtlCtryBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbDtlCtryOptlBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbPfBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbDtlPfBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbExpCbBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbExpCtryBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

	@Modifying
	@Query(nativeQuery = true)
	void moveInDaaPbExpPfBackup(@Param("pbAmdSysSeq") Long pbAmdSysSeq, @Param("pbSysSeq") Long pbSysSeq);

@Query("SELECT NEW com.corrtec.corrrisk.transaction.TransValidationAndComputationDto "
		+ "(trx.sysSeq, trx.amount, trx.amountCv, trx.balAmount, trx.balAmountCv, trx.prodSysSeq, trx.cpSysSeq, "
		+ "trx.stDate, trx.expDate, trx.origStDate, trx.matDate, trx.versionNo, trx.status) "
		+ "FROM TransactionAmendmentModel trx WHERE trx.sysSeq = :transId ")
public TransValidationAndComputationDto findByTransId(@Param("transId") Long transId);

	@Modifying
	@Query(nativeQuery=true)
	void mergePartBoughtAmdWithPartBought(@Param("pbAmendSysSeq")Long pbAmendSysSeq, @Param("pbSysSeq")Long pbSysSeq);	
}
