/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;

/**
 * @author asadsheikh
 *
 */

@Repository
public interface AutoApprovalConditionRepository extends BaseRepository<AutoApprovalConditionModel, Long> {

	List<AutoApprovalConditionModel> findAllByCondSetSysSeq(long condSetSysSeq);
	void deleteByCondSetSysSeq(List<Long> condSetSysSeq);
}
