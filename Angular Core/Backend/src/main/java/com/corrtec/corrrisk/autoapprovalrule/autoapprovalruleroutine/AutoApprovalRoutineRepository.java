/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalruleroutine;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.corrtec.core.base.BaseRepository;

/**
 * @author asadsheikh
 *
 */
public interface AutoApprovalRoutineRepository extends BaseRepository<AutoApprovalRoutineModel, Long> {

	public List<AutoApprovalRoutineModel> findAllByAutoApprovalRuleSysSeq(long AutoApprovalRuleSysSeq);

	public void deleteByAutoApprovalRuleSysSeqAndWfLimitCheckRoutineSysSeq(long autoApprovalRuleSysSeq, long wfLimitCheckRoutineSysSeq);
	
	public void deleteByAutoApprovalRuleSysSeq(long autoApprovalRuleSysSeq);
	
}
