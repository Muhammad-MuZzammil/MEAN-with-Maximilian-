package com.corrtec.core.configuration.businessPolicy.actortype;

/**
 * @author Natesh Kumar
 *
 */

public class SysActorGridDto {

	private long sysSeq;
	
	private String actorCode;
	
	private String actorName;

	
	
	public SysActorGridDto() {
		
	}

	public SysActorGridDto(long sysSeq, String actorCode, String actorName) {
		
		this.sysSeq = sysSeq;
		this.actorCode = actorCode;
		this.actorName = actorName;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getActorCode() {
		return actorCode;
	}

	public void setActorCode(String actorCode) {
		this.actorCode = actorCode;
	}

	public String getActorName() {
		return actorName;
	}

	public void setActorName(String actorName) {
		this.actorName = actorName;
	}
	
		
}
