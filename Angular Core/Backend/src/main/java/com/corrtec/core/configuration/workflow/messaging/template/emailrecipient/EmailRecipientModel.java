package com.corrtec.core.configuration.workflow.messaging.template.emailrecipient;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.security.usergroup.UserGroupModel;

@Entity
@Table(schema = "crlmtmeta", name = "DL_ACTION_MSG_TMPL_EMAIL")
public class EmailRecipientModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "MSG_TMPL_EMAIL_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "USR_SYS_SEQ", nullable = true)
	private Integer userSysSeq;

	@Column(name = "USR_EMAIL", length = 50, nullable = true)
	private String emailAddress;

	@Column(name = "DL_ACTION_MSG_TMPL_SYS_SEQ", nullable = false)
	private Long msgTemplateSysSeq;

	@Column(name = "IS_GRP_BASED", nullable = false)
	private Byte groupBased;

	@Column(name = "GRP_SYS_SEQ", nullable = true)
	private Integer grpSysSeq;

	@Column(name = "IS_FREE_TEXT", nullable = false)
	private Byte freeText;

	@Column(name = "IS_USR_BASED", nullable = false)
	private Byte userBased;

	@Column(name = "IS_TO_ADDRESS", nullable = false)
	private Byte toAddress;

	@Column(name = "IS_CC_ADDRESS", nullable = false)
	private Byte ccAddress;

	@Column(name = "IS_BCC_ADDRESS", nullable = false)
	private Byte bccAddress;

//	@Version
	@Column(name = "VERSION_NO", nullable = false)
	private int versionNo;

	@Column(name = "STATUS", nullable = false)
	private int status;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@ManyToOne()
	@JoinColumn(name = "DL_ACTION_MSG_TMPL_SYS_SEQ", referencedColumnName = "MSG_TMPL_SYS_SEQ", insertable = false, updatable = false)
	private MessageTemplateModel messageTemplateModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "USR_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel userModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "GRP_SYS_SEQ", referencedColumnName = "GRP_SYS_SEQ", insertable = false, updatable = false)
	private UserGroupModel userGroupModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Integer getUserSysSeq() {
		return userSysSeq;
	}

	public void setUserSysSeq(Integer userSysSeq) {
		this.userSysSeq = userSysSeq;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public Long getMsgTemplateSysSeq() {
		return msgTemplateSysSeq;
	}

	public void setMsgTemplateSysSeq(Long msgTemplateSysSeq) {
		this.msgTemplateSysSeq = msgTemplateSysSeq;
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

	public Byte getFreeText() {
		return freeText;
	}

	public void setFreeText(Byte freeText) {
		this.freeText = freeText;
	}

	public Byte getUserBased() {
		return userBased;
	}

	public void setUserBased(Byte userBased) {
		this.userBased = userBased;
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

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public MessageTemplateModel getMessageTemplateModel() {
		return messageTemplateModel;
	}

	public void setMessageTemplateModel(MessageTemplateModel messageTemplateModel) {
		this.messageTemplateModel = messageTemplateModel;
	}

	public UserModel getUserModel() {
		return userModel;
	}

	public void setUserModel(UserModel userModel) {
		this.userModel = userModel;
	}

	public UserGroupModel getUserGroupModel() {
		return userGroupModel;
	}

	public void setUserGroupModel(UserGroupModel userGroupModel) {
		this.userGroupModel = userGroupModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
