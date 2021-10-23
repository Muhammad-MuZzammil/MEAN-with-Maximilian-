package com.corrtec.core.configuration.ruleEngine.contingentcondition;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.corrtec.core.base.BaseRepository;

@Repository
public interface ContingentConditionSetRepository extends BaseRepository<ContingentConditionSetModel,Long> {

	/**
	 * This method updates the Where Clause (SQL based) of a record in ContingentConditionSetUV model.
	 * It should be invoked after the Rule Engine stored procedure has successfully generated and returned
	 * the Condition Set UV where clause.
	 * @param contingentConditionSetSysSeq The sequence of the Condition set row to be updated.
	 * @param whereClause The generated Where clause by the rule engine.
	 * @return Number of records / rows updated.
//	 * @see com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel
	 */
	
	@Modifying
	@Query("UPDATE ContingentConditionSetModel cntg SET cntg.whereClause =:whereClause "
			+ "WHERE cntg.sysSeq = :contingentConditionSetSysSeq")
	public int updateContingentConditionSetWhereClause(@Param("contingentConditionSetSysSeq") Long contingentConditionSetSysSeq,
			@Param("whereClause") String whereClause);
	
	
	List<ContingentConditionSetModel> findAllByCodeValueSysSeqContaining(String uwSysSeq);
	
	
	@Query("SELECT daa FROM ContingentConditionSetModel daa JOIN daa.externalLimitModel  "
			+ " Where daa.externalLimitModel.agreementSysSeq = :AgreementSysSeq ")
	List<ContingentConditionSetModel> findAllByAgreementSysSeq(Long AgreementSysSeq);
	
	
}





