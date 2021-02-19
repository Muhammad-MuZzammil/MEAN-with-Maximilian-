package com.corrtec.core.configuration.ruleEngine.contingentcondition;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto;

@Repository
public interface ContingentConditionSetUVRepository extends BaseRepository<ContingentConditionSetUVModel, Long> {

	List<ContingentConditionSetUVModel> findAllByContingentExtSysSeq(long contingentExtSysSeq);

	//condDescr is the same as whereClauseDescr here
	// TODO: Availability is deliberately set as CCS.cummAllocCV here so that it can be programmed later.
	@Query("SELECT NEW com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetGridDto "
			+ "(CCS.sysSeq, EXL.agreementSysSeq, CB.sysSeq, CB.cbname, "
			+ "CCS.condDescr, CCS.condSetName, CCS.condDescr, " 
			+ "CCS.cummAlloc, CCS.cummAllocCV, CCS.utlzAmtCV, CCS.blkAmtCV, CCS.submitAmtCV, CCS.cummAllocCV) "  
			+ "FROM ContingentConditionSetUVModel CCS JOIN CCS.externalLimitModel EXL JOIN EXL.counterPartyModel CB JOIN EXL.agreementLimit AGR " 
			+ "WHERE AGR.sysSeq =:agreementSySeq")
	List<ContingentConditionSetGridDto> fetchExtConditionSetByAgreementSysSeq(@Param("agreementSySeq") long agreementSySeq);

	/**
	 * This method updates the Where Clause (SQL based) of a record in ContingentConditionSet model.
	 * It should be invoked after the Rule Engine stored procedure has successfully generated and returned
	 * the Condition Set where clause.
	 * @param contingentConditionSetSysSeq The sequence of the Condition set row to be updated.
	 * @param whereClause The generated Where clause by the rule engine.
	 * @return Number of records / rows updated.
	 * @see com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetUVModel
	 */
	
	@Modifying
	@Query("UPDATE ContingentConditionSetUVModel cntg SET cntg.whereClause =:whereClause "
			+ "WHERE cntg.sysSeq = :contingentConditionSetSysSeq")
	public int updateContingentConditionSetUVWhereClause(@Param("contingentConditionSetSysSeq") Long contingentConditionSetSysSeq,
			@Param("whereClause") String whereClause);
	
	
	//AgreementLimitGridDto(Long sysSeq, String agreementCode, String agreementName, long status,
	//		String statusDescr, int versionNo) {
	
	@Query("SELECT NEW com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto " 
	+ " (agr.sysSeq, agr.agreementCode, agr.agreementName, sts.sysSeq, sts.statusDescr, agr.versionNo, agr.invstrShare, agr.bankSharePcnt )" 
	+ " FROM ContingentConditionSetUVModel cs JOIN cs.externalLimitModel ext JOIN ext.agreementLimit agr JOIN agr.statusModel sts "
	+ " WHERE cs.sysSeq = :contingentConditionSetSysSeq") 
	public AgreementLimitGridDto fetchParentAgreementByConditionSetSysSeq(@Param("contingentConditionSetSysSeq") Long contingentConditionSetSysSeq);
	
}
