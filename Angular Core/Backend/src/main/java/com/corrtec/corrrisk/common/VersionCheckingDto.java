/**
 * 
 */
package com.corrtec.corrrisk.common;

import java.io.Serializable;

/**
 * This is a general Dto which can be used for any operations entity
 * (Transaction, Part Bought, Distribution, Distribution Amendment etc) for a
 * manual version update, in case if a child record / entity has been updated
 * and the parent's version should also be updated (for concurrency control).
 * <b> This manual update must be avoided when a parent entity is to be updated
 * directly, in this case, @version JPA annotation automatically covers the
 * concurrency control.</b>
 * 
 * @author Asad Sheikh
 * @see javax.persistence.Version
 */

@SuppressWarnings("serial")
public class VersionCheckingDto implements Serializable {

	private long dealSysSeq;

	private int repoVersionNo;
	
	private long status;

	public VersionCheckingDto(long dealSysSeq, int repoVersionNo) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.repoVersionNo = repoVersionNo;
	}
	public VersionCheckingDto(long dealSysSeq, long status) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.status = status;
	}

	public long getStatus() {
		return status;
	}
	public void setStatus(long status) {
		this.status = status;
	}
	public VersionCheckingDto() {

	}

	public long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public int getRepoVersionNo() {
		return repoVersionNo;
	}

	public void setRepoVersionNo(int repoVersionNo) {
		this.repoVersionNo = repoVersionNo;
	}

}
