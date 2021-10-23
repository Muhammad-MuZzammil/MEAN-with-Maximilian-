package com.corrtec.corrrisk.common.commentbackup;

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

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.standardcomment.StandardCommentModel;

@Entity
@Table(schema = "corrriskadmin", name = "TRX_COMMENT_BK")
public class CommentBackupModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "TRX_COMMENT_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private Long sysSeq;

	@Column(name = "TRX_AMD_SYS_SEQ", nullable = false, precision = 10)
	private Long trxAmdSysSeq;

	@Column(name = "COMMENT_TEXT", length = 1000)
	private String commentText;

	@Column(name = "COMMENT_TYPE", nullable = false, precision = 1)
	private int commentType;

	@Column(name = "DT_TIME", nullable = false)
	private Date commentTimeStamp;

	@Column(name = "STD_COMM_SYS_SEQ", precision = 10)
	private Long standardCommSysSeq;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "STD_COMM_SYS_SEQ", updatable = false, insertable = false, referencedColumnName = "COMT_SYS_SEQ")
	private StandardCommentModel standardCommentModel;

	@Column(name = "USER_SYS_SEQ", nullable = false, precision = 19)
	private Long commentUserSysSeq;

	// UserModel must be fetched in LAZY mode because it is a very huge Model (with
	// many child entities as well)
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "USER_SYS_SEQ", referencedColumnName = "ID", insertable = false, updatable = false)
	private UserModel commentUserModel;

	@Column(name = "TRX_PRNT_DL_TYPE", nullable = false, length = 2)
	private String parentDealType;

	@Column(name = "TRX_PRNT_STATUS", nullable = false, precision = 10)
	private Long parentDealStatus;

	@Column(name = "TRX_COMMENT_STS", nullable = false, precision = 10)
	private Long commentStatus;

	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "TRX_COMMENT_STS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel commentStatusModel;

	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	@JoinColumn(name = "TRX_PRNT_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel parentDealStatusModel;

	@Column(name = "TRX_PRNT_SYS_SEQ", nullable = false, precision = 10)
	private Long parentDealSysSeq;

	@Column(name = "TRX_CHILD_DL_TYPE", length = 2)
	private String childDealType;

	@Column(name = "TRX_CHILD_STATUS", precision = 10)
	private Long childDealStatus;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "TRX_CHILD_STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel childDealStatusModel;

	@Column(name = "TRX_CHILD_SYS_SEQ", precision = 10)
	private Long childDealSysSeq;

	public CommentBackupModel() {
	}

	public CommentBackupModel(Long sysSeq, Long trxAmdSysSeq, String commentText, int commentType,
			Date commentTimeStamp, Long standardCommSysSeq, StandardCommentModel standardCommentModel,
			Long commentUserSysSeq, UserModel commentUserModel, String parentDealType, Long parentDealStatus,
			Long commentStatus, StatusModel commentStatusModel, StatusModel parentDealStatusModel,
			Long parentDealSysSeq, String childDealType, Long childDealStatus, StatusModel childDealStatusModel,
			Long childDealSysSeq) {
		super();
		this.sysSeq = sysSeq;
		this.trxAmdSysSeq = trxAmdSysSeq;
		this.commentText = commentText;
		this.commentType = commentType;
		this.commentTimeStamp = commentTimeStamp;
		this.standardCommSysSeq = standardCommSysSeq;
		this.standardCommentModel = standardCommentModel;
		this.commentUserSysSeq = commentUserSysSeq;
		this.commentUserModel = commentUserModel;
		this.parentDealType = parentDealType;
		this.parentDealStatus = parentDealStatus;
		this.commentStatus = commentStatus;
		this.commentStatusModel = commentStatusModel;
		this.parentDealStatusModel = parentDealStatusModel;
		this.parentDealSysSeq = parentDealSysSeq;
		this.childDealType = childDealType;
		this.childDealStatus = childDealStatus;
		this.childDealStatusModel = childDealStatusModel;
		this.childDealSysSeq = childDealSysSeq;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getTrxAmdSysSeq() {
		return trxAmdSysSeq;
	}

	public void setTrxAmdSysSeq(Long trxAmdSysSeq) {
		this.trxAmdSysSeq = trxAmdSysSeq;
	}

	public String getCommentText() {
		return commentText;
	}

	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}

	public int getCommentType() {
		return commentType;
	}

	public void setCommentType(int commentType) {
		this.commentType = commentType;
	}

	public Date getCommentTimeStamp() {
		return commentTimeStamp;
	}

	public void setCommentTimeStamp(Date commentTimeStamp) {
		this.commentTimeStamp = commentTimeStamp;
	}

	public Long getStandardCommSysSeq() {
		return standardCommSysSeq;
	}

	public void setStandardCommSysSeq(Long standardCommSysSeq) {
		this.standardCommSysSeq = standardCommSysSeq;
	}

	public StandardCommentModel getStandardCommentModel() {
		return standardCommentModel;
	}

	public void setStandardCommentModel(StandardCommentModel standardCommentModel) {
		this.standardCommentModel = standardCommentModel;
	}

	public Long getCommentUserSysSeq() {
		return commentUserSysSeq;
	}

	public void setCommentUserSysSeq(Long commentUserSysSeq) {
		this.commentUserSysSeq = commentUserSysSeq;
	}

	public UserModel getCommentUserModel() {
		return commentUserModel;
	}

	public void setCommentUserModel(UserModel commentUserModel) {
		this.commentUserModel = commentUserModel;
	}

	public String getParentDealType() {
		return parentDealType;
	}

	public void setParentDealType(String parentDealType) {
		this.parentDealType = parentDealType;
	}

	public Long getParentDealStatus() {
		return parentDealStatus;
	}

	public void setParentDealStatus(Long parentDealStatus) {
		this.parentDealStatus = parentDealStatus;
	}

	public Long getCommentStatus() {
		return commentStatus;
	}

	public void setCommentStatus(Long commentStatus) {
		this.commentStatus = commentStatus;
	}

	public StatusModel getCommentStatusModel() {
		return commentStatusModel;
	}

	public void setCommentStatusModel(StatusModel commentStatusModel) {
		this.commentStatusModel = commentStatusModel;
	}

	public StatusModel getParentDealStatusModel() {
		return parentDealStatusModel;
	}

	public void setParentDealStatusModel(StatusModel parentDealStatusModel) {
		this.parentDealStatusModel = parentDealStatusModel;
	}

	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public String getChildDealType() {
		return childDealType;
	}

	public void setChildDealType(String childDealType) {
		this.childDealType = childDealType;
	}

	public Long getChildDealStatus() {
		return childDealStatus;
	}

	public void setChildDealStatus(Long childDealStatus) {
		this.childDealStatus = childDealStatus;
	}

	public StatusModel getChildDealStatusModel() {
		return childDealStatusModel;
	}

	public void setChildDealStatusModel(StatusModel childDealStatusModel) {
		this.childDealStatusModel = childDealStatusModel;
	}

	public Long getChildDealSysSeq() {
		return childDealSysSeq;
	}

	public void setChildDealSysSeq(Long childDealSysSeq) {
		this.childDealSysSeq = childDealSysSeq;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}