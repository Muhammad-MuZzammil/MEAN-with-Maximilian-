package com.corrtec.springbatch;

import java.util.Date;

import org.springframework.batch.core.JobParameters;

public class DealProcessDto {
	
	private Long sysSeq;
	private Long prntSysSeq;
	
	private String dealType;
	private String prntDealType;
	
	private int versionNo;
	
	private int isBidDeal;
	private int isDetached;
	
	private Long leSysSeq;
	
	private int status;
	private Long secStatus;
	private Long lstActnStatus;
	
	private Date appValDate;
	
	private JobParameters params;

	
	
	public DealProcessDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getPrntSysSeq() {
		return prntSysSeq;
	}

	public void setPrntSysSeq(Long prntSysSeq) {
		this.prntSysSeq = prntSysSeq;
	}

	public String getDealType() {
		return dealType;
	}

	public void setDealType(String dealType) {
		this.dealType = dealType;
	}

	public String getPrntDealType() {
		return prntDealType;
	}

	public void setPrntDealType(String prntDealType) {
		this.prntDealType = prntDealType;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getIsBidDeal() {
		return isBidDeal;
	}

	public void setIsBidDeal(int isBidDeal) {
		this.isBidDeal = isBidDeal;
	}

	public int getIsDetached() {
		return isDetached;
	}

	public void setIsDetached(int isDetached) {
		this.isDetached = isDetached;
	}

	public Long getLeSysSeq() {
		return leSysSeq;
	}

	public void setLeSysSeq(Long leSysSeq) {
		this.leSysSeq = leSysSeq;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Long getSecStatus() {
		return secStatus;
	}

	public void setSecStatus(Long secStatus) {
		this.secStatus = secStatus;
	}

	public Long getLstActnStatus() {
		return lstActnStatus;
	}

	public void setLstActnStatus(Long lstActnStatus) {
		this.lstActnStatus = lstActnStatus;
	}
 
	public Date getAppValDate() {
		return appValDate;
	}

	public void setAppValDate(Date appValDate) {
		this.appValDate = appValDate;
	}

	public DealProcessDto(Long sysSeq, String dealType, int versionNo, int isBidDeal, int isDetached, Long leSysSeq,
			int status, Long secStatus, Long lstActnStatus, Date appValDate) {
		super();
		this.sysSeq = sysSeq;
		this.dealType = dealType;
		this.versionNo = versionNo;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.leSysSeq = leSysSeq;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.appValDate = appValDate;
		this.params = new JobParameters();
	}
	

	public DealProcessDto(Long sysSeq, String dealType,Long prntSysSeq ,int versionNo, int isBidDeal, int isDetached, Long leSysSeq,
			int status, Long secStatus, Long lstActnStatus, Date appValDate) {
		super();
		this.sysSeq = sysSeq;
		this.dealType = dealType;
		this.prntSysSeq = prntSysSeq;
		this.versionNo = versionNo;
		this.isBidDeal = isBidDeal;
		this.isDetached = isDetached;
		this.leSysSeq = leSysSeq;
		this.status = status;
		this.secStatus = secStatus;
		this.lstActnStatus = lstActnStatus;
		this.appValDate = appValDate;
		this.params = new JobParameters();
	}
	
	
	

	public JobParameters getParams() {
		return params;
	}

	public void setParams(JobParameters params) {
		this.params = params;
	}
	
	
	
	

}
