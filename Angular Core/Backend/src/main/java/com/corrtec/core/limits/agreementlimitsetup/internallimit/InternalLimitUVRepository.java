package com.corrtec.core.limits.agreementlimitsetup.internallimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.ParentRecDto;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;


@Repository

public interface InternalLimitUVRepository extends BaseRepository<InternalLimitUVModel,Long> {
	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitDto "
			+ "(EXL.sysSeq, EXL.agreementSysSeq, AGR.agreementCode, EXL.uwSysSeq, CASE WHEN (EXL.limitKey = 'INTERNALSB') THEN 'INTERNALSB' ELSE CB.cbname END, EXL.lmtEntity, "
			+ "EXL.limitKey, EXL.limitName, EXL.allocationAmt, EXL.allocationAmtCV, EXL.utilizeAmtCV, "
			+ "EXL.blockAmtCV, EXL.hierarchy, EXL.submitAmtCV, EXL.isAutoCreated, EXL.code, EXL.codeValue, EXL.codeValueDesc, EXL.limitState, EXL.codeValueSysSeq, EXL.parentSysSeq, EXL.status, EXL.versionNo ) " 
			+ "FROM InternalLimitUVModel AS EXL LEFT JOIN EXL.counterPartyModel CB JOIN EXL.agreementLimit AGR " 
			+ "WHERE AGR.sysSeq=:agrSysSeq ORDER BY EXL.parentSysSeq DESC")
	public List<InternalLimitDto> getInternalLimitAllDetail( @Param("agrSysSeq") Long agrSysSeq);

	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitDto "
			+ "(EXL.sysSeq, EXL.agreementSysSeq, AGR.agreementCode, EXL.uwSysSeq, CASE WHEN (EXL.limitKey = 'INTERNALSB') THEN 'INTERNALSB' ELSE CB.cbname END, EXL.lmtEntity, "
			+ "EXL.limitKey, EXL.limitName, EXL.allocationAmt, EXL.allocationAmtCV, EXL.utilizeAmtCV, "
			+ "EXL.blockAmtCV, EXL.hierarchy, EXL.submitAmtCV, EXL.isAutoCreated, EXL.code, EXL.codeValue, EXL.codeValueDesc, EXL.limitState, EXL.codeValueSysSeq, EXL.parentSysSeq, EXL.status, EXL.versionNo ) " 
			+ "FROM InternalLimitUVModel AS EXL LEFT JOIN EXL.counterPartyModel CB JOIN EXL.agreementLimit AGR " 
			+ "WHERE EXL.sysSeq=:sysSeq ORDER BY EXL.parentSysSeq DESC")
	public InternalLimitDto getDetail( @Param("sysSeq") Long sysSeq);
	
	
////METHOD FOR RECORD PARENT (EXTERNAL LIMIT) CHECKING
	////THIS RETURN PK OF EXTERNAL LIMIT TABLE OF THE ROW 
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.internallimit.ParentRecDto  "
			+ "(EXL.sysSeq  ) " 
			+ "FROM InternalLimitUVModel AS EXL " 
			+ "WHERE code = 'LT' "
			+ "AND codeValue = 'INTERNALSB' " 
			+ "AND EXL.agreementSysSeq=:agreementSysSeq ")
	public ParentRecDto chkParent( @Param("agreementSysSeq") Long agreementSysSeq);

	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.internallimit.ParentRecDto  "
			+ "(EXL.sysSeq  ) " 
			+ "FROM InternalLimitUVModel AS EXL " 
			+ "WHERE sysSeq = :pvlsysSeq "
			+ "AND EXL.code = 'LT,UW' "
			+ " AND EXISTS (SELECT 'exists' FROM ExternalLimitUVModel AS EXL2 WHERE  EXL2.uwSysSeq = EXL.uwSysSeq AND EXL2.agreementSysSeq=EXL.agreementSysSeq )")
	public ParentRecDto chkExternalUW( @Param("pvlsysSeq") Long pvlsysSeq);

	

	
	//
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.internallimit.CounterPartyLookupForCBLimitDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, CPM.swiftCode, CPM.wwid, CPM.cbtype, CTRY.ctryName, "
			+ "STS.statusDescr) "
			+ "FROM InternalLimitUVModel AS EXL JOIN EXL.counterPartyModel CPM  JOIN CPM.ctryModel CTRY JOIN CPM.statusModel STS "
			+ "WHERE STS.sysSeq IN (20,30)  "
			+ " And EXL.agreementSysSeq=:agreementSysSeq " 
			+ " AND NOT EXISTS (SELECT 'exists' FROM ExternalLimitUVModel AS EXL2 WHERE  EXL2.uwSysSeq = CPM.sysSeq  AND EXL2.agreementSysSeq=:agreementSysSeq )")
	List<CounterPartyLookupForCBLimitDto> cbUnderwriterLookupForExternalLimit(@Param("agreementSysSeq") Long agreementSysSeq,Pageable pageable);	

	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.internallimit.CounterPartyLookupForCBLimitDto( "
			+ "CPM.sysSeq, CPM.cbcode, CPM.cbname, CPM.swiftCode, CPM.wwid, CPM.cbtype, CTRY.ctryName, "
			+ "STS.statusDescr) "
			+ "FROM CounterPartyModel CPM  JOIN CPM.ctryModel CTRY JOIN CPM.statusModel STS "
			+ "WHERE STS.sysSeq IN (20,30)  "
			+ " AND NOT EXISTS (SELECT 'exists' FROM InternalLimitUVModel AS EXL  WHERE EXL.agreementSysSeq=:agreementSysSeq AND EXL.uwSysSeq = CPM.sysSeq )")
	List<CounterPartyLookupForCBLimitDto> cbUnderwriterLookupForInternalLimit(@Param("agreementSysSeq") Long agreementSysSeq,Pageable pageable);	
	
	
	@Modifying
	@Query(" UPDATE InternalLimitUVModel agr SET "
			+ " agr.allocationAmtCV  = agr.allocationAmt / :ccyRate "
			//+ " WHERE agr.agreementLimit.agreementCcy = :ccySysSeq ")
			+ " WHERE agr.agreementSysSeq in (Select sysSeq FROM  agr.agreementLimit Where agreementCcy = :ccySysSeq) ")
	public int updateAgrIntLimitUvByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
}


