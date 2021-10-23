package com.corrtec.corrrisk.messaging.common.email;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;

@Entity
@Table(schema = "CORRRISKADMIN", name = "DL_ACTN_MSG_EMAIL_FAIL")
public class FailedEmailMessageModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_ACTN_MSG_EMAIL_FAIL_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "DL_ACTION_MSG_TMPL_SYS_SEQ", nullable = true)
	private long msgTemplateSysSeq;

	@Column(name = "DT_STAMP", nullable = true)
	private Date dateStamp;

	@Column(name = "DL_INFO", nullable = true)
	private String dealInfo;

	@Column(name = "SMTP_ERR_MSG", nullable = false)
	private String smtpErrorMsg;

	@ManyToOne()
	@JoinColumn(name = "DL_ACTION_MSG_TMPL_SYS_SEQ", referencedColumnName = "MSG_TMPL_SYS_SEQ", insertable = false, updatable = false)
	private MessageTemplateModel messageTemplateModel;

	public FailedEmailMessageModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FailedEmailMessageModel(long sysSeq, long msgTemplateSysSeq, Date dateStamp, String dealInfo,
			String smtpErrorMsg, MessageTemplateModel messageTemplateModel) {
		super();
		this.sysSeq = sysSeq;
		this.msgTemplateSysSeq = msgTemplateSysSeq;
		this.dateStamp = dateStamp;
		this.dealInfo = dealInfo;
		this.smtpErrorMsg = smtpErrorMsg;
		this.messageTemplateModel = messageTemplateModel;
	}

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

	public Date getDateStamp() {
		return dateStamp;
	}

	public void setDateStamp(Date dateStamp) {
		this.dateStamp = dateStamp;
	}

	public String getDealInfo() {
		return dealInfo;
	}

	public void setDealInfo(String dealInfo) {
		this.dealInfo = dealInfo;
	}

	public String getSmtpErrorMsg() {
		return smtpErrorMsg;
	}

	public void setSmtpErrorMsg(String smtpErrorMsg) {
		this.smtpErrorMsg = smtpErrorMsg;
	}

	public MessageTemplateModel getMessageTemplateModel() {
		return messageTemplateModel;
	}

	public void setMessageTemplateModel(MessageTemplateModel messageTemplateModel) {
		this.messageTemplateModel = messageTemplateModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
