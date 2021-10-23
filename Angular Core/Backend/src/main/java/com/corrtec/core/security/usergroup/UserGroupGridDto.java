package com.corrtec.core.security.usergroup;

/**
 * This is the Dto for the Grid Screen of the security entity 'User Group' <br>
 * It contains data attributes which are required on the UI Grid screen.
 * 
 * @author Taimoor Adil
 * @see com.corrtec.core.security.usergroup.UserGroupModel
 */
public class UserGroupGridDto {
	
	
	private long sysSeq;

	private String groupCode;

	private String groupName;

	private String statusDescr;
		
	private byte groupType;
	
	private String siteName;
	
	private String policyName;

	public UserGroupGridDto() {}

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

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	public byte getGroupType() {
		return groupType;
	}

	public void setGroupType(byte groupType) {
		this.groupType = groupType;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}
	
	
	

}
