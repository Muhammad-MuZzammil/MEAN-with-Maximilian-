package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitSysSeqDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitGridDto;

@Repository
public interface CtryLimitReservationUVRepository extends BaseRepository<CtryLimitReservationUVModel,Long> {

	

	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationGridDto "
			+ "(CTRYR.sysSeq,	CTRYR.isShare,	CTRYR.lmtShareSysSeq,	CTRYR.isForAllSite,	CTRYR.siteSysSeq,	CTRYR.isLimitCap,	CTRYR.ctryLmtDetailSysSeq,	CTRYR.resAmt,	CTRYR.resAmtCV,	CTRYR.resExpireOn,	CTRYR.shortPurpose,	CTRYR.longPurpose,	CTRYR.restrictionSysSeq,	CTRYR.status,	CTRYR.utlzAmtCV,	CTRYR.blkAmtCV,	CTRYR.mtgAmtCU, "
			+ "CTRYR.reservationType,	CTRYR.manualRestr,CTRY.sysSeq,	CTRY.ctryCode,	CTRY.ctryName,	CTRYLD.code,	CTRYLD.codeValueDesc,	CTRYLD.codeValue, STS.statusDescr, CTRYR.versionNo,  CTRYR.effectvDate, CTRYLD.lmtName  ) " 
			+ "FROM CtryLimitReservationUVModel AS CTRYR JOIN CTRYR.ctryLimitDetailUVModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL JOIN CTRYL.countryModel CTRY JOIN CTRYR.statusModel STS " 
			+ "WHERE CTRYL.sysSeq=:ctryLimitSysSeq And CTRYR.reservationType != 4 And ( CTRYR.reservationType = 1 OR CTRYR.reservationType = 2 OR (CTRYR.reservationType = 3 AND CTRYR.status = 30) ) ")
	public List<CtryLimitReservationGridDto> getReservationGrid(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq);

	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationDetailDto "
			+ "(CTRYR.sysSeq,	CTRYR.isShare,	CTRYR.lmtShareSysSeq,	CTRYR.isForAllSite,	CTRYR.siteSysSeq,	CTRYR.isLimitCap,	CTRYR.ctryLmtDetailSysSeq,	CTRYR.resAmt,	CTRYR.resAmtCV,	CTRYR.resExpireOn,	CTRYR.shortPurpose,	CTRYR.longPurpose,	CTRYR.restrictionSysSeq,	CTRYR.status,	CTRYR.utlzAmtCV,	CTRYR.blkAmtCV,	CTRYR.mtgAmtCU, "
			+ "CTRYR.reservationType,	CTRYR.manualRestr,CTRY.sysSeq,	CTRY.ctryCode,	CTRY.ctryName,	CTRYLD.code,	CTRYLD.codeValueDesc,	CTRYLD.codeValue, STS.statusDescr, CTRYR.versionNo,  CTRYR.effectvDate, CTRYLD.cummAlloc,CTRYLD.cummAllocCV, CTRYLD.lmtName  ) " 
			+ "FROM CtryLimitReservationUVModel AS CTRYR JOIN CTRYR.ctryLimitDetailUVModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL JOIN CTRYL.countryModel CTRY JOIN CTRYR.statusModel STS " 
			+ "WHERE CTRYR.sysSeq=:ctryLimitSysSeq And CTRYR.reservationType != 4 And ( CTRYR.reservationType = 1 OR CTRYR.reservationType = 2 OR (CTRYR.reservationType = 3 AND CTRYR.status = 30) ) ")
	public CtryLimitReservationDetailDto getReservationDetail( @Param("ctryLimitSysSeq") Long ctryLimitSysSeq);

	
	
	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto(CTRYLD.sysSeq,  sum(CTRYR.resAmtCV)) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL "
			+ "WHERE CTRYL.sysSeq =:ctryLimitSysSeq And (CTRYR.reservationType = 1 OR CTRYR.reservationType = 3 ) GROUP BY CTRYLD.sysSeq ")
	public List<ReservationSumDto> getReservationSumForEachCtryLimitDetail(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq);
	//And CBLDUV.masterLmtSysSeq = (SELECT iiCBLDUV.masterLmtSysSeq FROM CBLimitDetailUVModel iiCBLDUV Where iiCBLDUV.sysSeq = :cbLimitDetailSysSeq )

