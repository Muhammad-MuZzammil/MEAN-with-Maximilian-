package com.corrtec.corrrisk.common.translogbackup;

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
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.common.metaobjects.systable.SysTableModel;
import com.corrtec.core.common.metaobjects.systask.SysTaskModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.security.user.User;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "TRX_LOG_BK", schema = "corrriskadmin")
public class TransLogBackupModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Id
	@Column(name = "TRX_LOG_ID")
	private long logId;

	@NotNull
	@Column(name = "TRX_LOG_TBL_ID", precision = 10, scale = 0)
	private long logTableId;

	@NotNull
	@Column(name = "TRX_LOG_TSK_ID", precision = 10, scale = 0)
	private long logTaskId;

	@NotNull
	@Column(name = "TRX_LOG_REC_ID", precision = 19, scale = 0)
	// Normally record IDs are long in most tables with precision=19
	private long logRecordId;

	@NotNull
	@Column(name = "TRX_LOG_USR_ID", length = 50)
	// Should match with the Users table field length
	private String logUserId;

	@Column(name = "TRX_LOG_SITE_ID", precision = 19, scale = 0, nullable = false)
	private long logSiteID;

	@Column(name = "TRX_DEAL_TYPE", length = 2, nullable = false)
	private String logDealType;

	@NotNull
	@Column(name = "TRX_LOG_ACT_DT_TM")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy HH:mm:ss")
	// Translates to Oracle's TIMESTAMP(6) datatype which is correct in this
	// scenario
	private Date logActionDateTime;

	@Column(name = "TRX_LOG_PRNT_REC_ID", nullable = true)
	private Long logParentRecordID;

	@Column(name = "TRX_LOG_STS_ID", nullable = true)
	private Long logRecStatusID;

	@Column(name = "TRX_LOG_USR_SYS_SEQ", precision = 10, scale = 0)
	private Long logUserSysSeq;

	// uni-directional many-to-one association to SysTbl
	// MANY (SetupLog) maps to ONE (SysTbl)
	@ManyToOne(optional = false)
	@JoinColumn(name = "TRX_LOG_TBL_ID", referencedColumnName = "TBL_ID", insertable = false, updatable = false)
	private SysTableModel systbl;

	// uni-directional many-to-one association to Systsk
	// MANY (SetupLog) maps to ONE (SysTsk)
	@ManyToOne(optional = false)
	@JoinColumn(name = "TRX_LOG_TSK_ID", referencedColumnName = "TSK_ID", insertable = false, updatable = false)
	private SysTaskModel systsk;

	// uni-directional many-to-one association to User
	// MANY (SetupLog) maps to ONE (User)
	@ManyToOne(optional = false)
	@JoinColumn(name = "TRX_LOG_USR_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
	private User user;

	// uni-directional many-to-one association to a Site
	// MANY (SetupLog) maps to ONE (Site)
	@ManyToOne(optional = false)
	@JoinColumn(name = "TRX_LOG_SITE_ID", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel site;

	// uni-directional many-to-one association to a Sys Status
	// MANY (SetupLog) maps to ONE (Sys Status)
	@ManyToOne(optional = true)
	@JoinColumn(name = "TRX_LOG_STS_ID", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel recStatus;

	@Column(name = "TRX_LOG_DL_SYS_SEQ", precision = 10, scale = 0)
	private Long logDealTypeSysSeq;

	@ManyToOne(optional = false)
	@JoinColumn(name = "TRX_LOG_DL_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel dealTypeModel;

	public TransLogBackupModel() {

	}

	public TransLogBackupModel(Long trxAmdSysSeq, long logId, @NotNull long logTableId,
			@NotNull long logTaskId, @NotNull long logRecordId, @NotNull String logUserId, long logSiteID,
			String logDealType, @NotNull Date logActionDateTime, Long logParentRecordID, Long logRecStatusID,
			Long logUserSysSeq, SysTableModel systbl, SysTaskModel systsk, User user, SiteModel site,
			StatusModel recStatus, Long logDealTypeSysSeq, SysDealtypeModel dealTypeModel) {
		super();
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.logId = logId;
		this.logTableId = logTableId;
		this.logTaskId = logTaskId;
		this.logRecordId = logRecordId;
		this.logUserId = logUserId;
		this.logSiteID = logSiteID;
		this.logDealType = logDealType;
		this.logActionDateTime = logActionDateTime;
		this.logParentRecordID = logParentRecordID;
		this.logRecStatusID = logRecStatusID;
		this.logUserSysSeq = logUserSysSeq;
		this.systbl = systbl;
		this.systsk = systsk;
		this.user = user;
		this.site = site;
		this.recStatus = recStatus;
		this.logDealTypeSysSeq = logDealTypeSysSeq;
		this.dealTypeModel = dealTypeModel;
	}

	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}

	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}

	public long getLogId() {
		return logId;
	}

	public void setLogId(long logId) {
		logId = logId;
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

	public long getLogSiteID() {
		return logSiteID;
	}

	public void setLogSiteID(long logSiteID) {
		this.logSiteID = logSiteID;
	}

	public String getLogDealType() {
		return logDealType;
	}

	public void setLogDealType(String logDealType) {
		this.logDealType = logDealType;
	}

	public Date getLogActionDateTime() {
		return logActionDateTime;
	}

	public void setLogActionDateTime(Date logActionDateTime) {
		this.logActionDateTime = logActionDateTime;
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

	public Long getLogUserSysSeq() {
		return logUserSysSeq;
	}

	public void setLogUserSysSeq(Long logUserSysSeq) {
		this.logUserSysSeq = logUserSysSeq;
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

	public SiteModel getSite() {
		return site;
	}

	public void setSite(SiteModel site) {
		this.site = site;
	}

	public StatusModel getRecStatus() {
		return recStatus;
	}

	public void setRecStatus(StatusModel recStatus) {
		this.recStatus = recStatus;
	}

	public Long getLogDealTypeSysSeq() {
		return logDealTypeSysSeq;
	}

	public void setLogDealTypeSysSeq(Long logDealTypeSysSeq) {
		this.logDealTypeSysSeq = logDealTypeSysSeq;
	}

	public SysDealtypeModel getDealTypeModel() {
		return dealTypeModel;
	}

	public void setDealTypeModel(SysDealtypeModel dealTypeModel) {
		this.dealTypeModel = dealTypeModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}