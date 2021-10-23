/**
 * 
 */
package com.corrtec.core.setup.counterparty;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimit.CBLimitGridDto;
import com.corrtec.core.setup.country.CountryLookupForCtryLimitDto;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.region.RegionModel;
import com.corrtec.corrrisk.transaction.TransactionGridDto;

/**
 * @author natesh kumar
 *
 */

@Repository
public interface CounterPartyRepository extends BaseRepository<CounterPartyModel, Long>, CustomizedBaseRepository<CounterPartyModel, Long>  {
	Page<CounterPartyModel> findAllByStatus(int status, Pageable pageable);
	
	List<CounterPartyModel> findBycbtierModelSysSeq(long cbTierId);
	//Page<CounterPartyModel> findAllByStatusInAndCtryModelCtrycusCuLegalEntitySysSeqEquals(List<Integer> status, Long legalEntitySysSeq, Pageable pageable);
	//List<CounterPartyModel> findAllByStatusInAndCtryModelCtrycusCuLegalEntitySysSeqEqualsAndCbtypeIn(List<Long> status, Long legalEntitySysSeq, List<String> cbtypesAllowed, Pageable pageable);
	
	
	//Page<CounterPartyModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	// Alternate method findCBLookupExlcude
	Page<CounterPartyModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, LE.sysSeq, LE.leCode, "
			+ "CUS.sysSeq, CUS.cuCode, CUS.cuName,"
			+ "STS.sysSeq, STS.statusDescr, CPPM.cbname) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS LEFT JOIN CPM.ctrprtyModel CPPM "
			+ "WHERE CPM.cbtype IN :cbtypesAllowed AND STS.sysSeq IN :status AND LE.sysSeq = :legalEntitySysSeq AND NOT EXISTS (SELECT 'exists' FROM CBLimitModel CBL WHERE CBL.leSysSeq =:legalEntitySysSeq AND CBL.cbSysSeq = CPM.sysSeq)" )
	List<CounterPartyLookupForCBLimitDto> findCBsForLookupFromCtryLimits(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, @Param("cbtypesAllowed") List<String> cbtypesAllowed, Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, LE.sysSeq, LE.leCode, "
			+ "CUS.sysSeq, CUS.cuCode, CUS.cuName,"
			+ "STS.sysSeq, STS.statusDescr, CPPM.cbname) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS LEFT JOIN CPM.ctrprtyModel CPPM "
			+ "WHERE STS.sysSeq IN (20,30) And CPM.isUndrWrter = 1 " )
	List<CounterPartyLookupForCBLimitDto> cbUnderwriterLookup(Pageable pageable);
		
	//@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupForCBLimitDto( "
		//	+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
		//	+ "CTRY.sysSeq, LE.sysSeq, LE.leCode, "
		//	+ "CUS.sysSeq, CUS.cuCode, CUS.cuName,"
		//	+ "STS.sysSeq, STS.statusDescr, CPPM.cbname) "
		//	+ "FROM CounterPartyModel CPM JOIN CPM.  JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS JOIN CPM.ctrprtyModel CPPM "
		//	+ "WHERE STS.sysSeq IN (20,30) And CPM.isUndrWrter = 1 And CPM.sysSeq IN () " )
	//List<CounterPartyLookupForCBLimitDto> cbUnderwriterLookupForExternalLimit(Pageable pageable);	
	
	
	@Modifying
	@Query("update CounterPartyModel cprtyModel set cprtyModel.cbtierSysSeq =:cbtierSysSeq, cprtyModel.cptSysSeq =:cptSysSeq, cprtyModel.ucrSysSeq =:ucrSysSeq, cprtyModel.custgrpSysSeq =:custgrpSysSeq where cprtyModel.prntCbSysSeq = :cbSysSeq")
	int updateChildCBsWithParentCBs(@Param("cbSysSeq") Long cbSysSeq,@Param("cbtierSysSeq") Long cbtierSysSeq,@Param("cptSysSeq") Long cptSysSeq,@Param("ucrSysSeq")Long ucrSysSeq,@Param("custgrpSysSeq") Long custgrpSysSeq);
	
	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, STS.sysSeq, STS.statusDescr, CPM.swiftCode, CPM.wwid ) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS"
			+ " WHERE STS.sysSeq IN :status AND LE.sysSeq = :legalEntitySysSeq "
			+ "  AND (( CPM.isInsurer =  (Case WHEN (:is_Insurer = 1) THEN  :is_Insurer ELSE CPM.isInsurer  END))  " 
			+ "  AND  (CPM.isGntr =  (CASE WHEN (:is_Gntr = 1) THEN  :is_Gntr ELSE CPM.isGntr END))  "
			+ "  AND  ( CPM.isUndrWrter =  (CASE WHEN (:is_Participation = 1 ) THEN :is_Participation ELSE CPM.isUndrWrter END )) )" )
	List<CounterPartyLookupDto> findCBLookupForDist(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, @Param("is_Insurer") Integer is_Insurer , @Param("is_Gntr") Integer is_Gntr, @Param("is_Participation") Integer is_Participation , Pageable pageable);
	//List<CounterPartyLookupDto> findCBLookupForDist(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, @Param("is_Insurer") Byte is_Insurer , @Param("is_Gntr") Byte is_Gntr, @Param("is_Participation") Byte is_Participation,  Pageable pageable);
	//+ "  AND  CPM.isInsurer =  (Case WHEN (:is_Insurer IS NOT NULL ) THEN  :is_Insurer ELSE CPM.isInsurer END)  AND  CPM.isGntr =  (CASE WHEN (:is_Gntr = IS NOT NULL) THEN  :is_Gntr ELSE  CPM.isGntr END )  AND  CPM.isUndrWrter =  (CASE WHEN (:is_Participation = IS NOT NULL) THEN  :is_Participation ELSE CPM.isUndrWrter END )" )
	//List<CounterPartyLookupDto> findCBLookupForDist(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, @Param("is_Insurer") Integer is_Insurer , @Param("is_Gntr") Integer is_Gntr, @Param("is_Participation") Integer is_Participation,  @Param("is_Other") Integer is_Other, Pageable pageable);
	//			+ "  AND  CPM.isInsurer =  Case WHEN (:Is_Other = 1) THEN  CPM.isInsurer ELSE :is_Insurer END  AND  CPM.isGntr =  CASE WHEN (:is_Other = 1) THEN CPM.isGntr ELSE  :is_Gntr END  AND CPM.isUndrWrter =  CASE WHEN (:Is_Other = 1) THEN CPM.isUndrWrter ELSE  :is_Participation END " )
