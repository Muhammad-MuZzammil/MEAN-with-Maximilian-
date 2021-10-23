/**
 * 
 */
package com.corrtec.core.common.auditlog;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.common.metaobjects.systask.SysTaskModel;
import com.corrtec.core.security.user.User;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * Entity class for the audit log records of the setup objects / entities.
 * Note: It has Foreign Key Relationships with the SysTable, SysTask, and User entities.
 * @author Asad Sheikh
 * @see SysTableModel
 * @see SysTaskModel
 * @see User
 *
 */

@Entity
@Table(name="setuplog", schema="crsetupadmin")
public class SetupLogModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="ST_LOG_ID")
	private long LogId;
	
	@NotNull
	@Column(name = "ST_LOG_TBL_ID", precision=10, scale=0)
	private long logTableId;
	
	@NotNull
	@Column(name = "ST_LOG_TSK_ID", precision=10, scale=0)
	private long logTaskId;
	
	@NotNull
	@Column(name = "ST_LOG_REC_ID", precision=19, scale=0) 
	//Normally record IDs are long in most tables with precision=19
	private long logRecordId;
	
	@NotNull
	@Column(name = "ST_LOG_USR_ID", length=50) 
	//Should match with the Users table field length
	private String logUserId;


	@NotNull
	@Column(name = "ST_LOG_ACT_DT_TM")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	//Translates to Oracle's TIMESTAMP(6) datatype which is correct in this scenario
	private Date logActionDateTime;
	
	//uni-directional many-to-one association to SysTbl
	//MANY (SetupLog) maps to ONE (SysTbl)
	@ManyToOne
	@JoinColumn(name="ST_LOG_TBL_ID",insertable=false, updatable=false)
	private SysTableModel systbl;

	//uni-directional many-to-one association to Systsk
	//MANY (SetupLog) maps to ONE (SysTsk)
	@ManyToOne
	@JoinColumn(name="ST_LOG_TSK_ID", insertable=false, updatable=false)
	private SysTaskModel systsk;

	@Column(name = "ST_LOG_USR_SYS_SEQ", precision = 10, scale = 0) 
	private Long logUserSysSeq;
	
	//uni-directional many-to-one association to User
	//MANY (SetupLog) maps to ONE (User)
	@ManyToOne
	@JoinColumn(name="ST_LOG_USR_SYS_SEQ", referencedColumnName="ID",
			insertable=false, updatable=false)
	private User user;
	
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

	public void setLogTaskId(long logTaskId) {
		this.logTaskId = logTaskId;
	}

	public long getLogRecordId() {
		return logRecordId;
	}

	public void setLogRecordId(long logRecordId) {
		this.logRecordId = logRecordId;
	}

	public String getLogUserId() {
		return logUserId;
	}

	public void setLogUserId(String logUserId) {
		this.logUserId = logUserId;
	}

	public Date getLogActionDateTime() {
		return logActionDateTime;
	}

	public void setLogActionDateTime(Date logActionDateTime) {
		this.logActionDateTime = logActionDateTime;
	}

	public SysTableModel getSystbl() {
		return systbl;
	}

	public void setSystbl(SysTableModel systbl) {
		this.systbl = systbl;
	}

	public SysTaskModel getSystsk() {
		return systsk;
	}

	public void setSystsk(SysTaskModel systsk) {
		this.systsk = systsk;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Long getLogUserSysSeq() {
		return logUserSysSeq;
	}

	public void setLogUserSysSeq(Long logUserSysSeq) {
		this.logUserSysSeq = logUserSysSeq;
	}	
	
	
	
}