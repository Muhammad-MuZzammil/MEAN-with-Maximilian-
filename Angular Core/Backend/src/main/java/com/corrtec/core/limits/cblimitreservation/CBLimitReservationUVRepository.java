package com.corrtec.core.limits.cblimitreservation;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.cblimit.CBLimitGridDto;

@Repository
public interface CBLimitReservationUVRepository extends BaseRepository<CBLimitReservationUVModel,Long> {

	

	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.CBLimitReservationGridDto "
			+ "(CBR.sysSeq,	CBR.isShare,	CBR.lmtShareSysSeq,	CBR.isForAllSite,	CBR.siteSysSeq,	CBR.isLimitCap,	CBR.cbLmtDetailSysSeq,	CBR.resAmt,	CBR.resAmtCV,	CBR.resExpireOn,	CBR.shortPurpose,	CBR.longPurpose,	CBR.restrictionSysSeq,	CBR.status,	CBR.utlzAmtCV,	CBR.blkAmtCV,	CBR.mtgAmtCU, "
			+ "CBR.reservationType,	CBR.manualRestr,CP.sysSeq,	CP.cbcode,	CP.cbname,	CBLD.code,	CBLD.codeValueDesc,	CBLD.codeValue, STS.statusDescr, CBR.versionNo,  CBR.effectvDate, CBLD.lmtName  ) " 
			+ "FROM CBLimitReservationUVModel AS CBR JOIN CBR.cbLimitDetailUVModel CBLD JOIN CBLD.cbLimitModel CBL JOIN CBL.counterPartyModel CP JOIN CBR.statusModel STS " 
			+ "WHERE CBL.sysSeq=:cbLimitSysSeq And CBR.reservationType != 4 And ( CBR.reservationType = 1 OR CBR.reservationType = 2 OR (CBR.reservationType = 3 AND CBR.status = 30) ) ")
	public List<CBLimitReservationGridDto> getReservationGrid(@Param("cbLimitSysSeq") Long cbLimitSysSeq);

	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.CBLimitReservationDetailDto "
			+ "(CBR.sysSeq,	CBR.isShare,	CBR.lmtShareSysSeq,	CBR.isForAllSite,	CBR.siteSysSeq,	CBR.isLimitCap,	CBR.cbLmtDetailSysSeq,	CBR.resAmt,	CBR.resAmtCV,	CBR.resExpireOn,	CBR.shortPurpose,	CBR.longPurpose,	CBR.restrictionSysSeq,	CBR.status,	CBR.utlzAmtCV,	CBR.blkAmtCV,	CBR.mtgAmtCU, "
			+ "CBR.reservationType,	CBR.manualRestr,CP.sysSeq,	CP.cbcode,	CP.cbname,	CBLD.code,	CBLD.codeValueDesc,	CBLD.codeValue, STS.statusDescr, CBR.versionNo,  CBR.effectvDate,CBLD.cummAlloc,CBLD.cummAllocCV, CBLD.lmtName  ) " 
			+ "FROM CBLimitReservationUVModel AS CBR JOIN CBR.cbLimitDetailUVModel CBLD JOIN CBLD.cbLimitModel CBL JOIN CBL.counterPartyModel CP JOIN CBR.statusModel STS " 
			+ "WHERE CBR.sysSeq=:cbLimitSysSeq And CBR.reservationType != 4 And ( CBR.reservationType = 1 OR CBR.reservationType = 2 OR (CBR.reservationType = 3 AND CBR.status = 30) ) ")
	public CBLimitReservationDetailDto getReservationDetail(@Param("cbLimitSysSeq") Long cbLimitSysSeq);

	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.ReservationSumDto(CBLD.sysSeq,  sum(CBR.resAmtCV)) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL "
			+ "WHERE CBL.sysSeq =:cbLimitSysSeq And (CBR.reservationType = 1 OR CBR.reservationType = 3 ) GROUP BY CBLD.sysSeq ")
	public List<ReservationSumDto> getReservationSumForEachCBLimitDetail(@Param("cbLimitSysSeq") Long cbLimitSysSeq);
	//And CBLDUV.masterLmtSysSeq = (SELECT iiCBLDUV.masterLmtSysSeq FROM CBLimitDetailUVModel iiCBLDUV Where iiCBLDUV.sysSeq = :cbLimitDetailSysSeq )
	
	@Modifying
	/*NEW VERSION*/
	@Query("update CBLimitDetailUVModel CBLDUV set CBLDUV.availableReserveAmtCV =:reservationSum where ( (  ( (CBLDUV.sysSeq = :cbLimitDetailSysSeq  OR Cast(CBLDUV.lmtKey As int) < (SELECT Cast(iCBLDUV.lmtKey as int) FROM CBLimitDetailUVModel iCBLDUV  Where iCBLDUV.sysSeq = :cbLimitDetailSysSeq  ) ) And CBLDUV.prntDETSysSeq = (SELECT iCBLDUV.prntDETSysSeq FROM CBLimitDetailUVModel iCBLDUV  Where iCBLDUV.sysSeq = :cbLimitDetailSysSeq)  ) ) )  OR  (   CBLDUV.sysSeq = :cbLimitDetailSysSeq and CBLDUV.lmtEntitySysSeq != 100   )")
	int updateReservationSumForEachCBLimitDetailUV(@Param("cbLimitDetailSysSeq") Long cbLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
	
	
	@Modifying
	/*NEW VERSION UPDATING SINGLE GLOBAL ROW*/
	@Query("update CBLimitDetailUVModel CBLDUV set CBLDUV.availableReserveAmtCV =:reservationSum where CBLDUV.sysSeq = ( SELECT iCBLDUV.prntDETSysSeq FROM CBLimitDetailUVModel iCBLDUV  Where iCBLDUV.sysSeq = :cbLimitDetailSysSeq ) ")
	int updateReservationSumForEachCBLimitDetailUVGLOBAL(@Param("cbLimitDetailSysSeq") Long cbLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
	
	
	@Modifying
	/*NEW VERSION UPDATING SINGLE GLOBAL ROW*/
	@Query("update CBLimitDetailModel CBLD set CBLD.availableReserveAmtCV =:reservationSum where CBLD.sysSeq = ( SELECT iCBLD.prntDETSysSeq FROM CBLimitDetailModel iCBLD  Where iCBLD.sysSeq = :cbLimitDetailSysSeq )  ")
	int updateReservationSumForEachCBLimitDetailGLOBAL(@Param("cbLimitDetailSysSeq") Long cbLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
	
	
	@Modifying
	
	/* NEW VERSION */
	@Query("update CBLimitDetailModel CBLD set CBLD.availableReserveAmtCV =:reservationSum where ( (  ( (CBLD.sysSeq = :cbLimitDetailSysSeq  OR Cast(CBLD.lmtKey As int) < (SELECT Cast(iCBLD.lmtKey As int) FROM CBLimitDetailModel iCBLD  Where iCBLD.sysSeq = :cbLimitDetailSysSeq  )) And CBLD.prntDETSysSeq = (SELECT iCBLD.prntDETSysSeq FROM CBLimitDetailModel iCBLD  Where iCBLD.sysSeq = :cbLimitDetailSysSeq)  ) ) ) OR  (   CBLD.sysSeq = :cbLimitDetailSysSeq and CBLD.lmtEntitySysSeq != 100   )")
	int updateReservationSumForEachCBLimitDetail(@Param("cbLimitDetailSysSeq") Long cbLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
    
    /*THIS METHOD/QUERY ALSO USE FOR TEMP RESERVATION. ALSO RETURNING RESERVATON TYPE*/
	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.CBLimitSysSeqDto(CBR.reservationType, CBL.sysSeq, CBLD.codeValue) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL "
			+ "WHERE CBR.sysSeq =:cbLimitReservationSysSeq ")
	public CBLimitSysSeqDto getCBLimitSysSeq(@Param("cbLimitReservationSysSeq") Long cbLimitReservationSysSeq);


	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.ReservationSumDto(CBLD2.sysSeq,  max(CBLD.availableReserveAmtCV)) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL JOIN CBLD.prntCBLimitDetailModel CBLD2 "
			+ "WHERE (CBR.reservationType = 1 OR CBR.reservationType = 3 ) And  CBLD.lmtEntitySysSeq = 100 AND CBLD2.lmtEntitySysSeq != 100 AND CBLD2.codeValue LIKE  CONCAT('%',:codeValue ,'%') AND CBL.sysSeq =:cbLimitSysSeq GROUP BY CBLD2.sysSeq ")
	public List<ReservationSumDto> getReservationForEachCBLimitGlobalHierarchyLevel(@Param("cbLimitSysSeq") Long cbLimitSysSeq,@Param("codeValue") String codeValue );
	
	
	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.ReservationSumDto(CBLD2.sysSeq,  max(CBLD.availableReserveAmtCV)) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL JOIN CBLD.prntCBLimitDetailModel CBLD2 "
			+ "WHERE (CBR.reservationType = 1 OR CBR.reservationType = 3 ) And CBLD.lmtEntitySysSeq != 100 AND CBLD2.lmtEntitySysSeq = 1 AND CBLD2.codeValue LIKE CONCAT('%',:codeValue ,'%') AND CBL.sysSeq =:cbLimitSysSeq GROUP BY CBLD2.sysSeq ")
	public List<ReservationSumDto> getReservationForEachCBLimitGlobalHierarchyLevel2(@Param("cbLimitSysSeq") Long cbLimitSysSeq,@Param("codeValue") String codeValue );
	
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	///////////////////////////////// TEMP RESERVATION RELATED WORK ///////////////////////////////////
	///////////////////////////////// ============================= //////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.ReservationSumDto(CBLD.sysSeq,  sum(CBR.resAmtCV)) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL "
			+ "WHERE CBL.sysSeq =:cbLimitSysSeq And (CBR.reservationType = 2) GROUP BY CBLD.sysSeq ")
	public List<ReservationSumDto> getTEMPReservationSumForEachCBLimitDetail(@Param("cbLimitSysSeq") Long cbLimitSysSeq);
	//And CBLDUV.masterLmtSysSeq = (SELECT iiCBLDUV.masterLmtSysSeq FROM CBLimitDetailUVModel iiCBLDUV Where iiCBLDUV.sysSeq = :cbLimitDetailSysSeq )
	
	@Modifying
	/*NEW VERSION*/
	@Query("update CBLimitDetailUVModel CBLDUV set CBLDUV.tempAllocCV =:reservationSum,  CBLDUV.totalAllocCV = CBLDUV.cummAllocCV + :reservationSum  where (  (CBLDUV.sysSeq = :cbLimitDetailSysSeq)  OR (CBLDUV.lmtKey < (SELECT iCBLDUV.lmtKey FROM CBLimitDetailUVModel iCBLDUV  Where iCBLDUV.sysSeq = :cbLimitDetailSysSeq  ) And CBLDUV.prntDETSysSeq = (SELECT iCBLDUV.prntDETSysSeq FROM CBLimitDetailUVModel iCBLDUV  Where iCBLDUV.sysSeq = :cbLimitDetailSysSeq)  ) )  ")
	int updateTEMPReservationSumForEachCBLimitDetailUV(@Param("cbLimitDetailSysSeq") Long cbLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
	
	@Modifying
	
	/* NEW VERSION */
	@Query("update CBLimitDetailModel CBLD set CBLD.tempAllocCV =:reservationSum,  CBLD.totalAllocCV = CBLD.cummAllocCV + :reservationSum    where (  (CBLD.sysSeq = :cbLimitDetailSysSeq)  OR (CBLD.lmtKey < (SELECT iCBLD.lmtKey FROM CBLimitDetailModel iCBLD  Where iCBLD.sysSeq = :cbLimitDetailSysSeq  ) And CBLD.prntDETSysSeq = (SELECT iCBLD.prntDETSysSeq FROM CBLimitDetailModel iCBLD  Where iCBLD.sysSeq = :cbLimitDetailSysSeq)  ) )  ")
	int updateTEMPReservationSumForEachCBLimitDetail(@Param("cbLimitDetailSysSeq") Long cbLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
    
	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.ReservationSumDto(CBLD2.sysSeq,  max(CBLD.tempAllocCV)) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL JOIN CBLD.prntCBLimitDetailModel CBLD2 "
			+ "WHERE (CBR.reservationType = 2) And  CBLD.lmtEntitySysSeq = 100 AND CBLD2.lmtEntitySysSeq != 100 AND CBLD2.codeValue LIKE  CONCAT('%',:codeValue ,'%') AND CBL.sysSeq =:cbLimitSysSeq GROUP BY CBLD2.sysSeq ")
	public List<ReservationSumDto> getTEMPReservationForEachCBLimitGlobalHierarchyLevel(@Param("cbLimitSysSeq") Long cbLimitSysSeq,@Param("codeValue") String codeValue );
	
	
	@Query("SELECT NEW com.corrtec.core.limits.cblimitreservation.ReservationSumDto(CBLD2.sysSeq,  max(CBLD.tempAllocCV)) "
			+ "FROM CBLimitReservationModel CBR JOIN CBR.cbLimitDetailModel CBLD JOIN CBLD.cbLimitModel CBL JOIN CBLD.prntCBLimitDetailModel CBLD2 "
			+ "WHERE (CBR.reservationType = 2) And CBLD.lmtEntitySysSeq != 100 AND CBLD2.lmtEntitySysSeq = 1 AND CBLD2.codeValue LIKE CONCAT('%',:codeValue ,'%') AND CBL.sysSeq =:cbLimitSysSeq GROUP BY CBLD2.sysSeq ")
	public List<ReservationSumDto> getTEMPReservationForEachCBLimitGlobalHierarchyLevel2(@Param("cbLimitSysSeq") Long cbLimitSysSeq,@Param("codeValue") String codeValue );

	
	
	
	@Modifying
	@Query(" UPDATE CBLimitReservationUVModel cbresv SET "
			+ " cbresv.resAmtCV  = cbresv.resAmt / :ccyRate "
			+ " WHERE cbresv.cbLimitDetailUVModel.cbLimitModel.ccySysSeq = :ccySysSeq ")
	public int updateCBLimitReservationUVByCcyReval(Long ccySysSeq, double ccyRate);
	
	
	
	
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/////////////////////////////////END OF THE TEMP RESERVERTION RELATED WORK/////////////////////////
	////////////////////////////////===========================================////////////////////////
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
}


