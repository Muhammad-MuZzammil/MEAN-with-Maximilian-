
package com.corrtec.core.security.groupprivilege;



import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel;

/**
 * @author TAB
 *
 */

@Repository
public interface GroupPrivilegeRepository extends BaseRepository<GroupPrivilegeModel, Long>, CustomizedBaseRepository<GroupPrivilegeModel, Long>  {

	void deleteByGroupSysSeq(long id);
	
	@Query("SELECT GP FROM GroupPrivilegeModel AS GP "
			+ "JOIN GP.groupModel AS GRP "
			+ "JOIN GRP.userGroupCascadeModel AS USRGRP "
			+ "JOIN GRP.policyModel AS POL "
			+ "WHERE USRGRP.userSysSeq=:userSysSeq")
	List<GroupPrivilegeModel> getAllGroupPrivilegesForUser(@Param("userSysSeq") long userSysSeq);
	
	
	@Query("SELECT TSK FROM GroupPrivilegeModel AS GP "
			+ "JOIN GP.groupModel AS GRP "
			+ "JOIN GRP.userGroupCascadeModel AS USRGRP "
			+ "JOIN GRP.policyModel AS POL "
			+ "JOIN GP.sysTableTaskModel TSK "
			+ "WHERE USRGRP.userSysSeq=:userSysSeq")
	List<SysTableTaskModel> getAllSysTableTasksForUser(@Param("userSysSeq") long userSysSeq);

}


