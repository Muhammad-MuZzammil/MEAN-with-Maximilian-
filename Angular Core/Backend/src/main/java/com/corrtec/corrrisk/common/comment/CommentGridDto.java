/**
 * 
 */
package com.corrtec.corrrisk.common.comment;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * This Dto would be used to display <b> both Grid & Detail </b> of a Deal
 * comment record.
 * 
 * @author Abdul Hadi
 *
 */
@SuppressWarnings("serial")
public class CommentGridDto implements Serializable {

	private Long sysSeq;

	private String commentText;

	private int commentType;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy'  'HH:mm:ss")
	private Date commentTimeStamp;

	private Long standardCommSysSeq;
	
	private String standardCommHeader;
	
	private String standardCommDescr;
	
	private Long commentUserSysSeq;

	private String commentUserName;
	
	private String siteCode;
	
	private String parentDealType;

	private Long parentDealStatus;
	
	private String parentDealStatusDescr;

	private Long parentDealSysSeq;
	
	private String commentStatus;

	private String childDealType;

	private Long childDealStatus;

	private String childDealStatusDescr;
	
	private Long childDealSysSeq;

	public CommentGridDto() {
		
	}
	


	public CommentGridDto(Long sysSeq, String commentText, int commentType, Date commentTimeStamp,
			Long standardCommSysSeq, String standardCommHeader, String standardCommDescr, Long commentUserSysSeq,
			String commentUserName, String parentDealType, Long parentDealStatus,
			String parentDealStatusDescr, Long parentDealSysSeq, String commentStatus, String childDealType,
			Long childDealStatus, String childDealStatusDescr, Long childDealSysSeq, String siteCode) {
		super();
		this.sysSeq = sysSeq;
		this.commentText = commentText;
		this.commentType = commentType;
		this.commentTimeStamp = commentTimeStamp;
		this.standardCommSysSeq = standardCommSysSeq;
		this.standardCommHeader = standardCommHeader;
		this.standardCommDescr = standardCommDescr;
		this.commentUserSysSeq = commentUserSysSeq;
		this.commentUserName = commentUserName;
		this.parentDealType = parentDealType;
		this.parentDealStatus = parentDealStatus;
		this.parentDealStatusDescr = parentDealStatusDescr;
		this.parentDealSysSeq = parentDealSysSeq;
		this.commentStatus = commentStatus;
		this.childDealType = childDealType;
		this.childDealStatus = childDealStatus;
		this.childDealStatusDescr = childDealStatusDescr;
		this.childDealSysSeq = childDealSysSeq;
		this.siteCode = siteCode;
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

	public void setStandardCommSysSeq(Long standardCommSysSeq) {
		this.standardCommSysSeq = standardCommSysSeq;
	}

	public String getStandardCommHeader() {
		return standardCommHeader;
	}

	public void setStandardCommHeader(String standardCommHeader) {
		this.standardCommHeader = standardCommHeader;
	}

	public String getStandardCommDescr() {
		return standardCommDescr;
	}

	public void setStandardCommDescr(String standardCommDescr) {
		this.standardCommDescr = standardCommDescr;
	}

	public String getCommentStatus() {
		return commentStatus;
	}



	public void setCommentStatus(String commentStatus) {
		this.commentStatus = commentStatus;
	}



	public Long getCommentUserSysSeq() {
		return commentUserSysSeq;
	}

	public void setCommentUserSysSeq(Long commentUserSysSeq) {
		this.commentUserSysSeq = commentUserSysSeq;
	}

	public String getCommentUserName() {
		return commentUserName;
	}

	public void setCommentUserName(String commentUserName) {
		this.commentUserName = commentUserName;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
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

	public String getParentDealStatusDescr() {
		return parentDealStatusDescr;
	}

	public void setParentDealStatusDescr(String parentDealStatusDescr) {
		this.parentDealStatusDescr = parentDealStatusDescr;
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

	public String getChildDealStatusDescr() {
		return childDealStatusDescr;
	}

	public void setChildDealStatusDescr(String childDealStatusDescr) {
		this.childDealStatusDescr = childDealStatusDescr;
	}

	public Long getChildDealSysSeq() {
		return childDealSysSeq;
	}

	public void setChildDealSysSeq(Long childDealSysSeq) {
		this.childDealSysSeq = childDealSysSeq;
	}

	
}
