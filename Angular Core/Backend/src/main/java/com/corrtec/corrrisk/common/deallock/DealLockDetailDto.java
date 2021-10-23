package com.corrtec.corrrisk.common.deallock;

import java.util.Date;


/**
 * @author Natesh Kumar
 *
 */

public class DealLockDetailDto {

	
	
	private long sysSeq;
		
	private Long trxSysSeq;
	
	private Long trxPbSysSeq;
	
	private Long trxDistSysSeq;
	
	private Long dlTypeSysSeq;
		
	private Long lockBySysSeq;

	private int lockId;
	
	private Date lockOn;

	private Date expireOn;

	private String lockByUserName;
	
	private int isLockByOtherUser;
	
	private int isLockByMe;
	
	private int isExplicitLock;
	
	private String name;
	
	public DealLockDetailDto(long sysSeq, Long trxSysSeq, Long trxPbSysSeq, Long trxDistSysSeq, Long dlTypeSysSeq,
			Long lockBySysSeq, int lockId, Date lockOn, Date expireOn,String lockByUserName,	String name, int isLockByOtherUser,int isLockByMe, int isExplicitLock
		) {
		super();
		this.sysSeq = sysSeq;
		this.trxSysSeq = trxSysSeq;
		this.trxPbSysSeq = trxPbSysSeq;
		this.trxDistSysSeq = trxDistSysSeq;
		this.dlTypeSysSeq = dlTypeSysSeq;
		this.lockBySysSeq = lockBySysSeq;
		this.lockId = lockId;
		this.lockOn = lockOn;
		this.expireOn = expireOn;
		this.lockByUserName= lockByUserName;
		this.isLockByOtherUser= isLockByOtherUser;
		this.isLockByMe = isLockByMe;
		this.isExplicitLock= isExplicitLock;
		this.name = name;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public Long getTrxDistSysSeq() {
		return trxDistSysSeq;
	}

	public void setTrxDistSysSeq(Long trxDistSysSeq) {
		this.trxDistSysSeq = trxDistSysSeq;
	}

	public Long getDlTypeSysSeq() {
		return dlTypeSysSeq;
	}

	public void setDlTypeSysSeq(Long dlTypeSysSeq) {
		this.dlTypeSysSeq = dlTypeSysSeq;
	}

	public Long getLockBySysSeq() {
		return lockBySysSeq;
	}

	public void setLockBySysSeq(Long lockBySysSeq) {
		this.lockBySysSeq = lockBySysSeq;
	}

	public int getLockId() {
		return lockId;
	}

	public void setLockId(int lockId) {
		this.lockId = lockId;
	}

	public Date getLockOn() {
		return lockOn;
	}

	public void setLockOn(Date lockOn) {
		this.lockOn = lockOn;
	}

	public Date getExpireOn() {
		return expireOn;
	}

	public void setExpireOn(Date expireOn) {
		this.expireOn = expireOn;
	}

	public String getLockByUserName() {
		return lockByUserName;
	}

	public void setLockByUserName(String lockByUserName) {
		this.lockByUserName = lockByUserName;
	}

	public int getIsLockByOtherUser() {
		return isLockByOtherUser;
	}

	public void setIsLockByOtherUser(int isLockByOtherUser) {
		this.isLockByOtherUser = isLockByOtherUser;
	}

	public int getIsLockByMe() {
		return isLockByMe;
	}

	public void setIsLockByMe(int isLockByMe) {
		this.isLockByMe = isLockByMe;
	}

	public int getIsExplicitLock() {
		return isExplicitLock;
	}

	public void setIsExplicitLock(int isExplicitLock) {
		this.isExplicitLock = isExplicitLock;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	
}
