/**
 * 
 */
package com.corrtec.core.common.auditlog;

import java.io.Serializable;
import java.util.Date;

import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.common.metaobjects.systask.SysTaskModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.security.user.User;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * A Dto for the audit log records of the setup objects / entities. This Dto
 * class can be used to display the audit log data to the end user. Note: This
 * Dto fetches the audit log records by performing JPQL joins to the referenced
 * entities (SysTable, SysTask, and User).
 * 
 * @author Asad Sheikh
 * @see SetupLogModel
 */

@SuppressWarnings("serial")
public class SetupLogDto implements Serializable {

	private long LogId;

	private long logTableId;
	private String logTableDescr;

	private long logTaskId;
	private String logTaskDescr;

	private long logRecordId;
	private String logUserName;

	private String logUserCode;

	private SiteModel siteModel;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	private Date logActionDateTime;

	public SetupLogDto(long logId, long logTableId, String logTableDescr, long logTaskId, String logTaskDescr,
			long logRecordId, String logUserName, String logUserCode, SiteModel siteModel, Date logActionDateTime) {
		super();
		LogId = logId;
		this.logTableId = logTableId;
		this.logTableDescr = logTableDescr;
		this.logTaskId = logTaskId;
		this.logTaskDescr = logTaskDescr;
		this.logRecordId = logRecordId;
		this.logUserName = logUserName;
		this.logUserCode = logUserCode;
		this.siteModel = siteModel;
		this.logActionDateTime = logActionDateTime;
	}

	public SiteModel getSiteModel() {
		return siteModel;
	}

	public void setSiteModel(SiteModel siteModel) {
		this.siteModel = siteModel;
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

}
