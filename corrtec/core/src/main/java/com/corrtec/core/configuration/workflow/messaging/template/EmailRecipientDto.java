package com.corrtec.core.configuration.workflow.messaging.template;

public class EmailRecipientDto {
	private long sysSeq;
	private Long msgTemplateSysSeq;
	private Integer userSysSeq;
	private Byte userBased;
	private String emailAddress;
	private Byte freeText;
	private Byte groupBased;
	private Integer grpSysSeq;
	private Byte toAddress;
	private Byte ccAddress;
	private Byte bccAddress;
	private String username;
	private String groupName;
	private String groupCode;

	public EmailRecipientDto() {
		super();
		// TODO Auto-generated constructor stub
	}

//	private String statusDescr;
	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public EmailRecipientDto(long sysSeq, Long msgTemplateSysSeq, Integer userSysSeq, Byte userBased,
			String emailAddress, Byte freeText, Byte groupBased, Integer grpSysSeq, Byte toAddress, Byte ccAddress,
			Byte bccAddress, String username, String groupName, String groupCode) {
		super();
		this.sysSeq = sysSeq;
		this.msgTemplateSysSeq = msgTemplateSysSeq;
		this.userSysSeq = userSysSeq;
		this.userBased = userBased;
		this.emailAddress = emailAddress;
		this.freeText = freeText;
		this.groupBased = groupBased;
		this.grpSysSeq = grpSysSeq;
		this.toAddress = toAddress;
		this.ccAddress = ccAddress;
		this.bccAddress = bccAddress;
		this.username = username;
		this.groupName = groupName;
		this.groupCode = groupCode;
	}

	public Long getMsgTemplateSysSeq() {
		return msgTemplateSysSeq;
	}

	public void setMsgTemplateSysSeq(Long msgTemplateSysSeq) {
		this.msgTemplateSysSeq = msgTemplateSysSeq;
	}

	public Integer getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(Integer userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public Byte getUserBased() {
		return userBased;
	}

	public void setUserBased(Byte userBased) {
		this.userBased = userBased;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public Byte getFreeText() {
		return freeText;
	}

	public void setFreeText(Byte freeText) {
		this.freeText = freeText;
	}

	public Byte getGroupBased() {
		return groupBased;
	}

	public void setGroupBased(Byte groupBased) {
		this.groupBased = groupBased;
	}

	public Integer getGrpSysSeq() {
		return grpSysSeq;
	}

	public void setGrpSysSeq(Integer grpSysSeq) {
		this.grpSysSeq = grpSysSeq;
	}

	public Byte getToAddress() {
		return toAddress;
	}

	public void setToAddress(Byte toAddress) {
		this.toAddress = toAddress;
	}

	public Byte getCcAddress() {
		return ccAddress;
	}

	public void setCcAddress(Byte ccAddress) {
		this.ccAddress = ccAddress;
	}

	public Byte getBccAddress() {
		return bccAddress;
	}

	public void setBccAddress(Byte bccAddress) {
		this.bccAddress = bccAddress;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

}
