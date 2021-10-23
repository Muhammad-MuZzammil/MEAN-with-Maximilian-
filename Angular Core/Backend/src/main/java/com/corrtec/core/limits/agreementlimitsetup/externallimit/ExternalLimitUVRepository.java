package com.corrtec.core.limits.agreementlimitsetup.externallimit;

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
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto;
import com.corrtec.core.setup.counterparty.CounterPartyModel;


@Repository

public interface ExternalLimitUVRepository extends BaseRepository<ExternalLimitUVModel,Long> {
	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto "
			+ "(EXL.sysSeq, EXL.agreementSysSeq, AGR.agreementCode, EXL.uwSysSeq, CASE WHEN (EXL.limitKey = 'EXTERNALSB') THEN 'EXTERNALSB' ELSE CB.cbname END, EXL.lmtEntity, "
			+ "EXL.limitKey, EXL.limitName, EXL.allocationAmt, EXL.allocationAmtCV, EXL.utilizeAmtCV, "
			+ "EXL.blockAmtCV, EXL.hierarchy, EXL.submitAmtCV, EXL.isAutoCreated, EXL.code, EXL.codeValue, EXL.codeValueDesc, EXL.limitState, EXL.codeValueSysSeq, EXL.parentSysSeq, EXL.status, EXL.versionNo, EXL.whereClause, EXL.whereClauseDescr ) " 
			+ "FROM ExternalLimitUVModel AS EXL LEFT JOIN EXL.counterPartyModel CB JOIN EXL.agreementLimit AGR " 
			+ "WHERE AGR.sysSeq=:agrSysSeq ORDER BY EXL.parentSysSeq DESC")
	public List<ExternalLimitDto> getExternalLimitAllDetail( @Param("agrSysSeq") Long agrSysSeq);

	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitDto "
			+ "(EXL.sysSeq, EXL.agreementSysSeq, AGR.agreementCode, EXL.uwSysSeq, CASE WHEN (EXL.limitKey = 'EXTERNALSB') THEN 'EXTERNALSB' ELSE CB.cbname END, EXL.lmtEntity, "
			+ "EXL.limitKey, EXL.limitName, EXL.allocationAmt, EXL.allocationAmtCV, EXL.utilizeAmtCV, "
			+ "EXL.blockAmtCV, EXL.hierarchy, EXL.submitAmtCV, EXL.isAutoCreated, EXL.code, EXL.codeValue, EXL.codeValueDesc, EXL.limitState, EXL.codeValueSysSeq, EXL.parentSysSeq, EXL.status, EXL.versionNo, EXL.whereClause, EXL.whereClauseDescr  ) " 
			+ "FROM ExternalLimitUVModel AS EXL LEFT JOIN EXL.counterPartyModel CB JOIN EXL.agreementLimit AGR " 
			+ "WHERE EXL.sysSeq=:sysSeq ORDER BY EXL.parentSysSeq DESC")
	public ExternalLimitDto getDetail( @Param("sysSeq") Long sysSeq);
	
	////METHOD FOR RECORD PARENT (EXTERNAL LIMIT) CHECKING
	////THIS RETURN PK OF EXTERNAL LIMIT TABLE OF THE ROW 
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.externallimit.ParentRecDto  "
			+ "(EXL.sysSeq  ) " 
			+ "FROM ExternalLimitUVModel AS EXL " 
			+ "WHERE code = 'LT' "
			+ "AND codeValue = 'EXTERNALSB' " 
			+ "AND EXL.agreementSysSeq=:agreementSysSeq ")
	public ParentRecDto chkParent( @Param("agreementSysSeq") Long agreementSysSeq);

	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalUWLimitGridDto "
			+ "(EXL.sysSeq, EXL.agreementSysSeq, AGR.agreementCode, AGR.agreementName,  EXL.uwSysSeq, CPM.cbcode, CPM.cbname ) "
			+ "FROM ExternalLimitModel AS EXL JOIN EXL.agreementLimit AGR JOIN EXL.counterPartyModel AS CPM " 
			+ "WHERE AGR.sysSeq=:agrSysSeq ")
	public List<ExternalUWLimitGridDto> getUnderWriterList( @Param("agrSysSeq") Long agrSysSeq);
	
	
	
	@Modifying
	@Query(" UPDATE ExternalLimitUVModel agr "
			+ " SET  agr.allocationAmtCV  = (( CASE When agr.allocationAmt is Null THEN 0.00 ELSE agr.allocationAmt  END) / cast( :ccyRate as double)) "
			//+ " WHERE agr.agreementLimit.agreementCcy = :ccySysSeq ")
			+ " WHERE agr.agreementSysSeq in (Select sysSeq FROM  agr.agreementLimit Where agreementCcy = :ccySysSeq) ")
	public int updateAgrExtLimitUvByCcyReval(Long ccySysSeq, @Param("ccyRate") BigDecimal ccyRate);


	
}


