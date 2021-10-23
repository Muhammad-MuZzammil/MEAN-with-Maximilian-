/**
 * 
 */
package com.corrtec.core.configuration.workflow.excesscheck.limitcheckruleexception;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author Asad Sheikh
 *
 */


@Repository
public interface WfLimitCheckRuleExceptionRepository extends BaseRepository<WfLimitCheckRuleExceptionModel, Long>, CustomizedBaseRepository<WfLimitCheckRuleExceptionModel, Long>  {
	
}
