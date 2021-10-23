package com.corrtec.core.configuration.scheduling.scheduler;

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
import javax.persistence.Version;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.process.ProcessModel;





@Entity
@Table(schema = "CRLMTMETA", name = "SYS_PROCESS_SCHEDULE")
public class ScheduleModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "SYS_SEQ", unique = true, nullable = false, precision = 10)
	private Long sysSeq;
	
	@Column(name="PROCESS_SYS_SEQ", nullable=false, precision=10)
	private long processSysSeq;

	@Column(name = "CODE", length = 100, nullable = false)
	private String scheduleCode;
	
	@Column(name = "NAME", length = 100, nullable = false)
	private String scheduleName;

	@Column(name = "CRON_EXP", length = 100, nullable = false)
	private String cronExpression;

	@Column(name = "IS_EXECUTING",  nullable = true)
	private Byte isExecuting;


	@Column(name = "LAST_EXECUTED_ON",  nullable = true)
	private Date lastExecution;

	@Column(name = "NEXT_EXECUTION_ON", nullable = true)
	private Date nextExecution;

	@Column(name = "READABLE_CRON", length = 2000, nullable = true)
	private String readableCron;
	

	@Column(name = "IS_QUEUED",  nullable = true)
	private Byte isQueued;
	
	@Column(name = "IS_MANUAL",  nullable = true)
	private Byte isManual;

	@Column(name = "IS_ACTN_BASED",  nullable = true)
	private Byte isActionBased;

	
	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@Column(name = "STATUS", nullable = false)
	private int status;
	
	
	public Byte getIsActionBased() {
		return isActionBased;
	}

	public void setIsActionBased(Byte isActionBased) {
		this.isActionBased = isActionBased;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "PROCESS_SYS_SEQ", referencedColumnName = "PROCESS_SYS_SEQ", 
	insertable = false, updatable = false)
	private ProcessModel processModel;

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getProcessSysSeq() {
		return processSysSeq;
	}

	public void setProcessSysSeq(long processSysSeq) {
		this.processSysSeq = processSysSeq;
	}

	public String getScheduleCode() {
		return scheduleCode;
	}

	public void setScheduleCode(String scheduleCode) {
		this.scheduleCode = scheduleCode;
	}

	public String getScheduleName() {
		return scheduleName;
	}

	public void setScheduleName(String scheduleName) {
		this.scheduleName = scheduleName;
	}

	public String getCronExpression() {
		return cronExpression;
	}

	public void setCronExpression(String cronExpression) {
		this.cronExpression = cronExpression;
	}

	public Byte getIsExecuting() {
		return isExecuting;
	}

	public void setIsExecuting(Byte isExecuting) {
		this.isExecuting = isExecuting;
	}

	public Date getLastExecution() {
		return lastExecution;
	}

	public void setLastExecution(Date lastExecution) {
		this.lastExecution = lastExecution;
	}

	public Date getNextExecution() {
		return nextExecution;
	}

	public void setNextExecution(Date nextExecution) {
		this.nextExecution = nextExecution;
	}

	public String getReadableCron() {
		return readableCron;
	}

	public void setReadableCron(String readableCron) {
		this.readableCron = readableCron;
	}

	public Byte getIsQueued() {
		return isQueued;
	}

	public void setIsQueued(Byte isQueued) {
		this.isQueued = isQueued;
	}

	public Byte getIsManual() {
		return isManual;
	}

	public void setIsManual(Byte isManual) {
		this.isManual = isManual;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public ProcessModel getProcessModel() {
		return processModel;
	}

	public void setProcessModel(ProcessModel processModel) {
		this.processModel = processModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
	

}


