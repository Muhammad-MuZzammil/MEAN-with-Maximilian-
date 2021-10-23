package com.corrtec.core.limits.common;

/**
 * @author SGD
 *
 */

public interface Revertable<U, V> {

	public Long revertChanges(long sysSeq, int versionNo);
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo);
}