//+ "  AND ( CPM.isInsurer =  Case WHEN (:is_Other = 1) THEN  CPM.isInsurer ELSE :is_Insurer END  OR  CPM.isGntr =  CASE WHEN (:is_Other = 1) THEN CPM.isGntr ELSE  :is_Gntr END  OR  CPM.isUndrWrter =  CASE WHEN (:is_Other = 1) THEN CPM.isUndrWrter ELSE  :is_Participation END )" )
//	+ " AND  CPM.isInsurer =  :is_Insurer AND  CPM.isGntr =  :is_Gntr AND CPM.isUndrWrter :is_Participation " )
	





//
//	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupDto( "
//			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
//			+ "CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, STS.sysSeq, STS.statusDescr, CPM.swiftCode, CPM.wwid ) "
//			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS"
//			+ " WHERE STS.sysSeq IN :status AND LE.sysSeq = :legalEntitySysSeq "
//			+ "  AND (( CPM.isInsurer =  (Case WHEN (:is_Insurer = 1) THEN  :is_Insurer ELSE CPM.isInsurer  END))  " 
//			+ "  AND  (CPM.isGntr =  (CASE WHEN (:is_Gntr = 1) THEN  :is_Gntr ELSE CPM.isGntr END))  "
//			+ "  AND  (CPM.isUndrWrter =  (CASE WHEN (:is_Participation = 1) THEN  :is_Participation ELSE CPM.isUndrWrter END)) )" )
//	List<CounterPartyLookupDto> findCBLookupForDist(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq, @Param("is_Insurer") Integer is_Insurer , @Param("is_Gntr") Integer is_Gntr, @Param("is_Participation") Integer is_Participation,  Pageable pageable);

	
	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyGridDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, CPM.swiftCode,  CPM.wwid , CPM.cbtype, "
			+ "CTRY.ctryName, STS.statusDescr) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CPM.statusModel STS " )
	Page<CounterPartyGridDto> getCBGrid( Pageable pageable);


	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupCtryLeDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, LE.sysSeq, LE.leCode, "
			+ "CUS.sysSeq, CUS.cuCode, CUS.cuName,"
			+ "STS.sysSeq, STS.statusDescr) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS LEFT JOIN CPM.ctrprtyModel CPPM "
			+ "WHERE LE.sysSeq = :legalEntitySysSeq " )
	List<CounterPartyLookupCtryLeDto> getCounterPartyForCtryLeDto( @Param("legalEntitySysSeq") Long legalEntitySysSeq);

	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, "
			+ "CPM.cpSysSeq, CITYPLACE.cpCode, CITYPLACE.cpName, "
			+ "CPM.custgrpSysSeq, CUSTGRP.customerGroupName, "
			+ "CPM.cbtierSysSeq, CBTIER.cptierName, CBTIER.cptierCode, "
			+ "CPM.ucrSysSeq, UCR.ucrDescr, "
			+ "CPM.cptSysSeq, CPRTYTIER.cptypeName, "
			+ "STS.sysSeq, STS.statusDescr, CPM.swiftCode, CPM.wwid, "
			+ "CASE WHEN (CTRY.isRiskCountry = 1) THEN 'Risk' ELSE 'Non-Risk' END , "
			+ "PRNTCP.cbcode, PRNTCP.cbcode, PRNTCP.cbname,   "
			+ "CPM.isGntr, CPM.isInsurer, CPM.isUndrWrter, CPM.isLmtMutlp, CPM.ucrbRewDte, CITYPLACE.cpName, CPM.cbtype,  "
			+ "CASE WHEN (CPM.cbtype = 'HO' ) THEN 0 ELSE 1 END, CPM.eqtyPrcnt , CU.cuCode, CU.cuName, CPM.isDistReq  ) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY LEFT JOIN CPM.cpModel CITYPLACE "
			+ "JOIN CPM.custgrpModel CUSTGRP  JOIN CPM.cbtierModel CBTIER JOIN CPM.ucrModel UCR  JOIN CPM.cptModel CPRTYTIER "
			+ "JOIN CPM.statusModel STS LEFT JOIN CPM.ctrprtyModel PRNTCP LEFT JOIN CPM.cuModel  CU "
			+ " WHERE STS.sysSeq NOT IN :status " )
	Page<CounterPartyLookupDto> findCBLookupExlcude(@Param("status") List<Long> status,  Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, "
			+ "CPM.cpSysSeq, CITYPLACE.cpCode, CITYPLACE.cpName, "
			+ "CPM.custgrpSysSeq, CUSTGRP.customerGroupName, "
			+ "CPM.cbtierSysSeq, CBTIER.cptierName, CBTIER.cptierCode, "
			+ "CPM.ucrSysSeq, UCR.ucrDescr, "
			+ "CPM.cptSysSeq, CPRTYTIER.cptypeName, "
			+ "STS.sysSeq, STS.statusDescr, CPM.swiftCode, CPM.wwid, "
			+ "CASE WHEN (CTRY.isRiskCountry = 1) THEN 'Risk' ELSE 'Non-Risk' END , "
			+ "PRNTCP.cbcode, PRNTCP.cbcode, PRNTCP.cbname,   "
			+ "CPM.isGntr, CPM.isInsurer, CPM.isUndrWrter, CPM.isLmtMutlp, CPM.ucrbRewDte, CITYPLACE.cpName, CPM.cbtype,  "
			+ "CASE WHEN (CPM.cbtype = 'HO' ) THEN 0 ELSE 1 END, CPM.eqtyPrcnt , CUS.cuCode, CUS.cuName, CPM.isDistReq  ) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS "
			+ "LEFT JOIN CPM.cpModel CITYPLACE JOIN CPM.custgrpModel CUSTGRP  JOIN CPM.cbtierModel CBTIER " 
			+ "JOIN CPM.ucrModel UCR  JOIN CPM.cptModel CPRTYTIER JOIN CPM.statusModel STS "
			+ "LEFT JOIN CPM.ctrprtyModel PRNTCP "
			+ " WHERE STS.sysSeq NOT IN :status AND LE.sysSeq = :legalEntitySysSeq " )
	Page<CounterPartyLookupDto> findCBLookupExlcudeCtryLe(@Param("status") List<Long> status, @Param("legalEntitySysSeq") Long legalEntitySysSeq,  Pageable pageable);
	
	
	//Not using in system
	@Query("SELECT NEW com.corrtec.core.setup.counterparty.CounterPartyLookupDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, "
			+ "CTRY.sysSeq, CTRY.ctryCode, CTRY.ctryName, STS.sysSeq, STS.statusDescr, CPM.swiftCode, CPM.wwid ) "
			+ "FROM CounterPartyModel CPM JOIN CPM.ctryModel CTRY JOIN CTRY.ctrycus CTRYCUS JOIN CTRYCUS.cu CUS JOIN CUS.legalEntity LE JOIN CPM.statusModel STS"
			+ " WHERE STS.sysSeq IN :status " )
	Page<CounterPartyLookupDto> findCBLookup(@Param("status") List<Long> status,  Pageable pageable);
	
	
	@Query("SELECT c.cbcode " 
			+ "FROM CounterPartyModel c Where c.sysSeq=:cbSysSeq" )
	public String getCBName(@Param("cbSysSeq") Long cbSysSeq);
	
}
