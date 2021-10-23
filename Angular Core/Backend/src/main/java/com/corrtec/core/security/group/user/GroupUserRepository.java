package com.corrtec.core.security.group.user;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.security.user.UserGroupCascadeModel;

public interface GroupUserRepository
		extends BaseRepository<UserGroupCascadeModel, Long>, CustomizedBaseRepository<UserGroupCascadeModel, Long> {

	// Not needed - Because the deletion of a single record (in cascade table) would be done by sysSeq 
	//Long deleteByUserGroupSysSeq(long groupSysSeq);
	
	Iterable<UserGroupCascadeModel> findByuserSysSeq(long userSysSeq);
}
