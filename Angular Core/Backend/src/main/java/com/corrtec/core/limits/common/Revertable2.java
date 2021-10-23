package com.corrtec.core.limits.common;

/**
 * @author SGD
 *
 */

public interface Revertable2<U, V> {

	public Long revertChanges(long sysSeq, int versionNo);
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo);

	public void incrementVersionOfVerifiedModel(V verifiedModel);

	public void incrementVersionOfUnverifiedModel(U verifiedModel);

	public void setStatusOfVerifiedModel(V verifiedModel, int status);

	public Long getSysSeqOfVerifiedModel(V verifiedModel);

	public V mapUnverifiedModelToVerifiedModel(U unverifiedModel);

	public U mapVerifiedModelToUnverifiedModel(V verifiedModel);

	public abstract long getSysSeq(U objModel);

	public abstract void setStatus(U objModel, int s);

	public abstract int getStatus(U objModel);

	public abstract int getVersionNo(U objModel);

	public abstract void setVersionNo(U objModel, int v);
	
	//public abstract EnmSysTable getTableId();

}
