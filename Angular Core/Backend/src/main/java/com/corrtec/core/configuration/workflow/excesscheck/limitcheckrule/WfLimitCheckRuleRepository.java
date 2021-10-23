/**
 * 
 */
package com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimitshare.LimitTypeFacilityLookupFromCBLimitShareDto;

/**
 * @author Asad Sheikh
 *
 */


@Repository
public interface WfLimitCheckRuleRepository extends BaseRepository<WfLimitCheckRuleModel, Long>, CustomizedBaseRepository<WfLimitCheckRuleModel, Long>  {
	

	@Query("SELECT rule "
			+ "FROM WfLimitCheckRuleModel As rule INNER JOIN FETCH rule.wfDealAction action INNER JOIN FETCH rule.wfLmtCheckRoutine routine LEFT JOIN FETCH rule.wfLmtCheckRuleExceptions exception LEFT JOIN FETCH exception.dealActor dlActor "
			+ "WHERE action.sysSeq=:dealActionSysSeq")
	public List<WfLimitCheckRuleModel> findLimitCheckRules(@Param("dealActionSysSeq") Long dealActionSysSeq);

	
}
