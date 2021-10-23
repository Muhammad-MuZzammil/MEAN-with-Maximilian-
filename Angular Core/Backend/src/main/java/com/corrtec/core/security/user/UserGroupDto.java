package com.corrtec.core.security.user;

public class UserGroupDto {
	
	private long sysSeq;

	private String groupCode;

	private String groupName;

	private String statusDescr;

	public UserGroupDto() {
		
	}
	
	public UserGroupDto(long groupUserSysSeq, String groupCode, String groupName, String statusDescr) {
		super();
		this.sysSeq = groupUserSysSeq;
		this.groupCode = groupCode;
		this.groupName = groupName;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long groupUserSysSeq) {
		this.sysSeq = groupUserSysSeq;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}	

}
