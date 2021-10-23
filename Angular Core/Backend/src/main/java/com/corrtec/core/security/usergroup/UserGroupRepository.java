

/**
 * 
 */
package com.corrtec.core.security.usergroup;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author TAB
 *
 */

@Repository
public interface UserGroupRepository extends BaseRepository<UserGroupModel, Long>, CustomizedBaseRepository<UserGroupModel, Long>  {
	
	////Iterable<com.corrtec.core.security.usergroup.UserGroupModel> findByUserGroupModelUserSysSeq(long userSysSeq);
Page<UserGroupModel> findAllByStatus(int status, Pageable pageable);
	
	Page<UserGroupModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<UserGroupModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}

