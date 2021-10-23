/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author asadsheikh
 *
 */
@Repository
public interface AutoApprovalRuleRepository
		extends BaseRepository<AutoApprovalRuleModel, Long>, CustomizedBaseRepository<AutoApprovalRuleModel, Long> {

	@Query("SELECT NEW com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleGridDto "
			+ "(atapp.sysSeq, atapp.autoApprovalRuleCode, atapp.autoApprovalRuleDescr, "
			+ "atapp.priority, atapp.status, st.statusDescr) "
			+ " FROM AutoApprovalRuleModel atapp JOIN atapp.statusModel st")
	public Page<AutoApprovalRuleGridDto> getAutoApprovalRuleModelGrid(Pageable pageable);

	/**
	 * This method updates the Where Clause (SQL based) of a record in
	 * AutoApprovalRuleModel model. It should be invoked after the Rule Engine stored
	 * procedure has successfully generated and returned the AutoApprovalRuleModel where
	 * clause.
	 * 
	 * @param autoApprovalRuleSysSeq The sequence of the AutoApprovalRuleModel row to be updated.
	 * @param whereClause     The generated Where clause by the rule engine.
	 * @return Number of records / rows updated.
	 * @see com.corrtec.corrrisk.autoapprovalrule.AutoApprovalRuleModel
	 */

	@Modifying
	@Query("UPDATE AutoApprovalRuleModel autoapp SET autoapp.whereClause =:whereClause "
			+ "WHERE autoapp.sysSeq = :autoApprovalRuleModelSysSeq")
	public int updateAutoApprovalRuleModelWhereClause(@Param("autoApprovalRuleModelSysSeq") Long autoApprovalRuleModelSysSeq,
			@Param("whereClause") String whereClause);

}
