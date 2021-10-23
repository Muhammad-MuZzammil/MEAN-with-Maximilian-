/**
 * 
 */
package com.corrtec.corrrisk.autoapprovalrule.autoapprovalcondition;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;

/**
 * @author asadsheikh
 *
 */

@Repository
public interface AutoApprovalConditionSetRepository extends BaseRepository<AutoApprovalConditionSetModel, Long> {

	List<AutoApprovalConditionSetModel> findAllByAutoApprovalRuleSysSeq(long autoApprovalSysSeq);
	
	void deleteByAutoApprovalRuleSysSeq(long autoAppSysSeq);
	
	 @Query("select AACSM.sysSeq from AutoApprovalConditionSetModel AACSM "
	 		+ "where AACSM.autoApprovalRuleSysSeq = :autoAppSysSeq")
	List<Long> findAllIdsByAutoApprovalRuleSysSeq(long autoAppSysSeq);
	
	
	   
}
