package com.corrtec.core.configuration.process;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;

@Entity
@Table(schema = "crlmtmeta", name="SYS_PROCESS")
public class ProcessModel {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="PROCESS_SYS_SEQ", unique=true, nullable=false, precision=10)
	private long sysSeq;
	
	@Column(name="PROCESS_CODE",nullable=false, precision=20)
	private String processCode;
	
	@Column(name = "PROCESS_NAME", length = 70)
	private String processName;
	
	@Column(name = "IS_EOD_PROCESS", precision = 1)
	private Integer isEODProcess;
	
	@Column(name = "IS_ENABLE", precision = 1)
	private Integer isEnable;
	
	@Column(name = "IS_ALLOW_MANUAL", precision = 1)
	private Byte isAllowManual;
	
	@Column(name = "IS_ON_VERIFY", precision = 1)
	private Integer isOnVerify;
	
	@Column(name = "RETRY_ATTEMPT", precision = 7)
	private Integer retryAttempt;
	
	
	
	@OneToMany(mappedBy = "processModel", cascade = CascadeType.ALL)
	private List<ScheduleModel> scheduleModel = new ArrayList<>();



	public long getSysSeq() {
		return sysSeq;
	}



	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}



	public String getProcessCode() {
		return processCode;
	}



	public void setProcessCode(String processCode) {
		this.processCode = processCode;
	}



	public String getProcessName() {
		return processName;
	}



	public void setProcessName(String processName) {
		this.processName = processName;
	}



	public Integer getIsEODProcess() {
		return isEODProcess;
	}



	public void setIsEODProcess(Integer isEODProcess) {
		this.isEODProcess = isEODProcess;
	}



	public Integer getIsEnable() {
		return isEnable;
	}



	public void setIsEnable(Integer isEnable) {
		this.isEnable = isEnable;
	}



	public Byte getIsAllowManual() {
		return isAllowManual;
	}



	public void setIsAllowManual(Byte isAllowManual) {
		this.isAllowManual = isAllowManual;
	}



	public Integer getIsOnVerify() {
		return isOnVerify;
	}



	public void setIsOnVerify(Integer isOnVerify) {
		this.isOnVerify = isOnVerify;
	}



	public Integer getRetryAttempt() {
		return retryAttempt;
	}



	public void setRetryAttempt(Integer retryAttempt) {
		this.retryAttempt = retryAttempt;
	}



	public List<ScheduleModel> getScheduleModel() {
		return scheduleModel;
	}



	public void setScheduleModel(List<ScheduleModel> scheduleModel) {
		this.scheduleModel = scheduleModel;
	}



	
	
	
}
