package com.corrtec.corrrisk.messaging.common.message;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.configuration.workflow.messaging.template.emailrecipient.EmailRecipientModel;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.transaction.TransactionModel;

@Entity
@Table(schema = "CORRRISKADMIN", name = "DL_ACTION_MSG")
public class MessageModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DL_ACTION_MSG_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "DL_ACTN_MSG_TMPL_TODO_SYS_SEQ", nullable = true)
	private Long msgTemplateTodoSysSeq;

	@Column(name = "DL_ACTN_MSG_TMPL_EMAIL_SYS_SEQ", nullable = true)
	private Long msgTemplateEmailSysSeq;

	@Column(name = "TRX_SYS_SEQ", nullable = true)
	private Long trxSysSeq;

	@Column(name = "TRX_PB_SYS_SEQ", nullable = true)
	private Long trxPbSysSeq;

	@Column(name = "TRX_DIST_SYS_SEQ", nullable = true)
	private Long trxDistSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = true)
	private Long trxAmendSysSeq;

	@Column(name = "TRX_PB_AMD_SYS_SEQ", nullable = true)
	private Long trxPbAmendSysSeq;

	@Column(name = "TRX_DIST_AMD_SYS_SEQ", nullable = true)
	private Long trxDistAmendSysSeq;

	@Column(name = "SENT_ON", nullable = false)
	private Date sentOn;

	@Column(name = "DL_STATUS", nullable = false)
	private Long dealStatus;

	@Column(name = "MSG_SUBJECT", length = 3000, nullable = false)
	private String msgSubject;

	@Column(name = "MSG_DETAIL", length = 5000, nullable = false)
	private String msgDetail;

	@Column(name = "IS_READ", nullable = false)
	private Byte read;
	@Column(name = "READ_ON", nullable = false)
	private Date readOn;
	@Column(name = "READ_BY", nullable = false)
	private Long readBy;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_ACTN_MSG_TMPL_TODO_SYS_SEQ", referencedColumnName = "MSG_TMPL_TODO_SYS_SEQ", insertable = false, updatable = false)
	private TodoRecipientModel todoRecipientModel;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "DL_ACTN_MSG_TMPL_EMAIL_SYS_SEQ", referencedColumnName = "MSG_TMPL_EMAIL_SYS_SEQ", insertable = false, updatable = false)
	private EmailRecipientModel emailRecipientModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "TRX_SYS_SEQ", referencedColumnName = "TRX_SYS_SEQ", insertable = false, updatable = false)
	private TransactionModel transactionModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "TRX_PB_SYS_SEQ", referencedColumnName = "TRX_PB_SYS_SEQ", insertable = false, updatable = false)
	private PartBoughtModel partBoughtModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "TRX_DIST_SYS_SEQ", referencedColumnName = "TRX_DIST_SYS_SEQ", insertable = false, updatable = false)
	private DistributionModel distributionModel;

	@ManyToOne(optional = true)
	@JoinColumn(name = "READ_BY", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel userModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getMsgTemplateTodoSysSeq() {
		return msgTemplateTodoSysSeq;
	}

	public void setMsgTemplateTodoSysSeq(Long msgTemplateTodoSysSeq) {
		this.msgTemplateTodoSysSeq = msgTemplateTodoSysSeq;
	}

	public Long getMsgTemplateEmailSysSeq() {
		return msgTemplateEmailSysSeq;
	}

	public void setMsgTemplateEmailSysSeq(Long msgTemplateEmailSysSeq) {
		this.msgTemplateEmailSysSeq = msgTemplateEmailSysSeq;
	}

	public Long getTrxSysSeq() {
		return trxSysSeq;
	}

	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}

	public Long getTrxPbSysSeq() {
		return trxPbSysSeq;
	}

	public void setTrxPbSysSeq(Long trxPbSysSeq) {
		this.trxPbSysSeq = trxPbSysSeq;
	}

	public Long getTrxDistSeq() {
		return trxDistSeq;
	}

	public void setTrxDistSeq(Long trxDistSeq) {
		this.trxDistSeq = trxDistSeq;
	}

	public Date getReadOn() {
		return readOn;
	}

	public void setReadOn(Date readOn) {
		this.readOn = readOn;
	}

	public Long getReadBy() {
		return readBy;
	}

	public void setReadBy(Long readBy) {
		this.readBy = readBy;
	}

	public Long getTrxAmendSysSeq() {
		return trxAmendSysSeq;
	}

	public void setTrxAmendSysSeq(Long trxAmendSysSeq) {
		this.trxAmendSysSeq = trxAmendSysSeq;
	}

	public Long getTrxPbAmendSysSeq() {
		return trxPbAmendSysSeq;
	}

	public void setTrxPbAmendSysSeq(Long trxPbAmendSysSeq) {
		this.trxPbAmendSysSeq = trxPbAmendSysSeq;
	}

	public Long getTrxDistAmendSysSeq() {
		return trxDistAmendSysSeq;
	}

	public void setTrxDistAmendSysSeq(Long trxDistAmendSysSeq) {
		this.trxDistAmendSysSeq = trxDistAmendSysSeq;
	}

	public Date getSentOn() {
		return sentOn;
	}

	public void setSentOn(Date sentOn) {
		this.sentOn = sentOn;
	}

	public Long getDealStatus() {
		return dealStatus;
	}

	public void setDealStatus(Long dealStatus) {
		this.dealStatus = dealStatus;
	}

	public String getMsgSubject() {
		return msgSubject;
	}

	public void setMsgSubject(String msgSubject) {
		this.msgSubject = msgSubject;
	}

	public String getMsgDetail() {
		return msgDetail;
	}

	public void setMsgDetail(String msgDetail) {
		this.msgDetail = msgDetail;
	}

	public Byte getRead() {
		return read;
	}

	public void setRead(Byte read) {
		this.read = read;
	}

	public TodoRecipientModel getTodoRecipientModel() {
		return todoRecipientModel;
	}

	public void setTodoRecipientModel(TodoRecipientModel todoRecipientModel) {
		this.todoRecipientModel = todoRecipientModel;
	}

	public EmailRecipientModel getEmailRecipientModel() {
		return emailRecipientModel;
	}

	public void setEmailRecipientModel(EmailRecipientModel emailRecipientModel) {
		this.emailRecipientModel = emailRecipientModel;
	}

	public TransactionModel getTransactionModel() {
		return transactionModel;
	}

	public void setTransactionModel(TransactionModel transactionModel) {
		this.transactionModel = transactionModel;
	}

	public PartBoughtModel getPartBoughtModel() {
		return partBoughtModel;
	}

	public void setPartBoughtModel(PartBoughtModel partBoughtModel) {
		this.partBoughtModel = partBoughtModel;
	}

	public DistributionModel getDistributionModel() {
		return distributionModel;
	}

	public void setDistributionModel(DistributionModel distributionModel) {
		this.distributionModel = distributionModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
