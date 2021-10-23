package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.corrrisk.distribution.daa.agr.AgreementLimitDetailDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.ChildRecDto;



@Repository
public interface AgreementLimitRepository extends BaseRepository<AgreementLimitModel, Long>, CustomizedBaseRepository<AgreementLimitUVModel, Long>  {
/*
 * COMMENTED OUT OLD
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto "
			+ "( agr.sysSeq,	agr.agreementCode, agr.agreementName, st.sysSeq, st.statusDescr, agr.versionNo ) " 
			+ "FROM AgreementLimitUVModel agr JOIN agr.statusModel st ORDER BY agr.sysSeq " )
	public Page<AgreementLimitGridDto> getAgreementLimitGrid(Pageable pageable);
*/	
/*NEW METHOD*/
	/////////////////////////////////////////////////////////////////////////
	@Query(nativeQuery = true)
	public Page<AgreementLimitGridDTONative> getAgreementLimitGrid(Pageable pageable);
	/////////////////////////////////////////////////////////////////////////
	
	@Query(nativeQuery=true)
    List<AgreementLimitDetailDto> getAgrLimitDetailForDAA(@Param("agrLmtSysSeq") long agrLmtSysSeq, @Param("uwSysSeq") long uwSysSeq, @Param("leSysSeq") long leSysSeq);

	
	
//	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto "
//			+ "(  agr.sysSeq,	agr.agreementCode, agr.agreementName, st.sysSeq, st.statusDescr, agr.versionNo, agr.invstrShare ) " 
//			+ "FROM AgreementLimitModel agr INNER JOIN ExternalLimitModel  ELM ON agr.sysSeq = ELM.agreementSysSeq JOIN  agr.statusModel st ORDER BY agr.sysSeq " )
//	public Page<AgreementLimitGridDto> getAgreementLimitLookUp(Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitLookupDto "
			+ "(  agr.sysSeq,	agr.agreementCode, agr.agreementName, st.sysSeq, st.statusDescr) " 
			+ "FROM AgreementLimitModel agr INNER JOIN ExternalLimitModel  ELM ON agr.sysSeq = ELM.agreementSysSeq JOIN  agr.statusModel st ORDER BY agr.sysSeq " )
	public Page<AgreementLimitLookupDto> getAgreementLimitLookUp(Pageable pageable);
	
	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.ChildRecDto(EXL.sysSeq, EXL.versionNo) "
			+ " FROM ExternalLimitUVModel AS EXL "
			+ " WHERE EXL.agreementSysSeq=:agreementSysSeq  ")
	public List<ChildRecDto> getExternalLimit(@Param("agreementSysSeq") Long agreementSysSeq);
	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.ChildRecDto(INL.sysSeq, INL.versionNo) "
			+ " FROM InternalLimitUVModel AS INL "
			+ " WHERE INL.agreementSysSeq=:agreementSysSeq  ")
	public List<ChildRecDto> getInternalLimit(@Param("agreementSysSeq") Long agreementSysSeq);
	
	@Modifying
	@Query("update ExternalLimitUVModel EXL set EXL.allocationAmt =:allocationAmt, EXL.allocationAmtCV =:allocationAmtCV  WHERE EXL.agreementSysSeq=:agrSysSeq AND code = 'LT' AND  codeValue = 'EXTERNALSB'  ")
	int updateExternalLimitUV(@Param("allocationAmt") BigDecimal allocationAmt, @Param("allocationAmtCV") BigDecimal allocationAmtCV, @Param("agrSysSeq") Long agrSysSeq);
	
	@Modifying
	@Query("update InternalLimitUVModel INL set INL.allocationAmt =:allocationAmt, INL.allocationAmtCV =:allocationAmtCV  WHERE INL.agreementSysSeq=:agrSysSeq AND code = 'LT' AND  codeValue = 'INTERNALSB'  ")
	int updateInternalLimitUV(@Param("allocationAmt") BigDecimal allocationAmt, @Param("allocationAmtCV") BigDecimal allocationAmtCV, @Param("agrSysSeq") Long agrSysSeq);
    
	/**
	 * This method fetches all condition Set records for a given Agreement limit record.
	 * @param agreementSysSeq The agreement system sequence number.
	 * @return A Dto containing Condition Set's system sequence and the version number of the parent Agreement record.
	 */
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.ChildRecDto(CS.sysSeq, AGR.versionNo) "
			+ " FROM ContingentConditionSetUVModel CS"
			+ " JOIN CS.externalLimitModel EXL JOIN EXL.agreementLimit AGR"
			+ " WHERE AGR.sysSeq=:agreementSysSeq")
	public List<ChildRecDto> getConditionSets(@Param("agreementSysSeq") Long agreementSysSeq);
	
	/**
	 * This method fetches all condition records for a given Agreement limit record.
	 * @param agreementSysSeq The agreement system sequence number.
	 * @return A Dto containing Condition's system sequence and the version number of the parent Agreement record.
	 */
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.ChildRecDto(C.sysSeq, AGR.versionNo) "
			+ " FROM ContingentConditionUVModel C JOIN C.contingentConditionSetModel CS"
			+ " JOIN CS.externalLimitModel EXL JOIN EXL.agreementLimit AGR"
			+ " WHERE AGR.sysSeq=:agreementSysSeq")
	public List<ChildRecDto> getConditions(@Param("agreementSysSeq") Long agreementSysSeq);
	
	
	@Modifying
	@Query(" UPDATE AgreementLimitModel agr SET "
			+ " agr.agreementAmountCV  = agr.agreementAmount / :ccyRate, "
			+ " agr.agreementCcyRate = :ccyRate"
			+ " WHERE agr.agreementCcy = :ccySysSeq ")
	public int updateAgrLimitAmtByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
	@Modifying
	@Query(" UPDATE AgreementLimitModel agr SET "
			+ " agr.minExposureAmtCV  = agr.minExposureAmt / :ccyRate "
			+ " WHERE agr.minExposureCcy = :ccySysSeq ")
	public int updateAgrLimitMinExpAmtByCcyReval(Long ccySysSeq, BigDecimal ccyRate);
	
	
	
}




