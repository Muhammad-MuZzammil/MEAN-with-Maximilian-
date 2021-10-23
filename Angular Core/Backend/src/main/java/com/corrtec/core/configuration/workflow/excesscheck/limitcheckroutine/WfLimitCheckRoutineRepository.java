/**
 * 
 */
package com.corrtec.core.configuration.workflow.excesscheck.limitcheckroutine;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.workflow.excesscheck.limitcheckrule.WfLimitCheckRuleModel;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine.AutoApprovalRoutineModel;

/**
 * @author Asad Sheikh
 *
 */


@Repository
public interface WfLimitCheckRoutineRepository extends BaseRepository<WfLimitCheckRoutineModel, Long>, CustomizedBaseRepository<WfLimitCheckRoutineModel, Long>  {

	

	Page<WfLimitCheckRoutineModel> findAllByLcRoutineDescr(List<Integer> name, Pageable pageable);
	
}
