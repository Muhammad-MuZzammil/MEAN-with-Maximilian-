package com.corrtec.core.configuration.workflow.messaging.template;

public class GroupLookupDto {

	private long groupSysSeq;
	private String groupCode;
	private String groupDescr;
	
	public GroupLookupDto() {
		
	}
	
	public GroupLookupDto(long groupSysSeq, String groupCode, String groupDescr) {
		super();
		this.groupSysSeq = groupSysSeq;
		this.groupCode = groupCode;
		this.groupDescr = groupDescr;
	}

	public long getGroupSysSeq() {
		return groupSysSeq;
	}

	public void setGroupSysSeq(long groupSysSeq) {
		this.groupSysSeq = groupSysSeq;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getGroupDescr() {
		return groupDescr;
	}

	public void setGroupDescr(String groupDescr) {
		this.groupDescr = groupDescr;
	}

	
	
}
