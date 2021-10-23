/**
 * This package contains the classes related to the audit log for setup objects / entities. 
 */
package com.corrtec.core.common.auditlog;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;


/**
 * A PagingAndSortingRepository based repo for saving, retrieving the setup log records.
 * In addition to the readily available methods, this repo does have two additional
 * methods to perform a specialized search (of the setup log) based on a recordID and based on 
 * a specific user ID.  
 * @author Asad Sheikh
 * @see SetupLogModel
 * @see SetupLogDto
 * 
*/

@Repository
public interface SetupLogRepository extends PagingAndSortingRepository<SetupLogModel, Long> {
	
	/**
	 * This method returns the setup log records (i.e. the audit logs) for a particular
	 * setup record item in a descending order. 
	 * @author Asad Sheikh
	 * @param pageable GridRequestObject (must also include the tableID and recordID parameter)
	 * @param tableID EnmSysTable's compatible value of a setup module
	 * @param recordID The numeric ID (sysSeq) of a setup record 
	 * @return SetupLogDto Model containing all log actions on a setup record 
	 * @see SetupLogDto
	 */
	@Query("SELECT NEW com.corrtec.core.common.auditlog.SetupLogDto "
			+ "(sl.LogId, sl.logTableId, tbl.tableDesc, sl.logTaskId, tsk.taskDesc, sl.logRecordId, usr.name, usr.username, usr.siteModel, sl.logActionDateTime) "
			+ "FROM SetupLogModel sl JOIN sl.systbl tbl JOIN sl.systsk tsk JOIN sl.user usr "
			+ "WHERE sl.logTableId=:tableID AND sl.logRecordId=:recordID "
			+ "ORDER BY sl.LogId DESC")
	public Page<SetupLogDto> findLogByRecordIDAndTableID(Pageable pageable,
					@Param("tableID") long tableID,
					@Param("recordID") long recordID);
	
	/**
	 * This method returns the setup log records (i.e. the audit logs) for a particular
	 * user. The user ID must be provided as an input parameter to this method to fetch
	 * audit data from all setup modules.
	 * Special Note - If GridRequestObject (in pageable param) does not container the user ID then the 
	 * caller must derive it from the SecurityContextHolder.getContext().getAuthentication().getName() method) 
	 * @author Asad Sheikh
	 * @param pageable - GridRequestObject (also containing the user ID in consideration)
	 * @param logUserId - The actual user ID (not the name)
	 * @return SetupLogDto Model containing all log actions of a user in Setup Module
	 * @see SetupLogDto 
	 */
	
	@Query("SELECT NEW com.corrtec.core.common.auditlog.SetupLogDto "
			+ "(sl.LogId, sl.logTableId, tbl.tableDesc, sl.logTaskId, tsk.taskDesc, sl.logRecordId, usr.name, usr.username, usr.siteModel, sl.logActionDateTime) "
			+ "FROM SetupLogModel sl JOIN sl.systbl tbl JOIN sl.systsk tsk JOIN sl.user usr "
			+ "WHERE sl.logUserId=:userId "
			+ "ORDER BY sl.LogId DESC")
	public Page<SetupLogDto> findLogByUserName(Pageable pageable,
					@Param("userId") String logUserId);
	
}
