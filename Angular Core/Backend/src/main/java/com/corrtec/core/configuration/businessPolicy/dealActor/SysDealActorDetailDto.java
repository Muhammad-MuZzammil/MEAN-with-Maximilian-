package com.corrtec.core.configuration.businessPolicy.dealActor;

public class SysDealActorDetailDto {

	
	private long sysSeq;
	
	private long dealTypeSysSeq;
	
	private String dealTypeName;
	
	private long actorTypeSysSeq;
	
	private String actorName;
	
	
	private byte isMandatory;
	
	private byte isBlockLimit;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public String getDealTypeName() {
		return dealTypeName;
	}

	public void setDealTypeName(String dealTypeName) {
		this.dealTypeName = dealTypeName;
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public String getActorName() {
		return actorName;
	}

	public void setActorName(String actorName) {
		this.actorName = actorName;
	}

	public byte getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(byte isMandatory) {
		this.isMandatory = isMandatory;
	}

	public byte getIsBlockLimit() {
		return isBlockLimit;
	}

	public void setIsBlockLimit(byte isBlockLimit) {
		this.isBlockLimit = isBlockLimit;
	}
	

}

