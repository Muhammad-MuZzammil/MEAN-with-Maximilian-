package com.corrtec.core.security.usergroup;

public class UserGroupLookupDto {
	private long sysSeq;

	private String groupCode;

	private String groupName;

	private Long status;
	
	private String statusDescr;

	public UserGroupLookupDto()
	{
		
	}
	
	public UserGroupLookupDto(long sysSeq, String groupCode, String groupName, Long status, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.groupCode = groupCode;
		this.groupName = groupName;
		this.status = status;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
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

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	
}
