/**
 * 
 */
package com.corrtec.corrrisk.common.comment;

import java.io.Serializable;
import java.sql.Timestamp;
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

/**
 * The persistent class for the TRX_COMMENT database table.
 * 
 * @author Abdul Hadi
 *
 */
@Entity
@Table(schema = "corrriskadmin", name = "trx_comment")
public class CommentModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TRX_COMMENT_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private Long sysSeq;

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

	// UserModel must be fetched in LAZY mode because it is a very huge Model (with many child entities as well)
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

	public CommentModel() {
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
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

	public void setStandardCommSysSeq(Long standarddCommSysSeq) {
		this.standardCommSysSeq = standarddCommSysSeq;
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

	public Long getChildDealSysSeq() {
		return childDealSysSeq;
	}

	public void setChildDealSysSeq(Long childDealSysSeq) {
		this.childDealSysSeq = childDealSysSeq;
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

	public Long getParentDealSysSeq() {
		return parentDealSysSeq;
	}

	public void setParentDealSysSeq(Long parentDealSysSeq) {
		this.parentDealSysSeq = parentDealSysSeq;
	}

	public Long getCommentUserSysSeq() {
		return commentUserSysSeq;
	}

	public void setCommentUserSysSeq(Long commentUserSysSeq) {
		this.commentUserSysSeq = commentUserSysSeq;
	}

	public StandardCommentModel getStandardCommentModel() {
		return standardCommentModel;
	}

	public void setStandardCommentModel(StandardCommentModel standardCommentModel) {
		this.standardCommentModel = standardCommentModel;
	}

	public UserModel getCommentUserModel() {
		return commentUserModel;
	}

	public void setCommentUserModel(UserModel commentUserModel) {
		this.commentUserModel = commentUserModel;
	}

	public StatusModel getParentDealStatusModel() {
		return parentDealStatusModel;
	}

	public void setParentDealStatusModel(StatusModel parentDealStatusModel) {
		this.parentDealStatusModel = parentDealStatusModel;
	}

	public StatusModel getChildDealStatusModel() {
		return childDealStatusModel;
	}

	public void setChildDealStatusModel(StatusModel childDealStatusModel) {
		this.childDealStatusModel = childDealStatusModel;
	}

	public Long getCommentStatus() {
		return commentStatus;
	}

	public void setCommentStatus(Long commentStatus) {
		this.commentStatus = commentStatus;
	}

	
}
