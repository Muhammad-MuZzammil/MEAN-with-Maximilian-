package com.corrtec.core.security.user;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;

@Repository
public interface UserRepository extends BaseRepository<UserModel, Long>, CustomizedBaseRepository<UserModel, Long> {

	UserModel findBySysSeq(long sysSeq);
	
	@Query("SELECT USR FROM UserModel AS USR "
			+ "WHERE USR.username=:username")
	UserModel findByUsername(@Param("username") String username);
	
	@Query("SELECT USR FROM UserModel AS USR "
			+ "INNER JOIN FETCH USR.siteModel SITE "
			+ "INNER JOIN FETCH SITE.cpModel CP "
			+ "INNER JOIN FETCH SITE.leModel "
			+ "WHERE USR.username=:username")
	UserModel getUserCustomDetail(@Param("username") String username);

	UserModel findByCode(String code);
	
	Boolean existsByUsername(String username);

	Boolean existsByEmail(String email);

	Page<UserModel> findAllByStatus(int status, Pageable pageable);
	
	Page<UserModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<UserModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
	
	@Query("SELECT usr.siteSysSeq FROM UserModel usr"
		+ " WHERE usr.sysSeq = :userSysSeq")
	public Long getUserSiteSysSeq(@Param("userSysSeq") long userSysSeq);
	 
	
	@Modifying
	@Query("UPDATE UserModel usr SET usr.status = -1 "
			+ " WHERE usr.sysSeq =:sysSeq  And usr.versionNo =:versionNo")
	public int deleteUser(@Param("sysSeq") long pvlSysSeq,@Param("versionNo") int pviVersionNo);
	
	@Query("SELECT usr.sysSeq FROM UserModel usr"
			+ " WHERE usr.username = :userName")
	public Long getUserSysSeqByUserName(@Param("userName") String userName);
	
	/*
	 * @Query("SELECT NEW com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel (TT.tblId, TT.tskId, TT.appStatus) "
	 * +
	 * "FROM Users U JOIN U.userGroupCascadeModel UGC JOIN UGC.userGroupModelPrnt UG "
	 * +
	 * "JOIN UG.groupPrivileges GP JOIN SysTableTaskModel TT ON GP.tableId=TT.tblId AND GP.taskId=TT.tskId "
	 * + "WHERE U.username=:userName") public List<SysTableTaskModel>
	 * findTableTasksStatusForUser(@Param("userName") String userName);
	 */

	/*
	 * @Query("SELECT NEW com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel (TT.tblId, TT.tskId, TT.appStatus) "
	 * +
	 * "FROM Users U JOIN U.userGroupCascadeModel.userGroupModelPrnt.groupPrivileges GP JOIN SysTableTaskModel TT ON GP.tableId=TT.tblId AND GP.taskId=TT.tskId "
	 * + "WHERE U.username=:userName") public List<SysTableTaskModel>
	 * findTableTasksStatusForUser(@Param("userName") String userName);
	 */

}