////////////////////////////////////////////////////////////////
	@Modifying
	/*NEW VERSION*/
	@Query("update CtryLimitDetailUVModel CTRYLDUV set CTRYLDUV.availableReserveAmtCV =:reservationSum where (  (CTRYLDUV.sysSeq = :ctryLimitDetailSysSeq)  OR (CTRYLDUV.lmtKey < (SELECT iCTRYLDUV.lmtKey FROM CtryLimitDetailUVModel iCTRYLDUV  Where iCTRYLDUV.sysSeq = :ctryLimitDetailSysSeq  ) And CTRYLDUV.prntDETSysSeq = (SELECT iCTRYLDUV.prntDETSysSeq FROM CtryLimitDetailUVModel iCTRYLDUV  Where iCTRYLDUV.sysSeq = :ctryLimitDetailSysSeq)  ) )  ")
	int updateReservationSumForEachCtryLimitDetailUV(@Param("ctryLimitDetailSysSeq") Long ctryLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
	
	@Modifying
	/* NEW VERSION */
	@Query("update CtryLimitDetailModel CTRYLD set CTRYLD.availableReserveAmtCV =:reservationSum where (  (CTRYLD.sysSeq = :ctryLimitDetailSysSeq)  OR (CTRYLD.lmtKey < (SELECT iCTRYLD.lmtKey FROM CtryLimitDetailModel iCTRYLD  Where iCTRYLD.sysSeq = :ctryLimitDetailSysSeq  ) And CTRYLD.prntDETSysSeq = (SELECT iCTRYLD.prntDETSysSeq FROM CtryLimitDetailModel iCTRYLD  Where iCTRYLD.sysSeq = :ctryLimitDetailSysSeq)  ) )  ")
	int updateReservationSumForEachCtryLimitDetail(@Param("ctryLimitDetailSysSeq") Long ctryLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
    

	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitSysSeqDto(CTRYR.reservationType,CTRYL.sysSeq,CTRYLD.codeValue) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL "
			+ "WHERE CTRYR.sysSeq =:ctryLimitReservationSysSeq ")
	public CtryLimitSysSeqDto getCtryLimitSysSeq(@Param("ctryLimitReservationSysSeq") Long ctryLimitReservationSysSeq);


	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto(CTRYLD2.sysSeq,  max(CTRYLD.availableReserveAmtCV)) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL JOIN CTRYLD.prntCtryLimitDetailModel CTRYLD2 "
			+ "WHERE (CTRYR.reservationType = 1 OR CTRYR.reservationType = 3 ) And  CTRYLD.lmtEntitySysSeq = 100 AND CTRYLD2.lmtEntitySysSeq != 100 AND CTRYLD2.codeValue LIKE  CONCAT('%',:codeValue ,'%') AND CTRYL.sysSeq =:ctryLimitSysSeq GROUP BY CTRYLD2.sysSeq ")

	public List<ReservationSumDto> getReservationForEachCtryLimitGlobalHierarchyLevel(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq,@Param("codeValue") String codeValue );
	
	
	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto(CTRYLD2.sysSeq,  max(CTRYLD.availableReserveAmtCV)) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL JOIN CTRYLD.prntCtryLimitDetailModel CTRYLD2 "
			+ "WHERE (CTRYR.reservationType = 1 OR CTRYR.reservationType = 3 ) And CTRYLD.lmtEntitySysSeq != 100 AND CTRYLD2.lmtEntitySysSeq = 1 AND CTRYLD2.codeValue LIKE CONCAT('%',:codeValue ,'%') AND CTRYL.sysSeq =:ctryLimitSysSeq GROUP BY CTRYLD2.sysSeq ")
	public List<ReservationSumDto> getReservationForEachCtryLimitGlobalHierarchyLevel2(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq,@Param("codeValue") String codeValue );
