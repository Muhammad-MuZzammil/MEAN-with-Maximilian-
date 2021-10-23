package com.corrtec.core.configuration.workflow.messaging.template.todorecipient;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;
import com.corrtec.core.security.usergroup.UserGroupModel;

@Entity
@Table(schema = "crlmtmeta", name = "DL_ACTION_MSG_TMPL_TODO")
public class TodoRecipientModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "MSG_TMPL_TODO_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "DL_ACTION_MSG_TMPL_SYS_SEQ", nullable = false)
	private long msgTemplateSysSeq;

	@Column(name = "GRP_SYS_SEQ", nullable = false)
	private long grpSysSeq;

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

	@ManyToOne()
	@JoinColumn(name = "GRP_SYS_SEQ", referencedColumnName = "GRP_SYS_SEQ", insertable = false, updatable = false)
	private UserGroupModel userGroupModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public long getMsgTemplateSysSeq() {
		return msgTemplateSysSeq;
	}

	public void setMsgTemplateSysSeq(long msgTemplateSysSeq) {
		this.msgTemplateSysSeq = msgTemplateSysSeq;
	}

	public long getGrpSysSeq() {
		return grpSysSeq;
	}

	public void setGrpSysSeq(long grpSysSeq) {
		this.grpSysSeq = grpSysSeq;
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
