package com.corrtec.core.common;

import java.util.Map;

public class UpdateRequest {

	private long sysSeq;
	private int versionNo;
	
	
	private long prntLmtSysSeq;
	private int prntLmtVersionNo;
	
	
	Map<String,Object> updateArgs ;
	
	
	public Map<String, Object> getUpdateArgs() {
		return updateArgs;
	}

	public void setUpdateArgs(Map<String, Object> updateArgs) {
		this.updateArgs = updateArgs;
	}

	public long getSysSeq() {
		return sysSeq;
	}
	
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	
	public int getVersionNo() {
		return versionNo;
	}
	
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	
	
	
	
	public long getPrntLmtSysSeq() {
		return prntLmtSysSeq;
	}

	public void setPrntLmtSysSeq(long prntLmtSysSeq) {
		this.prntLmtSysSeq = prntLmtSysSeq;
	}

	public int getPrntLmtVersionNo() {
		return prntLmtVersionNo;
	}

	public void setPrntLmtVersionNo(int prntLmtVersionNo) {
		this.prntLmtVersionNo = prntLmtVersionNo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + versionNo;
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UpdateRequest other = (UpdateRequest) obj;
		if (sysSeq != other.sysSeq)
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}
	
	@Override
	public String toString() {
		return "UpdateRequest [sysSeq=" + sysSeq + ", versionNo=" + versionNo + "]";
	}
	
}