////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	///////////////////////////////// TEMP RESERVATION RELATED WORK ///////////////////////////////////
	///////////////////////////////// ============================= //////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto(CTRYLD.sysSeq,  sum(CTRYR.resAmtCV)) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL "
			+ "WHERE CTRYL.sysSeq =:ctryLimitSysSeq And (CTRYR.reservationType = 2) GROUP BY CTRYLD.sysSeq ")
	public List<ReservationSumDto> getTEMPReservationSumForEachCtryLimitDetail(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq);
	//And CBLDUV.masterLmtSysSeq = (SELECT iiCBLDUV.masterLmtSysSeq FROM CBLimitDetailUVModel iiCBLDUV Where iiCBLDUV.sysSeq = :cbLimitDetailSysSeq )
	
	@Modifying
	/*NEW VERSION*/
	@Query("update CtryLimitDetailUVModel CTRYLDUV set CTRYLDUV.tempAllocCV =:reservationSum, CTRYLDUV.totalAllocCV =  CTRYLDUV.cummAllocCV + :reservationSum  where (  (CTRYLDUV.sysSeq = :ctryLimitDetailSysSeq)  OR (CTRYLDUV.lmtKey < (SELECT iCTRYLDUV.lmtKey FROM CtryLimitDetailUVModel iCTRYLDUV  Where iCTRYLDUV.sysSeq = :ctryLimitDetailSysSeq  ) And CTRYLDUV.prntDETSysSeq = (SELECT iCTRYLDUV.prntDETSysSeq FROM CtryLimitDetailUVModel iCTRYLDUV  Where iCTRYLDUV.sysSeq = :ctryLimitDetailSysSeq)  ) )  ")
	int updateTEMPReservationSumForEachCtryLimitDetailUV(@Param("ctryLimitDetailSysSeq") Long ctryLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
	
	@Modifying
	
	/* NEW VERSION */
	@Query("update CtryLimitDetailModel CTRYLD set CTRYLD.tempAllocCV =:reservationSum, CTRYLD.totalAllocCV = CTRYLD.cummAllocCV + :reservationSum   where (  (CTRYLD.sysSeq = :ctryLimitDetailSysSeq)  OR (CTRYLD.lmtKey < (SELECT iCTRYLD.lmtKey FROM CtryLimitDetailModel iCTRYLD  Where iCTRYLD.sysSeq = :ctryLimitDetailSysSeq  ) And CTRYLD.prntDETSysSeq = (SELECT iCTRYLD.prntDETSysSeq FROM CtryLimitDetailModel iCTRYLD  Where iCTRYLD.sysSeq = :ctryLimitDetailSysSeq)  ) )  ")
	int updateTEMPReservationSumForEachCtryLimitDetail(@Param("ctryLimitDetailSysSeq") Long ctryLimitDetailSysSeq, @Param("reservationSum") BigDecimal reservationSum);
    
	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto(CTRYLD2.sysSeq,  max(CTRYLD.tempAllocCV)) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL JOIN CTRYLD.prntCtryLimitDetailModel CTRYLD2 "
			+ "WHERE (CTRYR.reservationType = 2) And  CTRYLD.lmtEntitySysSeq = 100 AND CTRYLD2.lmtEntitySysSeq != 100 AND CTRYLD2.codeValue LIKE  CONCAT('%',:codeValue ,'%') AND CTRYL.sysSeq =:ctryLimitSysSeq GROUP BY CTRYLD2.sysSeq ")
	public List<ReservationSumDto> getTEMPReservationForEachCtryLimitGlobalHierarchyLevel(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq,@Param("codeValue") String codeValue );
	
	
	@Query("SELECT NEW com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto(CTRYLD2.sysSeq,  max(CTRYLD.tempAllocCV)) "
			+ "FROM CtryLimitReservationModel CTRYR JOIN CTRYR.ctryLimitDetailModel CTRYLD JOIN CTRYLD.ctryLimitModel CTRYL JOIN CTRYLD.prntCtryLimitDetailModel CTRYLD2 "
			+ "WHERE (CTRYR.reservationType = 2) And CTRYLD.lmtEntitySysSeq != 100 AND CTRYLD2.lmtEntitySysSeq = 1 AND CTRYLD2.codeValue LIKE CONCAT('%',:codeValue ,'%') AND CTRYL.sysSeq =:ctryLimitSysSeq GROUP BY CTRYLD2.sysSeq ")
	public List<ReservationSumDto> getTEMPReservationForEachCtryLimitGlobalHierarchyLevel2(@Param("ctryLimitSysSeq") Long ctryLimitSysSeq,@Param("codeValue") String codeValue );

	@Modifying
	@Query(" UPDATE CtryLimitReservationUVModel ctryresv SET "
			+ " ctryresv.resAmtCV  = ctryresv.resAmt / :ccyRate "
			+ " WHERE ctryresv.ctryLimitDetailUVModel.ctryLimitModel.ccySysSeq = :ccySysSeq ")
	public int updateCtryLimitReservationUVByCcyReval(Long ccySysSeq, double ccyRate);
	
	
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/////////////////////////////////END OF THE TEMP RESERVERTION RELATED WORK/////////////////////////
	////////////////////////////////===========================================////////////////////////
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	
	
}


