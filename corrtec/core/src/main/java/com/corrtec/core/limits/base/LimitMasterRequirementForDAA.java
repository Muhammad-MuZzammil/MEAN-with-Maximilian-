package com.corrtec.core.limits.base;

public interface LimitMasterRequirementForDAA {

	public boolean isLimitMasterExists(long masterSysSeq, long leSysSeq);
	
	public long autoCreateLimitMaster(long masterSysSeq, long leSysSeq, long cuSysSeq);
	
}
