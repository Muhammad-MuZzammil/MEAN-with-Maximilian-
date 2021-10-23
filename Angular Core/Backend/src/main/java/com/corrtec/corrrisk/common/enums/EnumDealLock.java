package com.corrtec.corrrisk.common.enums;

public enum EnumDealLock {


	AUTO_LOCK (10),
	EXPLICIT_LOCK (30),
	PARENT_LOCK(20);
	
	private final int dealLockId;

	private EnumDealLock(int dealLockId) {
		this.dealLockId = dealLockId;
	}

	public int getDealLockId() {
		return dealLockId;
	}
	
}
