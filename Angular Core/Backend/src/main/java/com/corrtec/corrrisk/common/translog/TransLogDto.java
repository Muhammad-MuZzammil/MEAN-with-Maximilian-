/**
 * 
 */
package com.corrtec.corrrisk.common.translog;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.common.metaobjects.systask.SysTaskModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.security.user.User;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * A Dto for the audit log records of the operations objects / entities. This
 * Dto class can be used to display the audit log data to the end user. Note:
 * This Dto fetches the audit log records by performing JPQL joins to the
 * referenced entities (SysTable, SysTask, Site, and User).
 * 
 * @author Asad Sheikh
 * @see TransLogModel
 */

@SuppressWarnings("serial")
public class TransLogDto implements Serializable {

	private long LogId;

	private long logTableId;
	private String logTableDescr;

	private long logTaskId;
	private String logTaskDescr;

	private long logRecordId;
	private String logUserName;

	private String logUserCode;

	private long logSiteID;
	private String logSiteName;

	private String logDealType;
	
	private Long logParentRecordID;
	
	private Long logRecStatusID;
	private String logRecStatusDescr;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	private Date logActionDateTime;

	public TransLogDto() {}
	

	public TransLogDto(long logId, long logTableId, String logTableDescr, long logTaskId, String logTaskDescr,
			long logRecordId, String logUserName, String logUserCode, long logSiteID, String logSiteName,
			String logDealType, Long logParentRecordID, Long logRecStatusID, String logRecStatusDescr,
			Date logActionDateTime) {
		super();
		LogId = logId;
		this.logTableId = logTableId;
		this.logTableDescr = logTableDescr;
		this.logTaskId = logTaskId;
		this.logTaskDescr = logTaskDescr;
		this.logRecordId = logRecordId;
		this.logUserName = logUserName;
		this.logUserCode = logUserCode;
		this.logSiteID = logSiteID;
		this.logSiteName = logSiteName;
		this.logDealType = logDealType;
		this.logParentRecordID = logParentRecordID;
		this.logRecStatusID = logRecStatusID;
		this.logRecStatusDescr = logRecStatusDescr;
		this.logActionDateTime = logActionDateTime;
	}


	public long getLogSiteID() {
		return logSiteID;
	}

	public void setLogSiteID(long logSiteID) {
		this.logSiteID = logSiteID;
	}

	public String getLogSiteName() {
		return logSiteName;
	}

	public void setLogSiteName(String logSiteName) {
		this.logSiteName = logSiteName;
	}

	public String getLogUserCode() {
		return logUserCode;
	}

	public void setLogUserCode(String logUserCode) {
		this.logUserCode = logUserCode;
	}

	public long getLogId() {
		return LogId;
	}

	public void setLogId(long logId) {
		LogId = logId;
	}

	public long getLogTableId() {
		return logTableId;
	}

	public void setLogTableId(long logTableId) {
		this.logTableId = logTableId;
	}

	public long getLogTaskId() {
		return logTaskId;
	}

	public String getLogTaskDescr() {
		return logTaskDescr;
	}

	public void setLogTaskDescr(String logTaskDescr) {
		this.logTaskDescr = logTaskDescr;
	}

	public String getLogTableDescr() {
		return logTableDescr;
	}

	public void setLogTableDescr(String logTableDescr) {
		this.logTableDescr = logTableDescr;
	}

	public void setLogTaskId(long logTaskId) {
		this.logTaskId = logTaskId;
	}

	public long getLogRecordId() {
		return logRecordId;
	}

	public void setLogRecordId(long logRecordId) {
		this.logRecordId = logRecordId;
	}

	public String getLogUserName() {
		return logUserName;
	}

	public void setLogUserName(String logUserName) {
		this.logUserName = logUserName;
	}

	public Date getLogActionDateTime() {
		return logActionDateTime;
	}

	public void setLogActionDateTime(Date logActionDateTime) {
		this.logActionDateTime = logActionDateTime;
	}

	public String getLogDealType() {
		return logDealType;
	}

	public void setLogDealType(String logDealType) {
		this.logDealType = logDealType;
	}


	public String getLogRecStatusDescr() {
		return logRecStatusDescr;
	}

	public void setLogRecStatusDescr(String logRecStatusDescr) {
		this.logRecStatusDescr = logRecStatusDescr;
	}


	public Long getLogParentRecordID() {
		return logParentRecordID;
	}


	public void setLogParentRecordID(Long logParentRecordID) {
		this.logParentRecordID = logParentRecordID;
	}


	public Long getLogRecStatusID() {
		return logRecStatusID;
	}


	public void setLogRecStatusID(Long logRecStatusID) {
		this.logRecStatusID = logRecStatusID;
	}

}
