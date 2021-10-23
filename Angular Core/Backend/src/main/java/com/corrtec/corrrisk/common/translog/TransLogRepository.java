/**
 * This package contains the classes related to the audit log for setup objects / entities. 
 */
package com.corrtec.corrrisk.common.translog;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.common.ApprovalDetailDto;
import com.corrtec.corrrisk.transaction.TransactionLookupDto;


/**
 * A PagingAndSortingRepository based repo for saving, retrieving the setup log records.
 * In addition to the readily available methods, this repo does have two additional
 * methods to perform a specialized search (of the setup log) based on a recordID and based on 
 * a specific user ID.  
 * @author Asad Sheikh
 * @see TransLogModel
 * @see TransLogDto
 * 
*/

@Repository
public interface TransLogRepository extends PagingAndSortingRepository<TransLogModel, Long> {
	
	/**
	 * This method returns the operations log records (i.e. the audit logs) for a particular
	 * transaction item in a descending order.
	 * It fetches the log records based on current Trx sys sequence to search for it's log entries
	 * or it's child entries (by using the field locParentRecordID) 
	 * @author Asad Sheikh
	 * @param pageable GridRequestObject (must also include the tableID and recordID parameter)
	 * @param recordID The numeric ID (sysSeq) of a transaction record 
	 * @return TransLogDto Model containing all log actions on a transaction record 
	 * @see TransLogDto
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.translog.TransLogDto "
			+ "(sl.LogId, sl.logTableId, tbl.tableDesc, sl.logTaskId, tsk.taskDesc, "
			+ "sl.logRecordId, usr.name, usr.username, sl.logSiteID, site.siteName, "
			+ "dltp.dealTypeName, sl.logParentRecordID, sl.logRecStatusID, "
			+ "status.statusDescr, sl.logActionDateTime) "
			+ "FROM TransLogModel sl JOIN sl.systbl tbl JOIN sl.systsk tsk JOIN sl.user usr "
			+ "JOIN sl.site site JOIN sl.recStatus status JOIN sl.dealTypeModel dltp "
			+ "WHERE sl.logRecordId=:recordID OR sl.logParentRecordID=:recordID "
			+ "ORDER BY sl.LogId DESC")
	public Page<TransLogDto> findLogForTransByRecordID(Pageable pageable,
					@Param("recordID") long recordID);
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.translog.TransLogDto "
			+ "(sl.LogId, sl.logTableId, tbl.tableDesc, sl.logTaskId, tsk.taskDesc, "
			+ "sl.logRecordId, usr.name, usr.username, sl.logSiteID, site.siteName, "
			+ "dltp.dealTypeName, sl.logParentRecordID, sl.logRecStatusID, "
			+ "status.statusDescr, sl.logActionDateTime) "
			+ "FROM TransLogModel sl JOIN sl.systbl tbl JOIN sl.systsk tsk JOIN sl.user usr "
			+ "JOIN sl.site site JOIN sl.recStatus status JOIN sl.dealTypeModel dltp "
			+ "WHERE sl.logRecordId=:recordID OR sl.logParentRecordID=:recordID "
			+ "ORDER BY sl.LogId DESC")
	public List<TransLogDto> findLogForTransByRecordID(@Param("recordID") long recordID);
	
	/**
	 * This method returns the operations log records (i.e. the audit logs) for a particular
	 * transaction item in a descending order.
	 * It fetches the log records based on current Trx sys sequence to search for it's log entries
	 * or it's child entries (by using the field locParentRecordID) 
	 * @author Asad Sheikh
	 * @param pageable GridRequestObject (must also include the tableID and recordID parameter)
	 * @param recordID The numeric ID (sysSeq) of a child deal record
	 * @param tableID The EnmSysTable compatible tableID of the current operations record 
	 * @return TransLogDto Model containing all log actions on an operations (child deal) record 
	 * @see TransLogDto
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.translog.TransLogDto "
			+ "(sl.LogId, sl.logTableId, tbl.tableDesc, sl.logTaskId, tsk.taskDesc, "
			+ "sl.logRecordId, usr.name, usr.username, sl.logSiteID, site.siteName, "
			+ "sl.logDealType, sl.logParentRecordID, sl.logRecStatusID, "
			+ "status.statusDescr, sl.logActionDateTime) "
			+ "FROM TransLogModel sl JOIN sl.systbl tbl JOIN sl.systsk tsk JOIN sl.user usr "
			+ "JOIN sl.site site JOIN sl.recStatus status "
			+ "WHERE sl.logRecordId=:recordID AND sl.logTableId=:tableID "
			+ "ORDER BY sl.LogId DESC")
	public Page<TransLogDto> findLogForChildDealsByRecordID(Pageable pageable,
				@Param("tableID") long tableID,	
				@Param("recordID") long recordID);
	
	/**
	 * This method fetches the FIRST APPROVER details from the TransLogModel for a operations record.
	 * @param logTableId Table ID for T/PB/TA/D etc
	 * @param logRecordId The numeric system sequence of the record.
	 * @return ApprovalDetailDto which needs to be merged with second approver data.
	 */
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.ApprovalDetailDto "
			+ " ( trx.logRecordId, trx.logActionDateTime, 0L, userModel.name, CURRENT_DATE, -1L, 'N/A') "
			+ " FROM TransLogModel trx"
			+ " JOIN trx.user userModel"
			+ " WHERE trx.logTableId = :logTableId AND trx.logRecordId = :logRecordId "
			+ " AND trx.logTaskId = 581") // TaskID = 581 (First Approve)
	public List<ApprovalDetailDto> fetchFirstApproverDetailFromLog(@Param("logTableId") long logTableId,
					@Param("logRecordId") long logRecordId);
	
	
	/**
	 * This method fetches the SECOND APPROVER details from the TransLogModel for a operations record.
	 * @param logTableId Table ID for T/PB/TA/D etc
	 * @param logRecordId The numeric system sequence of the record.
	 * @return ApprovalDetailDto which needs to be merged with first approver data.
	 */
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.ApprovalDetailDto "
			+ " ( trx.logRecordId, CURRENT_DATE, -1L, 'N/A', trx.logActionDateTime, 0L, userModel.name) "
			+ " FROM TransLogModel trx"
			+ " JOIN trx.user userModel"
			+ " WHERE trx.logTableId = :logTableId AND trx.logRecordId = :logRecordId "
			+ " AND trx.logTaskId = 580") // TaskID = 580 (Second Approve)
	public ApprovalDetailDto fetchSecondApproverDetailFromLog(@Param("logTableId") long logTableId,
					@Param("logRecordId") long logRecordId);
	
}
